package org.apache.tika.sax.xpath;

import j..util.Objects;

public class NamedAttributeMatcher extends Matcher {
    private final String name;
    private final String namespace;

    public NamedAttributeMatcher(String s, String s1) {
        this.namespace = s;
        this.name = s1;
    }

    // 去混淆评级： 低(20)
    @Override  // org.apache.tika.sax.xpath.Matcher
    public boolean matchesAttribute(String s, String s1) {
        return Objects.equals(s, this.namespace) && s1.equals(this.name);
    }
}

