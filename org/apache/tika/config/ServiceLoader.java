package org.apache.tika.config;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.utils.ServiceLoaderUtils;

public class ServiceLoader {
    static class RankedService implements Comparable {
        private final int rank;
        private final Object service;

        public RankedService(Object object0, int v) {
            this.service = object0;
            this.rank = v;
        }

        @Override
        public int compareTo(Object object0) {
            return this.compareTo(((RankedService)object0));
        }

        public int compareTo(RankedService serviceLoader$RankedService0) {
            return serviceLoader$RankedService0.rank - this.rank;
        }

        public boolean isInstanceOf(Class class0) {
            return class0.isAssignableFrom(this.service.getClass());
        }
    }

    private static final Pattern COMMENT;
    private static volatile ClassLoader CONTEXT_CLASS_LOADER;
    private static final Map SERVICES;
    private static final Pattern WHITESPACE;
    private final boolean dynamic;
    private final LoadErrorHandler handler;
    private final InitializableProblemHandler initializableProblemHandler;
    private final ClassLoader loader;

    static {
        ServiceLoader.SERVICES = new HashMap();
        ServiceLoader.COMMENT = Pattern.compile("#.*");
        ServiceLoader.WHITESPACE = Pattern.compile("\\s+");
        ServiceLoader.CONTEXT_CLASS_LOADER = null;
    }

    public ServiceLoader() {
        this(ServiceLoader.getContextClassLoader(), LoadErrorHandler.IGNORE, true);
    }

    public ServiceLoader(ClassLoader classLoader0) {
        this(classLoader0, LoadErrorHandler.IGNORE);
    }

    public ServiceLoader(ClassLoader classLoader0, LoadErrorHandler loadErrorHandler0) {
        this(classLoader0, loadErrorHandler0, false);
    }

    public ServiceLoader(ClassLoader classLoader0, LoadErrorHandler loadErrorHandler0, InitializableProblemHandler initializableProblemHandler0, boolean z) {
        this.loader = classLoader0;
        this.handler = loadErrorHandler0;
        this.initializableProblemHandler = initializableProblemHandler0;
        this.dynamic = z;
    }

    public ServiceLoader(ClassLoader classLoader0, LoadErrorHandler loadErrorHandler0, boolean z) {
        this(classLoader0, loadErrorHandler0, InitializableProblemHandler.WARN, z);
    }

    public static void addService(Object object0, Object object1, int v) {
        synchronized(ServiceLoader.SERVICES) {
            ServiceLoader.SERVICES.put(object0, new RankedService(object1, v));
        }
    }

    private void collectServiceClassNames(URL uRL0, Collection collection0) {
        try(InputStream inputStream0 = uRL0.openStream(); BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, StandardCharsets.UTF_8))) {
            String s;
            while((s = bufferedReader0.readLine()) != null) {
                String s1 = ServiceLoader.COMMENT.matcher(s).replaceFirst("");
                String s2 = ServiceLoader.WHITESPACE.matcher(s1).replaceAll("");
                if(s2.length() > 0) {
                    collection0.add(s2);
                }
            }
        }
    }

    public Enumeration findServiceResources(String s) {
        try {
            return this.loader.getResources(s);
        }
        catch(IOException unused_ex) {
            return Collections.enumeration(Collections.EMPTY_LIST);
        }
    }

    public static ClassLoader getContextClassLoader() {
        ClassLoader classLoader0 = ServiceLoader.CONTEXT_CLASS_LOADER == null ? ServiceLoader.class.getClassLoader() : ServiceLoader.CONTEXT_CLASS_LOADER;
        return classLoader0 == null ? ClassLoader.getSystemClassLoader() : classLoader0;
    }

    public InitializableProblemHandler getInitializableProblemHandler() {
        return this.initializableProblemHandler;
    }

    public LoadErrorHandler getLoadErrorHandler() {
        return this.handler;
    }

    public ClassLoader getLoader() {
        return this.loader;
    }

    public InputStream getResourceAsStream(String s) {
        return this.loader == null ? null : this.loader.getResourceAsStream(s);
    }

    public Class getServiceClass(Class class0, String s) {
        ClassLoader classLoader0 = this.loader;
        if(classLoader0 == null) {
            throw new ClassNotFoundException("Service class " + s + " is not available");
        }
        Class class1 = Class.forName(s, true, classLoader0);
        if(class1.isInterface()) {
            throw new ClassNotFoundException("Service class " + s + " is an interface");
        }
        if(!class0.isAssignableFrom(class1)) {
            throw new ClassNotFoundException("Service class " + s + " does not implement " + class0.getName());
        }
        return class1;
    }

    public List identifyStaticServiceProviders(Class class0) {
        List list0 = new ArrayList();
        if(this.loader != null) {
            String s = class0.getName();
            for(Object object0: Collections.list(this.findServiceResources("META-INF/services/" + s))) {
                URL uRL0 = (URL)object0;
                try {
                    this.collectServiceClassNames(uRL0, list0);
                }
                catch(IOException iOException0) {
                    this.handler.handleLoadError(s, iOException0);
                }
            }
        }
        return list0;
    }

    public boolean isDynamic() {
        return this.dynamic;
    }

    public List loadDynamicServiceProviders(Class class0) {
        if(this.dynamic) {
            Map map0 = ServiceLoader.SERVICES;
            synchronized(map0) {
                ArrayList arrayList0 = new ArrayList(map0.values());
                Collections.sort(arrayList0);
                List list0 = new ArrayList(arrayList0.size());
                for(Object object0: arrayList0) {
                    RankedService serviceLoader$RankedService0 = (RankedService)object0;
                    if(serviceLoader$RankedService0.isInstanceOf(class0)) {
                        ((ArrayList)list0).add(serviceLoader$RankedService0.service);
                    }
                }
                return list0;
            }
        }
        return Collections.EMPTY_LIST;
    }

    public List loadServiceProviders(Class class0) {
        ArrayList arrayList0 = new ArrayList();
        arrayList0.addAll(this.loadDynamicServiceProviders(class0));
        arrayList0.addAll(this.loadStaticServiceProviders(class0));
        List list0 = new ArrayList();
        HashSet hashSet0 = new HashSet();
        for(Object object0: arrayList0) {
            if(!hashSet0.contains(object0.getClass().getCanonicalName())) {
                ((ArrayList)list0).add(object0);
                hashSet0.add(object0.getClass().getCanonicalName());
            }
        }
        return list0;
    }

    public List loadStaticServiceProviders(Class class0) {
        return this.loadStaticServiceProviders(class0, Collections.EMPTY_SET);
    }

    public List loadStaticServiceProviders(Class class0, Collection collection0) {
        List list0 = new ArrayList();
        if(this.loader != null) {
            Iterator iterator0 = this.identifyStaticServiceProviders(class0).iterator();
        label_3:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                String s = (String)object0;
                try {
                    Class class1 = this.loader.loadClass(s);
                    if(!class0.isAssignableFrom(class1)) {
                        throw new TikaConfigException("Class " + s + " is not of type: " + class0);
                    }
                    for(Object object1: collection0) {
                        if(((Class)object1).isAssignableFrom(class1)) {
                            continue label_3;
                        }
                        if(false) {
                            break;
                        }
                    }
                    Object object2 = ServiceLoaderUtils.newInstance(class1, this);
                    if(object2 instanceof Initializable) {
                        ((Initializable)object2).initialize(Collections.EMPTY_MAP);
                        ((Initializable)object2).checkInitialization(this.initializableProblemHandler);
                    }
                    ((ArrayList)list0).add(object2);
                    continue;
                }
                catch(Throwable throwable0) {
                }
                this.handler.handleLoadError(s, throwable0);
            }
        }
        return list0;
    }

    public static Object removeService(Object object0) {
        synchronized(ServiceLoader.SERVICES) {
        }
        return ServiceLoader.SERVICES.remove(object0);
    }

    public static void setContextClassLoader(ClassLoader classLoader0) {
        ServiceLoader.CONTEXT_CLASS_LOADER = classLoader0;
    }
}

