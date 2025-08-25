package org.apache.tika.sax;

import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.helpers.AttributesImpl;

public class SafeContentHandler extends ContentHandlerDecorator {
    public interface Output {
        void write(char[] arg1, int arg2, int arg3);
    }

    static class StringOutput implements Output {
        private final StringBuilder builder;

        private StringOutput() {
            this.builder = new StringBuilder();
        }

        public StringOutput(int v) {
        }

        @Override
        public String toString() [...] // 潜在的解密器

        @Override  // org.apache.tika.sax.SafeContentHandler$Output
        public void write(char[] arr_c, int v, int v1) {
            this.builder.append(arr_c, v, v1);
        }
    }

    private static final char[] REPLACEMENT;
    private final Output charactersOutput;
    private final Output ignorableWhitespaceOutput;

    static {
        SafeContentHandler.REPLACEMENT = new char[]{'\uFFFD'};
    }

    public SafeContentHandler(ContentHandler contentHandler0) {
        super(contentHandler0);
        this.charactersOutput = new a(this, 0);
        this.ignorableWhitespaceOutput = new a(this, 1);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void characters(char[] arr_c, int v, int v1) {
        this.filter(arr_c, v, v1, this.charactersOutput);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endDocument() {
        super.endDocument();
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endElement(String s, String s1, String s2) {
        super.endElement(s, s1, s2);
    }

    private void filter(char[] arr_c, int v, int v1, Output safeContentHandler$Output0) {
        int v2 = v1 + v;
        int v3 = v;
        while(v < v2) {
            int v4 = Character.codePointAt(arr_c, v, v2);
            int v5 = Character.charCount(v4) + v;
            if(this.isInvalid(v4)) {
                if(v > v3) {
                    safeContentHandler$Output0.write(arr_c, v3, v - v3);
                }
                this.writeReplacement(safeContentHandler$Output0);
                v3 = v5;
            }
            v = v5;
        }
        safeContentHandler$Output0.write(arr_c, v3, v2 - v3);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        this.filter(arr_c, v, v1, this.ignorableWhitespaceOutput);
    }

    private boolean isInvalid(String s) {
        char[] arr_c = s.toCharArray();
        for(int v = 0; v < arr_c.length; v += Character.charCount(v1)) {
            int v1 = Character.codePointAt(arr_c, v);
            if(this.isInvalid(v1)) {
                return true;
            }
        }
        return false;
    }

    public boolean isInvalid(int v) {
        if(v < 0x20) {
            return v != 9 && v != 10 && v != 13;
        }
        if(v < 0xE000) {
            return v > 0xD7FF;
        }
        return v >= 0x10000 ? v > 0x10FFFF : v > 0xFFFD;
    }

    private void lambda$new$0(char[] arr_c, int v, int v1) {
        super.characters(arr_c, v, v1);
    }

    private void lambda$new$1(char[] arr_c, int v, int v1) {
        super.ignorableWhitespace(arr_c, v, v1);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        for(int v = 0; v < attributes0.getLength(); ++v) {
            if(this.isInvalid(attributes0.getValue(v))) {
                AttributesImpl attributesImpl0 = new AttributesImpl();
                for(int v1 = 0; v1 < attributes0.getLength(); ++v1) {
                    String s3 = attributes0.getValue(v1);
                    if(v1 >= v && this.isInvalid(s3)) {
                        this.filter(s3.toCharArray(), 0, s3.length(), new StringOutput(0));
                        s3 = "";
                    }
                    attributesImpl0.addAttribute(attributes0.getURI(v1), attributes0.getLocalName(v1), attributes0.getQName(v1), attributes0.getType(v1), s3);
                }
                attributes0 = attributesImpl0;
                break;
            }
        }
        super.startElement(s, s1, s2, attributes0);
    }

    public void writeReplacement(Output safeContentHandler$Output0) {
        safeContentHandler$Output0.write(SafeContentHandler.REPLACEMENT, 0, SafeContentHandler.REPLACEMENT.length);
    }
}

