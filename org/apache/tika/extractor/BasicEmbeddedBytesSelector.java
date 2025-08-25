package org.apache.tika.extractor;

import java.util.Set;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaType;
import org.apache.tika.utils.StringUtils;

public class BasicEmbeddedBytesSelector implements EmbeddedBytesSelector {
    private final Set excludeEmbeddedResourceTypes;
    private final Set excludeMimes;
    private final Set includeEmbeddedResourceTypes;
    private final Set includeMimes;

    public BasicEmbeddedBytesSelector(Set set0, Set set1, Set set2, Set set3) {
        this.includeMimes = set0;
        this.excludeMimes = set1;
        this.includeEmbeddedResourceTypes = set2;
        this.excludeEmbeddedResourceTypes = set3;
    }

    @Override  // org.apache.tika.extractor.EmbeddedBytesSelector
    public boolean select(Metadata metadata0) {
        String s = metadata0.get("Content-Type");
        if(s == null) {
            s = "";
        }
        else if(this.includeMimes.size() > 0 || this.excludeMimes.size() > 0) {
            MediaType mediaType0 = MediaType.parse(s);
            if(mediaType0 != null) {
                s = mediaType0.getType() + "/" + mediaType0.getSubtype();
            }
        }
        if(this.excludeMimes.contains(s)) {
            return false;
        }
        if(this.includeMimes.size() > 0 && !this.includeMimes.contains(s)) {
            return false;
        }
        String s1 = metadata0.get(TikaCoreProperties.EMBEDDED_RESOURCE_TYPE);
        if(StringUtils.isBlank(s1)) {
            s1 = "ATTACHMENT";
        }
        return this.excludeEmbeddedResourceTypes.contains(s1) ? false : this.includeEmbeddedResourceTypes.size() > 0 && this.includeEmbeddedResourceTypes.contains(s1);
    }
}

