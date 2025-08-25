package org.apache.tika.sax.xpath;

public class NodeMatcher extends Matcher {
    public static final Matcher INSTANCE;

    static {
        NodeMatcher.INSTANCE = new NodeMatcher();
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesAttribute(String s, String s1) {
        return true;
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesElement() {
        return true;
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesText() {
        return true;
    }
}

