package org.apache.tika.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexUtils {
    private static final Pattern LINKS_PATTERN = null;
    private static final String LINKS_REGEX = "([A-Za-z][A-Za-z0-9+.-]{1,120}:[A-Za-z0-9/](([A-Za-z0-9$_.+!*,;/?:@&~=-])|%[A-Fa-f0-9]{2}){1,333}(#([a-zA-Z0-9][a-zA-Z0-9$_.+!*,;/?:@&~=%-]{0,1000}))?)";

    static {
        RegexUtils.LINKS_PATTERN = Pattern.compile("([A-Za-z][A-Za-z0-9+.-]{1,120}:[A-Za-z0-9/](([A-Za-z0-9$_.+!*,;/?:@&~=-])|%[A-Fa-f0-9]{2}){1,333}(#([a-zA-Z0-9][a-zA-Z0-9$_.+!*,;/?:@&~=%-]{0,1000}))?)", 10);
    }

    public static List extractLinks(String s) {
        if(s != null && !s.isEmpty()) {
            List list0 = new ArrayList();
            Matcher matcher0 = RegexUtils.LINKS_PATTERN.matcher(s);
            while(matcher0.find()) {
                ((ArrayList)list0).add(matcher0.group());
            }
            return list0;
        }
        return Collections.EMPTY_LIST;
    }
}

