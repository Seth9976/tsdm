package org.apache.tika.sax.xpath;

public class ChildMatcher extends Matcher {
    private final Matcher then;

    public ChildMatcher(Matcher matcher0) {
        this.then = matcher0;
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public Matcher descend(String s, String s1) {
        return this.then;
    }
}

