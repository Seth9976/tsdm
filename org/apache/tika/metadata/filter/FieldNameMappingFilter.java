package org.apache.tika.metadata.filter;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import org.apache.tika.config.Field;
import org.apache.tika.metadata.Metadata;

public class FieldNameMappingFilter extends MetadataFilter {
    boolean excludeUnmapped;
    Map mappings;

    public FieldNameMappingFilter() {
        this.mappings = new LinkedHashMap();
        this.excludeUnmapped = true;
    }

    @Override  // org.apache.tika.metadata.filter.MetadataFilter
    public void filter(Metadata metadata0) {
        if(this.excludeUnmapped) {
            String[] arr_s = metadata0.names();
            for(int v = 0; v < arr_s.length; ++v) {
                String s = arr_s[v];
                if(this.mappings.containsKey(s)) {
                    String[] arr_s1 = metadata0.getValues(s);
                    metadata0.remove(s);
                    for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                        String s1 = arr_s1[v1];
                        metadata0.add(((String)this.mappings.get(s)), s1);
                    }
                }
                else {
                    metadata0.remove(s);
                }
            }
            return;
        }
        String[] arr_s2 = metadata0.names();
        for(int v2 = 0; v2 < arr_s2.length; ++v2) {
            String s2 = arr_s2[v2];
            if(this.mappings.containsKey(s2)) {
                String[] arr_s3 = metadata0.getValues(s2);
                metadata0.remove(s2);
                for(int v3 = 0; v3 < arr_s3.length; ++v3) {
                    String s3 = arr_s3[v3];
                    metadata0.add(((String)this.mappings.get(s2)), s3);
                }
            }
        }
    }

    public Map getMappins() {
        return this.mappings;
    }

    @Field
    public void setExcludeUnmapped(boolean z) {
        this.excludeUnmapped = z;
    }

    @Field
    public void setMappings(Map map0) {
        for(Object object0: map0.entrySet()) {
            this.mappings.put(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
        }
    }

    @Override
    public String toString() {
        return "FieldNameMappingFilter{mappings=" + this.mappings + ", excludeUnmapped=" + this.excludeUnmapped + "}";
    }
}

