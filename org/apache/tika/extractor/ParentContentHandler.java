package org.apache.tika.extractor;

import org.xml.sax.ContentHandler;

public class ParentContentHandler {
    private final ContentHandler contentHandler;

    public ParentContentHandler(ContentHandler contentHandler0) {
        this.contentHandler = contentHandler0;
    }

    public ContentHandler getContentHandler() {
        return this.contentHandler;
    }
}

