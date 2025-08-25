package org.apache.tika.metadata.writefilter;

import java.io.Serializable;
import java.util.Map;

public interface MetadataWriteFilter extends Serializable {
    void add(String arg1, String arg2, Map arg3);

    void filterExisting(Map arg1);

    void set(String arg1, String arg2, Map arg3);
}

