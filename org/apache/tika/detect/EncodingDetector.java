package org.apache.tika.detect;

import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import org.apache.tika.metadata.Metadata;

public interface EncodingDetector extends Serializable {
    Charset detect(InputStream arg1, Metadata arg2);
}

