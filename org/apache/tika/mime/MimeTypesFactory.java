package org.apache.tika.mime;

import j..util.Collection.-EL;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import org.w3c.dom.Document;
import q3.b;
import q3.d;

public class MimeTypesFactory {
    public static final String CUSTOM_MIMES_SYS_PROP = "tika.custom-mimetypes";
    private static final b LOG;

    static {
        MimeTypesFactory.LOG = d.b(MimeTypesFactory.class);
    }

    public static MimeTypes create() {
        return new MimeTypes();
    }

    public static MimeTypes create(InputStream inputStream0) {
        return MimeTypesFactory.create(new InputStream[]{inputStream0});
    }

    public static MimeTypes create(String s) {
        return MimeTypesFactory.create(MimeTypesReader.class.getResource(s));
    }

    public static MimeTypes create(String s, String s1) {
        return MimeTypesFactory.create(s, s1, null);
    }

    public static MimeTypes create(String s, String s1, ClassLoader classLoader0) {
        Class class0 = MimeTypesReader.class;
        if(classLoader0 == null) {
            classLoader0 = class0.getClassLoader();
        }
        URL uRL0 = classLoader0.getResource(d2.b.d(class0.getPackage().getName().replace('.', '/'), "/") + s);
        ArrayList arrayList0 = Collections.list(classLoader0.getResources(s1));
        ArrayList arrayList1 = new ArrayList();
        arrayList1.add(uRL0);
        arrayList1.addAll(arrayList0);
        b b0 = MimeTypesFactory.LOG;
        if(b0.f()) {
            Collection.-EL.stream(arrayList1).forEach(new a(0));
        }
        String s2 = System.getProperty("tika.custom-mimetypes");
        if(s2 != null) {
            File file0 = new File(s2);
            if(!file0.exists()) {
                throw new IOException("Specified custom mimetypes file not found: " + s2);
            }
            arrayList1.add(file0.toURI().toURL());
            if(b0.f()) {
                b0.a(file0.getAbsolutePath(), "Loaded external custom mimetypes file: {}");
                return MimeTypesFactory.create(((URL[])arrayList1.toArray(new URL[0])));
            }
        }
        return MimeTypesFactory.create(((URL[])arrayList1.toArray(new URL[0])));
    }

    public static MimeTypes create(URL uRL0) {
        return MimeTypesFactory.create(new URL[]{uRL0});
    }

    public static MimeTypes create(Document document0) {
        MimeTypes mimeTypes0 = new MimeTypes();
        new MimeTypesReader(mimeTypes0).read(document0);
        mimeTypes0.init();
        return mimeTypes0;
    }

    public static MimeTypes create(InputStream[] arr_inputStream) {
        MimeTypes mimeTypes0 = new MimeTypes();
        MimeTypesReader mimeTypesReader0 = new MimeTypesReader(mimeTypes0);
        for(int v = 0; v < arr_inputStream.length; ++v) {
            mimeTypesReader0.read(arr_inputStream[v]);
        }
        mimeTypes0.init();
        return mimeTypes0;
    }

    public static MimeTypes create(URL[] arr_uRL) {
        InputStream[] arr_inputStream = new InputStream[arr_uRL.length];
        for(int v1 = 0; v1 < arr_uRL.length; ++v1) {
            arr_inputStream[v1] = arr_uRL[v1].openStream();
        }
        try {
            return MimeTypesFactory.create(arr_inputStream);
        }
        finally {
            for(int v = 0; v < arr_uRL.length; ++v) {
                arr_inputStream[v].close();
            }
        }
    }

    private static void lambda$create$0(URL uRL0) {
        MimeTypesFactory.LOG.a(uRL0, "Loaded custom mimes file: {}");
    }
}

