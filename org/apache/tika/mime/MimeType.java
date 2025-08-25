package org.apache.tika.mime;

import j..util.DesugarCollections;
import java.io.Serializable;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MimeType implements Serializable, Comparable {
    static class RootXML implements Serializable {
        private String localName;
        private String namespaceURI;
        private static final long serialVersionUID = 5140496601491000730L;
        private MimeType type;

        public RootXML(MimeType mimeType0, String s, String s1) {
            this.type = null;
            this.namespaceURI = null;
            this.localName = null;
            if(this.isEmpty(s) && this.isEmpty(s1)) {
                throw new IllegalArgumentException("Both namespaceURI and localName cannot be empty");
            }
            this.type = mimeType0;
            this.namespaceURI = s;
            this.localName = s1;
        }

        public String getLocalName() {
            return this.localName;
        }

        public String getNameSpaceURI() {
            return this.namespaceURI;
        }

        public MimeType getType() {
            return this.type;
        }

        private boolean isEmpty(String s) {
            return s == null || s.equals("");
        }

        public boolean matches(String s, String s1) {
            if(!this.isEmpty(this.namespaceURI)) {
                if(!this.namespaceURI.equals(s)) {
                    return false;
                }
            }
            else if(!this.isEmpty(s)) {
                return false;
            }
            return this.isEmpty(this.localName) ? this.isEmpty(s1) : this.localName.equals(s1);
        }

        @Override
        public String toString() {
            return this.type + ", " + this.namespaceURI + ", " + this.localName;
        }
    }

    private String acronym;
    private String description;
    private List extensions;
    private boolean isInterpreted;
    private List links;
    private List magics;
    private final int minLength;
    private List rootXML;
    private static final long serialVersionUID = 0x3C7A1FB23F487571L;
    private final MediaType type;
    private String uti;

    public MimeType(MediaType mediaType0) {
        this.minLength = 0;
        this.acronym = "";
        this.uti = "";
        this.links = Collections.EMPTY_LIST;
        this.description = "";
        this.magics = null;
        this.rootXML = null;
        this.extensions = null;
        this.isInterpreted = false;
        if(mediaType0 == null) {
            throw new IllegalArgumentException("Media type name is missing");
        }
        this.type = mediaType0;
    }

    public void addExtension(String s) {
        List list0 = this.extensions;
        if(list0 == null) {
            this.extensions = Collections.singletonList(s);
        }
        else if(list0.size() == 1) {
            this.extensions = new ArrayList(this.extensions);
        }
        if(!this.extensions.contains(s)) {
            this.extensions.add(s);
        }
    }

    public void addLink(URI uRI0) {
        if(uRI0 == null) {
            throw new IllegalArgumentException("Missing Link");
        }
        ArrayList arrayList0 = new ArrayList(this.links.size() + 1);
        arrayList0.addAll(this.links);
        arrayList0.add(uRI0);
        this.links = DesugarCollections.unmodifiableList(arrayList0);
    }

    public void addMagic(Magic magic0) {
        if(magic0 == null) {
            return;
        }
        if(this.magics == null) {
            this.magics = new ArrayList();
        }
        this.magics.add(magic0);
    }

    public void addRootXML(String s, String s1) {
        if(this.rootXML == null) {
            this.rootXML = new ArrayList();
        }
        this.rootXML.add(new RootXML(this, s, s1));
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((MimeType)object0));
    }

    public int compareTo(MimeType mimeType0) {
        return this.type.compareTo(mimeType0.type);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof MimeType ? this.type.equals(((MimeType)object0).type) : false;
    }

    public String getAcronym() {
        return this.acronym;
    }

    public String getDescription() {
        return this.description;
    }

    public String getExtension() {
        return this.extensions == null ? "" : ((String)this.extensions.get(0));
    }

    public List getExtensions() {
        return this.extensions == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(this.extensions);
    }

    public List getLinks() {
        return this.links;
    }

    public List getMagics() {
        return this.magics == null ? Collections.EMPTY_LIST : this.magics;
    }

    public int getMinLength() {
        return 0;
    }

    public String getName() {
        return this.type.toString();
    }

    public MediaType getType() {
        return this.type;
    }

    public String getUniformTypeIdentifier() {
        return this.uti;
    }

    public boolean hasMagic() {
        return this.magics != null;
    }

    public boolean hasRootXML() {
        return this.rootXML != null;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode();
    }

    public boolean isInterpreted() {
        return this.isInterpreted;
    }

    public static boolean isValid(String s) {
        if(s == null) {
            throw new IllegalArgumentException("Name is missing");
        }
        int v = 0;
        boolean z = false;
        while(v < s.length()) {
            int v1 = s.charAt(v);
            if(v1 > 0x20 && v1 < 0x7F) {
                switch(v1) {
                    case 0x2F: {
                        if(!z && v != 0 && v + 1 != s.length()) {
                            z = true;
                            ++v;
                            continue;
                        }
                        return false;
                    }
                    case 34: 
                    case 40: 
                    case 41: 
                    case 44: 
                    case 58: 
                    case 59: 
                    case 60: 
                    case 61: 
                    case 62: 
                    case 0x3F: 
                    case 0x40: 
                    case 91: 
                    case 92: 
                    case 93: {
                        break;
                    }
                    default: {
                        ++v;
                        continue;
                    }
                }
            }
            return false;
        }
        return z;
    }

    public boolean matches(byte[] arr_b) {
        return this.matchesMagic(arr_b);
    }

    public boolean matchesMagic(byte[] arr_b) {
        for(int v = 0; this.magics != null && v < this.magics.size(); ++v) {
            if(((Magic)this.magics.get(v)).eval(arr_b)) {
                return true;
            }
        }
        return false;
    }

    public boolean matchesXML(String s, String s1) {
        List list0 = this.rootXML;
        if(list0 != null) {
            for(Object object0: list0) {
                if(((RootXML)object0).matches(s, s1)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public void setAcronym(String s) {
        if(s == null) {
            throw new IllegalArgumentException("Acronym is missing");
        }
        this.acronym = s;
    }

    public void setDescription(String s) {
        if(s == null) {
            throw new IllegalArgumentException("Description is missing");
        }
        this.description = s;
    }

    public void setInterpreted(boolean z) {
        this.isInterpreted = z;
    }

    public void setUniformTypeIdentifier(String s) {
        if(s == null) {
            throw new IllegalArgumentException("Uniform Type Identifier is missing");
        }
        this.uti = s;
    }

    @Override
    public String toString() {
        return this.type.toString();
    }
}

