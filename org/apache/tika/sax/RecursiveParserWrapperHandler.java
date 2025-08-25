package org.apache.tika.sax;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.metadata.filter.MetadataFilter;
import org.apache.tika.metadata.filter.NoOpFilter;
import org.apache.tika.parser.RecursiveParserWrapper;
import org.apache.tika.utils.ParserUtils;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class RecursiveParserWrapperHandler extends AbstractRecursiveParserWrapperHandler {
    private final MetadataFilter metadataFilter;
    protected final List metadataList;

    public RecursiveParserWrapperHandler(ContentHandlerFactory contentHandlerFactory0) {
        this(contentHandlerFactory0, -1, NoOpFilter.NOOP_FILTER);
    }

    public RecursiveParserWrapperHandler(ContentHandlerFactory contentHandlerFactory0, int v) {
        this(contentHandlerFactory0, v, NoOpFilter.NOOP_FILTER);
    }

    public RecursiveParserWrapperHandler(ContentHandlerFactory contentHandlerFactory0, int v, MetadataFilter metadataFilter0) {
        super(contentHandlerFactory0, v);
        this.metadataList = new LinkedList();
        this.metadataFilter = metadataFilter0;
    }

    public void addContent(ContentHandler contentHandler0, Metadata metadata0) {
        if(!contentHandler0.getClass().equals(DefaultHandler.class)) {
            String s = contentHandler0.toString();
            if(s != null) {
                int v = s.length();
                for(int v1 = 0; v1 < v; v1 += Character.charCount(v2)) {
                    int v2 = s.codePointAt(v1);
                    if(!Character.isWhitespace(v2)) {
                        metadata0.add(TikaCoreProperties.TIKA_CONTENT, s);
                        String s1 = contentHandler0.getClass().getSimpleName();
                        metadata0.add(TikaCoreProperties.TIKA_CONTENT_HANDLER, s1);
                        return;
                    }
                }
            }
        }
    }

    @Override  // org.apache.tika.sax.AbstractRecursiveParserWrapperHandler
    public void endDocument(ContentHandler contentHandler0, Metadata metadata0) {
        super.endDocument(contentHandler0, metadata0);
        this.addContent(contentHandler0, metadata0);
        try {
            this.metadataFilter.filter(metadata0);
        }
        catch(TikaException tikaException0) {
            throw new SAXException(tikaException0);
        }
        if(metadata0.size() > 0) {
            Metadata metadata1 = ParserUtils.cloneMetadata(metadata0);
            this.metadataList.add(0, metadata1);
        }
        this.writeFinalEmbeddedPaths();
    }

    @Override  // org.apache.tika.sax.AbstractRecursiveParserWrapperHandler
    public void endEmbeddedDocument(ContentHandler contentHandler0, Metadata metadata0) {
        super.endEmbeddedDocument(contentHandler0, metadata0);
        this.addContent(contentHandler0, metadata0);
        try {
            this.metadataFilter.filter(metadata0);
        }
        catch(TikaException tikaException0) {
            throw new SAXException(tikaException0);
        }
        if(metadata0.size() > 0) {
            Metadata metadata1 = ParserUtils.cloneMetadata(metadata0);
            this.metadataList.add(metadata1);
        }
    }

    public List getMetadataList() {
        return this.metadataList;
    }

    @Override  // org.apache.tika.sax.AbstractRecursiveParserWrapperHandler
    public void startEmbeddedDocument(ContentHandler contentHandler0, Metadata metadata0) {
        super.startEmbeddedDocument(contentHandler0, metadata0);
    }

    private void writeFinalEmbeddedPaths() {
        HashMap hashMap0 = new HashMap();
        AtomicInteger atomicInteger0 = new AtomicInteger(0);
        for(Object object0: this.metadataList) {
            Metadata metadata0 = (Metadata)object0;
            String s = metadata0.get(TikaCoreProperties.EMBEDDED_ID);
            if(s != null) {
                hashMap0.put(s, RecursiveParserWrapper.getResourceName(metadata0, atomicInteger0));
            }
        }
        for(Object object1: this.metadataList) {
            Metadata metadata1 = (Metadata)object1;
            String s1 = metadata1.get(TikaCoreProperties.EMBEDDED_ID_PATH);
            if(s1 != null) {
                if(s1.startsWith("/")) {
                    s1 = s1.substring(1);
                }
                String[] arr_s = s1.split("/");
                StringBuilder stringBuilder0 = new StringBuilder();
                for(int v = 0; v < arr_s.length; ++v) {
                    String s2 = arr_s[v];
                    stringBuilder0.append("/");
                    stringBuilder0.append(((String)hashMap0.get(s2)));
                }
                metadata1.set(TikaCoreProperties.FINAL_EMBEDDED_RESOURCE_PATH, stringBuilder0.toString());
            }
        }
    }
}

