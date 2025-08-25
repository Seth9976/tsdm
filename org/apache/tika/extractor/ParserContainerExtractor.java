package org.apache.tika.extractor;

import java.io.InputStream;
import java.util.Set;
import jeb.synthetic.TWR;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.detect.DefaultDetector;
import org.apache.tika.detect.Detector;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.parser.StatefulParser;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class ParserContainerExtractor implements ContainerExtractor {
    class RecursiveParser extends StatefulParser {
        private final ContainerExtractor extractor;
        private final EmbeddedResourceHandler handler;

        private RecursiveParser(Parser parser0, ContainerExtractor containerExtractor0, EmbeddedResourceHandler embeddedResourceHandler0) {
            super(parser0);
            this.extractor = containerExtractor0;
            this.handler = embeddedResourceHandler0;
        }

        public RecursiveParser(Parser parser0, ContainerExtractor containerExtractor0, EmbeddedResourceHandler embeddedResourceHandler0, int v) {
            this(parser0, containerExtractor0, embeddedResourceHandler0);
        }

        @Override  // org.apache.tika.parser.ParserDecorator
        public Set getSupportedTypes(ParseContext parseContext0) {
            return ParserContainerExtractor.this.parser.getSupportedTypes(parseContext0);
        }

        @Override  // org.apache.tika.parser.ParserDecorator
        public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
            TemporaryResources temporaryResources0 = new TemporaryResources();
            try {
                TikaInputStream tikaInputStream0 = TikaInputStream.get(inputStream0, temporaryResources0, metadata0);
                String s = metadata0.get("resourceName");
                MediaType mediaType0 = ParserContainerExtractor.this.detector.detect(tikaInputStream0, metadata0);
                if(this.extractor == null) {
                    this.handler.handle(s, mediaType0, tikaInputStream0);
                }
                else {
                    TikaInputStream tikaInputStream1 = TikaInputStream.get(tikaInputStream0.getFile());
                    TWR.declareResource(tikaInputStream1);
                    TWR.useResource$NT(tikaInputStream1);
                    this.handler.handle(s, mediaType0, tikaInputStream1);
                    this.extractor.extract(tikaInputStream0, this.extractor, this.handler);
                }
            }
            finally {
                temporaryResources0.dispose();
            }
        }
    }

    private final Detector detector;
    private final Parser parser;
    private static final long serialVersionUID = 0x1F6126B4BA74704AL;

    public ParserContainerExtractor() {
        this(TikaConfig.getDefaultConfig());
    }

    public ParserContainerExtractor(TikaConfig tikaConfig0) {
        this(new AutoDetectParser(tikaConfig0), new DefaultDetector(tikaConfig0.getMimeRepository()));
    }

    public ParserContainerExtractor(Parser parser0, Detector detector0) {
        this.parser = parser0;
        this.detector = detector0;
    }

    @Override  // org.apache.tika.extractor.ContainerExtractor
    public void extract(TikaInputStream tikaInputStream0, ContainerExtractor containerExtractor0, EmbeddedResourceHandler embeddedResourceHandler0) {
        ParseContext parseContext0 = new ParseContext();
        RecursiveParser parserContainerExtractor$RecursiveParser0 = new RecursiveParser(this, this.parser, containerExtractor0, embeddedResourceHandler0, 0);
        parseContext0.set(Parser.class, parserContainerExtractor$RecursiveParser0);
        try {
            DefaultHandler defaultHandler0 = new DefaultHandler();
            Metadata metadata0 = new Metadata();
            this.parser.parse(tikaInputStream0, defaultHandler0, metadata0, parseContext0);
        }
        catch(SAXException sAXException0) {
            throw new TikaException("Unexpected SAX exception", sAXException0);
        }
    }

    @Override  // org.apache.tika.extractor.ContainerExtractor
    public boolean isSupported(TikaInputStream tikaInputStream0) {
        Metadata metadata0 = new Metadata();
        MediaType mediaType0 = this.detector.detect(tikaInputStream0, metadata0);
        ParseContext parseContext0 = new ParseContext();
        return this.parser.getSupportedTypes(parseContext0).contains(mediaType0);
    }
}

