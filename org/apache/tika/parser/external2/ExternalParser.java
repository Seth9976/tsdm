package org.apache.tika.parser.external2;

import com.dexterous.flutterlocalnotifications.a;
import java.io.BufferedReader;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.config.TikaTaskTimeout;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.ExternalProcess;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.EmptyParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.sax.BodyContentHandler;
import org.apache.tika.sax.XHTMLContentHandler;
import org.apache.tika.utils.FileProcessResult;
import org.apache.tika.utils.ProcessUtils;
import org.xml.sax.ContentHandler;
import q3.b;
import q3.d;

public class ExternalParser implements Initializable, Parser {
    public static final long DEFAULT_TIMEOUT_MS = 60000L;
    public static final String INPUT_FILE_TOKEN = "${INPUT_FILE}";
    private static Pattern INPUT_TOKEN_MATCHER = null;
    private static final b LOG = null;
    public static final String OUTPUT_FILE_TOKEN = "${OUTPUT_FILE}";
    private static Pattern OUTPUT_TOKEN_MATCHER;
    private List commandLine;
    private int maxStdErr;
    private int maxStdOut;
    private Parser outputParser;
    private boolean returnStderr;
    private boolean returnStdout;
    private Set supportedTypes;
    private long timeoutMs;

    static {
        ExternalParser.INPUT_TOKEN_MATCHER = Pattern.compile("\\$\\{INPUT_FILE}");
        ExternalParser.OUTPUT_TOKEN_MATCHER = Pattern.compile("\\$\\{OUTPUT_FILE}");
        ExternalParser.LOG = d.b(ExternalParser.class);
    }

    public ExternalParser() {
        this.supportedTypes = new HashSet();
        this.commandLine = new ArrayList();
        this.outputParser = EmptyParser.INSTANCE;
        this.returnStdout = false;
        this.returnStderr = true;
        this.timeoutMs = 60000L;
        this.maxStdErr = 10000;
        this.maxStdOut = 10000;
    }

    @Override  // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
        if(this.supportedTypes.size() == 0) {
            throw new TikaConfigException("supportedTypes size must be > 0");
        }
        if(this.commandLine.isEmpty()) {
            throw new TikaConfigException("commandLine is empty?!");
        }
        if(this.outputParser == EmptyParser.INSTANCE) {
            ExternalParser.LOG.j("no parser selected for the output; contents will be written to the content handler");
        }
    }

    public Parser getOutputParser() {
        return this.outputParser;
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.supportedTypes;
    }

    private void handleOutput(FileProcessResult fileProcessResult0, Path path0, XHTMLContentHandler xHTMLContentHandler0, Metadata metadata0, ParseContext parseContext0) {
        if(this.outputParser == EmptyParser.INSTANCE) {
            if(path0 != null) {
                try(BufferedReader bufferedReader0 = Files.newBufferedReader(path0)) {
                    for(String s = bufferedReader0.readLine(); true; s = bufferedReader0.readLine()) {
                        if(s == null) {
                            break;
                        }
                        xHTMLContentHandler0.characters(s);
                        xHTMLContentHandler0.newline();
                    }
                }
                return;
            }
            xHTMLContentHandler0.characters("");
            return;
        }
        if(path0 != null) {
            try(TikaInputStream tikaInputStream0 = TikaInputStream.get(path0)) {
                this.outputParser.parse(tikaInputStream0, new BodyContentHandler(xHTMLContentHandler0), metadata0, parseContext0);
            }
            if(tikaInputStream0 != null) {
                return;
            }
            return;
        }
        try(TikaInputStream tikaInputStream1 = TikaInputStream.get("".getBytes(StandardCharsets.UTF_8))) {
            this.outputParser.parse(tikaInputStream1, new BodyContentHandler(xHTMLContentHandler0), metadata0, parseContext0);
        }
    }

    @Override  // org.apache.tika.config.Initializable
    public void initialize(Map map0) {
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        Throwable throwable5;
        Throwable throwable2;
        FileProcessResult fileProcessResult0;
        TemporaryResources temporaryResources0;
        Path path0 = null;
        try {
            temporaryResources0 = new TemporaryResources();
            try {
                Path path1 = TikaInputStream.get(inputStream0, temporaryResources0, metadata0).getPath();
                ArrayList arrayList0 = new ArrayList();
                Matcher matcher0 = ExternalParser.INPUT_TOKEN_MATCHER.matcher("");
                Matcher matcher1 = ExternalParser.OUTPUT_TOKEN_MATCHER.matcher("");
                boolean z = false;
                for(Object object0: this.commandLine) {
                    String s = (String)object0;
                    if(matcher0.reset(s).find()) {
                        arrayList0.add(s.replace("${INPUT_FILE}", ProcessUtils.escapeCommandLine(path1.toAbsolutePath().toString())));
                    }
                    else if(matcher1.reset(s).find()) {
                        path0 = a.n(new FileAttribute[0]);
                        arrayList0.add(s.replace("${OUTPUT_FILE}", ProcessUtils.escapeCommandLine(path0.toAbsolutePath().toString())));
                        z = true;
                    }
                    else {
                        arrayList0.add(s);
                    }
                }
                long v = TikaTaskTimeout.getTimeoutMillis(parseContext0, this.timeoutMs);
                if(z) {
                    fileProcessResult0 = ProcessUtils.execute(new ProcessBuilder(arrayList0), v, this.maxStdOut, this.maxStdErr);
                }
                else {
                    path0 = a.n(new FileAttribute[0]);
                    fileProcessResult0 = ProcessUtils.execute(new ProcessBuilder(arrayList0), v, path0, this.maxStdErr);
                }
            }
            catch(Throwable throwable1) {
                throwable2 = throwable1;
                goto label_48;
            }
            try {
                metadata0.set(ExternalProcess.IS_TIMEOUT, fileProcessResult0.isTimeout());
                metadata0.set(ExternalProcess.EXIT_VALUE, fileProcessResult0.getExitValue());
                metadata0.set(ExternalProcess.STD_OUT_LENGTH, fileProcessResult0.getStdoutLength());
                metadata0.set(ExternalProcess.STD_OUT_IS_TRUNCATED, fileProcessResult0.isStdoutTruncated());
                metadata0.set(ExternalProcess.STD_ERR_LENGTH, fileProcessResult0.getStderrLength());
                metadata0.set(ExternalProcess.STD_ERR_IS_TRUNCATED, fileProcessResult0.isStderrTruncated());
                if(this.returnStdout) {
                    metadata0.set(ExternalProcess.STD_OUT, "");
                }
                if(this.returnStderr) {
                    metadata0.set(ExternalProcess.STD_ERR, "");
                }
                XHTMLContentHandler xHTMLContentHandler0 = new XHTMLContentHandler(contentHandler0, metadata0);
                xHTMLContentHandler0.startDocument();
                this.handleOutput(fileProcessResult0, path0, xHTMLContentHandler0, metadata0, parseContext0);
                xHTMLContentHandler0.endDocument();
                goto label_56;
            }
            catch(Throwable throwable3) {
                throwable2 = throwable3;
            }
            try {
            label_48:
                temporaryResources0.close();
            }
            catch(Throwable throwable4) {
                throwable2.addSuppressed(throwable4);
            }
            throw throwable2;
        }
        catch(Throwable throwable0) {
            throwable5 = throwable0;
            goto label_60;
        }
        try {
        label_56:
            temporaryResources0.close();
            goto label_63;
        }
        catch(Throwable throwable6) {
            throwable5 = throwable6;
        }
    label_60:
        if(path0 != null) {
            Files.delete(path0);
        }
        throw throwable5;
    label_63:
        if(path0 != null) {
            Files.delete(path0);
        }
    }

    @Field
    public void setCommandLine(List list0) {
        this.commandLine = list0;
    }

    @Field
    public void setMaxStdErr(int v) {
        this.maxStdErr = v;
    }

    @Field
    public void setMaxStdOut(int v) {
        this.maxStdOut = v;
    }

    @Field
    public void setOutputParser(Parser parser0) {
        this.outputParser = parser0;
    }

    @Field
    public void setReturnStderr(boolean z) {
        this.returnStderr = z;
    }

    @Field
    public void setReturnStdout(boolean z) {
        this.returnStdout = z;
    }

    @Field
    public void setSupportedTypes(List list0) {
        if(this.supportedTypes.size() > 0) {
            throw new IllegalStateException("can\'t set supportedTypes after initialization");
        }
        for(Object object0: list0) {
            this.supportedTypes.add(MediaType.parse(((String)object0)));
        }
    }

    @Field
    public void setTimeoutMs(long v) {
        this.timeoutMs = v;
    }
}

