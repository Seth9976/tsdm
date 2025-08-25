package org.apache.tika.pipes;

import d3.e;
import d3.g;
import e3.c;
import j..util.Optional;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import jeb.synthetic.TWR;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.detect.Detector;
import org.apache.tika.exception.EncryptedDocumentException;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.extractor.BasicEmbeddedDocumentBytesHandler;
import org.apache.tika.extractor.DocumentSelector;
import org.apache.tika.extractor.EmbeddedDocumentByteStoreExtractorFactory;
import org.apache.tika.extractor.EmbeddedDocumentBytesHandler;
import org.apache.tika.extractor.EmbeddedDocumentExtractor;
import org.apache.tika.extractor.EmbeddedDocumentExtractorFactory;
import org.apache.tika.extractor.RUnpackExtractor;
import org.apache.tika.extractor.RUnpackExtractorFactory;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.metadata.filter.MetadataFilter;
import org.apache.tika.metadata.listfilter.MetadataListFilter;
import org.apache.tika.metadata.listfilter.NoOpListFilter;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.DigestingParser.Digester;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.parser.RecursiveParserWrapper;
import org.apache.tika.pipes.emitter.EmitData;
import org.apache.tika.pipes.emitter.EmitKey;
import org.apache.tika.pipes.emitter.Emitter;
import org.apache.tika.pipes.emitter.EmitterManager;
import org.apache.tika.pipes.emitter.StreamEmitter;
import org.apache.tika.pipes.emitter.TikaEmitterException;
import org.apache.tika.pipes.extractor.EmbeddedDocumentBytesConfig;
import org.apache.tika.pipes.extractor.EmittingEmbeddedDocumentBytesHandler;
import org.apache.tika.pipes.fetcher.Fetcher;
import org.apache.tika.pipes.fetcher.FetcherManager;
import org.apache.tika.sax.BasicContentHandlerFactory;
import org.apache.tika.sax.RecursiveParserWrapperHandler;
import org.apache.tika.utils.ExceptionUtils;
import org.apache.tika.utils.StringUtils;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import q3.b;
import q3.d;

public class PipesServer implements Runnable {
    static class MetadataListAndEmbeddedBytes {
        final Optional embeddedDocumentBytesHandler;
        List metadataList;

        public MetadataListAndEmbeddedBytes(List list0, EmbeddedDocumentBytesHandler embeddedDocumentBytesHandler0) {
            this.metadataList = list0;
            this.embeddedDocumentBytesHandler = Optional.ofNullable(embeddedDocumentBytesHandler0);
        }

        public void filter(MetadataListFilter metadataListFilter0) {
            this.metadataList = metadataListFilter0.filter(this.metadataList);
        }

        public EmbeddedDocumentBytesHandler getEmbeddedDocumentBytesHandler() {
            return (EmbeddedDocumentBytesHandler)this.embeddedDocumentBytesHandler.get();
        }

        public List getMetadataList() {
            return this.metadataList;
        }

        public boolean hasEmbeddedDocumentByteStore() {
            return this.embeddedDocumentBytesHandler.isPresent();
        }

        public boolean toBePackagedForStreamEmitter() {
            return !(this.embeddedDocumentBytesHandler.get() instanceof EmittingEmbeddedDocumentBytesHandler);
        }
    }

    public static enum STATUS {
        READY,
        CALL,
        PING,
        FAILED_TO_START,
        FETCHER_NOT_FOUND,
        EMITTER_NOT_FOUND,
        FETCHER_INITIALIZATION_EXCEPTION,
        FETCH_EXCEPTION,
        PARSE_SUCCESS,
        PARSE_EXCEPTION_NO_EMIT,
        EMIT_SUCCESS,
        EMIT_SUCCESS_PARSE_EXCEPTION,
        EMIT_EXCEPTION,
        OOM,
        TIMEOUT,
        EMPTY_OUTPUT,
        INTERMEDIATE_RESULT;

        public byte getByte() {
            return (byte)(this.ordinal() + 1);
        }

        public static STATUS lookup(int v) {
            if(v - 1 < 0) {
                throw new IllegalArgumentException("byte must be > 0");
            }
            STATUS[] arr_pipesServer$STATUS = STATUS.values();
            if(v - 1 >= arr_pipesServer$STATUS.length) {
                throw new IllegalArgumentException("byte with index " + (v - 1) + " must be < " + arr_pipesServer$STATUS.length);
            }
            return arr_pipesServer$STATUS[v - 1];
        }
    }

    private static final b LOG = null;
    public static final int TIMEOUT_EXIT_CODE = 17;
    private Parser autoDetectParser;
    private long checkForTimeoutMs;
    private Detector detector;
    private Digester digester;
    private EmitterManager emitterManager;
    private FetcherManager fetcherManager;
    private final DataInputStream input;
    private final Object[] lock;
    private final long maxForEmitBatchBytes;
    private final DataOutputStream output;
    private volatile boolean parsing;
    private Parser rMetaParser;
    private final long serverParseTimeoutMillis;
    private final long serverWaitTimeoutMillis;
    private volatile long since;
    private TikaConfig tikaConfig;
    private final Path tikaConfigPath;

    static {
        PipesServer.LOG = d.b(PipesServer.class);
    }

    public PipesServer(Path path0, InputStream inputStream0, PrintStream printStream0, long v, long v1, long v2) {
        this.lock = new Object[0];
        this.checkForTimeoutMs = 1000L;
        this.tikaConfigPath = path0;
        this.input = new DataInputStream(inputStream0);
        this.output = new DataOutputStream(printStream0);
        this.maxForEmitBatchBytes = v;
        this.serverParseTimeoutMillis = v1;
        this.serverWaitTimeoutMillis = v2;
        this.parsing = false;
        this.since = System.currentTimeMillis();
    }

    private void _preParse(FetchEmitTuple fetchEmitTuple0, TikaInputStream tikaInputStream0, Metadata metadata0, ParseContext parseContext0) {
        Digester digestingParser$Digester0 = this.digester;
        if(digestingParser$Digester0 != null) {
            try {
                digestingParser$Digester0.digest(tikaInputStream0, metadata0, parseContext0);
            }
            catch(IOException iOException0) {
                PipesServer.LOG.i("problem digesting: " + fetchEmitTuple0.getId(), iOException0);
            }
        }
        try {
            MediaType mediaType0 = this.detector.detect(tikaInputStream0, metadata0);
            metadata0.set("Content-Type", mediaType0.toString());
            metadata0.set(TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE, mediaType0.toString());
        }
        catch(IOException iOException1) {
            PipesServer.LOG.i("problem detecting: " + fetchEmitTuple0.getId(), iOException1);
        }
        EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig0 = (EmbeddedDocumentBytesConfig)parseContext0.get(EmbeddedDocumentBytesConfig.class);
        if(embeddedDocumentBytesConfig0 != null && embeddedDocumentBytesConfig0.isIncludeOriginal()) {
            EmbeddedDocumentBytesHandler embeddedDocumentBytesHandler0 = (EmbeddedDocumentBytesHandler)parseContext0.get(EmbeddedDocumentBytesHandler.class);
            try(InputStream inputStream0 = Files.newInputStream(tikaInputStream0.getPath(), new OpenOption[0])) {
                embeddedDocumentBytesHandler0.add(0, metadata0, inputStream0);
                if(inputStream0 != null) {
                }
            }
            catch(IOException iOException2) {
                PipesServer.LOG.i("problem reading source file into embedded document byte store", iOException2);
            }
        }
    }

    private void actuallyParse(FetchEmitTuple fetchEmitTuple0) {
        MetadataListAndEmbeddedBytes pipesServer$MetadataListAndEmbeddedBytes0;
        long v = System.currentTimeMillis();
        Fetcher fetcher0 = this.getFetcher(fetchEmitTuple0);
        if(fetcher0 != null) {
            b b0 = PipesServer.LOG;
            if(b0.k()) {
                b0.s("timer -- got fetcher: {}ms", ((long)(System.currentTimeMillis() - v)));
            }
            try {
                long v1 = System.currentTimeMillis();
                pipesServer$MetadataListAndEmbeddedBytes0 = null;
                pipesServer$MetadataListAndEmbeddedBytes0 = this.parseFromTuple(fetchEmitTuple0, fetcher0);
                if(b0.k()) {
                    b0.s("timer -- to parse: {} ms", ((long)(System.currentTimeMillis() - v1)));
                }
                if(pipesServer$MetadataListAndEmbeddedBytes0 != null && !this.metadataIsEmpty(pipesServer$MetadataListAndEmbeddedBytes0.getMetadataList())) {
                    this.emitParseData(fetchEmitTuple0, pipesServer$MetadataListAndEmbeddedBytes0);
                    goto label_13;
                }
                goto label_17;
            }
            catch(Throwable throwable0) {
                goto label_20;
            }
        label_13:
            if(pipesServer$MetadataListAndEmbeddedBytes0.hasEmbeddedDocumentByteStore() && pipesServer$MetadataListAndEmbeddedBytes0.getEmbeddedDocumentBytesHandler() != null) {
                try {
                    pipesServer$MetadataListAndEmbeddedBytes0.getEmbeddedDocumentBytesHandler().close();
                }
                catch(IOException iOException0) {
                    PipesServer.LOG.i("problem closing embedded document byte store", iOException0);
                }
                return;
            }
            return;
            try {
            label_17:
                this.write(STATUS.EMPTY_OUTPUT);
            }
            catch(Throwable throwable0) {
            label_20:
                if(pipesServer$MetadataListAndEmbeddedBytes0 != null && pipesServer$MetadataListAndEmbeddedBytes0.hasEmbeddedDocumentByteStore() && pipesServer$MetadataListAndEmbeddedBytes0.getEmbeddedDocumentBytesHandler() != null) {
                    try {
                        pipesServer$MetadataListAndEmbeddedBytes0.getEmbeddedDocumentBytesHandler().close();
                    }
                    catch(IOException iOException1) {
                        PipesServer.LOG.i("problem closing embedded document byte store", iOException1);
                    }
                }
                throw throwable0;
            }
            if(pipesServer$MetadataListAndEmbeddedBytes0 != null && pipesServer$MetadataListAndEmbeddedBytes0.hasEmbeddedDocumentByteStore() && pipesServer$MetadataListAndEmbeddedBytes0.getEmbeddedDocumentBytesHandler() != null) {
                try {
                    pipesServer$MetadataListAndEmbeddedBytes0.getEmbeddedDocumentBytesHandler().close();
                }
                catch(IOException iOException0) {
                    PipesServer.LOG.i("problem closing embedded document byte store", iOException0);
                }
            }
        }
    }

    private void emit(String s, EmitKey emitKey0, boolean z, MetadataListAndEmbeddedBytes pipesServer$MetadataListAndEmbeddedBytes0, String s1, ParseContext parseContext0) {
        Emitter emitter0;
        try {
            emitter0 = this.emitterManager.getEmitter(emitKey0.getEmitterName());
        }
        catch(IllegalArgumentException unused_ex) {
            String s2 = this.getNoEmitterMsg(s);
            PipesServer.LOG.t(s2);
            this.write(STATUS.EMITTER_NOT_FOUND, s2);
            return;
        }
        if(z) {
            try {
                if(pipesServer$MetadataListAndEmbeddedBytes0.toBePackagedForStreamEmitter()) {
                    this.emitContentsAndBytes(emitter0, emitKey0, pipesServer$MetadataListAndEmbeddedBytes0);
                }
                else {
                    emitter0.emit(emitKey0.getEmitKey(), pipesServer$MetadataListAndEmbeddedBytes0.getMetadataList(), parseContext0);
                    goto label_19;
                label_12:
                    emitter0.emit(emitKey0.getEmitKey(), pipesServer$MetadataListAndEmbeddedBytes0.getMetadataList(), parseContext0);
                }
            }
            catch(IOException | TikaEmitterException iOException0) {
                goto label_15;
            }
        }
        else {
            goto label_12;
        label_15:
            PipesServer.LOG.i("emit exception", iOException0);
            byte[] arr_b = ExceptionUtils.getStackTrace(iOException0).getBytes(StandardCharsets.UTF_8);
            this.write(STATUS.EMIT_EXCEPTION, arr_b);
            return;
        }
    label_19:
        if(StringUtils.isBlank(s1)) {
            this.write(STATUS.EMIT_SUCCESS);
            return;
        }
        this.write(STATUS.EMIT_SUCCESS_PARSE_EXCEPTION, s1.getBytes(StandardCharsets.UTF_8));
    }

    private void emitContentsAndBytes(Emitter emitter0, EmitKey emitKey0, MetadataListAndEmbeddedBytes pipesServer$MetadataListAndEmbeddedBytes0) {
        if(emitter0 instanceof StreamEmitter) {
            throw new UnsupportedOperationException("this is not yet implemented");
        }
        throw new IllegalArgumentException("The emitter for embedded document byte store must be a StreamEmitter. I see: " + emitter0.getClass());
    }

    private void emitParseData(FetchEmitTuple fetchEmitTuple0, MetadataListAndEmbeddedBytes pipesServer$MetadataListAndEmbeddedBytes0) {
        EmitKey emitKey2;
        long v = System.currentTimeMillis();
        String s = this.getContainerStacktrace(fetchEmitTuple0, pipesServer$MetadataListAndEmbeddedBytes0.getMetadataList());
        this.filterMetadata(fetchEmitTuple0, pipesServer$MetadataListAndEmbeddedBytes0.getMetadataList());
        this.filterMetadataList(fetchEmitTuple0, pipesServer$MetadataListAndEmbeddedBytes0);
        ParseContext parseContext0 = fetchEmitTuple0.getParseContext();
        EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig0 = (EmbeddedDocumentBytesConfig)parseContext0.get(EmbeddedDocumentBytesConfig.class);
        if(!StringUtils.isBlank(s) && fetchEmitTuple0.getOnParseException() != ON_PARSE_EXCEPTION.EMIT) {
            this.write(STATUS.PARSE_EXCEPTION_NO_EMIT, s);
            return;
        }
        this.injectUserMetadata(fetchEmitTuple0.getMetadata(), pipesServer$MetadataListAndEmbeddedBytes0.getMetadataList());
        EmitKey emitKey0 = fetchEmitTuple0.getEmitKey();
        if(StringUtils.isBlank(emitKey0.getEmitKey())) {
            EmitKey emitKey1 = new EmitKey(emitKey0.getEmitterName(), fetchEmitTuple0.getFetchKey().getFetchKey());
            fetchEmitTuple0.setEmitKey(emitKey1);
            emitKey2 = emitKey1;
        }
        else {
            emitKey2 = emitKey0;
        }
        EmitData emitData0 = new EmitData(fetchEmitTuple0.getEmitKey(), pipesServer$MetadataListAndEmbeddedBytes0.getMetadataList(), s);
        if(embeddedDocumentBytesConfig0.isExtractEmbeddedDocumentBytes() && pipesServer$MetadataListAndEmbeddedBytes0.toBePackagedForStreamEmitter()) {
            this.emit(fetchEmitTuple0.getId(), emitKey2, embeddedDocumentBytesConfig0.isExtractEmbeddedDocumentBytes(), pipesServer$MetadataListAndEmbeddedBytes0, s, parseContext0);
        }
        else if(this.maxForEmitBatchBytes < 0L || emitData0.getEstimatedSizeBytes() < this.maxForEmitBatchBytes) {
            this.write(emitData0);
        }
        else {
            this.emit(fetchEmitTuple0.getId(), emitKey2, embeddedDocumentBytesConfig0.isExtractEmbeddedDocumentBytes(), pipesServer$MetadataListAndEmbeddedBytes0, s, parseContext0);
        }
        b b0 = PipesServer.LOG;
        if(b0.k()) {
            b0.s("timer -- emitted: {} ms", ((long)(System.currentTimeMillis() - v)));
        }
    }

    private void exit(int v) {
        if(v == 0) {
            PipesServer.LOG.q(0, "exiting: {}");
        }
        else {
            PipesServer.LOG.c("exiting: {}", v);
        }
        System.exit(v);
    }

    private void filterMetadata(FetchEmitTuple fetchEmitTuple0, List list0) {
        MetadataFilter metadataFilter0 = (MetadataFilter)fetchEmitTuple0.getParseContext().get(MetadataFilter.class);
        if(metadataFilter0 == null) {
            metadataFilter0 = this.tikaConfig.getMetadataFilter();
        }
        for(Object object0: list0) {
            Metadata metadata0 = (Metadata)object0;
            try {
                metadataFilter0.filter(metadata0);
            }
            catch(TikaException tikaException0) {
                PipesServer.LOG.i("failed to filter metadata", tikaException0);
            }
        }
    }

    private void filterMetadataList(FetchEmitTuple fetchEmitTuple0, MetadataListAndEmbeddedBytes pipesServer$MetadataListAndEmbeddedBytes0) {
        MetadataListFilter metadataListFilter0 = (MetadataListFilter)fetchEmitTuple0.getParseContext().get(MetadataListFilter.class);
        if(metadataListFilter0 == null) {
            metadataListFilter0 = this.tikaConfig.getMetadataListFilter();
        }
        if(!(metadataListFilter0 instanceof NoOpListFilter)) {
            try {
                pipesServer$MetadataListAndEmbeddedBytes0.filter(metadataListFilter0);
            }
            catch(TikaException tikaException0) {
                PipesServer.LOG.i("failed to filter metadata list", tikaException0);
            }
        }
    }

    private String getContainerStacktrace(FetchEmitTuple fetchEmitTuple0, List list0) {
        if(this.metadataIsEmpty(list0)) {
            return "";
        }
        String s = ((Metadata)list0.get(0)).get(TikaCoreProperties.CONTAINER_EXCEPTION);
        return s == null ? "" : s;
    }

    private Fetcher getFetcher(FetchEmitTuple fetchEmitTuple0) {
        try {
            return this.fetcherManager.getFetcher(fetchEmitTuple0.getFetchKey().getFetcherName());
        }
        catch(IllegalArgumentException unused_ex) {
            String s = this.getNoFetcherMsg(fetchEmitTuple0.getFetchKey().getFetcherName());
            PipesServer.LOG.t(s);
            this.write(STATUS.FETCHER_NOT_FOUND, s);
            return null;
        }
        catch(IOException | TikaException iOException0) {
            PipesServer.LOG.i("Couldn\'t initialize fetcher for fetch id \'" + fetchEmitTuple0.getId() + "\'", iOException0);
            String s1 = ExceptionUtils.getStackTrace(iOException0);
            this.write(STATUS.FETCHER_INITIALIZATION_EXCEPTION, s1);
            return null;
        }
    }

    private String getNoEmitterMsg(String s) {
        StringBuilder stringBuilder0 = d2.b.h("Emitter \'", s, "\' not found.\nThe configured emitterManager supports:");
        int v = 0;
        for(Object object0: this.emitterManager.getSupported()) {
            if(v > 0) {
                stringBuilder0.append(", ");
            }
            stringBuilder0.append(((String)object0));
            ++v;
        }
        return stringBuilder0.toString();
    }

    private String getNoFetcherMsg(String s) {
        StringBuilder stringBuilder0 = d2.b.h("Fetcher \'", s, "\' not found.\nThe configured FetcherManager supports:");
        int v = 0;
        for(Object object0: this.fetcherManager.getSupported()) {
            if(v > 0) {
                stringBuilder0.append(", ");
            }
            stringBuilder0.append(((String)object0));
            ++v;
        }
        return stringBuilder0.toString();
    }

    private void handleOOM(String s, OutOfMemoryError outOfMemoryError0) {
        this.write(STATUS.OOM);
        PipesServer.LOG.p("oom: " + s, outOfMemoryError0);
        this.exit(1);
    }

    public void initializeResources() {
        this.tikaConfig = new TikaConfig(this.tikaConfigPath);
        this.fetcherManager = FetcherManager.load(this.tikaConfigPath);
        if(this.maxForEmitBatchBytes > -1L) {
            this.emitterManager = EmitterManager.load(this.tikaConfigPath);
        }
        else {
            PipesServer.LOG.j("\'maxForEmitBatchBytes\' < 0. Not initializing emitters in PipesServer");
            this.emitterManager = null;
        }
        AutoDetectParser autoDetectParser0 = new AutoDetectParser(this.tikaConfig);
        this.autoDetectParser = autoDetectParser0;
        if(autoDetectParser0.getAutoDetectParserConfig().getDigesterFactory() != null) {
            this.digester = ((AutoDetectParser)this.autoDetectParser).getAutoDetectParserConfig().getDigesterFactory().build();
            ((AutoDetectParser)this.autoDetectParser).getAutoDetectParserConfig().getDigesterFactory().setSkipContainerDocument(true);
            if(((AutoDetectParser)this.autoDetectParser).getAutoDetectParserConfig().getEmbeddedDocumentExtractorFactory() == null) {
                ((AutoDetectParser)this.autoDetectParser).getAutoDetectParserConfig().setEmbeddedDocumentExtractorFactory(new RUnpackExtractorFactory());
            }
        }
        this.detector = ((AutoDetectParser)this.autoDetectParser).getDetector();
        this.rMetaParser = new RecursiveParserWrapper(this.autoDetectParser);
    }

    private void injectUserMetadata(Metadata metadata0, List list0) {
        String[] arr_s = metadata0.names();
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            ((Metadata)list0.get(0)).set(s, null);
            String[] arr_s1 = metadata0.getValues(s);
            for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                String s1 = arr_s1[v1];
                ((Metadata)list0.get(0)).add(s, s1);
            }
        }
    }

    public static void main(String[] arr_s) {
        try {
            Path path0 = Paths.get(arr_s[0], new String[0]);
            long v1 = Long.parseLong(arr_s[1]);
            long v2 = Long.parseLong(arr_s[2]);
            long v3 = Long.parseLong(arr_s[3]);
            PipesServer pipesServer0 = new PipesServer(path0, System.in, System.out, v1, v2, v3);
            g g0 = new g();  // 初始化器: La3/d;-><init>()V
            g0.X(new byte[0]);
            System.setIn(g0.W());
            System.setOut(System.err);
            Thread thread0 = new Thread(pipesServer0, "Tika Watchdog");
            thread0.setDaemon(true);
            thread0.start();
            pipesServer0.processRequests();
        }
        finally {
            PipesServer.LOG.r("server shutting down");
        }
    }

    private boolean metadataIsEmpty(List list0) {
        return list0 == null || list0.size() == 0;
    }

    private List parseConcatenated(FetchEmitTuple fetchEmitTuple0, HandlerConfig handlerConfig0, InputStream inputStream0, Metadata metadata0, ParseContext parseContext0) {
        b b0;
        ContentHandler contentHandler0 = new BasicContentHandlerFactory(handlerConfig0.getType(), handlerConfig0.getWriteLimit(), handlerConfig0.isThrowOnWriteLimitReached(), parseContext0).getNewContentHandler();
        org.apache.tika.pipes.PipesServer.1 pipesServer$10 = new DocumentSelector() {
            int embedded;
            final int maxEmbedded;

            {
                HandlerConfig handlerConfig0 = handlerConfig0;  // 捕获的参数 （可能与外部方法变量命名冲突；考虑手动重命名）
                this.maxEmbedded = handlerConfig0.maxEmbeddedResources;
                this.embedded = 0;
            }

            @Override  // org.apache.tika.extractor.DocumentSelector
            public boolean select(Metadata metadata0) {
                int v = this.maxEmbedded;
                if(v < 0) {
                    return true;
                }
                int v1 = this.embedded;
                this.embedded = v1 + 1;
                return v1 < v;
            }
        };
        parseContext0.set(DocumentSelector.class, pipesServer$10);
        long v = System.currentTimeMillis();
        this.preParse(fetchEmitTuple0, inputStream0, metadata0, parseContext0);
        String s = null;
        try {
            try {
                this.autoDetectParser.parse(inputStream0, contentHandler0, metadata0, parseContext0);
                goto label_47;
            }
            catch(SAXException sAXException0) {
            }
            catch(EncryptedDocumentException encryptedDocumentException0) {
                goto label_18;
            }
            catch(SecurityException securityException0) {
                goto label_27;
            }
            catch(Exception exception0) {
                goto label_30;
            }
            s = ExceptionUtils.getStackTrace(sAXException0);
            b0 = PipesServer.LOG;
            b0.i("sax problem:" + fetchEmitTuple0.getId(), sAXException0);
        }
        catch(Throwable throwable0) {
            goto label_40;
        }
        metadata0.add(TikaCoreProperties.TIKA_CONTENT, contentHandler0.toString());
        if(s != null) {
            metadata0.add(TikaCoreProperties.CONTAINER_EXCEPTION, s);
        }
        if(b0.k()) {
            b0.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
            return Collections.singletonList(metadata0);
        }
        return Collections.singletonList(metadata0);
        try {
        label_18:
            s = ExceptionUtils.getStackTrace(encryptedDocumentException0);
            b0 = PipesServer.LOG;
            b0.i("encrypted document:" + fetchEmitTuple0.getId(), encryptedDocumentException0);
        }
        catch(Throwable throwable0) {
            goto label_40;
        }
        metadata0.add(TikaCoreProperties.TIKA_CONTENT, contentHandler0.toString());
        if(s != null) {
            metadata0.add(TikaCoreProperties.CONTAINER_EXCEPTION, s);
        }
        if(b0.k()) {
            b0.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
            return Collections.singletonList(metadata0);
            try {
            label_27:
                PipesServer.LOG.i("security exception:" + fetchEmitTuple0.getId(), securityException0);
                throw securityException0;
            label_30:
                s = ExceptionUtils.getStackTrace(exception0);
                b0 = PipesServer.LOG;
                b0.i("parse exception: " + fetchEmitTuple0.getId(), exception0);
            }
            catch(Throwable throwable0) {
                goto label_40;
            }
            metadata0.add(TikaCoreProperties.TIKA_CONTENT, contentHandler0.toString());
            if(s != null) {
                metadata0.add(TikaCoreProperties.CONTAINER_EXCEPTION, s);
            }
            if(b0.k()) {
                b0.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
                return Collections.singletonList(metadata0);
            label_40:
                metadata0.add(TikaCoreProperties.TIKA_CONTENT, contentHandler0.toString());
                if(s != null) {
                    metadata0.add(TikaCoreProperties.CONTAINER_EXCEPTION, s);
                }
                b b1 = PipesServer.LOG;
                if(b1.k()) {
                    b1.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
                }
                throw throwable0;
            label_47:
                metadata0.add(TikaCoreProperties.TIKA_CONTENT, contentHandler0.toString());
                b b2 = PipesServer.LOG;
                if(b2.k()) {
                    b2.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
                    return Collections.singletonList(metadata0);
                }
            }
        }
        return Collections.singletonList(metadata0);
    }

    public MetadataListAndEmbeddedBytes parseFromTuple(FetchEmitTuple fetchEmitTuple0, Fetcher fetcher0) {
        Metadata metadata0 = new Metadata();
        try(InputStream inputStream0 = fetcher0.fetch(fetchEmitTuple0.getFetchKey().getFetchKey(), metadata0, fetchEmitTuple0.getParseContext())) {
            return this.parseWithStream(fetchEmitTuple0, inputStream0, metadata0);
        }
        catch(SecurityException securityException0) {
            PipesServer.LOG.p("security exception " + fetchEmitTuple0.getId(), securityException0);
            throw securityException0;
        }
        catch(TikaException | IOException tikaException0) {
            PipesServer.LOG.i("fetch exception " + fetchEmitTuple0.getId(), tikaException0);
            String s = ExceptionUtils.getStackTrace(tikaException0);
            this.write(STATUS.FETCH_EXCEPTION, s);
            return null;
        }
    }

    private void parseOne() {
        synchronized(this.lock) {
            this.parsing = true;
            this.since = System.currentTimeMillis();
        }
        FetchEmitTuple fetchEmitTuple0 = null;
        try {
            try {
                long v = System.currentTimeMillis();
                fetchEmitTuple0 = this.readFetchEmitTuple();
                b b0 = PipesServer.LOG;
                if(b0.k()) {
                    b0.s("timer -- read fetchEmitTuple: {} ms", ((long)(System.currentTimeMillis() - v)));
                }
                long v1 = System.currentTimeMillis();
                this.actuallyParse(fetchEmitTuple0);
                if(b0.k()) {
                    b0.s("timer -- actually parsed: {} ms", ((long)(System.currentTimeMillis() - v1)));
                }
                goto label_29;
            }
            catch(OutOfMemoryError outOfMemoryError0) {
            }
            this.handleOOM(fetchEmitTuple0.getId(), outOfMemoryError0);
        }
        catch(Throwable throwable0) {
            __monitor_enter(this.lock);
            this.parsing = false;
            this.since = System.currentTimeMillis();
            throw throwable0;
        }
        synchronized(this.lock) {
            this.parsing = false;
            this.since = System.currentTimeMillis();
            return;
        label_29:
            __monitor_enter(this.lock);
            this.parsing = false;
            this.since = System.currentTimeMillis();
        }
    }

    private List parseRecursive(FetchEmitTuple fetchEmitTuple0, HandlerConfig handlerConfig0, InputStream inputStream0, Metadata metadata0, ParseContext parseContext0) {
        b b0;
        RecursiveParserWrapperHandler recursiveParserWrapperHandler0 = new RecursiveParserWrapperHandler(new BasicContentHandlerFactory(handlerConfig0.getType(), handlerConfig0.getWriteLimit(), handlerConfig0.isThrowOnWriteLimitReached(), parseContext0), handlerConfig0.getMaxEmbeddedResources());
        long v = System.currentTimeMillis();
        this.preParse(fetchEmitTuple0, inputStream0, metadata0, parseContext0);
        try {
            try {
                this.rMetaParser.parse(inputStream0, recursiveParserWrapperHandler0, metadata0, parseContext0);
                goto label_29;
            }
            catch(SAXException sAXException0) {
            }
            catch(EncryptedDocumentException encryptedDocumentException0) {
                goto label_11;
            }
            catch(SecurityException securityException0) {
                goto label_16;
            }
            catch(Exception exception0) {
                goto label_19;
            }
            b0 = PipesServer.LOG;
            b0.i("sax problem:" + fetchEmitTuple0.getId(), sAXException0);
        }
        catch(Throwable throwable0) {
            goto label_25;
        }
        if(b0.k()) {
            b0.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
            return recursiveParserWrapperHandler0.getMetadataList();
        }
        return recursiveParserWrapperHandler0.getMetadataList();
        try {
        label_11:
            b0 = PipesServer.LOG;
            b0.i("encrypted document:" + fetchEmitTuple0.getId(), encryptedDocumentException0);
        }
        catch(Throwable throwable0) {
            goto label_25;
        }
        if(b0.k()) {
            b0.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
            return recursiveParserWrapperHandler0.getMetadataList();
            try {
            label_16:
                PipesServer.LOG.i("security exception:" + fetchEmitTuple0.getId(), securityException0);
                throw securityException0;
            label_19:
                b0 = PipesServer.LOG;
                b0.i("parse exception: " + fetchEmitTuple0.getId(), exception0);
            }
            catch(Throwable throwable0) {
                goto label_25;
            }
            if(b0.k()) {
                b0.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
                return recursiveParserWrapperHandler0.getMetadataList();
            label_25:
                b b1 = PipesServer.LOG;
                if(b1.k()) {
                    b1.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
                }
                throw throwable0;
            label_29:
                b b2 = PipesServer.LOG;
                if(b2.k()) {
                    b2.s("timer -- parse only time: {} ms", ((long)(System.currentTimeMillis() - v)));
                    return recursiveParserWrapperHandler0.getMetadataList();
                }
            }
        }
        return recursiveParserWrapperHandler0.getMetadataList();
    }

    private MetadataListAndEmbeddedBytes parseWithStream(FetchEmitTuple fetchEmitTuple0, InputStream inputStream0, Metadata metadata0) {
        ParseContext parseContext0 = this.setupParseContext(fetchEmitTuple0);
        Object object0 = parseContext0.get(HandlerConfig.class);
        return ((HandlerConfig)object0).getParseMode() == PARSE_MODE.RMETA ? new MetadataListAndEmbeddedBytes(this.parseRecursive(fetchEmitTuple0, ((HandlerConfig)object0), inputStream0, metadata0, parseContext0), ((EmbeddedDocumentBytesHandler)parseContext0.get(EmbeddedDocumentBytesHandler.class))) : new MetadataListAndEmbeddedBytes(this.parseConcatenated(fetchEmitTuple0, ((HandlerConfig)object0), inputStream0, metadata0, parseContext0), ((EmbeddedDocumentBytesHandler)parseContext0.get(EmbeddedDocumentBytesHandler.class)));
    }

    private void preParse(FetchEmitTuple fetchEmitTuple0, InputStream inputStream0, Metadata metadata0, ParseContext parseContext0) {
        TikaInputStream tikaInputStream0 = TikaInputStream.cast(inputStream0);
        if(tikaInputStream0 == null) {
            tikaInputStream0 = TikaInputStream.get(inputStream0, null, metadata0);
        }
        this._preParse(fetchEmitTuple0, tikaInputStream0, metadata0, parseContext0);
        this.writeIntermediate(fetchEmitTuple0.getEmitKey(), metadata0);
    }

    public void processRequests() {
        b b0 = PipesServer.LOG;
        b0.j("processing requests");
        try {
            long v = System.currentTimeMillis();
            this.initializeResources();
            if(b0.k()) {
                b0.s("timer -- initialize parser and other resources: {} ms", ((long)(System.currentTimeMillis() - v)));
            }
            b0.j("pipes server initialized");
            goto label_16;
        }
        catch(Throwable throwable0) {
        }
        PipesServer.LOG.p("couldn\'t initialize parser", throwable0);
        try {
            this.output.writeByte(STATUS.FAILED_TO_START.getByte());
            this.output.flush();
        }
        catch(IOException iOException0) {
            PipesServer.LOG.i("couldn\'t notify of failure to start", iOException0);
        }
        return;
        try {
        label_16:
            this.write(STATUS.READY);
            long v1 = System.currentTimeMillis();
            while(true) {
                int v2 = this.input.read();
                if(v2 == -1) {
                    PipesServer.LOG.t("received -1 from client; shutting down");
                    this.exit(1);
                }
                else {
                    STATUS pipesServer$STATUS0 = STATUS.PING;
                    if(v2 == pipesServer$STATUS0.getByte()) {
                        b b1 = PipesServer.LOG;
                        if(b1.k()) {
                            b1.s("timer -- ping: {} ms", ((long)(System.currentTimeMillis() - v1)));
                        }
                        this.write(pipesServer$STATUS0);
                    }
                    else {
                        if(v2 != STATUS.CALL.getByte()) {
                            break;
                        }
                        this.parseOne();
                        b b2 = PipesServer.LOG;
                        if(b2.k()) {
                            b2.s("timer -- parse one: {} ms", ((long)(System.currentTimeMillis() - v1)));
                        }
                    }
                    v1 = System.currentTimeMillis();
                }
                this.output.flush();
            }
            throw new IllegalStateException("Unexpected request");
        }
        catch(Throwable throwable1) {
        }
        PipesServer.LOG.p("main loop error (did the forking process shut down?)", throwable1);
        this.exit(1);
        System.err.flush();
    }

    private FetchEmitTuple readFetchEmitTuple() {
        try {
            byte[] arr_b = new byte[this.input.readInt()];
            this.input.readFully(arr_b);
            g g0 = new g();  // 初始化器: La3/d;-><init>()V
            g0.X(arr_b);
            try(ObjectInputStream objectInputStream0 = new ObjectInputStream(g0.W())) {
                return (FetchEmitTuple)objectInputStream0.readObject();
            }
        }
        catch(IOException iOException0) {
            PipesServer.LOG.p("problem reading tuple", iOException0);
            this.exit(1);
            return null;
        }
        catch(ClassNotFoundException classNotFoundException0) {
            PipesServer.LOG.p("can\'t find class?!", classNotFoundException0);
            this.exit(1);
            return null;
        }
    }

    @Override
    public void run() {
        try {
            while(true) {
                Object[] arr_object = this.lock;
                synchronized(arr_object) {
                    long v1 = System.currentTimeMillis() - this.since;
                    if(this.parsing && v1 > this.serverParseTimeoutMillis) {
                        PipesServer.LOG.z(v1, this.serverParseTimeoutMillis, "timeout server; elapsed {}  with {}");
                        this.exit(17);
                    }
                    else if(!this.parsing && (this.serverWaitTimeoutMillis > 0L && v1 > this.serverWaitTimeoutMillis)) {
                        PipesServer.LOG.r("closing down from inactivity");
                        this.exit(0);
                    }
                }
                Thread.sleep(this.checkForTimeoutMs);
            }
        }
        catch(InterruptedException unused_ex) {
            PipesServer.LOG.j("interrupted");
        }
    }

    private ParseContext setupParseContext(FetchEmitTuple fetchEmitTuple0) {
        ParseContext parseContext0 = fetchEmitTuple0.getParseContext();
        Class class0 = HandlerConfig.class;
        if(parseContext0.get(class0) == null) {
            parseContext0.set(class0, HandlerConfig.DEFAULT_HANDLER_CONFIG);
        }
        Class class1 = EmbeddedDocumentBytesConfig.class;
        EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig0 = (EmbeddedDocumentBytesConfig)parseContext0.get(class1);
        if(embeddedDocumentBytesConfig0 == null) {
            parseContext0.set(class1, EmbeddedDocumentBytesConfig.SKIP);
            return parseContext0;
        }
        EmbeddedDocumentExtractorFactory embeddedDocumentExtractorFactory0 = ((AutoDetectParser)this.autoDetectParser).getAutoDetectParserConfig().getEmbeddedDocumentExtractorFactory();
        if(embeddedDocumentExtractorFactory0 == null) {
            RUnpackExtractor rUnpackExtractor0 = new RUnpackExtractor(parseContext0, RUnpackExtractorFactory.DEFAULT_MAX_EMBEDDED_BYTES_FOR_EXTRACTION);
            parseContext0.set(EmbeddedDocumentExtractor.class, rUnpackExtractor0);
        }
        else if(embeddedDocumentExtractorFactory0 instanceof EmbeddedDocumentByteStoreExtractorFactory) {
        }
        else {
            throw new TikaConfigException("EmbeddedDocumentExtractorFactory must be an instance of EmbeddedDocumentByteStoreExtractorFactory if you wantto extract embedded bytes! I see this embedded doc factory: " + embeddedDocumentExtractorFactory0.getClass() + "and a request: " + embeddedDocumentBytesConfig0);
        }
        Class class2 = EmbeddedDocumentBytesHandler.class;
        if(!StringUtils.isBlank(embeddedDocumentBytesConfig0.getEmitter())) {
            parseContext0.set(class2, new EmittingEmbeddedDocumentBytesHandler(fetchEmitTuple0, this.emitterManager));
            return parseContext0;
        }
        parseContext0.set(class2, new BasicEmbeddedDocumentBytesHandler(embeddedDocumentBytesConfig0));
        return parseContext0;
    }

    private void write(STATUS pipesServer$STATUS0) {
        try {
            this.output.write(pipesServer$STATUS0.getByte());
            this.output.flush();
        }
        catch(IOException iOException0) {
            PipesServer.LOG.p("problem writing data (forking process shutdown?)", iOException0);
            this.exit(1);
        }
    }

    private void write(STATUS pipesServer$STATUS0, String s) {
        this.write(pipesServer$STATUS0, s.getBytes(StandardCharsets.UTF_8));
    }

    private void write(STATUS pipesServer$STATUS0, byte[] arr_b) {
        try {
            this.output.write(pipesServer$STATUS0.getByte());
            this.output.writeInt(arr_b.length);
            this.output.write(arr_b);
            this.output.flush();
        }
        catch(IOException iOException0) {
            PipesServer.LOG.p("problem writing data (forking process shutdown?)", iOException0);
            this.exit(1);
        }
    }

    private void write(EmitData emitData0) {
        try {
            new e();  // 初始化器: La3/d;-><init>()V
            c c0 = new c();
            ObjectOutputStream objectOutputStream0 = new ObjectOutputStream(c0);
            try {
                objectOutputStream0.writeObject(emitData0);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(objectOutputStream0, throwable0);
                throw throwable0;
            }
            objectOutputStream0.close();
            byte[] arr_b = c0.b();
            this.write(STATUS.PARSE_SUCCESS, arr_b);
        }
        catch(IOException iOException0) {
            PipesServer.LOG.p("problem writing emit data (forking process shutdown?)", iOException0);
            this.exit(1);
        }
    }

    private void writeIntermediate(EmitKey emitKey0, Metadata metadata0) {
        try {
            new e();  // 初始化器: La3/d;-><init>()V
            c c0 = new c();
            ObjectOutputStream objectOutputStream0 = new ObjectOutputStream(c0);
            try {
                objectOutputStream0.writeObject(metadata0);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(objectOutputStream0, throwable0);
                throw throwable0;
            }
            objectOutputStream0.close();
            byte[] arr_b = c0.b();
            this.write(STATUS.INTERMEDIATE_RESULT, arr_b);
        }
        catch(IOException iOException0) {
            PipesServer.LOG.p("problem writing intermediate data (forking process shutdown?)", iOException0);
            this.exit(1);
        }
    }
}

