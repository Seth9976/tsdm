package org.apache.tika.mime;

import j..util.DesugarCollections;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MediaType implements Serializable, Comparable {
    static final boolean $assertionsDisabled = false;
    public static final MediaType APPLICATION_XML = null;
    public static final MediaType APPLICATION_ZIP = null;
    private static final Pattern CHARSET_FIRST_PATTERN = null;
    public static final MediaType EMPTY = null;
    public static final MediaType OCTET_STREAM = null;
    private static final Map SIMPLE_TYPES = null;
    private static final Pattern SPECIAL = null;
    private static final Pattern SPECIAL_OR_WHITESPACE = null;
    public static final MediaType TEXT_HTML = null;
    public static final MediaType TEXT_PLAIN = null;
    private static final Pattern TYPE_PATTERN = null;
    private static final String VALID_CHARS = "([^\\c\\(\\)<>@,;:\\\\\"/\\[\\]\\?=\\s]+)";
    private final Map parameters;
    private final int semicolon;
    private static final long serialVersionUID = -3831000556189036392L;
    private final int slash;
    private final String string;

    static {
        MediaType.SPECIAL = Pattern.compile("[\\(\\)<>@,;:\\\\\"/\\[\\]\\?=]");
        MediaType.SPECIAL_OR_WHITESPACE = Pattern.compile("[\\(\\)<>@,;:\\\\\"/\\[\\]\\?=\\s]");
        MediaType.TYPE_PATTERN = Pattern.compile("(?s)\\s*([^\\c\\(\\)<>@,;:\\\\\"/\\[\\]\\?=\\s]+)\\s*/\\s*([^\\c\\(\\)<>@,;:\\\\\"/\\[\\]\\?=\\s]+)\\s*($|;.*)");
        MediaType.CHARSET_FIRST_PATTERN = Pattern.compile("(?is)\\s*(charset\\s*=\\s*[^\\c;\\s]+)\\s*;\\s*([^\\c\\(\\)<>@,;:\\\\\"/\\[\\]\\?=\\s]+)\\s*/\\s*([^\\c\\(\\)<>@,;:\\\\\"/\\[\\]\\?=\\s]+)\\s*");
        MediaType.SIMPLE_TYPES = new HashMap();
        MediaType.OCTET_STREAM = MediaType.parse("application/octet-stream");
        MediaType.EMPTY = MediaType.parse("application/x-empty");
        MediaType.TEXT_PLAIN = MediaType.parse("text/plain");
        MediaType.TEXT_HTML = MediaType.parse("text/html");
        MediaType.APPLICATION_XML = MediaType.parse("application/xml");
        MediaType.APPLICATION_ZIP = MediaType.parse("application/zip");
    }

    private MediaType(String s, int v) {
        this.string = s;
        this.slash = v;
        this.semicolon = s.length();
        this.parameters = Collections.EMPTY_MAP;
    }

    public MediaType(String s, String s1) {
        this(s, s1, Collections.EMPTY_MAP);
    }

    public MediaType(String s, String s1, Map map0) {
        Locale locale0 = Locale.ENGLISH;
        String s2 = s.trim().toLowerCase(locale0);
        String s3 = s1.trim().toLowerCase(locale0);
        int v = s2.length();
        this.slash = v;
        this.semicolon = s3.length() + (v + 1);
        if(map0.isEmpty()) {
            this.parameters = Collections.EMPTY_MAP;
            this.string = s2 + "/" + s3;
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s2);
        stringBuilder0.append('/');
        stringBuilder0.append(s3);
        TreeMap treeMap0 = new TreeMap();
        for(Object object0: map0.entrySet()) {
            treeMap0.put(((String)((Map.Entry)object0).getKey()).trim().toLowerCase(Locale.ENGLISH), ((String)((Map.Entry)object0).getValue()));
        }
        for(Object object1: treeMap0.entrySet()) {
            stringBuilder0.append("; ");
            stringBuilder0.append(((String)((Map.Entry)object1).getKey()));
            stringBuilder0.append("=");
            String s4 = (String)((Map.Entry)object1).getValue();
            if(MediaType.SPECIAL_OR_WHITESPACE.matcher(s4).find()) {
                stringBuilder0.append('\"');
                stringBuilder0.append(MediaType.SPECIAL.matcher(s4).replaceAll("\\\\$0"));
                stringBuilder0.append('\"');
            }
            else {
                stringBuilder0.append(s4);
            }
        }
        this.string = stringBuilder0.toString();
        this.parameters = DesugarCollections.unmodifiableSortedMap(treeMap0);
    }

    public MediaType(MediaType mediaType0, String s, String s1) {
        this(mediaType0, Collections.singletonMap(s, s1));
    }

    public MediaType(MediaType mediaType0, Charset charset0) {
        this(mediaType0, "charset", charset0.name());
    }

    public MediaType(MediaType mediaType0, Map map0) {
        this(mediaType0.getType(), mediaType0.getSubtype(), MediaType.union(mediaType0.parameters, map0));
    }

    public static MediaType application(String s) {
        return MediaType.parse(("application/" + s));
    }

    public static MediaType audio(String s) {
        return MediaType.parse(("audio/" + s));
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((MediaType)object0));
    }

    public int compareTo(MediaType mediaType0) {
        return this.string.compareTo(mediaType0.string);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof MediaType ? this.string.equals(((MediaType)object0).string) : false;
    }

    // 去混淆评级： 低(20)
    public MediaType getBaseType() {
        return this.parameters.isEmpty() ? this : MediaType.parse(this.string.substring(0, this.semicolon));
    }

    public Map getParameters() {
        return this.parameters;
    }

    public String getSubtype() {
        return this.string.substring(this.slash + 1, this.semicolon);
    }

    public String getType() {
        return this.string.substring(0, this.slash);
    }

    public boolean hasParameters() {
        return !this.parameters.isEmpty();
    }

    @Override
    public int hashCode() {
        return this.string.hashCode();
    }

    public static MediaType image(String s) {
        return MediaType.parse(("image/" + s));
    }

    private static boolean isSimpleName(String s) {
        for(int v = 0; v < s.length(); ++v) {
            int v1 = s.charAt(v);
            if(v1 != 43 && v1 != 45 && v1 != 46 && v1 != 0x5F && (0x30 > v1 || v1 > 57) && (97 > v1 || v1 > 0x7A)) {
                return false;
            }
        }
        return s.length() > 0;
    }

    public static MediaType parse(String s) {
        if(s == null) {
            return null;
        }
        Map map0 = MediaType.SIMPLE_TYPES;
        synchronized(map0) {
            MediaType mediaType0 = (MediaType)map0.get(s);
            if(mediaType0 == null) {
                int v1 = s.indexOf(0x2F);
                if(v1 == -1) {
                    return null;
                }
                if(map0.size() < 10000 && MediaType.isSimpleName(s.substring(0, v1)) && MediaType.isSimpleName(s.substring(v1 + 1))) {
                    mediaType0 = new MediaType(s, v1);
                    map0.put(s, mediaType0);
                }
            }
            if(mediaType0 != null) {
                return mediaType0;
            }
        }
        Matcher matcher0 = MediaType.TYPE_PATTERN.matcher(s);
        if(matcher0.matches()) {
            return new MediaType(matcher0.group(1), matcher0.group(2), MediaType.parseParameters(matcher0.group(3)));
        }
        Matcher matcher1 = MediaType.CHARSET_FIRST_PATTERN.matcher(s);
        return matcher1.matches() ? new MediaType(matcher1.group(2), matcher1.group(3), MediaType.parseParameters(matcher1.group(1))) : null;
    }

    private static Map parseParameters(String s) {
        String s2;
        if(s.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        Map map0 = new HashMap();
        while(s.length() > 0) {
            int v = s.indexOf(59);
            String s1 = "";
            if(v == -1) {
                s2 = "";
            }
            else {
                s2 = s.substring(v + 1);
                s = s.substring(0, v);
            }
            int v1 = s.indexOf(61);
            if(v1 != -1) {
                s1 = s.substring(v1 + 1);
                s = s.substring(0, v1);
            }
            String s3 = s.trim();
            if(s3.length() > 0) {
                ((HashMap)map0).put(s3, MediaType.unquote(s1.trim()));
            }
            s = s2;
        }
        return map0;
    }

    public static Set set(String[] arr_s) {
        HashSet hashSet0 = new HashSet();
        for(int v = 0; v < arr_s.length; ++v) {
            MediaType mediaType0 = MediaType.parse(arr_s[v]);
            if(mediaType0 != null) {
                hashSet0.add(mediaType0);
            }
        }
        return DesugarCollections.unmodifiableSet(hashSet0);
    }

    public static Set set(MediaType[] arr_mediaType) {
        HashSet hashSet0 = new HashSet();
        for(int v = 0; v < arr_mediaType.length; ++v) {
            MediaType mediaType0 = arr_mediaType[v];
            if(mediaType0 != null) {
                hashSet0.add(mediaType0);
            }
        }
        return DesugarCollections.unmodifiableSet(hashSet0);
    }

    public static MediaType text(String s) {
        return MediaType.parse(("text/" + s));
    }

    @Override
    public String toString() {
        return this.string;
    }

    private static Map union(Map map0, Map map1) {
        if(map0.isEmpty()) {
            return map1;
        }
        if(map1.isEmpty()) {
            return map0;
        }
        Map map2 = new HashMap();
        ((HashMap)map2).putAll(map0);
        ((HashMap)map2).putAll(map1);
        return map2;
    }

    private static String unquote(String s) {
        while(s.startsWith("\"") || s.startsWith("\'")) {
            s = s.substring(1);
        }
        while(s.endsWith("\"") || s.endsWith("\'")) {
            s = s.substring(0, s.length() - 1);
        }
        return s;
    }

    public static MediaType video(String s) {
        return MediaType.parse(("video/" + s));
    }
}

