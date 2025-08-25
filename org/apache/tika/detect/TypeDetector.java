package org.apache.tika.detect;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;

public class TypeDetector implements Detector {
    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        String s = metadata0.get("Content-Type");
        if(s != null) {
            MediaType mediaType0 = MediaType.parse(s);
            return mediaType0 == null ? MediaType.OCTET_STREAM : mediaType0;
        }
        return MediaType.OCTET_STREAM;
    }
}

