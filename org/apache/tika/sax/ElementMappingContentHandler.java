package org.apache.tika.sax;

import java.util.Collections;
import java.util.Map;
import javax.xml.namespace.QName;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.helpers.AttributesImpl;

public class ElementMappingContentHandler extends ContentHandlerDecorator {
    public static class TargetElement {
        private final Map attributesMapping;
        private final QName mappedTagName;

        public TargetElement(String s, String s1) {
            this(s, s1, Collections.EMPTY_MAP);
        }

        public TargetElement(String s, String s1, Map map0) {
            this(new QName(s, s1), map0);
        }

        public TargetElement(QName qName0) {
            this(qName0, Collections.EMPTY_MAP);
        }

        public TargetElement(QName qName0, Map map0) {
            this.mappedTagName = qName0;
            this.attributesMapping = map0;
        }

        public Map getAttributesMapping() {
            return this.attributesMapping;
        }

        public QName getMappedTagName() {
            return this.mappedTagName;
        }

        public Attributes mapAttributes(Attributes attributes0) {
            Attributes attributes1 = new AttributesImpl();
            for(int v = 0; v < attributes0.getLength(); ++v) {
                QName qName0 = new QName(attributes0.getURI(v), attributes0.getLocalName(v));
                QName qName1 = (QName)this.attributesMapping.get(qName0);
                if(qName1 != null) {
                    ((AttributesImpl)attributes1).addAttribute(qName1.getNamespaceURI(), qName1.getLocalPart(), ElementMappingContentHandler.getQNameAsString(qName1), attributes0.getType(v), attributes0.getValue(v));
                }
            }
            return attributes1;
        }
    }

    private final Map mappings;

    public ElementMappingContentHandler(ContentHandler contentHandler0, Map map0) {
        super(contentHandler0);
        this.mappings = map0;
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endElement(String s, String s1, String s2) {
        QName qName0 = new QName(s, s1);
        TargetElement elementMappingContentHandler$TargetElement0 = (TargetElement)this.mappings.get(qName0);
        if(elementMappingContentHandler$TargetElement0 != null) {
            QName qName1 = elementMappingContentHandler$TargetElement0.getMappedTagName();
            super.endElement(qName1.getNamespaceURI(), qName1.getLocalPart(), ElementMappingContentHandler.getQNameAsString(qName1));
        }
    }

    public static final String getQNameAsString(QName qName0) {
        String s = qName0.getPrefix();
        return s.length() <= 0 ? qName0.getLocalPart() : s + ":" + qName0.getLocalPart();
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        QName qName0 = new QName(s, s1);
        TargetElement elementMappingContentHandler$TargetElement0 = (TargetElement)this.mappings.get(qName0);
        if(elementMappingContentHandler$TargetElement0 != null) {
            QName qName1 = elementMappingContentHandler$TargetElement0.getMappedTagName();
            super.startElement(qName1.getNamespaceURI(), qName1.getLocalPart(), ElementMappingContentHandler.getQNameAsString(qName1), elementMappingContentHandler$TargetElement0.mapAttributes(attributes0));
        }
    }
}

