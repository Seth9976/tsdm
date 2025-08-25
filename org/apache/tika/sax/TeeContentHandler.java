package org.apache.tika.sax;

import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.helpers.DefaultHandler;

public class TeeContentHandler extends DefaultHandler {
    private final ContentHandler[] handlers;

    public TeeContentHandler(ContentHandler[] arr_contentHandler) {
        this.handlers = arr_contentHandler;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v2 = 0; v2 < arr_contentHandler.length; ++v2) {
            arr_contentHandler[v2].characters(arr_c, v, v1);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endDocument() {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v = 0; v < arr_contentHandler.length; ++v) {
            arr_contentHandler[v].endDocument();
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endElement(String s, String s1, String s2) {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v = 0; v < arr_contentHandler.length; ++v) {
            arr_contentHandler[v].endElement(s, s1, s2);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endPrefixMapping(String s) {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v = 0; v < arr_contentHandler.length; ++v) {
            arr_contentHandler[v].endPrefixMapping(s);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v2 = 0; v2 < arr_contentHandler.length; ++v2) {
            arr_contentHandler[v2].ignorableWhitespace(arr_c, v, v1);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void processingInstruction(String s, String s1) {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v = 0; v < arr_contentHandler.length; ++v) {
            arr_contentHandler[v].processingInstruction(s, s1);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void setDocumentLocator(Locator locator0) {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v = 0; v < arr_contentHandler.length; ++v) {
            arr_contentHandler[v].setDocumentLocator(locator0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void skippedEntity(String s) {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v = 0; v < arr_contentHandler.length; ++v) {
            arr_contentHandler[v].skippedEntity(s);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startDocument() {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v = 0; v < arr_contentHandler.length; ++v) {
            arr_contentHandler[v].startDocument();
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v = 0; v < arr_contentHandler.length; ++v) {
            arr_contentHandler[v].startElement(s, s1, s2, attributes0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startPrefixMapping(String s, String s1) {
        ContentHandler[] arr_contentHandler = this.handlers;
        for(int v = 0; v < arr_contentHandler.length; ++v) {
            arr_contentHandler[v].startPrefixMapping(s, s1);
        }
    }
}

