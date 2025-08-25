package org.apache.tika.detect;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.apache.tika.config.Field;
import org.apache.tika.metadata.Metadata;

public class NonDetectingEncodingDetector implements EncodingDetector {
    private Charset charset;

    public NonDetectingEncodingDetector() {
        this.charset = StandardCharsets.UTF_8;
    }

    public NonDetectingEncodingDetector(Charset charset0) {
        this.charset = charset0;
    }

    @Override  // org.apache.tika.detect.EncodingDetector
    public Charset detect(InputStream inputStream0, Metadata metadata0) {
        return this.charset;
    }

    public Charset getCharset() {
        return this.charset;
    }

    @Field
    private void setCharset(String s) {
        this.charset = Charset.forName(s);
    }
}

