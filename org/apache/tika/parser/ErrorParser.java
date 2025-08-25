package org.apache.tika.parser;

import java.io.InputStream;
import java.util.Collections;
import java.util.Set;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.xml.sax.ContentHandler;

public class ErrorParser implements Parser {
    public static final ErrorParser INSTANCE = null;
    private static final long serialVersionUID = 0x6B3D5325AF4DBC60L;

    static {
        ErrorParser.INSTANCE = new ErrorParser();
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return Collections.EMPTY_SET;
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        throw new TikaException("Parse error");
    }
}

