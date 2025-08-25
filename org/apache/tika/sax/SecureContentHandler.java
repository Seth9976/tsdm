package org.apache.tika.sax;

import C2.X;
import java.io.IOException;
import java.util.LinkedList;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TikaInputStream;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

public class SecureContentHandler extends ContentHandlerDecorator {
    class SecureSAXException extends SAXException {
        private static final long serialVersionUID = 0x1FB6D290CEAE7FB5L;

        public SecureSAXException(String s) {
            super(s);
        }

        public boolean isCausedBy(SecureContentHandler secureContentHandler0) {
            return SecureContentHandler.this == secureContentHandler0;
        }
    }

    private long characterCount;
    private int currentDepth;
    private int maxDepth;
    private int maxPackageEntryDepth;
    private final LinkedList packageEntryDepths;
    private long ratio;
    private final TikaInputStream stream;
    private long threshold;

    public SecureContentHandler(ContentHandler contentHandler0, TikaInputStream tikaInputStream0) {
        super(contentHandler0);
        this.packageEntryDepths = new LinkedList();
        this.characterCount = 0L;
        this.currentDepth = 0;
        this.threshold = 1000000L;
        this.ratio = 100L;
        this.maxDepth = 100;
        this.maxPackageEntryDepth = 10;
        this.stream = tikaInputStream0;
    }

    public void advance(int v) {
        this.characterCount += (long)v;
        long v1 = this.getByteCount();
        if(this.characterCount > this.threshold && this.characterCount > this.ratio * v1) {
            throw new SecureSAXException(this, "Suspected zip bomb: " + v1 + " input bytes produced " + this.characterCount + " output characters");
        }
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void characters(char[] arr_c, int v, int v1) {
        this.advance(v1);
        super.characters(arr_c, v, v1);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endElement(String s, String s1, String s2) {
        super.endElement(s, s1, s2);
        if(!this.packageEntryDepths.isEmpty() && ((int)(((Integer)this.packageEntryDepths.getLast()))) == this.currentDepth) {
            this.packageEntryDepths.removeLast();
        }
        --this.currentDepth;
    }

    private long getByteCount() {
        try {
            return this.stream.hasLength() ? this.stream.getLength() : this.stream.getPosition();
        }
        catch(IOException iOException0) {
        }
        throw new SAXException("Unable to get stream length", iOException0);
    }

    public long getMaximumCompressionRatio() {
        return this.ratio;
    }

    public int getMaximumDepth() {
        return this.maxDepth;
    }

    public int getMaximumPackageEntryDepth() {
        return this.maxPackageEntryDepth;
    }

    public long getOutputThreshold() {
        return this.threshold;
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        this.advance(v1);
        super.ignorableWhitespace(arr_c, v, v1);
    }

    public void setMaximumCompressionRatio(long v) {
        this.ratio = v;
    }

    public void setMaximumDepth(int v) {
        this.maxDepth = v;
    }

    public void setMaximumPackageEntryDepth(int v) {
        this.maxPackageEntryDepth = v;
    }

    public void setOutputThreshold(long v) {
        this.threshold = v;
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        int v = this.currentDepth + 1;
        this.currentDepth = v;
        if(v >= this.maxDepth) {
            throw new SecureSAXException(this, "Suspected zip bomb: " + this.currentDepth + " levels of XML element nesting");
        }
        if("div".equals(s2) && "package-entry".equals(attributes0.getValue("class"))) {
            this.packageEntryDepths.addLast(this.currentDepth);
            if(this.packageEntryDepths.size() >= this.maxPackageEntryDepth) {
                throw new SecureSAXException(this, X.h("Suspected zip bomb: ", this.packageEntryDepths.size(), " levels of package entry nesting"));
            }
        }
        super.startElement(s, s1, s2, attributes0);
    }

    public void throwIfCauseOf(SAXException sAXException0) {
        if(sAXException0 instanceof SecureSAXException && ((SecureSAXException)sAXException0).isCausedBy(this)) {
            throw new TikaException("Zip bomb detected!", sAXException0);
        }
    }
}

