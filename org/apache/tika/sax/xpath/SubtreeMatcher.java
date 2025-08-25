package org.apache.tika.sax.xpath;

public class SubtreeMatcher extends Matcher {
    private final Matcher then;

    public SubtreeMatcher(Matcher matcher0) {
        this.then = matcher0;
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public Matcher descend(String s, String s1) {
        Matcher matcher0 = this.then.descend(s, s1);
        return matcher0 != Matcher.FAIL && matcher0 != this.then ? new CompositeMatcher(matcher0, this) : this;
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesAttribute(String s, String s1) {
        return this.then.matchesAttribute(s, s1);
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesElement() {
        return this.then.matchesElement();
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesText() {
        return this.then.matchesText();
    }
}

