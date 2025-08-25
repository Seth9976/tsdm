package org.apache.tika.sax;

import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;

public class TextAndAttributeContentHandler extends TextContentHandler {
    public TextAndAttributeContentHandler(ContentHandler contentHandler0) {
        this(contentHandler0, false);
    }

    public TextAndAttributeContentHandler(ContentHandler contentHandler0, boolean z) {
        super(contentHandler0, z);
    }

    @Override  // org.apache.tika.sax.TextContentHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        super.startElement(s, s1, s2, attributes0);
        int v = attributes0.getLength();
        if(v > 0) {
            char[] arr_c = (s1.trim() + " ").toCharArray();
            this.characters(arr_c, 0, arr_c.length);
            for(int v1 = 0; v1 < v; ++v1) {
                char[] arr_c1 = (attributes0.getLocalName(v1).trim() + " ").toCharArray();
                char[] arr_c2 = (attributes0.getValue(v1).trim() + " ").toCharArray();
                this.characters(arr_c1, 0, arr_c1.length);
                this.characters(arr_c2, 0, arr_c2.length);
            }
        }
    }
}

