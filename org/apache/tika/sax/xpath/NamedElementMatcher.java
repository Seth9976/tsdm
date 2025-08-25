package org.apache.tika.sax.xpath;

import j..util.Objects;

public class NamedElementMatcher extends ChildMatcher {
    private final String name;
    private final String namespace;

    public NamedElementMatcher(String s, String s1, Matcher matcher0) {
        super(matcher0);
        this.namespace = s;
        this.name = s1;
    }

    // 去混淆评级： 低(20)
    @Override  // org.apache.tika.sax.xpath.ChildMatcher
    public Matcher descend(String s, String s1) {
        return !Objects.equals(s, this.namespace) || !s1.equals(this.name) ? Matcher.FAIL : super.descend(s, s1);
    }
}

