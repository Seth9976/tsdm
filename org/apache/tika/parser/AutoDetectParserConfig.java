package org.apache.tika.parser;

import java.io.Serializable;
import org.apache.tika.config.ConfigBase;
import org.apache.tika.extractor.EmbeddedDocumentExtractorFactory;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.writefilter.MetadataWriteFilterFactory;
import org.apache.tika.sax.ContentHandlerDecoratorFactory;
import org.w3c.dom.Element;
import org.xml.sax.ContentHandler;

public class AutoDetectParserConfig extends ConfigBase implements Serializable {
    public static AutoDetectParserConfig DEFAULT;
    private static ContentHandlerDecoratorFactory NOOP_CONTENT_HANDLER_DECORATOR_FACTORY;
    private ContentHandlerDecoratorFactory contentHandlerDecoratorFactory;
    private DigesterFactory digesterFactory;
    private EmbeddedDocumentExtractorFactory embeddedDocumentExtractorFactory;
    private Long maximumCompressionRatio;
    private Integer maximumDepth;
    private Integer maximumPackageEntryDepth;
    private MetadataWriteFilterFactory metadataWriteFilterFactory;
    private Long outputThreshold;
    private Long spoolToDisk;
    private boolean throwOnZeroBytes;

    static {
        AutoDetectParserConfig.NOOP_CONTENT_HANDLER_DECORATOR_FACTORY = new ContentHandlerDecoratorFactory() {
            @Override  // org.apache.tika.sax.ContentHandlerDecoratorFactory
            public ContentHandler decorate(ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
                return contentHandler0;
            }
        };
        AutoDetectParserConfig.DEFAULT = new AutoDetectParserConfig();
    }

    public AutoDetectParserConfig() {
        this.spoolToDisk = null;
        this.outputThreshold = null;
        this.maximumCompressionRatio = null;
        this.maximumDepth = null;
        this.maximumPackageEntryDepth = null;
        this.metadataWriteFilterFactory = null;
        this.embeddedDocumentExtractorFactory = null;
        this.contentHandlerDecoratorFactory = AutoDetectParserConfig.NOOP_CONTENT_HANDLER_DECORATOR_FACTORY;
        this.digesterFactory = null;
        this.throwOnZeroBytes = true;
    }

    public AutoDetectParserConfig(Long long0, Long long1, Long long2, Integer integer0, Integer integer1) {
        this.metadataWriteFilterFactory = null;
        this.embeddedDocumentExtractorFactory = null;
        this.contentHandlerDecoratorFactory = AutoDetectParserConfig.NOOP_CONTENT_HANDLER_DECORATOR_FACTORY;
        this.digesterFactory = null;
        this.throwOnZeroBytes = true;
        this.spoolToDisk = long0;
        this.outputThreshold = long1;
        this.maximumCompressionRatio = long2;
        this.maximumDepth = integer0;
        this.maximumPackageEntryDepth = integer1;
    }

    public ContentHandlerDecoratorFactory getContentHandlerDecoratorFactory() {
        return this.contentHandlerDecoratorFactory;
    }

    public DigesterFactory getDigesterFactory() {
        return this.digesterFactory;
    }

    public EmbeddedDocumentExtractorFactory getEmbeddedDocumentExtractorFactory() {
        return this.embeddedDocumentExtractorFactory;
    }

    public Long getMaximumCompressionRatio() {
        return this.maximumCompressionRatio;
    }

    public Integer getMaximumDepth() {
        return this.maximumDepth;
    }

    public Integer getMaximumPackageEntryDepth() {
        return this.maximumPackageEntryDepth;
    }

    public MetadataWriteFilterFactory getMetadataWriteFilterFactory() {
        return this.metadataWriteFilterFactory;
    }

    public Long getOutputThreshold() {
        return this.outputThreshold;
    }

    public Long getSpoolToDisk() {
        return this.spoolToDisk;
    }

    public boolean getThrowOnZeroBytes() {
        return this.throwOnZeroBytes;
    }

    public static AutoDetectParserConfig load(Element element0) {
        return (AutoDetectParserConfig)ConfigBase.buildSingle("autoDetectParserConfig", AutoDetectParserConfig.class, element0, AutoDetectParserConfig.DEFAULT);
    }

    public void setContentHandlerDecoratorFactory(ContentHandlerDecoratorFactory contentHandlerDecoratorFactory0) {
        this.contentHandlerDecoratorFactory = contentHandlerDecoratorFactory0;
    }

    public void setDigesterFactory(DigesterFactory digestingParser$DigesterFactory0) {
        this.digesterFactory = digestingParser$DigesterFactory0;
    }

    public void setEmbeddedDocumentExtractorFactory(EmbeddedDocumentExtractorFactory embeddedDocumentExtractorFactory0) {
        this.embeddedDocumentExtractorFactory = embeddedDocumentExtractorFactory0;
    }

    public void setMaximumCompressionRatio(long v) {
        this.maximumCompressionRatio = v;
    }

    public void setMaximumDepth(int v) {
        this.maximumDepth = v;
    }

    public void setMaximumPackageEntryDepth(int v) {
        this.maximumPackageEntryDepth = v;
    }

    public void setMetadataWriteFilterFactory(MetadataWriteFilterFactory metadataWriteFilterFactory0) {
        this.metadataWriteFilterFactory = metadataWriteFilterFactory0;
    }

    public void setOutputThreshold(long v) {
        this.outputThreshold = v;
    }

    public void setSpoolToDisk(long v) {
        this.spoolToDisk = v;
    }

    public void setThrowOnZeroBytes(boolean z) {
        this.throwOnZeroBytes = z;
    }

    @Override
    public String toString() {
        return "AutoDetectParserConfig{spoolToDisk=" + this.spoolToDisk + ", outputThreshold=" + this.outputThreshold + ", maximumCompressionRatio=" + this.maximumCompressionRatio + ", maximumDepth=" + this.maximumDepth + ", maximumPackageEntryDepth=" + this.maximumPackageEntryDepth + ", metadataWriteFilterFactory=" + this.metadataWriteFilterFactory + ", embeddedDocumentExtractorFactory=" + this.embeddedDocumentExtractorFactory + ", contentHandlerDecoratorFactory=" + this.contentHandlerDecoratorFactory + ", digesterFactory=" + this.digesterFactory + ", throwOnZeroBytes=" + this.throwOnZeroBytes + "}";
    }
}

