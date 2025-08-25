package org.apache.tika.extractor;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;

public interface EmbeddedStreamTranslator {
    boolean shouldTranslate(InputStream arg1, Metadata arg2);

    InputStream translate(InputStream arg1, Metadata arg2);
}

