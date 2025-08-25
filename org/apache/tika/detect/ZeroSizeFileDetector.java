package org.apache.tika.detect;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;

public class ZeroSizeFileDetector implements Detector {
    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        if(inputStream0 != null) {
            try {
                inputStream0.mark(1);
                if(inputStream0.read() == -1) {
                    return MediaType.EMPTY;
                }
            }
            finally {
                inputStream0.reset();
            }
        }
        return MediaType.OCTET_STREAM;
    }
}

