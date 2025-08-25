package org.apache.tika.fork;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import jeb.synthetic.FIN;

class ClassLoaderProxy extends ClassLoader implements ForkProxy {
    private transient DataInputStream input;
    private final Set notFound;
    private transient DataOutputStream output;
    private final int resource;
    private static final long serialVersionUID = -7303109260448540420L;

    public ClassLoaderProxy(int v) {
        this.notFound = new HashSet();
        this.resource = v;
    }

    private void definePackageIfNecessary(String s, Class class0) {
        String s1 = this.toPackageName(s);
        if(s1 != null && this.getDefinedPackage(s1) == null) {
            this.definePackage(s1, null, null, null, null, null, null, null);
        }
    }

    @Override
    public Class findClass(String s) {
        Class class0;
        synchronized(this) {
            try {
                this.output.write(3);
                this.output.write(this.resource);
                this.output.write(1);
                this.output.writeUTF(s.replace('.', '/') + ".class");
                this.output.flush();
                if(!this.input.readBoolean()) {
                    throw new ClassNotFoundException("Unable to find class " + s);
                }
                byte[] arr_b = this.readStream();
                class0 = this.defineClass(s, arr_b, 0, arr_b.length);
                this.definePackageIfNecessary(s, class0);
                return class0;
            }
            catch(IOException iOException0) {
                throw new ClassNotFoundException("Unable to load class " + s, iOException0);
            }
        }
    }

    @Override
    public URL findResource(String s) {
        __monitor_enter(this);
        int v = FIN.finallyOpen$NT();
        if(this.notFound.contains(s)) {
            FIN.finallyCodeBegin$NT(v);
            __monitor_exit(this);
            FIN.finallyCodeEnd$NT(v);
            return null;
        }
        try {
            this.output.write(3);
            this.output.write(this.resource);
            this.output.write(1);
            this.output.writeUTF(s);
            this.output.flush();
            if(this.input.readBoolean()) {
                URL uRL0 = MemoryURLStreamHandler.createURL(this.readStream());
                FIN.finallyExec$NT(v);
                return uRL0;
            }
            this.notFound.add(s);
            FIN.finallyExec$NT(v);
        }
        catch(IOException unused_ex) {
            FIN.finallyExec$NT(v);
        }
        return null;
    }

    @Override
    public Enumeration findResources(String s) {
        synchronized(this) {
            this.output.write(3);
            this.output.write(this.resource);
            this.output.write(2);
            this.output.writeUTF(s);
            this.output.flush();
            ArrayList arrayList0 = new ArrayList();
            while(this.input.readBoolean()) {
                arrayList0.add(MemoryURLStreamHandler.createURL(this.readStream()));
            }
            return Collections.enumeration(arrayList0);
        }
    }

    @Override  // org.apache.tika.fork.ForkProxy
    public void init(DataInputStream dataInputStream0, DataOutputStream dataOutputStream0) {
        this.input = dataInputStream0;
        this.output = dataOutputStream0;
    }

    private byte[] readStream() {
        try(ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream()) {
            byte[] arr_b = new byte[0xFFFF];
            int v;
            while((v = this.input.readUnsignedShort()) > 0) {
                this.input.readFully(arr_b, 0, v);
                byteArrayOutputStream0.write(arr_b, 0, v);
            }
            return byteArrayOutputStream0.toByteArray();
        }
    }

    private String toPackageName(String s) {
        int v = s.lastIndexOf(46);
        return v <= 0 ? null : s.substring(0, v);
    }
}

