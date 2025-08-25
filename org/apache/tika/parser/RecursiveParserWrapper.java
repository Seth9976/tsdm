package org.apache.tika.parser;

import d2.b;
import d3.a;
import java.io.InputStream;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.tika.exception.CorruptedFileException;
import org.apache.tika.exception.EncryptedDocumentException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.exception.WriteLimitReachedException;
import org.apache.tika.exception.ZeroByteFileException.IgnoreZeroByteFileException;
import org.apache.tika.exception.ZeroByteFileException;
import org.apache.tika.extractor.ParentContentHandler;
import org.apache.tika.io.FilenameUtils;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.sax.AbstractRecursiveParserWrapperHandler;
import org.apache.tika.sax.ContentHandlerFactory;
import org.apache.tika.sax.SecureContentHandler;
import org.apache.tika.sax.WriteLimiter;
import org.apache.tika.utils.ExceptionUtils;
import org.apache.tika.utils.ParserUtils;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

public class RecursiveParserWrapper extends ParserDecorator {
    class EmbeddedParserDecorator extends StatefulParser {
        private String embeddedIdPath;
        private String location;
        private final ParserState parserState;
        private static final long serialVersionUID = 0x2E1B6F02AEBE8A9L;

        private EmbeddedParserDecorator(Parser parser0, String s, String s1, ParserState recursiveParserWrapper$ParserState0) {
            super(parser0);
            this.embeddedIdPath = null;
            this.location = s;
            if(!s.endsWith("/")) {
                this.location = this.location + "/";
            }
            this.embeddedIdPath = s1;
            this.parserState = recursiveParserWrapper$ParserState0;
        }

        public EmbeddedParserDecorator(Parser parser0, ParserState recursiveParserWrapper$ParserState0) {
            this(parser0, "/", "/", recursiveParserWrapper$ParserState0);
        }

        @Override  // org.apache.tika.parser.ParserDecorator
        public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
            TemporaryResources temporaryResources1;
            String s3;
            if(!this.parserState.recursiveParserWrapperHandler.hasHitMaximumEmbeddedResources()) {
                String s = RecursiveParserWrapper.getResourceName(metadata0, this.parserState.unknownCount);
                String s1 = this.location + s;
                metadata0.add(TikaCoreProperties.EMBEDDED_RESOURCE_PATH, s1);
                if(this.embeddedIdPath.equals("/")) {
                    String s2 = this.embeddedIdPath;
                    int v = this.parserState.embeddedCount;
                    this.parserState.embeddedCount = v + 1;
                    s3 = s2 + (v + 1);
                }
                else {
                    String s4 = this.embeddedIdPath;
                    int v1 = this.parserState.embeddedCount;
                    this.parserState.embeddedCount = v1 + 1;
                    s3 = s4 + "/" + (v1 + 1);
                }
                metadata0.add(TikaCoreProperties.EMBEDDED_ID_PATH, s3);
                metadata0.set(TikaCoreProperties.EMBEDDED_ID, this.parserState.embeddedCount);
                ContentHandler contentHandler1 = this.parserState.recursiveParserWrapperHandler.getNewContentHandler();
                this.parserState.recursiveParserWrapperHandler.startEmbeddedDocument(contentHandler1, metadata0);
                Class class0 = Parser.class;
                Parser parser0 = (Parser)parseContext0.get(class0);
                parseContext0.set(class0, new EmbeddedParserDecorator(RecursiveParserWrapper.this, this.getWrappedParser(), s1, s3, this.parserState));
                long v2 = System.currentTimeMillis();
                Class class1 = RecursivelySecureContentHandler.class;
                Object object0 = parseContext0.get(class1);
                Class class2 = ParentContentHandler.class;
                Object object1 = parseContext0.get(class2);
                parseContext0.set(class2, new ParentContentHandler(((RecursivelySecureContentHandler)object0)));
                TikaInputStream tikaInputStream0 = TikaInputStream.cast(inputStream0);
                if(tikaInputStream0 == null) {
                    TemporaryResources temporaryResources0 = new TemporaryResources();
                    temporaryResources1 = temporaryResources0;
                    tikaInputStream0 = TikaInputStream.get(new a(inputStream0), temporaryResources0, metadata0);  // 初始化器: Ld3/c;-><init>(Ljava/io/InputStream;)V
                }
                else {
                    temporaryResources1 = null;
                }
                RecursivelySecureContentHandler recursiveParserWrapper$RecursivelySecureContentHandler0 = new RecursivelySecureContentHandler(contentHandler1, tikaInputStream0, ((RecursivelySecureContentHandler)object0).handlerCounter, ((RecursivelySecureContentHandler)object0).throwOnWriteLimitReached, parseContext0);
                try {
                    try {
                        super.parse(inputStream0, recursiveParserWrapper$RecursivelySecureContentHandler0, metadata0, parseContext0);
                        goto label_77;
                    }
                    catch(SAXException sAXException0) {
                    }
                    catch(CorruptedFileException corruptedFileException0) {
                        throw corruptedFileException0;
                    }
                    catch(TikaException tikaException0) {
                        goto label_54;
                    }
                    if(WriteLimitReachedException.isWriteLimitReached(sAXException0)) {
                        metadata0.add(TikaCoreProperties.WRITE_LIMIT_REACHED, "true");
                        throw sAXException0;
                    }
                    if(!RecursiveParserWrapper.this.catchEmbeddedExceptions) {
                        throw sAXException0;
                    }
                    ParserUtils.recordParserFailure(this, sAXException0, metadata0);
                }
                catch(Throwable throwable0) {
                    goto label_69;
                }
                parseContext0.set(class0, parser0);
                parseContext0.set(class1, ((RecursivelySecureContentHandler)object0));
                parseContext0.set(class2, ((ParentContentHandler)object1));
                metadata0.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - v2));
                this.parserState.recursiveParserWrapperHandler.endEmbeddedDocument(contentHandler1, metadata0);
                if(temporaryResources1 != null) {
                    tikaInputStream0.close();
                    return;
                }
                return;
                try {
                    throw corruptedFileException0;
                label_54:
                    if(tikaException0 instanceof EncryptedDocumentException) {
                        metadata0.set(TikaCoreProperties.IS_ENCRYPTED, true);
                    }
                    if(parseContext0.get(IgnoreZeroByteFileException.class) == null || !(tikaException0 instanceof ZeroByteFileException)) {
                        if(!RecursiveParserWrapper.this.catchEmbeddedExceptions) {
                            throw tikaException0;
                        }
                        ParserUtils.recordParserFailure(this, tikaException0, metadata0);
                    }
                }
                catch(Throwable throwable0) {
                    goto label_69;
                }
                parseContext0.set(class0, parser0);
                parseContext0.set(class1, ((RecursivelySecureContentHandler)object0));
                parseContext0.set(class2, ((ParentContentHandler)object1));
                metadata0.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - v2));
                this.parserState.recursiveParserWrapperHandler.endEmbeddedDocument(contentHandler1, metadata0);
                if(temporaryResources1 != null) {
                    tikaInputStream0.close();
                    return;
                label_69:
                    parseContext0.set(class0, parser0);
                    parseContext0.set(class1, ((RecursivelySecureContentHandler)object0));
                    parseContext0.set(class2, ((ParentContentHandler)object1));
                    metadata0.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - v2));
                    this.parserState.recursiveParserWrapperHandler.endEmbeddedDocument(contentHandler1, metadata0);
                    if(temporaryResources1 != null) {
                        tikaInputStream0.close();
                    }
                    throw throwable0;
                label_77:
                    parseContext0.set(class0, parser0);
                    parseContext0.set(class1, ((RecursivelySecureContentHandler)object0));
                    parseContext0.set(class2, ((ParentContentHandler)object1));
                    metadata0.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - v2));
                    this.parserState.recursiveParserWrapperHandler.endEmbeddedDocument(contentHandler1, metadata0);
                    if(temporaryResources1 != null) {
                        tikaInputStream0.close();
                    }
                }
            }
        }
    }

    static class ParserState {
        private int embeddedCount;
        private final AbstractRecursiveParserWrapperHandler recursiveParserWrapperHandler;
        private AtomicInteger unknownCount;

        private ParserState(AbstractRecursiveParserWrapperHandler abstractRecursiveParserWrapperHandler0) {
            this.unknownCount = new AtomicInteger(0);
            this.embeddedCount = 0;
            this.recursiveParserWrapperHandler = abstractRecursiveParserWrapperHandler0;
        }

        public ParserState(AbstractRecursiveParserWrapperHandler abstractRecursiveParserWrapperHandler0, int v) {
            this(abstractRecursiveParserWrapperHandler0);
        }
    }

    static class RecursivelySecureContentHandler extends SecureContentHandler {
        private static AtomicInteger COUNTER;
        private final ContentHandler handler;
        private final SecureHandlerCounter handlerCounter;
        private final int id;
        private final ParseContext parseContext;
        private final boolean throwOnWriteLimitReached;

        static {
            RecursivelySecureContentHandler.COUNTER = new AtomicInteger();
        }

        public RecursivelySecureContentHandler(ContentHandler contentHandler0, TikaInputStream tikaInputStream0, SecureHandlerCounter recursiveParserWrapper$SecureHandlerCounter0, boolean z, ParseContext parseContext0) {
            super(contentHandler0, tikaInputStream0);
            this.id = RecursivelySecureContentHandler.COUNTER.getAndIncrement();
            this.handler = contentHandler0;
            this.handlerCounter = recursiveParserWrapper$SecureHandlerCounter0;
            this.throwOnWriteLimitReached = z;
            this.parseContext = parseContext0;
        }

        @Override  // org.apache.tika.sax.SecureContentHandler
        public void characters(char[] arr_c, int v, int v1) {
            if(!this.handlerCounter.writeLimitReached) {
                if(this.handlerCounter.totalWriteLimit < 0) {
                    super.characters(arr_c, v, v1);
                    return;
                }
                int v2 = this.handlerCounter.getAvailable(v1);
                super.characters(arr_c, v, v2);
                this.handlerCounter.addChars(v2);
                if(v2 < v1) {
                    this.handleWriteLimitReached();
                }
            }
        }

        @Override  // org.apache.tika.sax.SecureContentHandler
        public void endElement(String s, String s1, String s2) {
            this.handler.endElement(s, s1, s2);
        }

        private void handleWriteLimitReached() {
            SecureHandlerCounter.c(this.handlerCounter);
            if(this.throwOnWriteLimitReached) {
                throw new WriteLimitReachedException(this.handlerCounter.totalWriteLimit);
            }
            ParseRecord parseRecord0 = (ParseRecord)this.parseContext.get(ParseRecord.class);
            if(parseRecord0 != null) {
                parseRecord0.setWriteLimitReached(true);
            }
        }

        @Override  // org.apache.tika.sax.SecureContentHandler
        public void ignorableWhitespace(char[] arr_c, int v, int v1) {
            if(!this.handlerCounter.writeLimitReached) {
                if(this.handlerCounter.totalWriteLimit < 0) {
                    super.ignorableWhitespace(arr_c, v, v1);
                    return;
                }
                int v2 = this.handlerCounter.getAvailable(v1);
                super.ignorableWhitespace(arr_c, v, v2);
                this.handlerCounter.addChars(v2);
                if(v2 < v1) {
                    this.handleWriteLimitReached();
                }
            }
        }

        @Override  // org.apache.tika.sax.SecureContentHandler
        public void startElement(String s, String s1, String s2, Attributes attributes0) {
            this.handler.startElement(s, s1, s2, attributes0);
        }
    }

    static class SecureHandlerCounter {
        private int totalChars;
        private final int totalWriteLimit;
        private boolean writeLimitReached;

        private SecureHandlerCounter(int v) {
            this.writeLimitReached = false;
            this.totalChars = 0;
            this.totalWriteLimit = v;
        }

        public SecureHandlerCounter(int v, int v1) {
            this(v);
        }

        public void addChars(int v) {
            this.totalChars += v;
        }

        public static void c(SecureHandlerCounter recursiveParserWrapper$SecureHandlerCounter0) {
            recursiveParserWrapper$SecureHandlerCounter0.writeLimitReached = true;
        }

        public int getAvailable(int v) {
            return Math.min(this.totalWriteLimit - this.totalChars, v);
        }
    }

    private final boolean catchEmbeddedExceptions;
    private final boolean inlineContent;
    private static final long serialVersionUID = 9086536568120690938L;

    public RecursiveParserWrapper(Parser parser0) {
        this(parser0, true);
    }

    public RecursiveParserWrapper(Parser parser0, boolean z) {
        super(parser0);
        this.inlineContent = false;
        this.catchEmbeddedExceptions = z;
    }

    public static String getResourceName(Metadata metadata0, AtomicInteger atomicInteger0) {
        if(metadata0.get("resourceName") != null) {
            return FilenameUtils.getName(metadata0.get("resourceName"));
        }
        if(metadata0.get("embeddedRelationshipId") != null) {
            return FilenameUtils.getName(metadata0.get("embeddedRelationshipId"));
        }
        return metadata0.get(TikaCoreProperties.VERSION_NUMBER) == null ? FilenameUtils.getName(b.c(atomicInteger0.incrementAndGet(), "embedded-")) : FilenameUtils.getName(b.j("version-number-", metadata0.get(TikaCoreProperties.VERSION_NUMBER)));
    }

    @Override  // org.apache.tika.parser.ParserDecorator
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.getWrappedParser().getSupportedTypes(parseContext0);
    }

    @Override  // org.apache.tika.parser.ParserDecorator
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        ContentHandler contentHandler2;
        boolean z;
        int v1;
        Class class0 = RecursivelySecureContentHandler.class;
        if(!(contentHandler0 instanceof AbstractRecursiveParserWrapperHandler)) {
            throw new IllegalStateException("ContentHandler must implement RecursiveParserWrapperHandler");
        }
        ParserState recursiveParserWrapper$ParserState0 = new ParserState(((AbstractRecursiveParserWrapperHandler)contentHandler0), 0);
        EmbeddedParserDecorator recursiveParserWrapper$EmbeddedParserDecorator0 = new EmbeddedParserDecorator(this, this.getWrappedParser(), recursiveParserWrapper$ParserState0);
        parseContext0.set(Parser.class, recursiveParserWrapper$EmbeddedParserDecorator0);
        ContentHandler contentHandler1 = recursiveParserWrapper$ParserState0.recursiveParserWrapperHandler.getNewContentHandler();
        long v = System.currentTimeMillis();
        recursiveParserWrapper$ParserState0.recursiveParserWrapperHandler.startDocument();
        TemporaryResources temporaryResources0 = new TemporaryResources();
        if(contentHandler0 == null) {
            v1 = -1;
            z = true;
        }
        else {
            ContentHandlerFactory contentHandlerFactory0 = ((AbstractRecursiveParserWrapperHandler)contentHandler0).getContentHandlerFactory();
            if(contentHandlerFactory0 instanceof WriteLimiter) {
                v1 = ((WriteLimiter)contentHandlerFactory0).getWriteLimit();
                z = ((WriteLimiter)contentHandlerFactory0).isThrowOnWriteLimitReached();
            }
            else {
                v1 = -1;
                z = true;
            }
        }
        try {
            TikaInputStream tikaInputStream0 = TikaInputStream.get(inputStream0, temporaryResources0, metadata0);
            contentHandler2 = contentHandler1;
            RecursivelySecureContentHandler recursiveParserWrapper$RecursivelySecureContentHandler0 = new RecursivelySecureContentHandler(contentHandler2, tikaInputStream0, new SecureHandlerCounter(v1, 0), z, parseContext0);
            parseContext0.set(class0, recursiveParserWrapper$RecursivelySecureContentHandler0);
            this.getWrappedParser().parse(tikaInputStream0, recursiveParserWrapper$RecursivelySecureContentHandler0, metadata0, parseContext0);
        }
        catch(Throwable unused_ex) {
            try {
                if(throwable0 instanceof EncryptedDocumentException) {
                    metadata0.set(TikaCoreProperties.IS_ENCRYPTED, "true");
                }
                if(WriteLimitReachedException.isWriteLimitReached(throwable0)) {
                    metadata0.set(TikaCoreProperties.WRITE_LIMIT_REACHED, "true");
                    return;
                }
                String s = ExceptionUtils.getFilteredStackTrace(throwable0);
                metadata0.add(TikaCoreProperties.CONTAINER_EXCEPTION, s);
            }
            finally {
                temporaryResources0.dispose();
                metadata0.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - v));
                recursiveParserWrapper$ParserState0.recursiveParserWrapperHandler.endDocument(contentHandler2, metadata0);
                recursiveParserWrapper$ParserState0.recursiveParserWrapperHandler.endDocument();
                parseContext0.set(class0, null);
            }
            throw throwable0;
        }
        temporaryResources0.dispose();
        metadata0.set(TikaCoreProperties.PARSE_TIME_MILLIS, Long.toString(System.currentTimeMillis() - v));
        recursiveParserWrapper$ParserState0.recursiveParserWrapperHandler.endDocument(contentHandler2, metadata0);
        recursiveParserWrapper$ParserState0.recursiveParserWrapperHandler.endDocument();
        parseContext0.set(class0, null);
    }
}

