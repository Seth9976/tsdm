package org.apache.tika.parser;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.xml.sax.ContentHandler;

@Deprecated
public abstract class AbstractParser implements Parser {
    private static final long serialVersionUID = 0x63BD4D23A8B90FCFL;

    @Deprecated
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0) {
        this.parse(inputStream0, contentHandler0, metadata0, new ParseContext());
    }
}

