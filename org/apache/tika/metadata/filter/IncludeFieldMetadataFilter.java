package org.apache.tika.metadata.filter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.tika.config.Field;
import org.apache.tika.metadata.Metadata;

public class IncludeFieldMetadataFilter extends MetadataFilter {
    private final Set includeSet;

    public IncludeFieldMetadataFilter() {
        this(new HashSet());
    }

    public IncludeFieldMetadataFilter(Set set0) {
        this.includeSet = set0;
    }

    @Override  // org.apache.tika.metadata.filter.MetadataFilter
    public void filter(Metadata metadata0) {
        String[] arr_s = metadata0.names();
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            if(!this.includeSet.contains(s)) {
                metadata0.remove(s);
            }
        }
    }

    public List getInclude() {
        return new ArrayList(this.includeSet);
    }

    @Field
    public void setInclude(List list0) {
        this.includeSet.addAll(list0);
    }
}

