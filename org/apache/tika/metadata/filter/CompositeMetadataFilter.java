package org.apache.tika.metadata.filter;

import java.util.ArrayList;
import java.util.List;
import org.apache.tika.metadata.Metadata;

public class CompositeMetadataFilter extends MetadataFilter {
    private List filters;

    public CompositeMetadataFilter() {
        this.filters = new ArrayList();
    }

    public CompositeMetadataFilter(List list0) {
        this.filters = list0;
    }

    @Override  // org.apache.tika.metadata.filter.MetadataFilter
    public void filter(Metadata metadata0) {
        for(Object object0: this.filters) {
            ((MetadataFilter)object0).filter(metadata0);
        }
    }

    public List getFilters() {
        return this.filters;
    }

    public void setFilters(List list0) {
        this.filters.clear();
        this.filters.addAll(list0);
    }

    @Override
    public String toString() {
        return "CompositeMetadataFilter{filters=" + this.filters + "}";
    }
}

