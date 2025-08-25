package org.apache.tika.mime;

import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

class Patterns implements Serializable {
    static final class LengthComparator implements Serializable, Comparator {
        private static final long serialVersionUID = 0x7585689E2D60E647L;

        private LengthComparator() {
        }

        public LengthComparator(int v) {
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.compare(((String)object0), ((String)object1));
        }

        public int compare(String s, String s1) {
            int v = s1.length() - s.length();
            return v == 0 ? s.compareTo(s1) : v;
        }
    }

    private final Map extensions;
    private final SortedMap globs;
    private int maxExtensionLength;
    private int minExtensionLength;
    private final Map names;
    private final MediaTypeRegistry registry;
    private static final long serialVersionUID = 0xAFD05DA7A6BB9E5CL;

    public Patterns(MediaTypeRegistry mediaTypeRegistry0) {
        this.names = new HashMap();
        this.extensions = new HashMap();
        this.globs = new TreeMap(new LengthComparator(0));
        this.minExtensionLength = 0x7FFFFFFF;
        this.maxExtensionLength = 0;
        this.registry = mediaTypeRegistry0;
    }

    public void add(String s, MimeType mimeType0) {
        this.add(s, false, mimeType0);
    }

    public void add(String s, boolean z, MimeType mimeType0) {
        if(s == null || mimeType0 == null) {
            throw new IllegalArgumentException("Pattern and/or mime type is missing");
        }
        if(z) {
            this.addGlob(s, mimeType0);
            return;
        }
        if(s.indexOf(42) == -1 && s.indexOf(0x3F) == -1 && s.indexOf(91) == -1) {
            this.addName(s, mimeType0);
            return;
        }
        if(s.startsWith("*") && s.indexOf(42, 1) == -1 && s.indexOf(0x3F) == -1 && s.indexOf(91) == -1) {
            String s1 = s.substring(1);
            this.addExtension(s1, mimeType0);
            mimeType0.addExtension(s1);
            return;
        }
        this.addGlob(this.compile(s), mimeType0);
    }

    private void addExtension(String s, MimeType mimeType0) {
        MimeType mimeType1 = (MimeType)this.extensions.get(s);
        if(mimeType1 != null && !this.registry.isSpecializationOf(mimeType1.getType(), mimeType0.getType())) {
            if(mimeType1 != mimeType0 && !this.registry.isSpecializationOf(mimeType0.getType(), mimeType1.getType())) {
                throw new MimeTypeException("Conflicting extension pattern: " + s);
            }
            return;
        }
        this.extensions.put(s, mimeType0);
        int v = s.length();
        this.minExtensionLength = Math.min(this.minExtensionLength, v);
        this.maxExtensionLength = Math.max(this.maxExtensionLength, v);
    }

    private void addGlob(String s, MimeType mimeType0) {
        MimeType mimeType1 = (MimeType)this.globs.get(s);
        if(mimeType1 != null && !this.registry.isSpecializationOf(mimeType1.getType(), mimeType0.getType())) {
            if(mimeType1 != mimeType0 && !this.registry.isSpecializationOf(mimeType0.getType(), mimeType1.getType())) {
                throw new MimeTypeException("Conflicting glob pattern: " + s);
            }
            return;
        }
        this.globs.put(s, mimeType0);
    }

    private void addName(String s, MimeType mimeType0) {
        MimeType mimeType1 = (MimeType)this.names.get(s);
        if(mimeType1 != null && !this.registry.isSpecializationOf(mimeType1.getType(), mimeType0.getType())) {
            if(mimeType1 != mimeType0 && !this.registry.isSpecializationOf(mimeType0.getType(), mimeType1.getType())) {
                throw new MimeTypeException("Conflicting name pattern: " + s);
            }
            return;
        }
        this.names.put(s, mimeType0);
    }

    private String compile(String s) {
        StringBuilder stringBuilder0 = new StringBuilder("\\A");
        for(int v = 0; v < s.length(); ++v) {
            int v1 = s.charAt(v);
            if(v1 == 0x3F) {
                stringBuilder0.append('.');
            }
            else if(v1 == 42) {
                stringBuilder0.append(".*");
            }
            else {
                if("\\[]^.-$+(){}|".indexOf(v1) != -1) {
                    stringBuilder0.append('\\');
                }
                stringBuilder0.append(((char)v1));
            }
        }
        stringBuilder0.append("\\z");
        return stringBuilder0.toString();
    }

    public MimeType matches(String s) {
        if(s == null) {
            throw new IllegalArgumentException("Name is missing");
        }
        if(this.names.containsKey(s)) {
            return (MimeType)this.names.get(s);
        }
        for(int v = Math.min(this.maxExtensionLength, s.length()); v >= this.minExtensionLength; --v) {
            String s1 = s.substring(s.length() - v);
            if(this.extensions.containsKey(s1)) {
                return (MimeType)this.extensions.get(s1);
            }
        }
        for(Object object0: this.globs.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(s.matches(((String)map$Entry0.getKey()))) {
                return (MimeType)map$Entry0.getValue();
            }
            if(false) {
                break;
            }
        }
        return null;
    }
}

