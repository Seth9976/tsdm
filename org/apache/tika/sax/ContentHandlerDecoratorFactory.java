package org.apache.tika.sax;

import java.io.Serializable;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.xml.sax.ContentHandler;

public interface ContentHandlerDecoratorFactory extends Serializable {
    ContentHandler decorate(ContentHandler arg1, Metadata arg2, ParseContext arg3);
}

