package org.apache.tika.mime;

import d3.g;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.tika.Tika;
import org.apache.tika.detect.Detector;
import org.apache.tika.detect.TextDetector;
import org.apache.tika.detect.XmlRootExtractor;
import org.apache.tika.metadata.Metadata;

public final class MimeTypes implements Serializable, Detector {
    private static final Map CLASSLOADER_SPECIFIC_DEFAULT_TYPES = null;
    private static MimeTypes DEFAULT_TYPES = null;
    public static final String OCTET_STREAM = "application/octet-stream";
    public static final String PLAIN_TEXT = "text/plain";
    public static final String XML = "application/xml";
    private final MimeType htmlMimeType;
    private final List magics;
    private final Patterns patterns;
    private final MediaTypeRegistry registry;
    private final MimeType rootMimeType;
    private final List rootMimeTypeL;
    private static final long serialVersionUID = 0xED40C51A9B44D014L;
    private final MimeType textMimeType;
    private final Map types;
    private final MimeType xmlMimeType;
    private final List xmls;

    static {
        MimeTypes.CLASSLOADER_SPECIFIC_DEFAULT_TYPES = new HashMap();
        MimeTypes.DEFAULT_TYPES = null;
    }

    public MimeTypes() {
        MediaTypeRegistry mediaTypeRegistry0 = new MediaTypeRegistry();
        this.registry = mediaTypeRegistry0;
        this.types = new HashMap();
        this.patterns = new Patterns(mediaTypeRegistry0);
        this.magics = new ArrayList();
        this.xmls = new ArrayList();
        MimeType mimeType0 = new MimeType(MediaType.OCTET_STREAM);
        this.rootMimeType = mimeType0;
        MimeType mimeType1 = new MimeType(MediaType.TEXT_PLAIN);
        this.textMimeType = mimeType1;
        this.htmlMimeType = new MimeType(MediaType.TEXT_HTML);
        MimeType mimeType2 = new MimeType(MediaType.APPLICATION_XML);
        this.xmlMimeType = mimeType2;
        this.rootMimeTypeL = Collections.singletonList(mimeType0);
        this.add(mimeType0);
        this.add(mimeType1);
        this.add(mimeType2);
    }

    public void add(MimeType mimeType0) {
        this.registry.addType(mimeType0.getType());
        this.types.put(mimeType0.getType(), mimeType0);
        if(mimeType0.hasMagic()) {
            List list0 = mimeType0.getMagics();
            this.magics.addAll(list0);
        }
        if(mimeType0.hasRootXML()) {
            this.xmls.add(mimeType0);
        }
    }

    public void addAlias(MimeType mimeType0, MediaType mediaType0) {
        synchronized(this) {
            this.registry.addAlias(mimeType0.getType(), mediaType0);
        }
    }

    public void addPattern(MimeType mimeType0, String s) {
        this.addPattern(mimeType0, s, false);
    }

    public void addPattern(MimeType mimeType0, String s, boolean z) {
        this.patterns.add(s, z, mimeType0);
    }

    private List applyHint(List list0, MimeType mimeType0) {
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                if(mimeType0.equals(((MimeType)object0)) || this.registry.isSpecializationOf(mimeType0.getType(), ((MimeType)object0).getType())) {
                    return Collections.singletonList(mimeType0);
                }
                if(false) {
                    break;
                }
            }
            return list0;
        }
        return Collections.singletonList(mimeType0);
    }

    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        boolean z;
        URI uRI0;
        List list0;
        String s = null;
        if(inputStream0 == null) {
            list0 = null;
        }
        else {
            inputStream0.mark(0x10000);
            try {
                list0 = this.getMimeType(this.readMagicHeader(inputStream0));
            }
            finally {
                inputStream0.reset();
            }
        }
        String s1 = metadata0.get("resourceName");
        if(s1 != null) {
            try {
                uRI0 = new URI(s1);
                String s2 = uRI0.getScheme();
                if(s2 == null || !s2.startsWith("http")) {
                    goto label_20;
                }
                else {
                    z = true;
                }
                goto label_21;
            }
            catch(URISyntaxException unused_ex) {
                z = false;
                goto label_27;
            }
            z = true;
            goto label_21;
        label_20:
            z = false;
            try {
            label_21:
                String s3 = uRI0.getPath();
                if(s3 != null) {
                    int v1 = s3.lastIndexOf(0x2F);
                    if(v1 + 1 < s3.length()) {
                        s = s3.substring(v1 + 1);
                    }
                }
                s1 = s;
            }
            catch(URISyntaxException unused_ex) {
            }
        label_27:
            if(s1 != null) {
                MimeType mimeType0 = this.getMimeType(s1);
                if(!z || !mimeType0.isInterpreted()) {
                    list0 = this.applyHint(list0, mimeType0);
                }
            }
        }
        String s4 = metadata0.get("Content-Type");
        if(s4 != null) {
            try {
                list0 = this.applyHint(list0, this.forName(s4));
            }
            catch(MimeTypeException unused_ex) {
            }
        }
        return list0 == null || list0.isEmpty() ? MediaType.OCTET_STREAM : ((MimeType)list0.get(0)).getType();
    }

    public MimeType forName(String s) {
        MediaType mediaType0 = MediaType.parse(s);
        if(mediaType0 == null) {
            throw new MimeTypeException("Invalid media type name: " + s);
        }
        MediaType mediaType1 = this.registry.normalize(mediaType0);
        MimeType mimeType0 = (MimeType)this.types.get(mediaType1);
        if(mimeType0 == null) {
            synchronized(this) {
                MimeType mimeType1 = (MimeType)this.types.get(mediaType1);
                if(mimeType1 == null) {
                    mimeType1 = new MimeType(mediaType0);
                    this.add(mimeType1);
                    this.types.put(mediaType0, mimeType1);
                }
                return mimeType1;
            }
        }
        return mimeType0;
    }

    public static MimeTypes getDefaultMimeTypes() {
        synchronized(MimeTypes.class) {
            return MimeTypes.getDefaultMimeTypes(null);
        }
    }

    public static MimeTypes getDefaultMimeTypes(ClassLoader classLoader0) {
        synchronized(MimeTypes.class) {
            MimeTypes mimeTypes0 = classLoader0 == null ? MimeTypes.DEFAULT_TYPES : ((MimeTypes)MimeTypes.CLASSLOADER_SPECIFIC_DEFAULT_TYPES.get(classLoader0));
            if(mimeTypes0 == null) {
                try {
                    mimeTypes0 = MimeTypesFactory.create("tika-mimetypes.xml", "custom-mimetypes.xml", classLoader0);
                }
                catch(MimeTypeException mimeTypeException0) {
                    throw new RuntimeException("Unable to parse the default media type registry", mimeTypeException0);
                }
                catch(IOException iOException0) {
                    throw new RuntimeException("Unable to read the default media type registry", iOException0);
                }
                if(classLoader0 == null) {
                    MimeTypes.DEFAULT_TYPES = mimeTypes0;
                }
                else {
                    MimeTypes.CLASSLOADER_SPECIFIC_DEFAULT_TYPES.put(classLoader0, mimeTypes0);
                }
            }
            return mimeTypes0;
        }
    }

    public MediaTypeRegistry getMediaTypeRegistry() {
        return this.registry;
    }

    public List getMimeType(byte[] arr_b) {
        if(arr_b != null) {
            if(arr_b.length == 0) {
                return this.rootMimeTypeL;
            }
            List list0 = new ArrayList(1);
            int v = -1;
            for(Object object0: this.magics) {
                Magic magic0 = (Magic)object0;
                if(v > 0 && v > magic0.getPriority()) {
                    break;
                }
                if(magic0.eval(arr_b)) {
                    ((ArrayList)list0).add(magic0.getType());
                    v = magic0.getPriority();
                }
            }
            if(!((ArrayList)list0).isEmpty()) {
                int v1 = 0;
                while(v1 < ((ArrayList)list0).size()) {
                    MimeType mimeType0 = (MimeType)((ArrayList)list0).get(v1);
                    if("application/xml".equals(mimeType0.getName()) || "text/html".equals(mimeType0.getName())) {
                        QName qName0 = new XmlRootExtractor().extractRootElement(arr_b);
                        if(qName0 != null) {
                            for(Object object1: this.xmls) {
                                MimeType mimeType1 = (MimeType)object1;
                                if(mimeType1.matchesXML(qName0.getNamespaceURI(), qName0.getLocalPart())) {
                                    ((ArrayList)list0).set(v1, mimeType1);
                                    break;
                                }
                            }
                        }
                        else if("application/xml".equals(mimeType0.getName())) {
                            for(Object object2: this.magics) {
                                if(!((Magic)object2).getType().equals(this.htmlMimeType) || !((Magic)object2).eval(arr_b)) {
                                    continue;
                                }
                                ((ArrayList)list0).set(v1, this.htmlMimeType);
                                goto label_36;
                            }
                            ((ArrayList)list0).set(v1, this.textMimeType);
                        }
                    }
                label_36:
                    ++v1;
                }
                return list0;
            }
            try {
                TextDetector textDetector0 = new TextDetector(0x10000);
                g g0 = new g();  // 初始化器: La3/d;-><init>()V
                g0.X(arr_b);
                return Collections.singletonList(this.forName(textDetector0.detect(g0.W(), new Metadata()).toString()));
            }
            catch(Exception unused_ex) {
                return this.rootMimeTypeL;
            }
        }
        throw new IllegalArgumentException("Data is missing");
    }

    @Deprecated
    public MimeType getMimeType(File file0) {
        return this.forName(new Tika(this).detect(file0));
    }

    @Deprecated
    public MimeType getMimeType(String s) {
        MimeType mimeType0 = this.patterns.matches(s);
        if(mimeType0 != null) {
            return mimeType0;
        }
        MimeType mimeType1 = this.patterns.matches(s.toLowerCase(Locale.ENGLISH));
        return mimeType1 == null ? this.rootMimeType : mimeType1;
    }

    public int getMinLength() [...] // Inlined contents

    public MimeType getRegisteredMimeType(String s) {
        MediaType mediaType0 = MediaType.parse(s);
        if(mediaType0 == null) {
            throw new MimeTypeException("Invalid media type name: " + s);
        }
        MediaType mediaType1 = this.registry.normalize(mediaType0);
        MimeType mimeType0 = (MimeType)this.types.get(mediaType1);
        if(mimeType0 != null) {
            return mimeType0;
        }
        if(mediaType1.hasParameters()) {
            MediaType mediaType2 = mediaType1.getBaseType();
            return (MimeType)this.types.get(mediaType2);
        }
        return null;
    }

    public void init() {
        for(Object object0: this.types.values()) {
            MimeType mimeType0 = (MimeType)object0;
            List list0 = mimeType0.getMagics();
            this.magics.addAll(list0);
            if(mimeType0.hasRootXML()) {
                this.xmls.add(mimeType0);
            }
        }
        Collections.sort(this.magics);
        Collections.sort(this.xmls);
    }

    public byte[] readMagicHeader(InputStream inputStream0) {
        if(inputStream0 == null) {
            throw new IllegalArgumentException("InputStream is missing");
        }
        byte[] arr_b = new byte[0x10000];
        int v = inputStream0.read(arr_b);
        int v1 = 0;
        while(v != -1) {
            v1 += v;
            if(v1 == 0x10000) {
                return arr_b;
            }
            v = inputStream0.read(arr_b, v1, 0x10000 - v1);
        }
        byte[] arr_b1 = new byte[v1];
        System.arraycopy(arr_b, 0, arr_b1, 0, v1);
        return arr_b1;
    }

    public void setSuperType(MimeType mimeType0, MediaType mediaType0) {
        synchronized(this) {
            this.registry.addSuperType(mimeType0.getType(), mediaType0);
        }
    }
}

