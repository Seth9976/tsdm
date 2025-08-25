package org.apache.tika.metadata.writefilter;

import j..util.DesugarCollections;
import j..util.concurrent.ConcurrentHashMap.KeySetView;
import j..util.concurrent.ConcurrentHashMap;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class StandardWriteFilterFactory implements MetadataWriteFilterFactory {
    public static int DEFAULT_MAX_FIELD_SIZE = 0x19000;
    public static int DEFAULT_MAX_KEY_SIZE = 0x400;
    public static int DEFAULT_MAX_VALUES_PER_FIELD = 10;
    public static int DEFAULT_TOTAL_ESTIMATED_BYTES = 0xA00000;
    private Set excludeFields;
    private boolean includeEmpty;
    private Set includeFields;
    private int maxFieldSize;
    private int maxKeySize;
    private int maxTotalEstimatedBytes;
    private int maxValuesPerField;

    public StandardWriteFilterFactory() {
        this.includeFields = Collections.EMPTY_SET;
        this.excludeFields = Collections.EMPTY_SET;
        this.maxKeySize = StandardWriteFilterFactory.DEFAULT_MAX_KEY_SIZE;
        this.maxFieldSize = StandardWriteFilterFactory.DEFAULT_MAX_FIELD_SIZE;
        this.maxTotalEstimatedBytes = StandardWriteFilterFactory.DEFAULT_TOTAL_ESTIMATED_BYTES;
        this.maxValuesPerField = StandardWriteFilterFactory.DEFAULT_MAX_VALUES_PER_FIELD;
        this.includeEmpty = false;
    }

    public Set getIncludeFields() {
        return this.includeFields;
    }

    public int getMaxFieldSize() {
        return this.maxFieldSize;
    }

    public int getMaxKeySize() {
        return this.maxKeySize;
    }

    public int getMaxTotalEstimatedBytes() {
        return this.maxTotalEstimatedBytes;
    }

    public int getMaxValuesPerField() {
        return this.maxValuesPerField;
    }

    public boolean isIncludeEmpty() {
        return this.includeEmpty;
    }

    @Override  // org.apache.tika.metadata.writefilter.MetadataWriteFilterFactory
    public MetadataWriteFilter newInstance() {
        if(this.maxFieldSize < 0) {
            throw new IllegalArgumentException("maxFieldSize must be > 0");
        }
        if(this.maxValuesPerField < 1) {
            throw new IllegalArgumentException("maxValuesPerField must be > 0");
        }
        if(this.maxTotalEstimatedBytes < 0) {
            throw new IllegalArgumentException("max estimated size must be > 0");
        }
        return new StandardWriteFilter(this.maxKeySize, this.maxFieldSize, this.maxTotalEstimatedBytes, this.maxValuesPerField, this.includeFields, this.excludeFields, this.includeEmpty);
    }

    public void setExcludeFields(List list0) {
        KeySetView concurrentHashMap$KeySetView0 = ConcurrentHashMap.newKeySet(list0.size());
        concurrentHashMap$KeySetView0.addAll(list0);
        this.excludeFields = DesugarCollections.unmodifiableSet(concurrentHashMap$KeySetView0);
    }

    public void setIncludeEmpty(boolean z) {
        this.includeEmpty = z;
    }

    public void setIncludeFields(List list0) {
        KeySetView concurrentHashMap$KeySetView0 = ConcurrentHashMap.newKeySet(list0.size());
        concurrentHashMap$KeySetView0.addAll(list0);
        this.includeFields = DesugarCollections.unmodifiableSet(concurrentHashMap$KeySetView0);
    }

    public void setMaxFieldSize(int v) {
        this.maxFieldSize = v;
    }

    public void setMaxKeySize(int v) {
        this.maxKeySize = v;
    }

    public void setMaxTotalEstimatedBytes(int v) {
        this.maxTotalEstimatedBytes = v;
    }

    public void setMaxValuesPerField(int v) {
        this.maxValuesPerField = v;
    }

    @Override
    public String toString() {
        return "StandardWriteFilterFactory{includeFields=" + this.includeFields + ", maxKeySize=" + this.maxKeySize + ", maxFieldSize=" + this.maxFieldSize + ", maxTotalEstimatedBytes=" + this.maxTotalEstimatedBytes + ", maxValuesPerField=" + this.maxValuesPerField + ", includeEmpty=" + this.includeEmpty + "}";
    }
}

