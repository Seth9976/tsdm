package org.apache.tika.parser;

import java.io.InputStream;
import java.util.Collections;
import java.util.Set;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.sax.XHTMLContentHandler;
import org.xml.sax.ContentHandler;

public class EmptyParser implements Parser {
    public static final EmptyParser INSTANCE = null;
    private static final long serialVersionUID = 0xC574587335972065L;

    static {
        EmptyParser.INSTANCE = new EmptyParser();
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return Collections.EMPTY_SET;
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        XHTMLContentHandler xHTMLContentHandler0 = new XHTMLContentHandler(contentHandler0, metadata0);
        xHTMLContentHandler0.startDocument();
        xHTMLContentHandler0.endDocument();
    }
}

