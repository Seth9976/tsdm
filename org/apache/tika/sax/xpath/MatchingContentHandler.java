package org.apache.tika.sax.xpath;

import java.util.LinkedList;
import org.apache.tika.sax.ContentHandlerDecorator;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.helpers.AttributesImpl;

public class MatchingContentHandler extends ContentHandlerDecorator {
    private Matcher matcher;
    private final LinkedList matchers;

    public MatchingContentHandler(ContentHandler contentHandler0, Matcher matcher0) {
        super(contentHandler0);
        this.matchers = new LinkedList();
        this.matcher = matcher0;
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void characters(char[] arr_c, int v, int v1) {
        if(this.matcher.matchesText()) {
            super.characters(arr_c, v, v1);
        }
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endElement(String s, String s1, String s2) {
        if(this.matcher.matchesElement()) {
            super.endElement(s, s1, s2);
        }
        if(!this.matchers.isEmpty()) {
            this.matcher = (Matcher)this.matchers.removeFirst();
        }
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        if(this.matcher.matchesText()) {
            super.ignorableWhitespace(arr_c, v, v1);
        }
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void processingInstruction(String s, String s1) {
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void skippedEntity(String s) {
        if(this.matcher.matchesText()) {
            super.skippedEntity(s);
        }
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        this.matchers.addFirst(this.matcher);
        this.matcher = this.matcher.descend(s, s1);
        AttributesImpl attributesImpl0 = new AttributesImpl();
        for(int v = 0; v < attributes0.getLength(); ++v) {
            String s3 = attributes0.getURI(v);
            String s4 = attributes0.getLocalName(v);
            if(this.matcher.matchesAttribute(s3, s4)) {
                attributesImpl0.addAttribute(s3, s4, attributes0.getQName(v), attributes0.getType(v), attributes0.getValue(v));
            }
        }
        if(this.matcher.matchesElement() || attributesImpl0.getLength() > 0) {
            super.startElement(s, s1, s2, attributesImpl0);
            if(!this.matcher.matchesElement()) {
                this.matcher = new CompositeMatcher(this.matcher, ElementMatcher.INSTANCE);
            }
        }
    }
}

