package org.apache.tika.detect;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaType;

@Deprecated
public class OverrideDetector implements Detector {
    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        String s = metadata0.get(TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE);
        if(s != null) {
            return MediaType.parse(s);
        }
        String s1 = metadata0.get(TikaCoreProperties.CONTENT_TYPE_USER_OVERRIDE);
        return s1 == null ? MediaType.OCTET_STREAM : MediaType.parse(s1);
    }
}

