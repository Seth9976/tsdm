package org.apache.tika.sax;

import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

public class TaggedContentHandler extends ContentHandlerDecorator {
    public TaggedContentHandler(ContentHandler contentHandler0) {
        super(contentHandler0);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void handleException(SAXException sAXException0) {
        throw new TaggedSAXException(sAXException0, this);
    }

    public boolean isCauseOf(SAXException sAXException0) {
        return sAXException0 instanceof TaggedSAXException && this == ((TaggedSAXException)sAXException0).getTag();
    }

    public void throwIfCauseOf(Exception exception0) {
        if(exception0 instanceof TaggedSAXException && this == ((TaggedSAXException)exception0).getTag()) {
            throw ((TaggedSAXException)exception0).getCause();
        }
    }
}

