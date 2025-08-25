package org.apache.tika.sax;

import java.io.OutputStream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ToHTMLContentHandler extends ToXMLContentHandler {
    private static final Set EMPTY_ELEMENTS;

    static {
        ToHTMLContentHandler.EMPTY_ELEMENTS = new HashSet(Arrays.asList(new String[]{"area", "base", "basefont", "br", "col", "frame", "hr", "img", "input", "isindex", "link", "meta", "param"}));
    }

    public ToHTMLContentHandler() {
    }

    public ToHTMLContentHandler(OutputStream outputStream0, String s) {
        super(outputStream0, s);
    }

    @Override  // org.apache.tika.sax.ToXMLContentHandler
    public void endElement(String s, String s1, String s2) {
        if(this.inStartElement) {
            this.write('>');
            this.inStartElement = false;
            if(ToHTMLContentHandler.EMPTY_ELEMENTS.contains(s1)) {
                this.namespaces.clear();
                return;
            }
        }
        super.endElement(s, s1, s2);
    }

    @Override  // org.apache.tika.sax.ToXMLContentHandler
    public void startDocument() {
    }
}

