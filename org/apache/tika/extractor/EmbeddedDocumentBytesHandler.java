package org.apache.tika.extractor;

import java.io.Closeable;
import java.io.InputStream;
import java.util.List;
import org.apache.tika.metadata.Metadata;

public interface EmbeddedDocumentBytesHandler extends Closeable {
    void add(int arg1, Metadata arg2, InputStream arg3);

    List getIds();
}

