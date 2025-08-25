package org.apache.tika.metadata.filter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.tika.config.Field;
import org.apache.tika.metadata.Metadata;

public class ExcludeFieldMetadataFilter extends MetadataFilter {
    private final Set excludeSet;

    public ExcludeFieldMetadataFilter() {
        this(new HashSet());
    }

    public ExcludeFieldMetadataFilter(Set set0) {
        this.excludeSet = set0;
    }

    @Override  // org.apache.tika.metadata.filter.MetadataFilter
    public void filter(Metadata metadata0) {
        for(Object object0: this.excludeSet) {
            metadata0.remove(((String)object0));
        }
    }

    public List getExclude() {
        return new ArrayList(this.excludeSet);
    }

    @Field
    public void setExclude(List list0) {
        this.excludeSet.addAll(list0);
    }
}

