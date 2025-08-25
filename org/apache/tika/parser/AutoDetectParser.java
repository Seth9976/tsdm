package org.apache.tika.parser;

import java.io.InputStream;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.detect.DefaultDetector;
import org.apache.tika.detect.Detector;
import org.apache.tika.exception.ZeroByteFileException;
import org.apache.tika.extractor.EmbeddedDocumentExtractor;
import org.apache.tika.extractor.EmbeddedDocumentExtractorFactory;
import org.apache.tika.extractor.ParsingEmbeddedDocumentExtractorFactory;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaType;
import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.sax.SecureContentHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

public class AutoDetectParser extends CompositeParser {
    private AutoDetectParserConfig autoDetectParserConfig;
    private Detector detector;
    private static final long serialVersionUID = 0x54CCB32EF03A56D2L;

    public AutoDetectParser() {
        this(TikaConfig.getDefaultConfig());
    }

    public AutoDetectParser(TikaConfig tikaConfig0) {
        super(tikaConfig0.getMediaTypeRegistry(), new Parser[]{AutoDetectParser.getParser(tikaConfig0)});
        this.setFallback(AutoDetectParser.buildFallbackParser(tikaConfig0));
        this.setDetector(tikaConfig0.getDetector());
        this.setAutoDetectParserConfig(tikaConfig0.getAutoDetectParserConfig());
    }

    public AutoDetectParser(Detector detector0) {
        this(TikaConfig.getDefaultConfig());
        this.setDetector(detector0);
    }

    public AutoDetectParser(Detector detector0, Parser[] arr_parser) {
        super(MediaTypeRegistry.getDefaultRegistry(), arr_parser);
        this.setDetector(detector0);
        this.setAutoDetectParserConfig(AutoDetectParserConfig.DEFAULT);
    }

    public AutoDetectParser(Parser[] arr_parser) {
        this(new DefaultDetector(), arr_parser);
    }

    private static Parser buildFallbackParser(TikaConfig tikaConfig0) {
        Parser parser0 = tikaConfig0.getParser();
        Parser parser1 = parser0 instanceof DefaultParser ? ((DefaultParser)parser0).getFallback() : new EmptyParser();
        return tikaConfig0.getAutoDetectParserConfig().getDigesterFactory() == null ? parser1 : new DigestingParser(parser1, tikaConfig0.getAutoDetectParserConfig().getDigesterFactory().build(), tikaConfig0.getAutoDetectParserConfig().getDigesterFactory().isSkipContainerDocument());
    }

    private SecureContentHandler createSecureContentHandler(ContentHandler contentHandler0, TikaInputStream tikaInputStream0, AutoDetectParserConfig autoDetectParserConfig0) {
        SecureContentHandler secureContentHandler0 = new SecureContentHandler(contentHandler0, tikaInputStream0);
        if(autoDetectParserConfig0 != null) {
            if(autoDetectParserConfig0.getOutputThreshold() != null) {
                secureContentHandler0.setOutputThreshold(((long)autoDetectParserConfig0.getOutputThreshold()));
            }
            if(autoDetectParserConfig0.getMaximumCompressionRatio() != null) {
                secureContentHandler0.setMaximumCompressionRatio(((long)autoDetectParserConfig0.getMaximumCompressionRatio()));
            }
            if(autoDetectParserConfig0.getMaximumDepth() != null) {
                secureContentHandler0.setMaximumDepth(((int)autoDetectParserConfig0.getMaximumDepth()));
            }
            if(autoDetectParserConfig0.getMaximumPackageEntryDepth() != null) {
                secureContentHandler0.setMaximumPackageEntryDepth(((int)autoDetectParserConfig0.getMaximumPackageEntryDepth()));
            }
        }
        return secureContentHandler0;
    }

    private ContentHandler decorateHandler(ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0, AutoDetectParserConfig autoDetectParserConfig0) {
        if(parseContext0.get(RecursivelySecureContentHandler.class) != null) {
            return autoDetectParserConfig0.getContentHandlerDecoratorFactory().decorate(contentHandler0, metadata0, parseContext0);
        }
        ParseRecord parseRecord0 = (ParseRecord)parseContext0.get(ParseRecord.class);
        return parseRecord0 == null || parseRecord0.getDepth() == 0 ? autoDetectParserConfig0.getContentHandlerDecoratorFactory().decorate(contentHandler0, metadata0, parseContext0) : contentHandler0;
    }

    public AutoDetectParserConfig getAutoDetectParserConfig() {
        return this.autoDetectParserConfig;
    }

    public Detector getDetector() {
        return this.detector;
    }

    private static Parser getParser(TikaConfig tikaConfig0) {
        return tikaConfig0.getAutoDetectParserConfig().getDigesterFactory() == null ? tikaConfig0.getParser() : new DigestingParser(tikaConfig0.getParser(), tikaConfig0.getAutoDetectParserConfig().getDigesterFactory().build(), tikaConfig0.getAutoDetectParserConfig().getDigesterFactory().isSkipContainerDocument());
    }

    private void initializeEmbeddedDocumentExtractor(Metadata metadata0, ParseContext parseContext0) {
        Class class0 = EmbeddedDocumentExtractor.class;
        if(parseContext0.get(class0) != null) {
            return;
        }
        Class class1 = Parser.class;
        if(((Parser)parseContext0.get(class1)) == null) {
            parseContext0.set(class1, this);
        }
        EmbeddedDocumentExtractorFactory embeddedDocumentExtractorFactory0 = this.autoDetectParserConfig.getEmbeddedDocumentExtractorFactory();
        if(embeddedDocumentExtractorFactory0 == null) {
            embeddedDocumentExtractorFactory0 = new ParsingEmbeddedDocumentExtractorFactory();
        }
        parseContext0.set(class0, embeddedDocumentExtractorFactory0.newInstance(metadata0, parseContext0));
    }

    private void maybeSpool(TikaInputStream tikaInputStream0, AutoDetectParserConfig autoDetectParserConfig0, Metadata metadata0) {
        if(!tikaInputStream0.hasFile() && autoDetectParserConfig0.getSpoolToDisk() != null) {
            if(((long)autoDetectParserConfig0.getSpoolToDisk()) == 0L) {
                tikaInputStream0.getPath();
                metadata0.set("Content-Length", Long.toString(tikaInputStream0.getLength()));
                return;
            }
            if(metadata0.get("Content-Length") != null) {
                try {
                    if(Long.parseLong(metadata0.get("Content-Length")) > ((long)autoDetectParserConfig0.getSpoolToDisk())) {
                        tikaInputStream0.getPath();
                        metadata0.set("Content-Length", Long.toString(tikaInputStream0.getLength()));
                    }
                }
                catch(NumberFormatException unused_ex) {
                }
            }
        }
    }

    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0) {
        ParseContext parseContext0 = new ParseContext();
        parseContext0.set(Parser.class, this);
        this.parse(inputStream0, contentHandler0, metadata0, parseContext0);
    }

    @Override  // org.apache.tika.parser.CompositeParser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        if(this.autoDetectParserConfig.getMetadataWriteFilterFactory() != null) {
            metadata0.setMetadataWriteFilter(this.autoDetectParserConfig.getMetadataWriteFilterFactory().newInstance());
        }
        TemporaryResources temporaryResources0 = new TemporaryResources();
        try {
            TikaInputStream tikaInputStream0 = TikaInputStream.get(inputStream0, temporaryResources0, metadata0);
            this.maybeSpool(tikaInputStream0, this.autoDetectParserConfig, metadata0);
            MediaType mediaType0 = this.detector.detect(tikaInputStream0, metadata0);
            if(metadata0.get(TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE) == null || !metadata0.get(TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE).equals(mediaType0.toString())) {
                metadata0.set("Content-Type", mediaType0.toString());
            }
            if(tikaInputStream0.getOpenContainer() == null && this.autoDetectParserConfig.getThrowOnZeroBytes()) {
                tikaInputStream0.mark(1);
                if(tikaInputStream0.read() == -1) {
                    throw new ZeroByteFileException("InputStream must have > 0 bytes");
                }
                tikaInputStream0.reset();
            }
            ContentHandler contentHandler1 = this.decorateHandler(contentHandler0, metadata0, parseContext0, this.autoDetectParserConfig);
            SecureContentHandler secureContentHandler0 = contentHandler1 == null ? null : this.createSecureContentHandler(contentHandler1, tikaInputStream0, this.autoDetectParserConfig);
            this.initializeEmbeddedDocumentExtractor(metadata0, parseContext0);
            try {
                super.parse(tikaInputStream0, secureContentHandler0, metadata0, parseContext0);
            }
            catch(SAXException sAXException0) {
                secureContentHandler0.throwIfCauseOf(sAXException0);
                throw sAXException0;
            }
        }
        finally {
            temporaryResources0.dispose();
        }
    }

    public void setAutoDetectParserConfig(AutoDetectParserConfig autoDetectParserConfig0) {
        this.autoDetectParserConfig = autoDetectParserConfig0;
    }

    public void setDetector(Detector detector0) {
        this.detector = detector0;
    }
}

