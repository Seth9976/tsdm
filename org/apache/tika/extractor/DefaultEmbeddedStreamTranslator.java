package org.apache.tika.extractor;

import java.io.InputStream;
import java.util.List;
import org.apache.tika.config.ServiceLoader;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.utils.ServiceLoaderUtils;

public class DefaultEmbeddedStreamTranslator implements EmbeddedStreamTranslator {
    final List translators;

    public DefaultEmbeddedStreamTranslator() {
        this(DefaultEmbeddedStreamTranslator.getDefaultFilters(new ServiceLoader()));
    }

    private DefaultEmbeddedStreamTranslator(List list0) {
        this.translators = list0;
    }

    private static List getDefaultFilters(ServiceLoader serviceLoader0) {
        List list0 = serviceLoader0.loadServiceProviders(EmbeddedStreamTranslator.class);
        ServiceLoaderUtils.sortLoadedClasses(list0);
        return list0;
    }

    @Override  // org.apache.tika.extractor.EmbeddedStreamTranslator
    public boolean shouldTranslate(InputStream inputStream0, Metadata metadata0) {
        for(Object object0: this.translators) {
            if(((EmbeddedStreamTranslator)object0).shouldTranslate(inputStream0, metadata0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override  // org.apache.tika.extractor.EmbeddedStreamTranslator
    public InputStream translate(InputStream inputStream0, Metadata metadata0) {
        for(Object object0: this.translators) {
            InputStream inputStream1 = ((EmbeddedStreamTranslator)object0).translate(inputStream0, metadata0);
            if(inputStream1 != null) {
                return inputStream1;
            }
            if(false) {
                break;
            }
        }
        return inputStream0;
    }
}

