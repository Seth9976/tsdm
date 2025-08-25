package org.apache.tika.fork;

import Z2.c;
import d2.b;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.NotSerializableException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.zip.ZipEntry;
import jeb.synthetic.TWR;
import org.apache.tika.detect.a;
import org.apache.tika.exception.TikaException;
import org.apache.tika.sax.AbstractRecursiveParserWrapperHandler;
import org.apache.tika.sax.RecursiveParserWrapperHandler;
import org.apache.tika.utils.ProcessUtils;
import org.xml.sax.ContentHandler;

class ForkClient {
    private static final AtomicInteger CLIENT_COUNTER;
    private volatile int filesProcessed;
    private final int id;
    private final DataInputStream input;
    private final File jar;
    private final ClassLoader loader;
    private final DataOutputStream output;
    private final Process process;
    private final List resources;

    static {
        ForkClient.CLIENT_COUNTER = new AtomicInteger(0);
    }

    public ForkClient(ClassLoader classLoader0, Object object0, List list0, TimeoutLimits timeoutLimits0) {
        ArrayList arrayList0 = new ArrayList();
        this.resources = arrayList0;
        this.id = ForkClient.CLIENT_COUNTER.incrementAndGet();
        this.filesProcessed = 0;
        try {
            this.loader = classLoader0;
            File file0 = ForkClient.createBootstrapJar();
            this.jar = file0;
            ProcessBuilder processBuilder0 = new ProcessBuilder(new String[0]);
            ArrayList arrayList1 = new ArrayList(list0);
            arrayList1.add("-jar");
            arrayList1.add(file0.getPath());
            arrayList1.add(Long.toString(timeoutLimits0.getPulseMS()));
            arrayList1.add(Long.toString(timeoutLimits0.getParseTimeoutMS()));
            arrayList1.add(Long.toString(timeoutLimits0.getWaitTimeoutMS()));
            processBuilder0.command(arrayList1);
            a.q(processBuilder0);
            Process process0 = processBuilder0.start();
            this.process = process0;
            DataOutputStream dataOutputStream0 = new DataOutputStream(process0.getOutputStream());
            this.output = dataOutputStream0;
            this.input = new DataInputStream(process0.getInputStream());
            this.waitForStartBeacon();
            dataOutputStream0.writeByte(7);
            dataOutputStream0.flush();
            this.sendObject(classLoader0, arrayList0);
            this.sendObject(object0, arrayList0);
            this.waitForStartBeacon();
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(this, throwable0);
            throw throwable0;
        }
    }

    public ForkClient(Path path0, ParserFactoryFactory parserFactoryFactory0, ClassLoader classLoader0, List list0, TimeoutLimits timeoutLimits0) {
        ArrayList arrayList0 = new ArrayList();
        this.resources = arrayList0;
        this.id = ForkClient.CLIENT_COUNTER.incrementAndGet();
        this.filesProcessed = 0;
        this.jar = null;
        this.loader = null;
        ProcessBuilder processBuilder0 = new ProcessBuilder(new String[0]);
        ArrayList arrayList1 = new ArrayList(list0);
        arrayList1.add("-cp");
        String s = path0.toAbsolutePath().toString();
        arrayList1.add(ProcessUtils.escapeCommandLine((s.endsWith("/") ? s + "/" : s + "/*")));
        arrayList1.add("org.apache.tika.fork.ForkServer");
        arrayList1.add(Long.toString(timeoutLimits0.getPulseMS()));
        arrayList1.add(Long.toString(timeoutLimits0.getParseTimeoutMS()));
        arrayList1.add(Long.toString(timeoutLimits0.getWaitTimeoutMS()));
        processBuilder0.command(arrayList1);
        a.q(processBuilder0);
        try {
            Process process0 = processBuilder0.start();
            this.process = process0;
            DataOutputStream dataOutputStream0 = new DataOutputStream(process0.getOutputStream());
            this.output = dataOutputStream0;
            this.input = new DataInputStream(process0.getInputStream());
            this.waitForStartBeacon();
            if(classLoader0 == null) {
                dataOutputStream0.writeByte(6);
            }
            else {
                dataOutputStream0.writeByte(8);
            }
            dataOutputStream0.flush();
            this.sendObject(parserFactoryFactory0, arrayList0);
            if(classLoader0 != null) {
                this.sendObject(classLoader0, arrayList0);
            }
            this.waitForStartBeacon();
            return;
        }
        catch(Throwable throwable0) {
        }
        try {
            throwable0.printStackTrace();
            throw throwable0;
        }
        catch(Throwable throwable1) {
            TWR.safeClose$NT(this, throwable1);
            throw throwable1;
        }
    }

    public ForkClient(Path path0, ParserFactoryFactory parserFactoryFactory0, List list0, TimeoutLimits timeoutLimits0) {
        this(path0, parserFactoryFactory0, null, list0, timeoutLimits0);
    }

    public Throwable call(String s, Object[] arr_object) {
        synchronized(this) {
            ++this.filesProcessed;
            ArrayList arrayList0 = new ArrayList(this.resources);
            this.output.writeByte(1);
            this.output.writeUTF(s);
            for(int v1 = 0; v1 < arr_object.length; ++v1) {
                this.sendObject(arr_object[v1], arrayList0);
            }
            return this.waitForResponse(arrayList0);
        }
    }

    public void close() {
        synchronized(this) {
            try {
                DataOutputStream dataOutputStream0 = this.output;
                if(dataOutputStream0 != null) {
                    dataOutputStream0.close();
                }
                DataInputStream dataInputStream0 = this.input;
                if(dataInputStream0 != null) {
                    dataInputStream0.close();
                }
            }
            catch(IOException unused_ex) {
            }
        }
        Process process0 = this.process;
        if(process0 != null) {
            process0.destroyForcibly();
            try {
                this.process.waitFor();
            }
            catch(InterruptedException unused_ex) {
            }
        }
        File file0 = this.jar;
        if(file0 != null) {
            file0.delete();
        }
    }

    private static File createBootstrapJar() {
        File file0 = a.n(new FileAttribute[0]).toFile();
        try {
            ForkClient.fillBootstrapJar(file0);
            return file0;
        }
        catch(Throwable throwable0) {
            file0.delete();
            throw throwable0;
        }
    }

    private static void fillBootstrapJar(File file0) {
        try(JarOutputStream jarOutputStream0 = new JarOutputStream(new FileOutputStream(file0))) {
            jarOutputStream0.putNextEntry(new ZipEntry("META-INF/MANIFEST.MF"));
            jarOutputStream0.write("Main-Class: org.apache.tika.fork.ForkServer\n".getBytes(StandardCharsets.UTF_8));
            Class[] arr_class = {ForkServer.class, ForkObjectInputStream.class, ForkProxy.class, ClassLoaderProxy.class, MemoryURLConnection.class, MemoryURLStreamHandler.class, MemoryURLStreamHandlerFactory.class, MemoryURLStreamRecord.class, TikaException.class};
            ClassLoader classLoader0 = ForkServer.class.getClassLoader();
            for(int v = 0; true; ++v) {
                if(v >= 9) {
                    break;
                }
                String s = arr_class[v].getName().replace('.', '/');
                InputStream inputStream0 = classLoader0.getResourceAsStream(s + ".class");
                TWR.declareResource(inputStream0);
                TWR.useResource$NT(inputStream0);
                jarOutputStream0.putNextEntry(new JarEntry(s + ".class"));
                c.b(inputStream0, jarOutputStream0);
            }
        }
    }

    public int getFilesProcessed() {
        return this.filesProcessed;
    }

    public int getId() {
        return this.id;
    }

    public boolean ping() {
        synchronized(this) {
            boolean z = false;
            try {
                this.output.writeByte(2);
                this.output.flush();
                if(this.input.read() == 2) {
                    z = true;
                }
                return z;
            }
            catch(IOException unused_ex) {
                return false;
            }
        }
    }

    private void sendObject(Object object0, List list0) {
        int v = list0.size();
        if(object0 instanceof InputStream) {
            list0.add(new InputStreamResource(((InputStream)object0)));
            object0 = new InputStreamProxy(v);
        }
        else if(object0 instanceof RecursiveParserWrapperHandler) {
            list0.add(new RecursiveMetadataContentHandlerResource(((RecursiveParserWrapperHandler)object0)));
            object0 = new RecursiveMetadataContentHandlerProxy(v, ((RecursiveParserWrapperHandler)object0).getContentHandlerFactory());
        }
        else if(object0 instanceof ContentHandler && !(object0 instanceof AbstractRecursiveParserWrapperHandler)) {
            list0.add(new ContentHandlerResource(((ContentHandler)object0)));
            object0 = new ContentHandlerProxy(v);
        }
        else if(object0 instanceof ClassLoader) {
            list0.add(new ClassLoaderResource(((ClassLoader)object0)));
            object0 = new ClassLoaderProxy(v);
        }
        try {
            ForkObjectInputStream.sendObject(object0, this.output);
        }
        catch(NotSerializableException notSerializableException0) {
            throw new TikaException(b.e("Unable to serialize ", object0.getClass().getSimpleName(), " to pass to the Forked Parser"), notSerializableException0);
        }
        this.waitForResponse(list0);
    }

    private Throwable waitForResponse(List list0) {
        this.output.flush();
        while(!Thread.currentThread().isInterrupted()) {
            int v = this.input.read();
            switch(v) {
                case -1: {
                    throw new IOException("Lost connection to a forked server process");
                }
                case 3: {
                    ((ForkResource)list0.get(this.input.readUnsignedByte())).process(this.input, this.output);
                    continue;
                }
                default: {
                    if(((byte)v) == -1) {
                        try {
                            return (Throwable)ForkObjectInputStream.readObject(this.input, this.loader);
                        }
                        catch(ClassNotFoundException classNotFoundException0) {
                            throw new IOException("Unable to deserialize an exception", classNotFoundException0);
                        }
                    }
                    return null;
                }
            }
        }
        throw new IOException(new InterruptedException());
    }

    private void waitForStartBeacon() {
        while(true) {
            int v = this.input.read();
            if(((byte)v) == 4) {
                return;
            }
            if(((byte)v) == 5) {
                break;
            }
            if(v == -1) {
                throw new IOException("EOF while waiting for start beacon");
            }
        }
        throw new IOException("Server had a catastrophic initialization failure");
    }
}

