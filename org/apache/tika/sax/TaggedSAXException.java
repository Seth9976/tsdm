package org.apache.tika.sax;

import org.xml.sax.SAXException;

public class TaggedSAXException extends SAXException {
    private final Object tag;

    public TaggedSAXException(SAXException sAXException0, Object object0) {
        super(sAXException0.getMessage(), sAXException0);
        this.tag = object0;
    }

    @Override
    public Throwable getCause() {
        return this.getCause();
    }

    public SAXException getCause() {
        return (SAXException)super.getCause();
    }

    public Object getTag() {
        return this.tag;
    }
}

