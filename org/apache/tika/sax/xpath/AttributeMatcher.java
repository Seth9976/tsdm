package org.apache.tika.sax.xpath;

public class AttributeMatcher extends Matcher {
    public static final Matcher INSTANCE;

    static {
        AttributeMatcher.INSTANCE = new AttributeMatcher();
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesAttribute(String s, String s1) {
        return true;
    }
}

