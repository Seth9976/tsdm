package org.apache.tika.metadata.listfilter;

import java.io.Serializable;
import java.util.List;
import org.apache.tika.config.ConfigBase;
import org.apache.tika.exception.TikaConfigException;
import org.w3c.dom.Element;

public abstract class MetadataListFilter extends ConfigBase implements Serializable {
    public abstract List filter(List arg1);

    public static MetadataListFilter load(Element element0, boolean z) {
        try {
            return (MetadataListFilter)ConfigBase.buildComposite("metadataListFilters", CompositeMetadataListFilter.class, "metadataListFilter", MetadataListFilter.class, element0);
        }
        catch(TikaConfigException tikaConfigException0) {
            if(!z || !tikaConfigException0.getMessage().contains("could not find metadataListFilters")) {
                throw tikaConfigException0;
            }
            return new NoOpListFilter();
        }
    }
}

