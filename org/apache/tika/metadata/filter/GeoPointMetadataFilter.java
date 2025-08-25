package org.apache.tika.metadata.filter;

import org.apache.tika.config.Field;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;

public class GeoPointMetadataFilter extends MetadataFilter {
    String geoPointFieldName;

    public GeoPointMetadataFilter() {
        this.geoPointFieldName = "location";
    }

    @Override  // org.apache.tika.metadata.filter.MetadataFilter
    public void filter(Metadata metadata0) {
        String s = metadata0.get(TikaCoreProperties.LATITUDE);
        if(!StringUtils.isEmpty(s)) {
            String s1 = metadata0.get(TikaCoreProperties.LONGITUDE);
            if(!StringUtils.isEmpty(s1)) {
                metadata0.set(this.geoPointFieldName, s + "," + s1);
            }
        }
    }

    public String getGeoPointFieldName() {
        return this.geoPointFieldName;
    }

    @Field
    public void setGeoPointFieldName(String s) {
        this.geoPointFieldName = s;
    }
}

