package org.apache.tika.parser;

import Z2.c;
import d3.a;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URI;
import java.net.URLConnection;
import java.util.Collections;
import java.util.Set;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import org.apache.tika.sax.TaggedContentHandler;
import org.apache.tika.sax.TeeContentHandler;
import org.apache.tika.utils.XMLReaderUtils;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class NetworkParser implements Parser {
    static class MetaHandler extends DefaultHandler {
        private final Metadata metadata;

        public MetaHandler(Metadata metadata0) {
            this.metadata = metadata0;
        }

        @Override  // org.xml.sax.helpers.DefaultHandler
        public void startElement(String s, String s1, String s2, Attributes attributes0) {
            if("http://www.w3.org/1999/xhtml".equals(s) && "meta".equals(s1)) {
                String s3 = attributes0.getValue("", "name");
                String s4 = attributes0.getValue("", "content");
                if(s3 != null && s4 != null) {
                    this.metadata.add(s3, s4);
                }
            }
        }
    }

    static class ParsingTask implements Runnable {
        private volatile Exception exception;
        private final TikaInputStream input;
        private final OutputStream output;

        public ParsingTask(TikaInputStream tikaInputStream0, OutputStream outputStream0) {
            this.exception = null;
            this.input = tikaInputStream0;
            this.output = outputStream0;
        }

        public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
            Thread thread0 = new Thread(this, "Tika network parser");
            thread0.start();
            TaggedContentHandler taggedContentHandler0 = new TaggedContentHandler(contentHandler0);
            try {
                try {
                    XMLReaderUtils.parseSAX(inputStream0, new TeeContentHandler(new ContentHandler[]{taggedContentHandler0, new MetaHandler(metadata0)}), parseContext0);
                    goto label_19;
                }
                catch(SAXException sAXException0) {
                }
                catch(IOException iOException0) {
                    throw new TikaException("Unable to read network parser output", iOException0);
                }
                taggedContentHandler0.throwIfCauseOf(sAXException0);
                throw new TikaException("Invalid network parser output", sAXException0);
            }
            catch(Throwable throwable0) {
                try {
                    thread0.join(1000L);
                }
                catch(InterruptedException interruptedException0) {
                    throw new TikaException("Network parser interrupted", interruptedException0);
                }
                if(this.exception == null) {
                    throw throwable0;
                }
                this.input.throwIfCauseOf(this.exception);
                throw new TikaException("Unexpected network parser error", this.exception);
            }
            try {
            label_19:
                thread0.join(1000L);
            }
            catch(InterruptedException interruptedException1) {
                throw new TikaException("Network parser interrupted", interruptedException1);
            }
            if(this.exception == null) {
                return;
            }
            this.input.throwIfCauseOf(this.exception);
            throw new TikaException("Unexpected network parser error", this.exception);
        }

        @Override
        public void run() {
            try {
                c.b(this.input, this.output);
            }
            catch(Exception exception0) {
                this.exception = exception0;
            }
            finally {
                this.output.close();
            }
        }
    }

    private final Set supportedTypes;
    private final URI uri;

    public NetworkParser(URI uRI0) {
        this(uRI0, Collections.singleton(MediaType.OCTET_STREAM));
    }

    public NetworkParser(URI uRI0, Set set0) {
        this.uri = uRI0;
        this.supportedTypes = set0;
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.supportedTypes;
    }

    private void parse(TikaInputStream tikaInputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        if("telnet".equals(this.uri.getScheme())) {
            try(Socket socket0 = new Socket(this.uri.getHost(), this.uri.getPort())) {
                new ParsingTask(tikaInputStream0, new FilterOutputStream(socket0.getOutputStream()) {
                    @Override
                    public void close() {
                        socket0.shutdownOutput();
                    }
                }).parse(socket0.getInputStream(), contentHandler0, metadata0, parseContext0);
            }
            return;
        }
        URLConnection uRLConnection0 = this.uri.toURL().openConnection();
        uRLConnection0.setDoOutput(true);
        uRLConnection0.connect();
        try(InputStream inputStream0 = uRLConnection0.getInputStream()) {
            new ParsingTask(tikaInputStream0, uRLConnection0.getOutputStream()).parse(new a(inputStream0), contentHandler0, metadata0, parseContext0);  // 初始化器: Ld3/c;-><init>(Ljava/io/InputStream;)V
        }
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        TemporaryResources temporaryResources0 = new TemporaryResources();
        try {
            this.parse(TikaInputStream.get(inputStream0, temporaryResources0, metadata0), contentHandler0, metadata0, parseContext0);
        }
        finally {
            temporaryResources0.dispose();
        }
    }
}

