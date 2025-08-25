package org.apache.tika.sax;

import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public class ToXMLContentHandler extends ToTextContentHandler {
    static class ElementInfo {
        private final Map namespaces;
        private final ElementInfo parent;

        public ElementInfo(ElementInfo toXMLContentHandler$ElementInfo0, Map map0) {
            this.parent = toXMLContentHandler$ElementInfo0;
            if(map0.isEmpty()) {
                this.namespaces = Collections.EMPTY_MAP;
                return;
            }
            this.namespaces = new HashMap(map0);
        }

        public String getPrefix(String s) {
            String s1 = (String)this.namespaces.get(s);
            if(s1 != null) {
                return s1;
            }
            ElementInfo toXMLContentHandler$ElementInfo0 = this.parent;
            if(toXMLContentHandler$ElementInfo0 != null) {
                return toXMLContentHandler$ElementInfo0.getPrefix(s);
            }
            if(s != null && !s.isEmpty()) {
                throw new SAXException("Namespace " + s + " not declared");
            }
            return "";
        }

        public String getQName(String s, String s1) {
            String s2 = this.getPrefix(s);
            return s2.length() <= 0 ? s1 : s2 + ":" + s1;
        }
    }

    private ElementInfo currentElement;
    private final String encoding;
    protected boolean inStartElement;
    protected final Map namespaces;

    public ToXMLContentHandler() {
        this.namespaces = new HashMap();
        this.inStartElement = false;
        this.encoding = null;
    }

    public ToXMLContentHandler(OutputStream outputStream0, String s) {
        super(outputStream0, s);
        this.namespaces = new HashMap();
        this.inStartElement = false;
        this.encoding = s;
    }

    public ToXMLContentHandler(String s) {
        this.namespaces = new HashMap();
        this.inStartElement = false;
        this.encoding = s;
    }

    @Override  // org.apache.tika.sax.ToTextContentHandler
    public void characters(char[] arr_c, int v, int v1) {
        this.lazyCloseStartElement();
        this.writeEscaped(arr_c, v, v1 + v, false);
    }

    @Override  // org.apache.tika.sax.ToTextContentHandler
    public void endElement(String s, String s1, String s2) {
        if(this.inStartElement) {
            this.write(" />");
            this.inStartElement = false;
        }
        else {
            this.write("</");
            this.write(s2);
            this.write('>');
        }
        this.namespaces.clear();
        this.currentElement = this.currentElement.parent;
    }

    private void lazyCloseStartElement() {
        if(this.inStartElement) {
            this.write('>');
            this.inStartElement = false;
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startDocument() {
        if(this.encoding != null) {
            this.write("<?xml version=\"1.0\" encoding=\"");
            this.write(this.encoding);
            this.write("\"?>\n");
        }
        this.currentElement = null;
        this.namespaces.clear();
    }

    @Override  // org.apache.tika.sax.ToTextContentHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        this.lazyCloseStartElement();
        this.currentElement = new ElementInfo(this.currentElement, this.namespaces);
        this.write('<');
        this.write(this.currentElement.getQName(s, s1));
        for(int v = 0; v < attributes0.getLength(); ++v) {
            this.write(' ');
            this.write(this.currentElement.getQName(attributes0.getURI(v), attributes0.getLocalName(v)));
            this.write('=');
            this.write('\"');
            char[] arr_c = attributes0.getValue(v).toCharArray();
            this.writeEscaped(arr_c, 0, arr_c.length, true);
            this.write('\"');
        }
        for(Object object0: this.namespaces.entrySet()) {
            this.write(' ');
            this.write("xmlns");
            String s3 = (String)((Map.Entry)object0).getValue();
            if(s3.length() > 0) {
                this.write(':');
                this.write(s3);
            }
            this.write('=');
            this.write('\"');
            char[] arr_c1 = ((String)((Map.Entry)object0).getKey()).toCharArray();
            this.writeEscaped(arr_c1, 0, arr_c1.length, true);
            this.write('\"');
        }
        this.namespaces.clear();
        this.inStartElement = true;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startPrefixMapping(String s, String s1) {
        try {
            if(this.currentElement != null && s.equals(this.currentElement.getPrefix(s1))) {
                return;
            }
        }
        catch(SAXException unused_ex) {
        }
        this.namespaces.put(s1, s);
    }

    public void write(char c) {
        super.characters(new char[]{c}, 0, 1);
    }

    public void write(String s) {
        super.characters(s.toCharArray(), 0, s.length());
    }

    private int writeCharsAndEntity(char[] arr_c, int v, int v1, String s) {
        super.characters(arr_c, v, v1 - v);
        this.write('&');
        this.write(s);
        this.write(';');
        return v1 + 1;
    }

    private void writeEscaped(char[] arr_c, int v, int v1, boolean z) {
        int v2 = v;
        while(v < v1) {
            int v3 = arr_c[v];
            if(v3 == 60) {
                v2 = this.writeCharsAndEntity(arr_c, v2, v, "lt");
            }
            else {
                switch(v3) {
                    case 38: {
                        v2 = this.writeCharsAndEntity(arr_c, v2, v, "amp");
                        break;
                    }
                    case 62: {
                        v2 = this.writeCharsAndEntity(arr_c, v2, v, "gt");
                        break;
                    }
                    default: {
                        if(!z || v3 != 34) {
                            ++v;
                            continue;
                        }
                        else {
                            v2 = this.writeCharsAndEntity(arr_c, v2, v, "quot");
                            break;
                        }
                        v2 = this.writeCharsAndEntity(arr_c, v2, v, "amp");
                        break;
                    }
                }
            }
            v = v2;
        }
        super.characters(arr_c, v2, v1 - v2);
    }
}

