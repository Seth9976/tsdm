package org.apache.tika.sax.xpath;

public class TextMatcher extends Matcher {
    public static final Matcher INSTANCE;

    static {
        TextMatcher.INSTANCE = new TextMatcher();
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesText() {
        return true;
    }
}

