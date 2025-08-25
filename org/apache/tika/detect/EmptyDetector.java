package org.apache.tika.detect;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;

public class EmptyDetector implements Detector {
    public static final EmptyDetector INSTANCE;

    static {
        EmptyDetector.INSTANCE = new EmptyDetector();
    }

    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        return MediaType.OCTET_STREAM;
    }
}

