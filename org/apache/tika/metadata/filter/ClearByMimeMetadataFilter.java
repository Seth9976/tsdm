package org.apache.tika.metadata.filter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.tika.config.Field;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;

public class ClearByMimeMetadataFilter extends MetadataFilter {
    private final Set mimes;

    public ClearByMimeMetadataFilter() {
        this(new HashSet());
    }

    public ClearByMimeMetadataFilter(Set set0) {
        this.mimes = set0;
    }

    @Override  // org.apache.tika.metadata.filter.MetadataFilter
    public void filter(Metadata metadata0) {
        String s = metadata0.get("Content-Type");
        if(s != null) {
            MediaType mediaType0 = MediaType.parse(s);
            if(mediaType0 != null) {
                s = mediaType0.getBaseType().toString();
            }
            if(this.mimes.contains(s)) {
                String[] arr_s = metadata0.names();
                for(int v = 0; v < arr_s.length; ++v) {
                    metadata0.remove(arr_s[v]);
                }
            }
        }
    }

    public List getMimes() {
        return new ArrayList(this.mimes);
    }

    @Field
    public void setMimes(List list0) {
        this.mimes.addAll(list0);
    }
}

