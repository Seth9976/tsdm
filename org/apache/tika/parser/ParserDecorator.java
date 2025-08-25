package org.apache.tika.parser;

import java.io.InputStream;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.parser.multiple.AbstractMultipleParser.MetadataPolicy;
import org.apache.tika.parser.multiple.FallbackParser;
import org.xml.sax.ContentHandler;

public class ParserDecorator implements Parser {
    private final Parser parser;
    private static final long serialVersionUID = 0xCA68986646276CECL;

    public ParserDecorator(Parser parser0) {
        this.parser = parser0;
    }

    public String getDecorationName() {
        return null;
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.parser.getSupportedTypes(parseContext0);
    }

    public Parser getWrappedParser() {
        return this.parser;
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        this.parser.parse(inputStream0, contentHandler0, metadata0, parseContext0);
    }

    @Deprecated
    public static final Parser withFallbacks(Collection collection0, Set set0) {
        Parser parser0 = new FallbackParser(MediaTypeRegistry.getDefaultRegistry(), MetadataPolicy.KEEP_ALL, collection0);
        return set0 == null || set0.isEmpty() ? parser0 : ParserDecorator.withTypes(parser0, set0);
    }

    public static final Parser withTypes(Parser parser0, Set set0) {
        return new ParserDecorator(parser0) {
            private static final long serialVersionUID = 0x9A11228F075D86D5L;

            @Override  // org.apache.tika.parser.ParserDecorator
            public String getDecorationName() {
                return "With Types";
            }

            @Override  // org.apache.tika.parser.ParserDecorator
            public Set getSupportedTypes(ParseContext parseContext0) {
                return set0;
            }
        };
    }

    public static final Parser withoutTypes(Parser parser0, Set set0) {
        return new ParserDecorator(parser0) {
            private static final long serialVersionUID = 0x6EBD495BF206C5A1L;

            @Override  // org.apache.tika.parser.ParserDecorator
            public String getDecorationName() {
                return "Without Types";
            }

            @Override  // org.apache.tika.parser.ParserDecorator
            public Set getSupportedTypes(ParseContext parseContext0) {
                Set set0 = new HashSet(super.getSupportedTypes(parseContext0));
                set0.removeAll(set0);
                return set0;
            }
        };
    }
}

