package org.apache.tika.sax;

import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.helpers.DefaultHandler;

public class TextContentHandler extends DefaultHandler {
    private static final char[] SPACE;
    private final boolean addSpaceBetweenElements;
    private final ContentHandler delegate;

    static {
        TextContentHandler.SPACE = new char[]{' '};
    }

    public TextContentHandler(ContentHandler contentHandler0) {
        this(contentHandler0, false);
    }

    public TextContentHandler(ContentHandler contentHandler0, boolean z) {
        this.delegate = contentHandler0;
        this.addSpaceBetweenElements = z;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) {
        this.delegate.characters(arr_c, v, v1);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endDocument() {
        this.delegate.endDocument();
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        this.delegate.ignorableWhitespace(arr_c, v, v1);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void setDocumentLocator(Locator locator0) {
        this.delegate.setDocumentLocator(locator0);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startDocument() {
        this.delegate.startDocument();
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        if(this.addSpaceBetweenElements) {
            this.delegate.characters(TextContentHandler.SPACE, 0, TextContentHandler.SPACE.length);
        }
    }

    @Override
    public String toString() {
        return this.delegate.toString();
    }
}

