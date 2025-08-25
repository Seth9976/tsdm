package org.apache.tika.sax;

import org.xml.sax.ContentHandler;

public class EmbeddedContentHandler extends ContentHandlerDecorator {
    public EmbeddedContentHandler(ContentHandler contentHandler0) {
        super(contentHandler0);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endDocument() {
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startDocument() {
    }
}

