package org.apache.tika.parser.external;

import F0.j;
import F0.k;
import R.l;
import Z2.c;
import j..util.DesugarCollections;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jeb.synthetic.FIN;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.sax.XHTMLContentHandler;
import org.xml.sax.ContentHandler;
import q3.b;
import q3.d;

public class ExternalParser implements Parser {
    public interface LineConsumer extends Serializable {
        public static final LineConsumer NULL;

        static {
            LineConsumer.NULL = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        void consume(String arg1);
    }

    public static final String INPUT_FILE_TOKEN = "${INPUT}";
    private static final b LOG = null;
    public static final String OUTPUT_FILE_TOKEN = "${OUTPUT}";
    private String[] command;
    private LineConsumer ignoredLineConsumer;
    private Map metadataPatterns;
    private static final long serialVersionUID = -1079128990650687037L;
    private Set supportedTypes;
    private final long timeoutMs;

    static {
        ExternalParser.LOG = d.b(ExternalParser.class);
    }

    public ExternalParser() {
        this.timeoutMs = 60000L;
        this.supportedTypes = Collections.EMPTY_SET;
        this.metadataPatterns = null;
        this.command = new String[]{"cat"};
        this.ignoredLineConsumer = LineConsumer.NULL;
    }

    public static boolean check(String s, int[] arr_v) {
        return ExternalParser.check(new String[]{s}, arr_v);
    }

    public static boolean check(String[] arr_s, int[] arr_v) {
        int v1;
        Process process0;
        if(arr_v.length == 0) {
            arr_v = new int[]{0x7F};
        }
        try {
            process0 = null;
            process0 = Runtime.getRuntime().exec(arr_s);
            Thread thread0 = ExternalParser.ignoreStream(process0.getErrorStream(), false);
            Thread thread1 = ExternalParser.ignoreStream(process0.getInputStream(), false);
            thread0.join();
            thread1.join();
            if(!org.apache.tika.detect.a.v(process0)) {
                throw new TimeoutException();
            }
            int v = process0.exitValue();
            ExternalParser.LOG.m("exit value for {}: {}", arr_s[0], v);
            v1 = 0;
            while(true) {
                if(v1 >= arr_v.length) {
                    goto label_38;
                }
                if(v == arr_v[v1]) {
                    goto label_34;
                }
                ++v1;
            }
        }
        catch(IOException | InterruptedException | TimeoutException iOException0) {
        }
        catch(SecurityException securityException0) {
            throw securityException0;
        }
        catch(Error error0) {
            goto label_23;
        }
        catch(Throwable throwable0) {
            goto label_31;
        }
        try {
            ExternalParser.LOG.n("exception trying to run  " + arr_s[0], iOException0);
            if(process0 != null) {
                goto label_27;
            }
            return false;
        label_23:
            if(error0.getMessage() == null || !error0.getMessage().contains("posix_spawn") && !error0.getMessage().contains("UNIXProcess")) {
                throw error0;
            }
            ExternalParser.LOG.n("(TIKA-1526): exception trying to run: " + arr_s[0], error0);
            if(process0 != null) {
                goto label_27;
            }
            return false;
        }
        catch(Throwable throwable0) {
            goto label_31;
        }
    label_27:
        process0.destroyForcibly();
        return false;
    label_31:
        if(process0 != null) {
            process0.destroyForcibly();
        }
        throw throwable0;
    label_34:
        process0.destroyForcibly();
        return false;
    label_38:
        process0.destroyForcibly();
        return true;
    }

    private void extractMetadata(InputStream inputStream0, Metadata metadata0) {
        Thread thread0 = new Thread(new l(this, inputStream0, metadata0, 1));
        thread0.start();
        try {
            thread0.join();
        }
        catch(InterruptedException unused_ex) {
        }
    }

    private void extractOutput(InputStream inputStream0, XHTMLContentHandler xHTMLContentHandler0) {
        try(InputStreamReader inputStreamReader0 = new InputStreamReader(inputStream0, StandardCharsets.UTF_8)) {
            xHTMLContentHandler0.startDocument();
            xHTMLContentHandler0.startElement("p");
            char[] arr_c = new char[0x400];
            int v;
            while((v = inputStreamReader0.read(arr_c)) != -1) {
                xHTMLContentHandler0.characters(arr_c, 0, v);
            }
            xHTMLContentHandler0.endElement("p");
            xHTMLContentHandler0.endDocument();
        }
    }

    public String[] getCommand() {
        return this.command;
    }

    public LineConsumer getIgnoredLineConsumer() {
        return this.ignoredLineConsumer;
    }

    public Map getMetadataExtractionPatterns() {
        return this.metadataPatterns;
    }

    public Set getSupportedTypes() {
        return this.supportedTypes;
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.getSupportedTypes();
    }

    private static Thread ignoreStream(InputStream inputStream0, boolean z) {
        Thread thread0 = new Thread(new k(inputStream0, 7));
        thread0.start();
        if(z) {
            try {
                thread0.join();
            }
            catch(InterruptedException unused_ex) {
            }
        }
        return thread0;
    }

    private static void ignoreStream(InputStream inputStream0) {
        ExternalParser.ignoreStream(inputStream0, true);
    }

    private void lambda$extractMetadata$2(InputStream inputStream0, Metadata metadata0) {
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, StandardCharsets.UTF_8));
        try {
            String s;
            while((s = bufferedReader0.readLine()) != null) {
                boolean z = false;
                for(Object object0: this.metadataPatterns.entrySet()) {
                    Map.Entry map$Entry0 = (Map.Entry)object0;
                    Matcher matcher0 = ((Pattern)map$Entry0.getKey()).matcher(s);
                    if(matcher0.find()) {
                        if(map$Entry0.getValue() == null || ((String)map$Entry0.getValue()).equals("")) {
                            metadata0.add(matcher0.group(1), matcher0.group(2));
                        }
                        else {
                            metadata0.add(((String)map$Entry0.getValue()), matcher0.group(1));
                        }
                        z = true;
                    }
                }
                if(!z) {
                    this.ignoredLineConsumer.consume(s);
                }
            }
        }
        catch(IOException unused_ex) {
            c.a(bufferedReader0);
            c.a(inputStream0);
        }
        finally {
            c.a(bufferedReader0);
            c.a(inputStream0);
        }
    }

    private static void lambda$ignoreStream$0(InputStream inputStream0) {
        try {
            c.b(inputStream0, e3.a.i);
        }
        catch(IOException unused_ex) {
        }
        finally {
            c.a(inputStream0);
        }
    }

    private static void lambda$sendInput$1(Process process0, InputStream inputStream0) {
        OutputStream outputStream0 = process0.getOutputStream();
        try {
            c.b(inputStream0, outputStream0);
        }
        catch(IOException unused_ex) {
        }
    }

    private void parse(TikaInputStream tikaInputStream0, XHTMLContentHandler xHTMLContentHandler0, Metadata metadata0, TemporaryResources temporaryResources0) {
        String[] arr_s1;
        boolean z = this.metadataPatterns != null && !this.metadataPatterns.isEmpty();
        String[] arr_s = this.command;
        if(arr_s.length == 1) {
            arr_s1 = arr_s[0].split(" ");
        }
        else {
            String[] arr_s2 = new String[arr_s.length];
            System.arraycopy(arr_s, 0, arr_s2, 0, arr_s.length);
            arr_s1 = arr_s2;
        }
        Process process0 = null;
        File file0 = null;
        boolean z1 = true;
        boolean z2 = true;
        for(int v = 0; v < arr_s1.length; ++v) {
            if(arr_s1[v].contains("${INPUT}")) {
                arr_s1[v] = arr_s1[v].replace("${INPUT}", tikaInputStream0.getFile().getPath());
                z1 = false;
            }
            if(arr_s1[v].contains("${OUTPUT}")) {
                file0 = temporaryResources0.createTemporaryFile();
                arr_s1[v] = arr_s1[v].replace("${OUTPUT}", file0.getPath());
                z2 = false;
            }
        }
        try {
            process0 = arr_s1.length == 1 ? Runtime.getRuntime().exec(arr_s1[0]) : Runtime.getRuntime().exec(arr_s1);
        }
        catch(Exception exception0) {
            ExternalParser.LOG.i("problem with process exec", exception0);
        }
        int v1 = FIN.finallyOpen$NT();
        if(z1) {
            this.sendInput(process0, tikaInputStream0);
        }
        else {
            process0.getOutputStream().close();
        }
        InputStream inputStream0 = process0.getInputStream();
        InputStream inputStream1 = process0.getErrorStream();
        if(z) {
            this.extractMetadata(inputStream1, metadata0);
            if(z2) {
                this.extractOutput(inputStream0, xHTMLContentHandler0);
            }
            else {
                this.extractMetadata(inputStream0, metadata0);
            }
        }
        else {
            ExternalParser.ignoreStream(inputStream1);
            if(z2) {
                this.extractOutput(inputStream0, xHTMLContentHandler0);
            }
            else {
                ExternalParser.ignoreStream(inputStream0);
            }
        }
        try {
            FIN.finallyCodeBegin$NT(v1);
            process0.waitFor();
            FIN.finallyCodeEnd$NT(v1);
        }
        catch(InterruptedException unused_ex) {
        }
        if(!z2) {
            try(FileInputStream fileInputStream0 = new FileInputStream(file0)) {
                this.extractOutput(fileInputStream0, xHTMLContentHandler0);
            }
        }
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        XHTMLContentHandler xHTMLContentHandler0 = new XHTMLContentHandler(contentHandler0, metadata0);
        TemporaryResources temporaryResources0 = new TemporaryResources();
        try {
            this.parse(TikaInputStream.get(inputStream0, temporaryResources0, metadata0), xHTMLContentHandler0, metadata0, temporaryResources0);
        }
        finally {
            temporaryResources0.dispose();
        }
    }

    private void sendInput(Process process0, InputStream inputStream0) {
        Thread thread0 = new Thread(new j(process0, inputStream0, 5));
        thread0.start();
        try {
            thread0.join();
        }
        catch(InterruptedException unused_ex) {
        }
    }

    public void setCommand(String[] arr_s) {
        this.command = arr_s;
    }

    public void setIgnoredLineConsumer(LineConsumer externalParser$LineConsumer0) {
        this.ignoredLineConsumer = externalParser$LineConsumer0;
    }

    public void setMetadataExtractionPatterns(Map map0) {
        this.metadataPatterns = map0;
    }

    public void setSupportedTypes(Set set0) {
        this.supportedTypes = DesugarCollections.unmodifiableSet(new HashSet(set0));
    }
}

