package org.apache.tika.metadata.filter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.tika.config.Field;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;

public class ClearByAttachmentTypeMetadataFilter extends MetadataFilter {
    private final Set types;

    public ClearByAttachmentTypeMetadataFilter() {
        this(new HashSet());
    }

    public ClearByAttachmentTypeMetadataFilter(Set set0) {
        this.types = set0;
    }

    @Override  // org.apache.tika.metadata.filter.MetadataFilter
    public void filter(Metadata metadata0) {
        String s = metadata0.get(TikaCoreProperties.EMBEDDED_RESOURCE_TYPE);
        if(s != null && this.types.contains(s)) {
            String[] arr_s = metadata0.names();
            for(int v = 0; v < arr_s.length; ++v) {
                metadata0.remove(arr_s[v]);
            }
        }
    }

    public List getTypes() {
        return new ArrayList(this.types);
    }

    @Field
    public void setTypes(List list0) {
        for(Object object0: list0) {
            String s = (String)object0;
        }
        this.types.addAll(list0);
    }
}

