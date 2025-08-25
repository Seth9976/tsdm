package org.apache.tika.detect;

import java.io.InputStream;
import java.io.Serializable;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;

public interface Detector extends Serializable {
    MediaType detect(InputStream arg1, Metadata arg2);
}

