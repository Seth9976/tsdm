package org.apache.tika.extractor;

import java.io.Serializable;
import org.apache.tika.io.TikaInputStream;

public interface ContainerExtractor extends Serializable {
    void extract(TikaInputStream arg1, ContainerExtractor arg2, EmbeddedResourceHandler arg3);

    boolean isSupported(TikaInputStream arg1);
}

