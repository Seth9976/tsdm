package org.apache.tika.parser;

import java.io.InputStream;
import java.util.Set;
import org.apache.tika.metadata.Metadata;
import org.xml.sax.ContentHandler;

public class DelegatingParser implements Parser {
    public Parser getDelegateParser(ParseContext parseContext0) {
        return (Parser)parseContext0.get(Parser.class, EmptyParser.INSTANCE);
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.getDelegateParser(parseContext0).getSupportedTypes(parseContext0);
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        this.getDelegateParser(parseContext0).parse(inputStream0, contentHandler0, metadata0, parseContext0);
    }
}

