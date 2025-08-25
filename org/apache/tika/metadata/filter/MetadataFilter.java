package org.apache.tika.metadata.filter;

import java.io.Serializable;
import org.apache.tika.config.ConfigBase;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.metadata.Metadata;
import org.w3c.dom.Element;

public abstract class MetadataFilter extends ConfigBase implements Serializable {
    public abstract void filter(Metadata arg1);

    public static MetadataFilter load(Element element0, boolean z) {
        try {
            return (MetadataFilter)ConfigBase.buildComposite("metadataFilters", CompositeMetadataFilter.class, "metadataFilter", MetadataFilter.class, element0);
        }
        catch(TikaConfigException tikaConfigException0) {
            if(!z || !tikaConfigException0.getMessage().contains("could not find metadataFilters")) {
                throw tikaConfigException0;
            }
            return new NoOpFilter();
        }
    }
}

