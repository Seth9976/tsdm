package org.apache.tika.detect;

import java.util.Collection;
import org.apache.tika.config.ServiceLoader;

public class DefaultEncodingDetector extends CompositeEncodingDetector {
    public DefaultEncodingDetector() {
        this(new ServiceLoader(DefaultEncodingDetector.class.getClassLoader()));
    }

    public DefaultEncodingDetector(ServiceLoader serviceLoader0) {
        super(serviceLoader0.loadServiceProviders(EncodingDetector.class));
    }

    public DefaultEncodingDetector(ServiceLoader serviceLoader0, Collection collection0) {
        super(serviceLoader0.loadServiceProviders(EncodingDetector.class), collection0);
    }
}

