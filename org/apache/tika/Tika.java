package org.apache.tika;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.nio.file.Path;
import java.util.Properties;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.detect.Detector;
import org.apache.tika.exception.TikaException;
import org.apache.tika.exception.WriteLimitReachedException;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.language.translate.Translator;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.parser.ParsingReader;
import org.apache.tika.sax.BodyContentHandler;
import org.apache.tika.sax.WriteOutContentHandler;
import org.xml.sax.SAXException;

public class Tika {
    private final Detector detector;
    private int maxStringLength;
    private final Parser parser;
    private final Translator translator;

    public Tika() {
        this(TikaConfig.getDefaultConfig());
    }

    public Tika(TikaConfig tikaConfig0) {
        this(tikaConfig0.getDetector(), new AutoDetectParser(tikaConfig0), tikaConfig0.getTranslator());
    }

    public Tika(Detector detector0) {
        this(detector0, new AutoDetectParser(detector0));
    }

    public Tika(Detector detector0, Parser parser0) {
        this.maxStringLength = 100000;
        this.detector = detector0;
        this.parser = parser0;
        this.translator = TikaConfig.getDefaultConfig().getTranslator();
    }

    public Tika(Detector detector0, Parser parser0, Translator translator0) {
        this.maxStringLength = 100000;
        this.detector = detector0;
        this.parser = parser0;
        this.translator = translator0;
    }

    public String detect(File file0) {
        Metadata metadata0 = new Metadata();
        try(TikaInputStream tikaInputStream0 = TikaInputStream.get(file0, metadata0)) {
            return this.detect(tikaInputStream0, metadata0);
        }
    }

    public String detect(InputStream inputStream0) {
        return this.detect(inputStream0, new Metadata());
    }

    public String detect(InputStream inputStream0, String s) {
        Metadata metadata0 = new Metadata();
        metadata0.set("resourceName", s);
        return this.detect(inputStream0, metadata0);
    }

    public String detect(InputStream inputStream0, Metadata metadata0) {
        if(inputStream0 != null && !inputStream0.markSupported()) {
            BufferedInputStream bufferedInputStream0 = new BufferedInputStream(inputStream0);
            return this.detector.detect(bufferedInputStream0, metadata0).toString();
        }
        return this.detector.detect(inputStream0, metadata0).toString();
    }

    public String detect(String s) {
        try {
            return this.detect(null, s);
        }
        catch(IOException iOException0) {
            throw new IllegalStateException("Unexpected IOException", iOException0);
        }
    }

    public String detect(URL uRL0) {
        Metadata metadata0 = new Metadata();
        try(TikaInputStream tikaInputStream0 = TikaInputStream.get(uRL0, metadata0)) {
            return this.detect(tikaInputStream0, metadata0);
        }
    }

    public String detect(Path path0) {
        Metadata metadata0 = new Metadata();
        try(TikaInputStream tikaInputStream0 = TikaInputStream.get(path0, metadata0)) {
            return this.detect(tikaInputStream0, metadata0);
        }
    }

    public String detect(byte[] arr_b) {
        try(TikaInputStream tikaInputStream0 = TikaInputStream.get(arr_b)) {
            return this.detect(tikaInputStream0);
        }
        catch(IOException iOException0) {
            throw new IllegalStateException("Unexpected IOException", iOException0);
        }
    }

    public String detect(byte[] arr_b, String s) {
        try(TikaInputStream tikaInputStream0 = TikaInputStream.get(arr_b)) {
            return this.detect(tikaInputStream0, s);
        }
        catch(IOException iOException0) {
            throw new IllegalStateException("Unexpected IOException", iOException0);
        }
    }

    public Detector getDetector() {
        return this.detector;
    }

    public int getMaxStringLength() {
        return this.maxStringLength;
    }

    public Parser getParser() {
        return this.parser;
    }

    public static String getString() {
        try {
            String s = null;
            try(InputStream inputStream0 = Tika.class.getResourceAsStream("/META-INF/maven/org.apache.tika/tika-core/pom.properties")) {
                if(inputStream0 != null) {
                    Properties properties0 = new Properties();
                    properties0.load(inputStream0);
                    s = properties0.getProperty("version");
                }
            }
            return s == null ? "Apache Tika" : "Apache Tika " + s;
        }
        catch(Exception unused_ex) {
        }
        return "Apache Tika";
    }

    public Translator getTranslator() {
        return this.translator;
    }

    public Reader parse(File file0) {
        return this.parse(file0, new Metadata());
    }

    public Reader parse(File file0, Metadata metadata0) {
        return this.parse(TikaInputStream.get(file0, metadata0), metadata0);
    }

    public Reader parse(InputStream inputStream0) {
        return this.parse(inputStream0, new Metadata());
    }

    public Reader parse(InputStream inputStream0, Metadata metadata0) {
        ParseContext parseContext0 = new ParseContext();
        parseContext0.set(Parser.class, this.parser);
        return new ParsingReader(this.parser, inputStream0, metadata0, parseContext0);
    }

    public Reader parse(URL uRL0) {
        Metadata metadata0 = new Metadata();
        return this.parse(TikaInputStream.get(uRL0, metadata0), metadata0);
    }

    public Reader parse(Path path0) {
        return this.parse(path0, new Metadata());
    }

    public Reader parse(Path path0, Metadata metadata0) {
        return this.parse(TikaInputStream.get(path0, metadata0), metadata0);
    }

    public String parseToString(File file0) {
        Metadata metadata0 = new Metadata();
        return this.parseToString(TikaInputStream.get(file0, metadata0), metadata0);
    }

    public String parseToString(InputStream inputStream0) {
        return this.parseToString(inputStream0, new Metadata());
    }

    public String parseToString(InputStream inputStream0, Metadata metadata0) {
        return this.parseToString(inputStream0, metadata0, this.maxStringLength);
    }

    public String parseToString(InputStream inputStream0, Metadata metadata0, int v) {
        WriteOutContentHandler writeOutContentHandler0 = new WriteOutContentHandler(v);
        ParseContext parseContext0 = new ParseContext();
        parseContext0.set(Parser.class, this.parser);
        try(inputStream0) {
            BodyContentHandler bodyContentHandler0 = new BodyContentHandler(writeOutContentHandler0);
            this.parser.parse(inputStream0, bodyContentHandler0, metadata0, parseContext0);
            if(inputStream0 != null) {
                return "org.xml.sax.helpers.DefaultHandler@7d8af37d";
            }
        }
        catch(SAXException sAXException0) {
            if(!WriteLimitReachedException.isWriteLimitReached(sAXException0)) {
                throw new TikaException("Unexpected SAX processing failure", sAXException0);
            }
        }
        return "org.xml.sax.helpers.DefaultHandler@7d8af37d";
    }

    public String parseToString(URL uRL0) {
        Metadata metadata0 = new Metadata();
        return this.parseToString(TikaInputStream.get(uRL0, metadata0), metadata0);
    }

    public String parseToString(Path path0) {
        Metadata metadata0 = new Metadata();
        return this.parseToString(TikaInputStream.get(path0, metadata0), metadata0);
    }

    public void setMaxStringLength(int v) {
        this.maxStringLength = v;
    }

    @Override
    public String toString() {
        return Tika.getString();
    }

    public String translate(String s, String s1) {
        try {
            return this.translator.translate(s, s1);
        }
        catch(Exception exception0) {
            throw new IllegalStateException("Error translating data.", exception0);
        }
    }

    public String translate(String s, String s1, String s2) {
        try {
            return this.translator.translate(s, s1, s2);
        }
        catch(Exception exception0) {
            throw new IllegalStateException("Error translating data.", exception0);
        }
    }
}

