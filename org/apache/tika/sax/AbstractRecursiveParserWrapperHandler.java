package org.apache.tika.sax;

import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.apache.tika.metadata.TikaCoreProperties;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public abstract class AbstractRecursiveParserWrapperHandler extends DefaultHandler implements Serializable {
    public static final Property EMBEDDED_RESOURCE_LIMIT_REACHED = null;
    private static final int MAX_DEPTH = 100;
    private final ContentHandlerFactory contentHandlerFactory;
    private int embeddedDepth;
    private int embeddedResources;
    private final int maxEmbeddedResources;

    static {
        AbstractRecursiveParserWrapperHandler.EMBEDDED_RESOURCE_LIMIT_REACHED = Property.internalBoolean("X-TIKA:EXCEPTION:embedded_resource_limit_reached");
    }

    public AbstractRecursiveParserWrapperHandler(ContentHandlerFactory contentHandlerFactory0) {
        this(contentHandlerFactory0, -1);
    }

    public AbstractRecursiveParserWrapperHandler(ContentHandlerFactory contentHandlerFactory0, int v) {
        this.embeddedResources = 0;
        this.embeddedDepth = 0;
        this.contentHandlerFactory = contentHandlerFactory0;
        this.maxEmbeddedResources = v;
    }

    public void endDocument(ContentHandler contentHandler0, Metadata metadata0) {
        if(this.hasHitMaximumEmbeddedResources()) {
            metadata0.set(AbstractRecursiveParserWrapperHandler.EMBEDDED_RESOURCE_LIMIT_REACHED, "true");
        }
        metadata0.set(TikaCoreProperties.EMBEDDED_DEPTH, 0);
    }

    public void endEmbeddedDocument(ContentHandler contentHandler0, Metadata metadata0) {
        --this.embeddedDepth;
    }

    public ContentHandlerFactory getContentHandlerFactory() {
        return this.contentHandlerFactory;
    }

    public ContentHandler getNewContentHandler() {
        return this.contentHandlerFactory.getNewContentHandler();
    }

    public ContentHandler getNewContentHandler(OutputStream outputStream0, Charset charset0) {
        return this.contentHandlerFactory.getNewContentHandler(outputStream0, charset0);
    }

    public boolean hasHitMaximumEmbeddedResources() {
        return this.maxEmbeddedResources > -1 && this.embeddedResources >= this.maxEmbeddedResources;
    }

    public void startEmbeddedDocument(ContentHandler contentHandler0, Metadata metadata0) {
        ++this.embeddedResources;
        int v = this.embeddedDepth + 1;
        this.embeddedDepth = v;
        if(v >= 100) {
            throw new SAXException("Max embedded depth reached: " + this.embeddedDepth);
        }
        metadata0.set(TikaCoreProperties.EMBEDDED_DEPTH, v);
    }
}

