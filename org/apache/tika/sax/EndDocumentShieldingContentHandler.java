package org.apache.tika.sax;

import org.xml.sax.ContentHandler;

public class EndDocumentShieldingContentHandler extends ContentHandlerDecorator {
    private boolean endDocumentCalled;

    public EndDocumentShieldingContentHandler(ContentHandler contentHandler0) {
        super(contentHandler0);
        this.endDocumentCalled = false;
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endDocument() {
        this.endDocumentCalled = true;
    }

    public boolean isEndDocumentWasCalled() {
        return this.endDocumentCalled;
    }

    public void reallyEndDocument() {
        super.endDocument();
    }
}

