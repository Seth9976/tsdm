package org.apache.tika.parser;

import java.io.InputStream;
import java.io.Serializable;
import java.util.Set;
import org.apache.tika.metadata.Metadata;
import org.xml.sax.ContentHandler;

public interface Parser extends Serializable {
    Set getSupportedTypes(ParseContext arg1);

    void parse(InputStream arg1, ContentHandler arg2, Metadata arg3, ParseContext arg4);
}

