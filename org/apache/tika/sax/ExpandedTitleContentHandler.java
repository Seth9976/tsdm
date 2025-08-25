package org.apache.tika.sax;

import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;

public class ExpandedTitleContentHandler extends ContentHandlerDecorator {
    private static final String TITLE_TAG = "TITLE";
    private boolean isTitleTagOpen;

    public ExpandedTitleContentHandler() {
    }

    public ExpandedTitleContentHandler(ContentHandler contentHandler0) {
        super(contentHandler0);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void characters(char[] arr_c, int v, int v1) {
        if(this.isTitleTagOpen && v1 == 0) {
            try {
                super.characters(new char[0], 0, 1);
            }
            catch(ArrayIndexOutOfBoundsException unused_ex) {
            }
            return;
        }
        super.characters(arr_c, v, v1);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endElement(String s, String s1, String s2) {
        super.endElement(s, s1, s2);
        if("TITLE".equalsIgnoreCase(s1) && "http://www.w3.org/1999/xhtml".equals(s)) {
            this.isTitleTagOpen = false;
        }
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startDocument() {
        super.startDocument();
        this.isTitleTagOpen = false;
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        super.startElement(s, s1, s2, attributes0);
        if("TITLE".equalsIgnoreCase(s1) && "http://www.w3.org/1999/xhtml".equals(s)) {
            this.isTitleTagOpen = true;
        }
    }
}

