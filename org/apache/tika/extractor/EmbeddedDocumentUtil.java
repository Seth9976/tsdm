package org.apache.tika.extractor;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.detect.Detector;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MimeType;
import org.apache.tika.mime.MimeTypeException;
import org.apache.tika.mime.MimeTypes;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.CompositeParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.parser.ParserDecorator;
import org.apache.tika.parser.PasswordProvider;
import org.apache.tika.parser.StatefulParser;
import org.apache.tika.utils.ExceptionUtils;
import org.xml.sax.ContentHandler;

public class EmbeddedDocumentUtil implements Serializable {
    private final ParseContext context;
    private Detector detector;
    private final EmbeddedDocumentExtractor embeddedDocumentExtractor;
    private MimeTypes mimeTypes;
    private TikaConfig tikaConfig;

    public EmbeddedDocumentUtil(ParseContext parseContext0) {
        this.context = parseContext0;
        this.embeddedDocumentExtractor = EmbeddedDocumentUtil.getEmbeddedDocumentExtractor(parseContext0);
    }

    private static boolean equals(Parser parser0, Class class0) {
        return parser0 == null ? false : parser0.getClass().equals(class0);
    }

    private static Parser findInComposite(CompositeParser compositeParser0, Class class0, ParseContext parseContext0) {
        for(Object object0: compositeParser0.getAllComponentParsers()) {
            Parser parser0 = (Parser)object0;
            if(EmbeddedDocumentUtil.equals(parser0, class0)) {
                return parser0;
            }
            if(parser0 instanceof ParserDecorator) {
                parser0 = EmbeddedDocumentUtil.findInDecorated(((ParserDecorator)parser0), class0);
            }
            if(EmbeddedDocumentUtil.equals(parser0, class0)) {
                return parser0;
            }
            if(parser0 instanceof CompositeParser) {
                parser0 = EmbeddedDocumentUtil.findInComposite(((CompositeParser)parser0), class0, parseContext0);
            }
            if(EmbeddedDocumentUtil.equals(parser0, class0)) {
                return parser0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    private static Parser findInDecorated(ParserDecorator parserDecorator0, Class class0) {
        Parser parser0 = parserDecorator0.getWrappedParser();
        return EmbeddedDocumentUtil.equals(parser0, class0) || !(parser0 instanceof ParserDecorator) ? parser0 : EmbeddedDocumentUtil.findInDecorated(((ParserDecorator)parser0), class0);
    }

    public Detector getDetector() {
        Detector detector0 = (Detector)this.context.get(Detector.class);
        if(detector0 != null) {
            return detector0;
        }
        Detector detector1 = this.detector;
        if(detector1 != null) {
            return detector1;
        }
        Detector detector2 = this.getTikaConfig().getDetector();
        this.detector = detector2;
        return detector2;
    }

    private EmbeddedDocumentExtractor getEmbeddedDocumentExtractor() {
        return this.embeddedDocumentExtractor;
    }

    public static EmbeddedDocumentExtractor getEmbeddedDocumentExtractor(ParseContext parseContext0) {
        Class class0 = EmbeddedDocumentExtractor.class;
        EmbeddedDocumentExtractor embeddedDocumentExtractor0 = (EmbeddedDocumentExtractor)parseContext0.get(class0);
        if(embeddedDocumentExtractor0 != null) {
            return embeddedDocumentExtractor0;
        }
        Class class1 = Parser.class;
        if(((Parser)parseContext0.get(class1)) == null) {
            TikaConfig tikaConfig0 = (TikaConfig)parseContext0.get(TikaConfig.class);
            if(tikaConfig0 == null) {
                parseContext0.set(class1, new AutoDetectParser());
            }
            else {
                parseContext0.set(class1, new AutoDetectParser(tikaConfig0));
            }
        }
        EmbeddedDocumentExtractor embeddedDocumentExtractor1 = new ParsingEmbeddedDocumentExtractor(parseContext0);
        parseContext0.set(class0, embeddedDocumentExtractor1);
        return embeddedDocumentExtractor1;
    }

    public String getExtension(TikaInputStream tikaInputStream0, Metadata metadata0) {
        String s = metadata0.get("Content-Type");
        MimeTypes mimeTypes0 = this.getMimeTypes();
        MimeType mimeType0 = null;
        if(s != null) {
            try {
                mimeType0 = mimeTypes0.forName(s);
            }
            catch(MimeTypeException unused_ex) {
            }
        }
        boolean z = false;
        if(mimeType0 == null) {
            try {
                mimeType0 = mimeTypes0.forName(this.getDetector().detect(tikaInputStream0, metadata0).toString());
                z = true;
                tikaInputStream0.reset();
            }
            catch(IOException | MimeTypeException unused_ex) {
            }
        }
        if(mimeType0 != null) {
            if(z) {
                metadata0.set("Content-Type", mimeType0.toString());
            }
            return mimeType0.getExtension();
        }
        return ".bin";
    }

    public MimeTypes getMimeTypes() {
        MimeTypes mimeTypes0 = (MimeTypes)this.context.get(MimeTypes.class);
        if(mimeTypes0 != null) {
            return mimeTypes0;
        }
        MimeTypes mimeTypes1 = this.mimeTypes;
        if(mimeTypes1 != null) {
            return mimeTypes1;
        }
        MimeTypes mimeTypes2 = this.getTikaConfig().getMimeRepository();
        this.mimeTypes = mimeTypes2;
        return mimeTypes2;
    }

    public PasswordProvider getPasswordProvider() {
        return (PasswordProvider)this.context.get(PasswordProvider.class);
    }

    public static Parser getStatelessParser(ParseContext parseContext0) {
        Parser parser0 = (Parser)parseContext0.get(Parser.class);
        if(parser0 == null) {
            return null;
        }
        return parser0 instanceof StatefulParser ? ((StatefulParser)parser0).getWrappedParser() : parser0;
    }

    public TikaConfig getTikaConfig() {
        if(this.tikaConfig == null) {
            TikaConfig tikaConfig0 = (TikaConfig)this.context.get(TikaConfig.class);
            this.tikaConfig = tikaConfig0;
            if(tikaConfig0 == null) {
                this.tikaConfig = TikaConfig.getDefaultConfig();
            }
        }
        return this.tikaConfig;
    }

    public void parseEmbedded(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, boolean z) {
        this.embeddedDocumentExtractor.parseEmbedded(inputStream0, contentHandler0, metadata0, z);
    }

    public static void recordEmbeddedStreamException(Throwable throwable0, Metadata metadata0) {
        String s = ExceptionUtils.getFilteredStackTrace(throwable0);
        metadata0.add(TikaCoreProperties.TIKA_META_EXCEPTION_EMBEDDED_STREAM, s);
    }

    public static void recordException(Throwable throwable0, Metadata metadata0) {
        String s = ExceptionUtils.getFilteredStackTrace(throwable0);
        metadata0.add(TikaCoreProperties.TIKA_META_EXCEPTION_WARNING, s);
    }

    public boolean shouldParseEmbedded(Metadata metadata0) {
        return this.getEmbeddedDocumentExtractor().shouldParseEmbedded(metadata0);
    }

    public static Parser tryToFindExistingLeafParser(Class class0, ParseContext parseContext0) {
        Parser parser0 = (Parser)parseContext0.get(Parser.class);
        if(EmbeddedDocumentUtil.equals(parser0, class0)) {
            return parser0;
        }
        if(parser0 != null) {
            if(parser0 instanceof ParserDecorator) {
                parser0 = EmbeddedDocumentUtil.findInDecorated(((ParserDecorator)parser0), class0);
            }
            if(EmbeddedDocumentUtil.equals(parser0, class0)) {
                return parser0;
            }
            if(parser0 instanceof CompositeParser) {
                Parser parser1 = EmbeddedDocumentUtil.findInComposite(((CompositeParser)parser0), class0, parseContext0);
                return parser1 == null || !EmbeddedDocumentUtil.equals(parser1, class0) ? null : parser1;
            }
        }
        return null;
    }
}

