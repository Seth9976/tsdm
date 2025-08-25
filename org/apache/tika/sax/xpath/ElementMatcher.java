package org.apache.tika.sax.xpath;

public class ElementMatcher extends Matcher {
    public static final Matcher INSTANCE;

    static {
        ElementMatcher.INSTANCE = new ElementMatcher();
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesElement() {
        return true;
    }
}

