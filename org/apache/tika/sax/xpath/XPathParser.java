package org.apache.tika.sax.xpath;

import java.util.HashMap;
import java.util.Map;

public class XPathParser {
    private final Map prefixes;

    public XPathParser() {
        this.prefixes = new HashMap();
    }

    public XPathParser(String s, String s1) {
        this.prefixes = new HashMap();
        this.addPrefix(s, s1);
    }

    public void addPrefix(String s, String s1) {
        this.prefixes.put(s, s1);
    }

    public Matcher parse(String s) {
        String s1 = null;
        if(s.equals("/text()")) {
            return TextMatcher.INSTANCE;
        }
        if(s.equals("/node()")) {
            return NodeMatcher.INSTANCE;
        }
        if(!s.equals("/descendant::node()") && !s.equals("/descendant:node()")) {
            if(s.equals("/@*")) {
                return AttributeMatcher.INSTANCE;
            }
            if(s.isEmpty()) {
                return ElementMatcher.INSTANCE;
            }
            if(s.startsWith("/@")) {
                String s2 = s.substring(2);
                int v = s2.indexOf(58);
                if(v != -1) {
                    s1 = s2.substring(0, v);
                    s2 = s2.substring(v + 1);
                }
                return this.prefixes.containsKey(s1) ? new NamedAttributeMatcher(((String)this.prefixes.get(s1)), s2) : Matcher.FAIL;
            }
            if(s.startsWith("/*")) {
                return new ChildMatcher(this.parse(s.substring(2)));
            }
            if(s.startsWith("///")) {
                return Matcher.FAIL;
            }
            if(s.startsWith("//")) {
                return new SubtreeMatcher(this.parse(s.substring(1)));
            }
            if(s.startsWith("/")) {
                int v1 = s.indexOf(0x2F, 1) == -1 ? s.length() : s.indexOf(0x2F, 1);
                String s3 = s.substring(1, v1);
                int v2 = s3.indexOf(58);
                if(v2 != -1) {
                    s1 = s3.substring(0, v2);
                    s3 = s3.substring(v2 + 1);
                }
                return this.prefixes.containsKey(s1) ? new NamedElementMatcher(((String)this.prefixes.get(s1)), s3, this.parse(s.substring(v1))) : Matcher.FAIL;
            }
            return Matcher.FAIL;
        }
        ChildMatcher childMatcher0 = new ChildMatcher(new SubtreeMatcher(NodeMatcher.INSTANCE));
        return new CompositeMatcher(TextMatcher.INSTANCE, childMatcher0);
    }
}

