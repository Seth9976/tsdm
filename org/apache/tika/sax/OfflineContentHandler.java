package org.apache.tika.sax;

import d3.b;
import org.xml.sax.ContentHandler;
import org.xml.sax.InputSource;

public class OfflineContentHandler extends ContentHandlerDecorator {
    public OfflineContentHandler(ContentHandler contentHandler0) {
        super(contentHandler0);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public InputSource resolveEntity(String s, String s1) {
        return new InputSource(new b());  // 初始化器: Ljava/io/InputStream;-><init>()V
    }
}

