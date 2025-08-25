package org.apache.tika.sax;

import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.ErrorHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

public class ContentHandlerDecorator extends DefaultHandler {
    static final boolean $assertionsDisabled;
    private ContentHandler handler;

    public ContentHandlerDecorator() {
        this(new DefaultHandler());
    }

    public ContentHandlerDecorator(ContentHandler contentHandler0) {
        this.handler = contentHandler0;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) {
        try {
            this.handler.characters(arr_c, v, v1);
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endDocument() {
        try {
            this.handler.endDocument();
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endElement(String s, String s1, String s2) {
        try {
            this.handler.endElement(s, s1, s2);
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endPrefixMapping(String s) {
        try {
            this.handler.endPrefixMapping(s);
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void error(SAXParseException sAXParseException0) {
        ContentHandler contentHandler0 = this.handler;
        if(contentHandler0 instanceof ErrorHandler) {
            ((ErrorHandler)contentHandler0).error(sAXParseException0);
            return;
        }
        super.error(sAXParseException0);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void fatalError(SAXParseException sAXParseException0) {
        ContentHandler contentHandler0 = this.handler;
        if(contentHandler0 instanceof ErrorHandler) {
            ((ErrorHandler)contentHandler0).fatalError(sAXParseException0);
            return;
        }
        super.fatalError(sAXParseException0);
    }

    public void handleException(SAXException sAXException0) {
        ContentHandler contentHandler0 = this.handler;
        if(!(contentHandler0 instanceof ContentHandlerDecorator)) {
            throw sAXException0;
        }
        ((ContentHandlerDecorator)contentHandler0).handleException(sAXException0);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        try {
            this.handler.ignorableWhitespace(arr_c, v, v1);
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void processingInstruction(String s, String s1) {
        try {
            this.handler.processingInstruction(s, s1);
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    public void setContentHandler(ContentHandler contentHandler0) {
        this.handler = contentHandler0;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void setDocumentLocator(Locator locator0) {
        this.handler.setDocumentLocator(locator0);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void skippedEntity(String s) {
        try {
            this.handler.skippedEntity(s);
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startDocument() {
        try {
            this.handler.startDocument();
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        try {
            this.handler.startElement(s, s1, s2, attributes0);
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startPrefixMapping(String s, String s1) {
        try {
            this.handler.startPrefixMapping(s, s1);
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override
    public String toString() [...] // 潜在的解密器

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void warning(SAXParseException sAXParseException0) {
        ContentHandler contentHandler0 = this.handler;
        if(contentHandler0 instanceof ErrorHandler) {
            ((ErrorHandler)contentHandler0).warning(sAXParseException0);
            return;
        }
        super.warning(sAXParseException0);
    }
}

