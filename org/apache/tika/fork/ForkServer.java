package org.apache.tika.fork;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.NotSerializableException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import org.apache.tika.exception.TikaException;

class ForkServer implements Runnable {
    public static final byte CALL = 1;
    public static final byte DONE = 0;
    public static final byte ERROR = -1;
    public static final byte FAILED_TO_START = 5;
    public static final byte INIT_LOADER_PARSER = 7;
    public static final byte INIT_PARSER_FACTORY_FACTORY = 6;
    public static final byte INIT_PARSER_FACTORY_FACTORY_LOADER = 8;
    public static final byte PING = 2;
    public static final byte READY = 4;
    public static final byte RESOURCE = 3;
    private final boolean active;
    private ClassLoader classLoader;
    private final DataInputStream input;
    private final Object[] lock;
    private final DataOutputStream output;
    private Object parser;
    private boolean parsing;
    private long serverParserTimeoutMillis;
    private long serverPulseMillis;
    private long serverWaitTimeoutMillis;
    private long since;

    public ForkServer(InputStream inputStream0, OutputStream outputStream0, long v, long v1, long v2) {
        this.lock = new Object[0];
        this.active = true;
        this.serverPulseMillis = 5000L;
        this.serverParserTimeoutMillis = 60000L;
        this.serverWaitTimeoutMillis = 60000L;
        this.parsing = false;
        this.input = new DataInputStream(inputStream0);
        this.output = new DataOutputStream(outputStream0);
        this.serverPulseMillis = v;
        this.serverParserTimeoutMillis = v1;
        this.serverWaitTimeoutMillis = v2;
        this.parsing = false;
        this.since = System.currentTimeMillis();
    }

    private void call(ClassLoader classLoader0, Object object0) {
        synchronized(this.lock) {
            this.parsing = true;
            this.since = System.currentTimeMillis();
        }
        try {
            Method method0 = this.getMethod(object0, this.input.readUTF());
            Class[] arr_class = method0.getParameterTypes();
            Object[] arr_object = new Object[arr_class.length];
            for(int v1 = 0; v1 < arr_class.length; ++v1) {
                arr_object[v1] = this.readObject(classLoader0);
            }
            try {
                method0.invoke(object0, arr_object);
                this.output.write(0);
            }
            catch(InvocationTargetException invocationTargetException0) {
                this.output.write(-1);
                Throwable throwable0 = invocationTargetException0.getCause();
                try {
                    ForkObjectInputStream.sendObject(throwable0, this.output);
                }
                catch(NotSerializableException unused_ex) {
                    TikaException tikaException0 = new TikaException(throwable0.getMessage());
                    tikaException0.setStackTrace(throwable0.getStackTrace());
                    ForkObjectInputStream.sendObject(tikaException0, this.output);
                }
            }
        }
        finally {
            synchronized(this.lock) {
                this.parsing = false;
                this.since = System.currentTimeMillis();
            }
        }
    }

    private Method getMethod(Object object0, String s) {
        for(Class class0 = object0.getClass(); class0 != null; class0 = class0.getSuperclass()) {
            Class[] arr_class = class0.getInterfaces();
            for(int v = 0; v < arr_class.length; ++v) {
                Method[] arr_method = arr_class[v].getMethods();
                for(int v1 = 0; v1 < arr_method.length; ++v1) {
                    Method method0 = arr_method[v1];
                    if(s.equals(method0.getName())) {
                        return method0;
                    }
                }
            }
        }
        return null;
    }

    private void initializeParserAndLoader() {
        this.output.writeByte(4);
        this.output.flush();
        int v = this.input.read();
        if(v != -1) {
            Class class0 = ForkServer.class;
            Object object0 = this.readObject(class0.getClassLoader());
            switch(v) {
                case 6: {
                    if(!(object0 instanceof ParserFactoryFactory)) {
                        throw new IllegalArgumentException("Expecting only one object of class ParserFactoryFactory");
                    }
                    this.classLoader = class0.getClassLoader();
                    this.parser = ((ParserFactoryFactory)object0).build().build();
                    this.output.writeByte(4);
                    this.output.flush();
                    return;
                }
                case 7: {
                    if(!(object0 instanceof ClassLoader)) {
                        throw new IllegalArgumentException("Expecting ClassLoader followed by a Parser");
                    }
                    this.classLoader = (ClassLoader)object0;
                    Thread.currentThread().setContextClassLoader(this.classLoader);
                    this.parser = this.readObject(this.classLoader);
                    this.output.writeByte(4);
                    this.output.flush();
                    return;
                }
                case 8: {
                    if(!(object0 instanceof ParserFactoryFactory)) {
                        throw new IllegalStateException("Expecing ParserFactoryFactory followed by a class loader");
                    }
                    this.parser = ((ParserFactoryFactory)object0).build().build();
                    this.classLoader = (ClassLoader)this.readObject(class0.getClassLoader());
                    Thread.currentThread().setContextClassLoader(this.classLoader);
                    this.output.writeByte(4);
                    this.output.flush();
                    return;
                }
                default: {
                    this.output.writeByte(4);
                    this.output.flush();
                    return;
                }
            }
        }
        throw new TikaException("eof! pipe closed?!");
    }

    public static void main(String[] arr_s) {
        long v = Long.parseLong(arr_s[0]);
        long v1 = Long.parseLong(arr_s[1]);
        long v2 = Long.parseLong(arr_s[2]);
        URL.setURLStreamHandlerFactory(new MemoryURLStreamHandlerFactory());
        ForkServer forkServer0 = new ForkServer(System.in, System.out, v, v1, v2);
        System.setIn(new ByteArrayInputStream(new byte[0]));
        System.setOut(System.err);
        Thread thread0 = new Thread(forkServer0, "Tika Watchdog");
        thread0.setDaemon(true);
        thread0.start();
        forkServer0.processRequests();
    }

    public void processRequests() {
        try {
            this.initializeParserAndLoader();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            System.err.flush();
            try {
                this.output.writeByte(5);
                this.output.flush();
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
                System.err.flush();
            }
            return;
        }
    alab1:
        while(true) {
            try {
            label_12:
                switch(this.input.read()) {
                    case -1: {
                        break alab1;
                    }
                    case 1: {
                        this.call(this.classLoader, this.parser);
                        this.output.flush();
                        goto label_12;
                    }
                    case 2: {
                        this.output.writeByte(2);
                        this.output.flush();
                        goto label_12;
                    }
                    default: {
                        throw new IllegalStateException("Unexpected request");
                    }
                }
            }
            catch(Throwable throwable1) {
            }
            throwable1.printStackTrace();
            break;
        }
        System.err.flush();
    }

    private Object readObject(ClassLoader classLoader0) {
        Object object0 = ForkObjectInputStream.readObject(this.input, classLoader0);
        if(object0 instanceof ForkProxy) {
            ((ForkProxy)object0).init(this.input, this.output);
        }
        this.output.writeByte(0);
        this.output.flush();
        return object0;
    }

    @Override
    public void run() {
        try {
            while(true) {
                Object[] arr_object = this.lock;
                synchronized(arr_object) {
                    long v = System.currentTimeMillis() - this.since;
                    boolean z = this.parsing;
                    if(z && v > this.serverParserTimeoutMillis) {
                    }
                    else if(z || (this.serverWaitTimeoutMillis <= 0L || v <= this.serverWaitTimeoutMillis)) {
                        goto label_11;
                    }
                    System.exit(0);
                    return;
                }
            label_11:
                Thread.sleep(this.serverPulseMillis);
            }
        }
        catch(InterruptedException unused_ex) {
        }
    }
}

