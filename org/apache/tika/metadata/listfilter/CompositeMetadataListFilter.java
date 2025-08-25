package org.apache.tika.metadata.listfilter;

import java.util.ArrayList;
import java.util.List;

public class CompositeMetadataListFilter extends MetadataListFilter {
    private List filters;

    public CompositeMetadataListFilter() {
        this.filters = new ArrayList();
    }

    public CompositeMetadataListFilter(List list0) {
        this.filters = list0;
    }

    @Override  // org.apache.tika.metadata.listfilter.MetadataListFilter
    public List filter(List list0) {
        for(Object object0: this.filters) {
            list0 = ((MetadataListFilter)object0).filter(list0);
        }
        return list0;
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
        return "CompositeMetadataListFilter{filters=" + this.filters + "}";
    }
}

