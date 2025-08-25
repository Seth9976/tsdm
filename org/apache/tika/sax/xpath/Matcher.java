package org.apache.tika.sax.xpath;

public class Matcher {
    public static final Matcher FAIL;

    static {
        Matcher.FAIL = new Matcher();
    }

    public Matcher descend(String s, String s1) {
        return Matcher.FAIL;
    }

    public boolean matchesAttribute(String s, String s1) {
        return false;
    }

    public boolean matchesElement() {
        return false;
    }

    public boolean matchesText() {
        return false;
    }
}

