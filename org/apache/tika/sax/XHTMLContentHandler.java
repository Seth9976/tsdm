package org.apache.tika.sax;

import j..util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.helpers.AttributesImpl;

public class XHTMLContentHandler extends SafeContentHandler {
    private static final Set AUTO = null;
    private static final Attributes EMPTY_ATTRIBUTES = null;
    public static final Set ENDLINE = null;
    private static final Set HEAD = null;
    private static final Set INDENT = null;
    private static final char[] NL = null;
    private static final char[] TAB = null;
    public static final String XHTML = "http://www.w3.org/1999/xhtml";
    private boolean documentStarted;
    private boolean headEnded;
    private boolean headStarted;
    private final Metadata metadata;
    private boolean useFrameset;

    static {
        XHTMLContentHandler.ENDLINE = XHTMLContentHandler.unmodifiableSet(new String[]{"p", "h1", "h2", "h3", "h4", "h5", "h6", "div", "ul", "ol", "dl", "pre", "hr", "blockquote", "address", "fieldset", "table", "form", "noscript", "li", "dt", "dd", "noframes", "br", "tr", "select", "option", "link", "script"});
        XHTMLContentHandler.NL = new char[]{'\n'};
        XHTMLContentHandler.TAB = new char[]{'\t'};
        XHTMLContentHandler.HEAD = XHTMLContentHandler.unmodifiableSet(new String[]{"title", "link", "base", "meta", "script"});
        XHTMLContentHandler.AUTO = XHTMLContentHandler.unmodifiableSet(new String[]{"head", "frameset"});
        XHTMLContentHandler.INDENT = XHTMLContentHandler.unmodifiableSet(new String[]{"li", "dd", "dt", "td", "th", "frame"});
        XHTMLContentHandler.EMPTY_ATTRIBUTES = new AttributesImpl();
    }

    public XHTMLContentHandler(ContentHandler contentHandler0, Metadata metadata0) {
        super(contentHandler0);
        this.documentStarted = false;
        this.headStarted = false;
        this.headEnded = false;
        this.useFrameset = false;
        this.metadata = metadata0;
    }

    public void characters(String s) {
        if(s != null && s.length() > 0) {
            this.characters(s.toCharArray(), 0, s.length());
        }
    }

    @Override  // org.apache.tika.sax.SafeContentHandler
    public void characters(char[] arr_c, int v, int v1) {
        this.lazyEndHead(this.useFrameset);
        super.characters(arr_c, v, v1);
    }

    public void element(String s, String s1) {
        if(s1 != null && s1.length() > 0) {
            this.startElement(s);
            this.characters(s1);
            this.endElement(s);
        }
    }

    @Override  // org.apache.tika.sax.SafeContentHandler
    public void endDocument() {
        this.lazyEndHead(this.useFrameset);
        if(this.useFrameset) {
            super.endElement("http://www.w3.org/1999/xhtml", "frameset", "frameset");
        }
        else {
            super.endElement("http://www.w3.org/1999/xhtml", "body", "body");
        }
        super.endElement("http://www.w3.org/1999/xhtml", "html", "html");
        this.endPrefixMapping("");
        super.endDocument();
    }

    public void endElement(String s) {
        this.endElement("http://www.w3.org/1999/xhtml", s, s);
    }

    @Override  // org.apache.tika.sax.SafeContentHandler
    public void endElement(String s, String s1, String s2) {
        if(!XHTMLContentHandler.AUTO.contains(s2)) {
            super.endElement(s, s1, s2);
            if("http://www.w3.org/1999/xhtml".equals(s) && XHTMLContentHandler.ENDLINE.contains(s2)) {
                this.newline();
            }
        }
    }

    // 去混淆评级： 低(20)
    @Override  // org.apache.tika.sax.SafeContentHandler
    public boolean isInvalid(int v) {
        return super.isInvalid(v) ? true : 0x7F <= v && v <= 0x9F;
    }

    private void lazyEndHead(boolean z) {
        this.lazyStartHead();
        if(!this.headEnded) {
            this.headEnded = true;
            this.useFrameset = z;
            String[] arr_s = this.metadata.names();
            for(int v = 0; v < arr_s.length; ++v) {
                String s = arr_s[v];
                if(!s.equals("title")) {
                    String[] arr_s1 = this.metadata.getValues(s);
                    for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                        String s1 = arr_s1[v1];
                        if(s1 != null) {
                            AttributesImpl attributesImpl0 = new AttributesImpl();
                            attributesImpl0.addAttribute("", "name", "name", "CDATA", s);
                            attributesImpl0.addAttribute("", "content", "content", "CDATA", s1);
                            super.startElement("http://www.w3.org/1999/xhtml", "meta", "meta", attributesImpl0);
                            super.endElement("http://www.w3.org/1999/xhtml", "meta", "meta");
                            this.newline();
                        }
                    }
                }
            }
            Attributes attributes0 = XHTMLContentHandler.EMPTY_ATTRIBUTES;
            super.startElement("http://www.w3.org/1999/xhtml", "title", "title", attributes0);
            String s2 = this.metadata.get(TikaCoreProperties.TITLE);
            if(s2 == null || s2.length() <= 0) {
                super.characters(new char[0], 0, 0);
            }
            else {
                char[] arr_c = s2.toCharArray();
                super.characters(arr_c, 0, arr_c.length);
            }
            super.endElement("http://www.w3.org/1999/xhtml", "title", "title");
            this.newline();
            super.endElement("http://www.w3.org/1999/xhtml", "head", "head");
            this.newline();
            if(this.useFrameset) {
                super.startElement("http://www.w3.org/1999/xhtml", "frameset", "frameset", attributes0);
                return;
            }
            super.startElement("http://www.w3.org/1999/xhtml", "body", "body", attributes0);
        }
    }

    private void lazyStartHead() {
        if(!this.headStarted) {
            this.headStarted = true;
            AttributesImpl attributesImpl0 = new AttributesImpl();
            String s = this.metadata.get("Content-Language");
            if(s != null) {
                attributesImpl0.addAttribute("", "lang", "lang", "CDATA", s);
            }
            super.startElement("http://www.w3.org/1999/xhtml", "html", "html", attributesImpl0);
            this.newline();
            super.startElement("http://www.w3.org/1999/xhtml", "head", "head", XHTMLContentHandler.EMPTY_ATTRIBUTES);
            this.newline();
        }
    }

    public void newline() {
        this.ignorableWhitespace(XHTMLContentHandler.NL, 0, XHTMLContentHandler.NL.length);
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startDocument() {
        if(!this.documentStarted) {
            this.documentStarted = true;
            super.startDocument();
            this.startPrefixMapping("", "http://www.w3.org/1999/xhtml");
        }
    }

    public void startElement(String s) {
        this.startElement("http://www.w3.org/1999/xhtml", s, s, XHTMLContentHandler.EMPTY_ATTRIBUTES);
    }

    public void startElement(String s, String s1, String s2) {
        AttributesImpl attributesImpl0 = new AttributesImpl();
        attributesImpl0.addAttribute("", s1, s1, "CDATA", s2);
        this.startElement("http://www.w3.org/1999/xhtml", s, s, attributesImpl0);
    }

    @Override  // org.apache.tika.sax.SafeContentHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        if(s2.equals("frameset")) {
            this.lazyEndHead(true);
            return;
        }
        if(!XHTMLContentHandler.AUTO.contains(s2)) {
            if(XHTMLContentHandler.HEAD.contains(s2)) {
                this.lazyStartHead();
            }
            else {
                this.lazyEndHead(false);
            }
            if("http://www.w3.org/1999/xhtml".equals(s) && XHTMLContentHandler.INDENT.contains(s2)) {
                this.ignorableWhitespace(XHTMLContentHandler.TAB, 0, XHTMLContentHandler.TAB.length);
            }
            super.startElement(s, s1, s2, attributes0);
        }
    }

    public void startElement(String s, AttributesImpl attributesImpl0) {
        this.startElement("http://www.w3.org/1999/xhtml", s, s, attributesImpl0);
    }

    private static Set unmodifiableSet(String[] arr_s) {
        return DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(arr_s)));
    }
}

