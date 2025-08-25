package org.apache.tika.extractor;

import java.io.InputStream;
import org.apache.tika.mime.MediaType;

public interface EmbeddedResourceHandler {
    void handle(String arg1, MediaType arg2, InputStream arg3);
}

