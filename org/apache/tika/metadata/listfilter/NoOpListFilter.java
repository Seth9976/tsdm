package org.apache.tika.metadata.listfilter;

import java.util.List;

public class NoOpListFilter extends MetadataListFilter {
    @Override  // org.apache.tika.metadata.listfilter.MetadataListFilter
    public List filter(List list0) {
        return list0;
    }
}

