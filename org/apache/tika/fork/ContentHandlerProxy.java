package org.apache.tika.fork;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

class ContentHandlerProxy implements ForkProxy, ContentHandler {
    public static final int CHARACTERS = 7;
    public static final int END_DOCUMENT = 2;
    public static final int END_ELEMENT = 6;
    public static final int END_PREFIX_MAPPING = 4;
    public static final int IGNORABLE_WHITESPACE = 8;
    public static final int PROCESSING_INSTRUCTION = 9;
    public static final int SKIPPED_ENTITY = 10;
    public static final int START_DOCUMENT = 1;
    public static final int START_ELEMENT = 5;
    public static final int START_PREFIX_MAPPING = 3;
    private transient DataOutputStream output;
    private final int resource;
    private static final long serialVersionUID = 737511106054617524L;

    public ContentHandlerProxy(int v) {
        this.resource = v;
    }

    @Override  // org.xml.sax.ContentHandler
    public void characters(char[] arr_c, int v, int v1) {
        this.sendRequest(7);
        this.sendCharacters(arr_c, v, v1);
        this.doneSending();
    }

    private void doneSending() {
        try {
            this.output.flush();
        }
        catch(IOException iOException0) {
            throw new SAXException("Unexpected fork proxy problem", iOException0);
        }
    }

    @Override  // org.xml.sax.ContentHandler
    public void endDocument() {
        this.sendRequest(2);
        this.doneSending();
    }

    @Override  // org.xml.sax.ContentHandler
    public void endElement(String s, String s1, String s2) {
        this.sendRequest(6);
        this.sendString(s);
        this.sendString(s1);
        this.sendString(s2);
        this.doneSending();
    }

    @Override  // org.xml.sax.ContentHandler
    public void endPrefixMapping(String s) {
        this.sendRequest(4);
        this.sendString(s);
        this.doneSending();
    }

    @Override  // org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        this.sendRequest(8);
        this.sendCharacters(arr_c, v, v1);
        this.doneSending();
    }

    @Override  // org.apache.tika.fork.ForkProxy
    public void init(DataInputStream dataInputStream0, DataOutputStream dataOutputStream0) {
        this.output = dataOutputStream0;
    }

    @Override  // org.xml.sax.ContentHandler
    public void processingInstruction(String s, String s1) {
        this.sendRequest(9);
        this.sendString(s);
        this.sendString(s1);
        this.doneSending();
    }

    private void sendCharacters(char[] arr_c, int v, int v1) {
        try {
            this.writeString(new String(arr_c, v, v1));
        }
        catch(IOException iOException0) {
            throw new SAXException("Unexpected fork proxy problem", iOException0);
        }
    }

    private void sendRequest(int v) {
        try {
            this.output.writeByte(3);
            this.output.writeByte(this.resource);
            this.output.writeByte(v);
        }
        catch(IOException iOException0) {
            throw new SAXException("Unexpected fork proxy problem", iOException0);
        }
    }

    private void sendString(String s) {
        try {
            if(s != null) {
                this.output.writeBoolean(true);
                this.writeString(s);
                return;
            }
            this.output.writeBoolean(false);
            return;
        }
        catch(IOException iOException0) {
        }
        throw new SAXException("Unexpected fork proxy problem", iOException0);
    }

    @Override  // org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator0) {
    }

    @Override  // org.xml.sax.ContentHandler
    public void skippedEntity(String s) {
        this.sendRequest(10);
        this.sendString(s);
        this.doneSending();
    }

    @Override  // org.xml.sax.ContentHandler
    public void startDocument() {
        this.sendRequest(1);
        this.doneSending();
    }

    @Override  // org.xml.sax.ContentHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        this.sendRequest(5);
        this.sendString(s);
        this.sendString(s1);
        this.sendString(s2);
        int v = attributes0 == null ? -1 : attributes0.getLength();
        try {
            this.output.writeInt(v);
        }
        catch(IOException iOException0) {
            throw new SAXException("Unexpected fork proxy problem", iOException0);
        }
        for(int v1 = 0; v1 < v; ++v1) {
            this.sendString(attributes0.getURI(v1));
            this.sendString(attributes0.getLocalName(v1));
            this.sendString(attributes0.getQName(v1));
            this.sendString(attributes0.getType(v1));
            this.sendString(attributes0.getValue(v1));
        }
        this.doneSending();
    }

    @Override  // org.xml.sax.ContentHandler
    public void startPrefixMapping(String s, String s1) {
        this.sendRequest(3);
        this.sendString(s);
        this.sendString(s1);
        this.doneSending();
    }

    private void writeString(String s) {
        int v = (int)Math.ceil(((double)s.length()) / 21845.0);
        this.output.writeInt(v);
        for(int v1 = 0; v1 < v; ++v1) {
            this.output.writeUTF(s.substring(v1 * 0x5555, (v1 >= v - 1 ? s.length() : (v1 + 1) * 0x5555)));
        }
    }
}

