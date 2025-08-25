package org.apache.tika.detect;

import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Map.Entry;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;

public class NameDetector implements Detector {
    private final Map patterns;

    public NameDetector(Map map0) {
        this.patterns = map0;
    }

    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        String s = metadata0.get("resourceName");
        if(s != null) {
            int v = s.indexOf(0x3F);
            if(v != -1) {
                s = s.substring(0, v);
            }
            int v1 = s.lastIndexOf(0x2F);
            if(v1 != -1) {
                s = s.substring(v1 + 1);
            }
            int v2 = s.lastIndexOf(92);
            if(v2 != -1) {
                s = s.substring(v2 + 1);
            }
            int v3 = s.lastIndexOf(35);
            int v4 = s.lastIndexOf(46);
            if(v3 != -1 && (v4 == -1 || v3 > v4)) {
                s = s.substring(0, v3);
            }
            if(s.indexOf(37) != -1) {
                try {
                    s = URLDecoder.decode(s, "UTF-8");
                }
                catch(UnsupportedEncodingException unsupportedEncodingException0) {
                    throw new IllegalStateException("UTF-8 not supported", unsupportedEncodingException0);
                }
            }
            String s1 = s.trim();
            if(s1.length() > 0) {
                for(Object object0: this.patterns.entrySet()) {
                    Map.Entry map$Entry0 = (Map.Entry)object0;
                    if(((Pattern)map$Entry0.getKey()).matcher(s1).matches()) {
                        return (MediaType)map$Entry0.getValue();
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        return MediaType.OCTET_STREAM;
    }
}

