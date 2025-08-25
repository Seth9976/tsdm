package org.apache.tika.extractor;

import org.apache.tika.config.Field;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

public class ParsingEmbeddedDocumentExtractorFactory implements EmbeddedDocumentExtractorFactory {
    private boolean writeFileNameToContent;

    public ParsingEmbeddedDocumentExtractorFactory() {
        this.writeFileNameToContent = true;
    }

    @Override  // org.apache.tika.extractor.EmbeddedDocumentExtractorFactory
    public EmbeddedDocumentExtractor newInstance(Metadata metadata0, ParseContext parseContext0) {
        EmbeddedDocumentExtractor embeddedDocumentExtractor0 = new ParsingEmbeddedDocumentExtractor(parseContext0);
        ((ParsingEmbeddedDocumentExtractor)embeddedDocumentExtractor0).setWriteFileNameToContent(this.writeFileNameToContent);
        return embeddedDocumentExtractor0;
    }

    @Field
    public void setWriteFileNameToContent(boolean z) {
        this.writeFileNameToContent = z;
    }
}

