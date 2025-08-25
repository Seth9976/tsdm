package org.apache.tika.sax;

import java.io.Writer;
import org.apache.tika.sax.xpath.Matcher;
import org.apache.tika.sax.xpath.MatchingContentHandler;
import org.apache.tika.sax.xpath.XPathParser;
import org.xml.sax.ContentHandler;

public class BodyContentHandler extends ContentHandlerDecorator {
    private static final Matcher MATCHER;
    private static final XPathParser PARSER;

    static {
        XPathParser xPathParser0 = new XPathParser("xhtml", "http://www.w3.org/1999/xhtml");
        BodyContentHandler.PARSER = xPathParser0;
        BodyContentHandler.MATCHER = xPathParser0.parse("/xhtml:html/xhtml:body/descendant::node()");
    }

    public BodyContentHandler() {
        this(new WriteOutContentHandler());
    }

    public BodyContentHandler(int v) {
        this(new WriteOutContentHandler(v));
    }

    public BodyContentHandler(Writer writer0) {
        this(new WriteOutContentHandler(writer0));
    }

    public BodyContentHandler(ContentHandler contentHandler0) {
        super(new MatchingContentHandler(contentHandler0, BodyContentHandler.MATCHER));
    }
}

