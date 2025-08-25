package org.apache.tika.sax;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Locale;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class ToTextContentHandler extends DefaultHandler {
    private static final String SCRIPT = "SCRIPT";
    private static final String STYLE = "STYLE";
    private int scriptDepth;
    private int styleDepth;
    private final Writer writer;

    public ToTextContentHandler() {
        this(new StringWriter());
    }

    public ToTextContentHandler(OutputStream outputStream0, String s) {
        this(new OutputStreamWriter(outputStream0, s));
    }

    public ToTextContentHandler(Writer writer0) {
        this.styleDepth = 0;
        this.scriptDepth = 0;
        this.writer = writer0;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) {
        if(this.styleDepth + this.scriptDepth != 0) {
            return;
        }
        try {
            this.writer.write(arr_c, v, v1);
        }
        catch(IOException iOException0) {
            throw new SAXException("Error writing: " + new String(arr_c, v, v1), iOException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endDocument() {
        try {
            this.writer.flush();
        }
        catch(IOException iOException0) {
            throw new SAXException("Error flushing character output", iOException0);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endElement(String s, String s1, String s2) {
        String s3 = s2 == null ? "" : s2.toUpperCase(Locale.ENGLISH);
        if(s3.equals("STYLE")) {
            --this.styleDepth;
        }
        if(s3.equals("SCRIPT")) {
            --this.scriptDepth;
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        this.characters(arr_c, v, v1);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        String s3 = s2 == null ? "" : s2.toUpperCase(Locale.ENGLISH);
        if(s3.equals("STYLE")) {
            ++this.styleDepth;
        }
        if(s3.equals("SCRIPT")) {
            ++this.scriptDepth;
        }
    }

    @Override
    public String toString() {
        return this.writer.toString();
    }
}

