package org.apache.tika.sax;

import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.helpers.AttributesImpl;

public class XMPContentHandler extends SafeContentHandler {
    private static final Attributes EMPTY_ATTRIBUTES = null;
    public static final String RDF = "http://www.w3.org/1999/02/22-rdf-syntax-ns#";
    public static final String XMP = "http://ns.adobe.com/xap/1.0/";
    private String prefix;
    private String uri;

    static {
        XMPContentHandler.EMPTY_ATTRIBUTES = new AttributesImpl();
    }

    public XMPContentHandler(ContentHandler contentHandler0) {
        super(contentHandler0);
        this.prefix = null;
        this.uri = null;
    }

    private void description(Metadata metadata0, String s, String s1) {
        int v = 0;
        for(Object object0: Property.getProperties(s)) {
            Property property0 = (Property)object0;
            String s2 = metadata0.get(property0);
            if(s2 != null) {
                if(v == 0) {
                    this.startDescription("", s, s1);
                }
                this.property(property0.getName().substring(s.length() + 1), s2);
                ++v;
            }
        }
        if(v > 0) {
            this.endDescription();
        }
    }

    public void endDescription() {
        this.endElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "Description", "rdf:Description");
        this.endPrefixMapping(this.prefix);
        this.uri = null;
        this.prefix = null;
    }

    @Override  // org.apache.tika.sax.SafeContentHandler
    public void endDocument() {
        this.endElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "RDF", "rdf:RDF");
        this.endPrefixMapping("xmp");
        this.endPrefixMapping("rdf");
        super.endDocument();
    }

    public void metadata(Metadata metadata0) {
        this.description(metadata0, "xmp", "http://ns.adobe.com/xap/1.0/");
        this.description(metadata0, "dc", "http://purl.org/dc/elements/1.1/");
        this.description(metadata0, "xmpTPg", "http://ns.adobe.com/xap/1.0/t/pg/");
        this.description(metadata0, "xmpRigths", "http://ns.adobe.com/xap/1.0/rights/");
        this.description(metadata0, "xmpMM", "http://ns.adobe.com/xap/1.0/mm/");
        this.description(metadata0, "xmpidq", "http://ns.adobe.com/xmp/identifier/qual/1.0/");
        this.description(metadata0, "xmpBJ", "http://ns.adobe.com/xap/1.0/bj/");
        this.description(metadata0, "xmpDM", "http://ns.adobe.com/xmp/1.0/DynamicMedia/");
        this.description(metadata0, "pdf", "http://ns.adobe.com/pdf/1.3/");
        this.description(metadata0, "photoshop", "s http://ns.adobe.com/photoshop/1.0/");
        this.description(metadata0, "crs", "http://ns.adobe.com/camera-raw-settings/1.0/");
        this.description(metadata0, "tiff", "http://ns.adobe.com/tiff/1.0/");
        this.description(metadata0, "exif", "http://ns.adobe.com/exif/1.0/");
        this.description(metadata0, "aux", "http://ns.adobe.com/exif/1.0/aux/");
    }

    public void property(String s, String s1) {
        String s2 = this.prefix + ":" + s;
        this.startElement(this.uri, s, s2, XMPContentHandler.EMPTY_ATTRIBUTES);
        this.characters(s1.toCharArray(), 0, s1.length());
        this.endElement(this.uri, s, s2);
    }

    public void startDescription(String s, String s1, String s2) {
        this.prefix = s1;
        this.uri = s2;
        this.startPrefixMapping(s1, s2);
        AttributesImpl attributesImpl0 = new AttributesImpl();
        attributesImpl0.addAttribute("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "about", "rdf:about", "CDATA", s);
        this.startElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "Description", "rdf:Description", attributesImpl0);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startDocument() {
        super.startDocument();
        this.startPrefixMapping("rdf", "http://www.w3.org/1999/02/22-rdf-syntax-ns#");
        this.startPrefixMapping("xmp", "http://ns.adobe.com/xap/1.0/");
        this.startElement("http://www.w3.org/1999/02/22-rdf-syntax-ns#", "RDF", "rdf:RDF", XMPContentHandler.EMPTY_ATTRIBUTES);
    }
}

