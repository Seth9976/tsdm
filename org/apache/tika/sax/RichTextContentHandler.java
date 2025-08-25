package org.apache.tika.sax;

import d2.b;
import java.io.Writer;
import org.xml.sax.Attributes;

public class RichTextContentHandler extends WriteOutContentHandler {
    public RichTextContentHandler(Writer writer0) {
        super(writer0);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        super.startElement(s, s1, s2, attributes0);
        if("img".equals(s1) && attributes0.getValue("alt") != null) {
            String s3 = b.e("[image: ", attributes0.getValue("alt"), "]");
            this.characters(s3.toCharArray(), 0, s3.length());
        }
        if("a".equals(s1) && attributes0.getValue("name") != null) {
            String s4 = b.e("[bookmark: ", attributes0.getValue("name"), "]");
            this.characters(s4.toCharArray(), 0, s4.length());
        }
    }
}

