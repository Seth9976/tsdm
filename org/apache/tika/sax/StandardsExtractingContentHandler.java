package org.apache.tika.sax;

import java.util.Arrays;
import org.apache.tika.metadata.Metadata;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class StandardsExtractingContentHandler extends ContentHandlerDecorator {
    public static final String STANDARD_REFERENCES = "standard_references";
    private int maxBufferLength;
    private final Metadata metadata;
    private final StringBuilder stringBuilder;
    private double threshold;

    public StandardsExtractingContentHandler() {
        this(new DefaultHandler(), new Metadata());
    }

    public StandardsExtractingContentHandler(ContentHandler contentHandler0, Metadata metadata0) {
        super(contentHandler0);
        this.maxBufferLength = 100000;
        this.threshold = 0.0;
        this.metadata = metadata0;
        this.stringBuilder = new StringBuilder();
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void characters(char[] arr_c, int v, int v1) {
        try {
            int v2 = this.maxBufferLength;
            if(v2 > -1) {
                int v3 = v2 - this.stringBuilder.length();
                if(v3 <= v1) {
                    v1 = v3;
                }
            }
            String s = new String(Arrays.copyOfRange(arr_c, v, v + v1));
            this.stringBuilder.append(s);
            super.characters(arr_c, v, v1);
            return;
        }
        catch(SAXException sAXException0) {
        }
        this.handleException(sAXException0);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endDocument() {
        super.endDocument();
        for(Object object0: StandardsText.extractStandardReferences(this.stringBuilder.toString(), this.threshold)) {
            this.metadata.add("standard_references", ((StandardReference)object0).toString());
        }
    }

    public double getThreshold() {
        return this.threshold;
    }

    public void setMaxBufferLength(int v) {
        this.maxBufferLength = v;
    }

    public void setThreshold(double f) {
        this.threshold = f;
    }
}

