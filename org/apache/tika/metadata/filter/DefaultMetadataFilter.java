package org.apache.tika.metadata.filter;

import java.util.List;
import org.apache.tika.config.ServiceLoader;
import org.apache.tika.utils.ServiceLoaderUtils;

public class DefaultMetadataFilter extends CompositeMetadataFilter {
    public DefaultMetadataFilter() {
        this(new ServiceLoader());
    }

    public DefaultMetadataFilter(List list0) {
        super(list0);
    }

    public DefaultMetadataFilter(ServiceLoader serviceLoader0) {
        super(DefaultMetadataFilter.getDefaultFilters(serviceLoader0));
    }

    private static List getDefaultFilters(ServiceLoader serviceLoader0) {
        List list0 = serviceLoader0.loadStaticServiceProviders(MetadataFilter.class);
        ServiceLoaderUtils.sortLoadedClasses(list0);
        return list0;
    }
}

