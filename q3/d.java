package q3;

import P.i;
import Z.n;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;
import s3.c;
import s3.e;
import s3.f;
import s3.g;
import s3.h;

public abstract class d {
    public static volatile int a;
    public static final c b;
    public static final c c;
    public static final boolean d;
    public static volatile c e;
    public static final String[] f;

    static {
        String s;
        d.b = new c(1);
        d.c = new c(0);
        try {
            s = null;
            s = System.getProperty("slf4j.detectLoggerNameMismatch");
        }
        catch(SecurityException unused_ex) {
        }
        d.d = s == null ? false : s.equalsIgnoreCase("true");
        d.f = new String[]{"2.0"};
    }

    public static ArrayList a() {
        ArrayList arrayList0 = new ArrayList();
        ClassLoader classLoader0 = d.class.getClassLoader();
        String s = System.getProperty("slf4j.provider");
        c c0 = null;
        if(s != null && !s.isEmpty()) {
            try {
                if(i.b(2) >= i.b(s3.d.b)) {
                    s3.d.b().println("SLF4J(I): " + ("Attempting to load provider \"" + s + "\" specified via \"slf4j.provider\" system property"));
                }
                c0 = (c)classLoader0.loadClass(s).getConstructor().newInstance();
            }
            catch(ClassNotFoundException | NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException classNotFoundException0) {
                s3.d.a(("Failed to instantiate the specified SLF4JServiceProvider (" + s + ")"), classNotFoundException0);
            }
            catch(ClassCastException classCastException0) {
                s3.d.a(("Specified SLF4JServiceProvider (" + s + ") does not implement SLF4JServiceProvider interface"), classCastException0);
            }
        }
        if(c0 != null) {
            arrayList0.add(c0);
            return arrayList0;
        }
        Iterator iterator0 = (System.getSecurityManager() == null ? ServiceLoader.load(c.class, classLoader0) : ((ServiceLoader)AccessController.doPrivileged(new q3.c(classLoader0)))).iterator();
        while(iterator0.hasNext()) {
            try {
                Object object0 = iterator0.next();
                arrayList0.add(((c)object0));
            }
            catch(ServiceConfigurationError serviceConfigurationError0) {
                s3.d.b().println("SLF4J(E): " + ("A service provider failed to instantiate:\n" + serviceConfigurationError0.getMessage()));
            }
        }
        return arrayList0;
    }

    public static b b(Class class0) {
        b b0 = d.c(class0.getName());
        if(d.d) {
            g g0 = h.a;
            Class class1 = null;
            if(g0 == null) {
                if(h.b) {
                    g0 = null;
                }
                else {
                    try {
                        g0 = null;
                        g0 = new g();  // 初始化器: Ljava/lang/SecurityManager;-><init>()V
                    }
                    catch(SecurityException unused_ex) {
                    }
                    h.a = g0;
                    h.b = true;
                }
            }
            if(g0 != null) {
                Class[] arr_class = g0.getClassContext();
                int v;
                for(v = 0; v < arr_class.length && !"s3.h".equals(arr_class[v].getName()); ++v) {
                }
                if(v >= arr_class.length || v + 2 >= arr_class.length) {
                    throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
                }
                class1 = arr_class[v + 2];
            }
            if(class1 != null && !class1.isAssignableFrom(class0)) {
                s3.d.c(("Detected logger name mismatch. Given name: \"" + b0.getName() + "\"; computed name: \"" + class1.getName() + "\"."));
                s3.d.c("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
                return b0;
            }
        }
        return b0;
    }

    public static b c(String s) {
        if(d.a == 0) {
            Class class0 = d.class;
            synchronized(class0) {
                if(d.a == 0) {
                    d.a = 1;
                    d.d();
                }
            }
        }
        switch(d.a) {
            case 1: {
                return d.b.a == 0 ? ((n)d.b.b).b(s) : ((f)d.b.b).b(s);
            }
            case 2: {
                throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
            }
            case 3: {
                c c0 = d.e;
                return c0.a == 0 ? ((n)c0.b).b(s) : ((f)c0.b).b(s);
            }
            case 4: {
                return d.c.a == 0 ? ((n)d.c.b).b(s) : ((f)d.c.b).b(s);
            }
            default: {
                throw new IllegalStateException("Unreachable code");
            }
        }
    }

    public static final void d() {
        try {
            ArrayList arrayList0 = d.a();
            d.h(arrayList0);
            if(arrayList0.isEmpty()) {
                d.a = 4;
                s3.d.c("No SLF4J providers were found.");
                s3.d.c("Defaulting to no-operation (NOP) logger implementation");
                s3.d.c("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                try {
                    ClassLoader classLoader0 = d.class.getClassLoader();
                    Enumeration enumeration0 = classLoader0 == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader0.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while(true) {
                        if(!enumeration0.hasMoreElements()) {
                            goto label_23;
                        }
                        linkedHashSet0.add(((URL)enumeration0.nextElement()));
                    }
                }
                catch(IOException iOException0) {
                }
                s3.d.a("Error getting resources from path", iOException0);
            label_23:
                d.g(linkedHashSet0);
            }
            else {
                d.e = (c)arrayList0.get(0);
                d.e.getClass();
                d.e.getClass();
                d.a = 3;
                d.f(arrayList0);
            }
            d.e();
        }
        catch(Exception exception0) {
            d.a = 2;
            s3.d.a("Failed to instantiate SLF4J LoggerFactory", exception0);
            throw new IllegalStateException("Unexpected initialization failure", exception0);
        }
        if(d.a == 3) {
            try {
                if(d.e.a != 0) {
                    throw new UnsupportedOperationException();
                }
                String[] arr_s = d.f;
                boolean z = false;
                for(int v = 0; v < arr_s.length; ++v) {
                    if("2.0.99".startsWith(arr_s[v])) {
                        z = true;
                    }
                }
                if(!z) {
                    s3.d.c(("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(d.f).toString()));
                    s3.d.c("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                }
            }
            catch(Throwable throwable0) {
                s3.d.a("Unexpected problem occurred during version sanity check", throwable0);
            }
        }
    }

    public static void e() {
        c c0 = d.b;
        synchronized(c0) {
            ((f)c0.b).i = true;
            ((f)c0.b).getClass();
            for(Object object0: new ArrayList(((f)c0.b).j.values())) {
                ((e)object0).j = d.c(((e)object0).i);
            }
        }
        LinkedBlockingQueue linkedBlockingQueue0 = ((f)d.b.b).k;
        int v1 = linkedBlockingQueue0.size();
        ArrayList arrayList0 = new ArrayList(0x80);
        int v2 = 0;
        while(true) {
            if(linkedBlockingQueue0.drainTo(arrayList0, 0x80) == 0) {
                ((f)d.b.b).j.clear();
                ((f)d.b.b).k.clear();
                return;
            }
            for(Object object1: arrayList0) {
                r3.b b0 = (r3.b)object1;
                if(b0 != null) {
                    e e0 = b0.b;
                    String s = e0.i;
                    if(e0.j == null) {
                        throw new IllegalStateException("Delegate logger cannot be null at this state.");
                    }
                    if(!(e0.j instanceof s3.b)) {
                        if(!e0.B()) {
                            s3.d.c(s);
                        }
                        else if(e0.x(b0.a) && e0.B()) {
                            try {
                                e0.l.invoke(e0.j, b0);
                            }
                            catch(IllegalAccessException | IllegalArgumentException | InvocationTargetException unused_ex) {
                            }
                        }
                    }
                }
                if(v2 == 0) {
                    if(b0.b.B()) {
                        s3.d.c(("A number (" + v1 + ") of logging calls during the initialization phase have been intercepted and are"));
                        s3.d.c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        s3.d.c("See also https://www.slf4j.org/codes.html#replay");
                    }
                    else if(!(b0.b.j instanceof s3.b)) {
                        s3.d.c("The following set of substitute loggers may have been accessed");
                        s3.d.c("during the initialization phase. Logging calls during this");
                        s3.d.c("phase were not honored. However, subsequent logging calls to these");
                        s3.d.c("loggers will work as normally expected.");
                        s3.d.c("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                ++v2;
            }
            arrayList0.clear();
        }
    }

    public static void f(ArrayList arrayList0) {
        if(arrayList0.isEmpty()) {
            throw new IllegalStateException("No providers were found which is impossible after successful initialization.");
        }
        if(arrayList0.size() > 1) {
            String s = "Actual provider is of type [" + arrayList0.get(0) + "]";
            if(i.b(2) >= i.b(s3.d.b)) {
                s3.d.b().println("SLF4J(I): " + s);
            }
            return;
        }
        String s1 = "Connected with provider of type [" + ((c)arrayList0.get(0)).getClass().getName() + "]";
        if(i.b(1) >= i.b(s3.d.b)) {
            s3.d.b().println("SLF4J(D): " + s1);
        }
    }

    public static void g(LinkedHashSet linkedHashSet0) {
        if(linkedHashSet0.isEmpty()) {
            return;
        }
        s3.d.c("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        for(Object object0: linkedHashSet0) {
            s3.d.c(("Ignoring binding found at [" + ((URL)object0) + "]"));
        }
        s3.d.c("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void h(ArrayList arrayList0) {
        if(arrayList0.size() > 1) {
            s3.d.c("Class path contains multiple SLF4J providers.");
            for(Object object0: arrayList0) {
                s3.d.c(("Found provider [" + ((c)object0) + "]"));
            }
            s3.d.c("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}

