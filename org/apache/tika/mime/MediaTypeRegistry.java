package org.apache.tika.mime;

import j..util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

public class MediaTypeRegistry implements Serializable {
    private final Map inheritance;
    private final Map registry;
    private static final long serialVersionUID = 0x4160BEAF377AEAB2L;

    public MediaTypeRegistry() {
        this.registry = new ConcurrentHashMap();
        this.inheritance = new HashMap();
    }

    public void addAlias(MediaType mediaType0, MediaType mediaType1) {
        this.registry.put(mediaType1, mediaType0);
    }

    public void addSuperType(MediaType mediaType0, MediaType mediaType1) {
        this.inheritance.put(mediaType0, mediaType1);
    }

    public void addType(MediaType mediaType0) {
        this.registry.put(mediaType0, mediaType0);
    }

    public SortedSet getAliases(MediaType mediaType0) {
        SortedSet sortedSet0 = new TreeSet();
        for(Object object0: this.registry.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(((MediaType)map$Entry0.getValue()).equals(mediaType0) && !((MediaType)map$Entry0.getKey()).equals(mediaType0)) {
                ((TreeSet)sortedSet0).add(((MediaType)map$Entry0.getKey()));
            }
        }
        return sortedSet0;
    }

    public SortedSet getChildTypes(MediaType mediaType0) {
        SortedSet sortedSet0 = new TreeSet();
        for(Object object0: this.inheritance.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(((MediaType)map$Entry0.getValue()).equals(mediaType0)) {
                ((TreeSet)sortedSet0).add(((MediaType)map$Entry0.getKey()));
            }
        }
        return sortedSet0;
    }

    public static MediaTypeRegistry getDefaultRegistry() {
        return MimeTypes.getDefaultMimeTypes().getMediaTypeRegistry();
    }

    public MediaType getSupertype(MediaType mediaType0) {
        if(mediaType0 == null) {
            return null;
        }
        if(this.inheritance.containsKey(mediaType0)) {
            return (MediaType)this.inheritance.get(mediaType0);
        }
        if(mediaType0.hasParameters()) {
            return mediaType0.getBaseType();
        }
        if(mediaType0.getSubtype().endsWith("+xml")) {
            return MediaType.APPLICATION_XML;
        }
        if(mediaType0.getSubtype().endsWith("+zip")) {
            return MediaType.APPLICATION_ZIP;
        }
        if("text".equals(mediaType0.getType())) {
            MediaType mediaType1 = MediaType.TEXT_PLAIN;
            if(!mediaType1.equals(mediaType0)) {
                return mediaType1;
            }
        }
        if(mediaType0.getType().contains("empty")) {
            MediaType mediaType2 = MediaType.EMPTY;
            if(!mediaType2.equals(mediaType0)) {
                return mediaType2;
            }
        }
        return MediaType.OCTET_STREAM.equals(mediaType0) ? null : MediaType.OCTET_STREAM;
    }

    public SortedSet getTypes() {
        return new TreeSet(this.registry.values());
    }

    public boolean isInstanceOf(String s, MediaType mediaType0) {
        return this.isInstanceOf(this.normalize(MediaType.parse(s)), mediaType0);
    }

    // 去混淆评级： 低(20)
    public boolean isInstanceOf(MediaType mediaType0, MediaType mediaType1) {
        return mediaType0 != null && (mediaType0.equals(mediaType1) || this.isSpecializationOf(mediaType0, mediaType1));
    }

    public boolean isSpecializationOf(MediaType mediaType0, MediaType mediaType1) {
        return this.isInstanceOf(this.getSupertype(mediaType0), mediaType1);
    }

    public MediaType normalize(MediaType mediaType0) {
        if(mediaType0 == null) {
            return null;
        }
        MediaType mediaType1 = mediaType0.getBaseType();
        MediaType mediaType2 = (MediaType)this.registry.get(mediaType1);
        if(mediaType2 == null) {
            return mediaType0;
        }
        return mediaType0.hasParameters() ? new MediaType(mediaType2, mediaType0.getParameters()) : mediaType2;
    }
}

