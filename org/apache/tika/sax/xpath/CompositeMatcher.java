package org.apache.tika.sax.xpath;

public class CompositeMatcher extends Matcher {
    private final Matcher a;
    private final Matcher b;

    public CompositeMatcher(Matcher matcher0, Matcher matcher1) {
        this.a = matcher0;
        this.b = matcher1;
    }

    @Override  // org.apache.tika.sax.xpath.Matcher
    public Matcher descend(String s, String s1) {
        Matcher matcher0 = this.a.descend(s, s1);
        Matcher matcher1 = this.b.descend(s, s1);
        Matcher matcher2 = Matcher.FAIL;
        if(matcher0 == matcher2) {
            return matcher1;
        }
        if(matcher1 == matcher2) {
            return matcher0;
        }
        return this.a != matcher0 || this.b != matcher1 ? new CompositeMatcher(matcher0, matcher1) : this;
    }

    // 去混淆评级： 低(20)
    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesAttribute(String s, String s1) {
        return this.a.matchesAttribute(s, s1) || this.b.matchesAttribute(s, s1);
    }

    // 去混淆评级： 低(20)
    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesElement() {
        return this.a.matchesElement() || this.b.matchesElement();
    }

    // 去混淆评级： 低(20)
    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesText() {
        return this.a.matchesText() || this.b.matchesText();
    }
}

