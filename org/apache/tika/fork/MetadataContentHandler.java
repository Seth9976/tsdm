package org.apache.tika.fork;

import org.apache.tika.metadata.Metadata;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

class MetadataContentHandler extends DefaultHandler {
    private final Metadata metadata;

    public MetadataContentHandler(Metadata metadata0) {
        this.metadata = metadata0;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        if("meta".equals(s1)) {
            String s3 = attributes0.getValue("name");
            String s4 = attributes0.getValue("content");
            this.metadata.add(s3, s4);
        }
    }
}

