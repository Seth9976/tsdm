package org.apache.tika.extractor;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.xml.sax.ContentHandler;

public interface EmbeddedDocumentExtractor {
    void parseEmbedded(InputStream arg1, ContentHandler arg2, Metadata arg3, boolean arg4);

    boolean shouldParseEmbedded(Metadata arg1);
}

