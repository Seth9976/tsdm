package org.apache.tika.sax;

import d2.b;
import java.util.Stack;
import org.apache.tika.metadata.Metadata;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.DefaultHandler;

public class DIFContentHandler extends DefaultHandler {
    private static final Attributes EMPTY_ATTRIBUTES;
    private static final char[] NEWLINE;
    private static final char[] TABSPACE;
    private final Stack dataStack;
    private final ContentHandler delegate;
    private boolean isLeaf;
    private final Metadata metadata;
    private final Stack treeStack;

    static {
        DIFContentHandler.NEWLINE = new char[]{'\n'};
        DIFContentHandler.TABSPACE = new char[]{'\t'};
        DIFContentHandler.EMPTY_ATTRIBUTES = new AttributesImpl();
    }

    public DIFContentHandler(ContentHandler contentHandler0, Metadata metadata0) {
        this.delegate = contentHandler0;
        this.isLeaf = false;
        this.metadata = metadata0;
        this.treeStack = new Stack();
        this.dataStack = new Stack();
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) {
        String s = new String(arr_c, v, v1);
        this.dataStack.push(s);
        if(((String)this.treeStack.peek()).equals("Entry_Title")) {
            this.delegate.characters(DIFContentHandler.NEWLINE, 0, DIFContentHandler.NEWLINE.length);
            this.delegate.characters(DIFContentHandler.TABSPACE, 0, DIFContentHandler.TABSPACE.length);
            this.delegate.startElement("", "h3", "h3", DIFContentHandler.EMPTY_ATTRIBUTES);
            this.delegate.characters(("Title: " + s).toCharArray(), 0, ("Title: " + s).length());
            this.delegate.endElement("", "h3", "h3");
        }
        if(!((String)this.treeStack.peek()).equals("Southernmost_Latitude") && !((String)this.treeStack.peek()).equals("Northernmost_Latitude") && !((String)this.treeStack.peek()).equals("Westernmost_Longitude") && !((String)this.treeStack.peek()).equals("Easternmost_Longitude")) {
            return;
        }
        this.delegate.characters(DIFContentHandler.NEWLINE, 0, DIFContentHandler.NEWLINE.length);
        this.delegate.characters(DIFContentHandler.TABSPACE, 0, DIFContentHandler.TABSPACE.length);
        this.delegate.characters(DIFContentHandler.TABSPACE, 0, DIFContentHandler.TABSPACE.length);
        this.delegate.startElement("", "tr", "tr", DIFContentHandler.EMPTY_ATTRIBUTES);
        this.delegate.startElement("", "td", "td", DIFContentHandler.EMPTY_ATTRIBUTES);
        String s1 = b.d(((String)this.treeStack.peek()), " : ");
        this.delegate.characters(s1.toCharArray(), 0, s1.length());
        this.delegate.endElement("", "td", "td");
        this.delegate.startElement("", "td", "td", DIFContentHandler.EMPTY_ATTRIBUTES);
        this.delegate.characters(s.toCharArray(), 0, s.length());
        this.delegate.endElement("", "td", "td");
        this.delegate.endElement("", "tr", "tr");
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endDocument() {
        this.delegate.endDocument();
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endElement(String s, String s1, String s2) {
        if(s1.equals("Spatial_Coverage")) {
            this.delegate.characters(DIFContentHandler.NEWLINE, 0, DIFContentHandler.NEWLINE.length);
            this.delegate.characters(DIFContentHandler.TABSPACE, 0, DIFContentHandler.TABSPACE.length);
            this.delegate.endElement("", "table", "table");
        }
        if(this.isLeaf) {
            Stack stack0 = (Stack)this.treeStack.clone();
            StringBuilder stringBuilder0 = new StringBuilder();
            while(!stack0.isEmpty()) {
                if(stringBuilder0.length() == 0) {
                    stringBuilder0 = new StringBuilder(((String)stack0.pop()));
                }
                else {
                    stringBuilder0.insert(0, ((String)stack0.pop()) + "-");
                }
            }
            String s3 = (String)this.dataStack.peek();
            this.metadata.add(stringBuilder0.toString(), s3);
            this.isLeaf = false;
        }
        this.treeStack.pop();
        this.dataStack.pop();
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        this.delegate.ignorableWhitespace(arr_c, v, v1);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void setDocumentLocator(Locator locator0) {
        this.delegate.setDocumentLocator(locator0);
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startDocument() {
        this.delegate.startDocument();
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        this.isLeaf = true;
        if(s1.equals("Spatial_Coverage")) {
            this.delegate.characters(DIFContentHandler.NEWLINE, 0, DIFContentHandler.NEWLINE.length);
            this.delegate.characters(DIFContentHandler.TABSPACE, 0, DIFContentHandler.TABSPACE.length);
            this.delegate.startElement("", "h3", "h3", DIFContentHandler.EMPTY_ATTRIBUTES);
            this.delegate.characters("Geographic Data: ".toCharArray(), 0, 17);
            this.delegate.endElement("", "h3", "h3");
            this.delegate.characters(DIFContentHandler.NEWLINE, 0, DIFContentHandler.NEWLINE.length);
            this.delegate.characters(DIFContentHandler.TABSPACE, 0, DIFContentHandler.TABSPACE.length);
            this.delegate.startElement("", "table", "table", DIFContentHandler.EMPTY_ATTRIBUTES);
        }
        this.treeStack.push(s1);
    }

    @Override
    public String toString() {
        return this.delegate.toString();
    }
}

