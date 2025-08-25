package org.apache.tika.extractor;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.tika.config.Field;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

public class RUnpackExtractorFactory implements EmbeddedDocumentByteStoreExtractorFactory {
    public static long DEFAULT_MAX_EMBEDDED_BYTES_FOR_EXTRACTION = 0x280000000L;
    private Set embeddedBytesExcludeEmbeddedResourceTypes;
    private Set embeddedBytesExcludeMimeTypes;
    private Set embeddedBytesIncludeEmbeddedResourceTypes;
    private Set embeddedBytesIncludeMimeTypes;
    private long maxEmbeddedBytesForExtraction;
    private boolean writeFileNameToContent;

    public RUnpackExtractorFactory() {
        this.writeFileNameToContent = true;
        this.embeddedBytesIncludeMimeTypes = Collections.EMPTY_SET;
        this.embeddedBytesExcludeMimeTypes = Collections.EMPTY_SET;
        this.embeddedBytesIncludeEmbeddedResourceTypes = Collections.EMPTY_SET;
        this.embeddedBytesExcludeEmbeddedResourceTypes = Collections.EMPTY_SET;
        this.maxEmbeddedBytesForExtraction = RUnpackExtractorFactory.DEFAULT_MAX_EMBEDDED_BYTES_FOR_EXTRACTION;
    }

    private EmbeddedBytesSelector createEmbeddedBytesSelector() {
        return this.embeddedBytesIncludeMimeTypes.size() == 0 && this.embeddedBytesExcludeMimeTypes.size() == 0 && this.embeddedBytesIncludeEmbeddedResourceTypes.size() == 0 && this.embeddedBytesExcludeEmbeddedResourceTypes.size() == 0 ? EmbeddedBytesSelector.ACCEPT_ALL : new BasicEmbeddedBytesSelector(this.embeddedBytesIncludeMimeTypes, this.embeddedBytesExcludeMimeTypes, this.embeddedBytesIncludeEmbeddedResourceTypes, this.embeddedBytesExcludeEmbeddedResourceTypes);
    }

    @Override  // org.apache.tika.extractor.EmbeddedDocumentExtractorFactory
    public EmbeddedDocumentExtractor newInstance(Metadata metadata0, ParseContext parseContext0) {
        EmbeddedDocumentExtractor embeddedDocumentExtractor0 = new RUnpackExtractor(parseContext0, this.maxEmbeddedBytesForExtraction);
        ((ParsingEmbeddedDocumentExtractor)embeddedDocumentExtractor0).setWriteFileNameToContent(this.writeFileNameToContent);
        ((RUnpackExtractor)embeddedDocumentExtractor0).setEmbeddedBytesSelector(this.createEmbeddedBytesSelector());
        return embeddedDocumentExtractor0;
    }

    @Field
    public void setEmbeddedBytesExcludeEmbeddedResourceTypes(List list0) {
        HashSet hashSet0 = new HashSet();
        this.embeddedBytesExcludeEmbeddedResourceTypes = hashSet0;
        hashSet0.addAll(list0);
    }

    @Field
    public void setEmbeddedBytesExcludeMimeTypes(List list0) {
        HashSet hashSet0 = new HashSet();
        this.embeddedBytesExcludeMimeTypes = hashSet0;
        hashSet0.addAll(list0);
    }

    @Field
    public void setEmbeddedBytesIncludeEmbeddedResourceTypes(List list0) {
        HashSet hashSet0 = new HashSet();
        this.embeddedBytesIncludeEmbeddedResourceTypes = hashSet0;
        hashSet0.addAll(list0);
    }

    @Field
    public void setEmbeddedBytesIncludeMimeTypes(List list0) {
        HashSet hashSet0 = new HashSet();
        this.embeddedBytesIncludeMimeTypes = hashSet0;
        hashSet0.addAll(list0);
    }

    @Field
    public void setMaxEmbeddedBytesForExtraction(long v) {
        if(v < 0L) {
            throw new TikaConfigException("maxEmbeddedBytesForExtraction must be >= 0");
        }
        this.maxEmbeddedBytesForExtraction = v;
    }

    @Field
    public void setWriteFileNameToContent(boolean z) {
        this.writeFileNameToContent = z;
    }
}

