package com.github.dart_lang.jni;

import android.os.Looper;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class PortProxyBuilder implements InvocationHandler {
    static final class DartException extends Exception {
        Throwable cause;

        private DartException(String s, Throwable throwable0) {
            super(s);
            this.cause = throwable0;
        }
    }

    static final class DartImplementation {
        final long pointer;
        final long port;

        public DartImplementation(long v, long v1) {
            this.port = v;
            this.pointer = v1;
        }
    }

    private final HashSet asyncMethods;
    private boolean built;
    private static final PortCleaner cleaner;
    private final boolean constructedOnMainThread;
    private static final Method equals;
    private static final Method hashCode;
    private final HashMap implementations;
    private final long isolateId;
    private static final Method toString;

    static {
        PortProxyBuilder.cleaner = new PortCleaner();
        try {
            PortProxyBuilder.equals = Object.class.getDeclaredMethod("equals", Object.class);
            PortProxyBuilder.hashCode = Object.class.getDeclaredMethod("hashCode");
            PortProxyBuilder.toString = Object.class.getDeclaredMethod("toString");
        }
        catch(NoSuchMethodException unused_ex) {
            throw new Error();
        }
        System.loadLibrary("dartjni");
    }

    public PortProxyBuilder(long v) {
        this.built = false;
        this.implementations = new HashMap();
        this.asyncMethods = new HashSet();
        this.isolateId = v;
        this.constructedOnMainThread = PortProxyBuilder.isOnMainThread();
    }

    private static native void _cleanUp(long arg0) {
    }

    private static native Object[] _invoke(long arg0, long arg1, long arg2, Object arg3, String arg4, Object[] arg5, boolean arg6, boolean arg7) {
    }

    public void addImplementation(String s, long v, long v1, List list0) {
        DartImplementation portProxyBuilder$DartImplementation0 = new DartImplementation(v, v1);
        this.implementations.put(s, portProxyBuilder$DartImplementation0);
        this.asyncMethods.addAll(list0);
    }

    private static void appendType(StringBuilder stringBuilder0, Class class0) {
        if(class0 == Void.TYPE) {
            stringBuilder0.append('V');
            return;
        }
        if(class0 == Boolean.TYPE) {
            stringBuilder0.append('Z');
            return;
        }
        if(class0 == Byte.TYPE) {
            stringBuilder0.append('B');
            return;
        }
        if(class0 == Character.TYPE) {
            stringBuilder0.append('C');
            return;
        }
        if(class0 == Short.TYPE) {
            stringBuilder0.append('S');
            return;
        }
        if(class0 == Integer.TYPE) {
            stringBuilder0.append('I');
            return;
        }
        if(class0 == Long.TYPE) {
            stringBuilder0.append('J');
            return;
        }
        if(class0 == Float.TYPE) {
            stringBuilder0.append('F');
            return;
        }
        if(class0 == Double.TYPE) {
            stringBuilder0.append('D');
            return;
        }
        if(class0.isArray()) {
            stringBuilder0.append('[');
            PortProxyBuilder.appendType(stringBuilder0, class0.getComponentType());
            return;
        }
        stringBuilder0.append('L');
        stringBuilder0.append(class0.getName().replace('.', '/'));
        stringBuilder0.append(';');
    }

    public Object build() {
        if(this.implementations.isEmpty()) {
            throw new IllegalStateException("No interface implementation added");
        }
        if(this.built) {
            throw new IllegalStateException("This proxy has already been built");
        }
        this.built = true;
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.implementations.keySet()) {
            arrayList0.add(Class.forName(((String)object0)));
        }
        Object object1 = Proxy.newProxyInstance(((Class)arrayList0.get(0)).getClassLoader(), ((Class[])arrayList0.toArray(new Class[0])), this);
        for(Object object2: this.implementations.values()) {
            PortProxyBuilder.cleaner.register(object1, ((DartImplementation)object2).port);
        }
        return object1;
    }

    private static String getDescriptor(Method method0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(method0.getName());
        stringBuilder0.append('(');
        Class[] arr_class = method0.getParameterTypes();
        for(int v = 0; v < arr_class.length; ++v) {
            PortProxyBuilder.appendType(stringBuilder0, arr_class[v]);
        }
        stringBuilder0.append(')');
        PortProxyBuilder.appendType(stringBuilder0, method0.getReturnType());
        return stringBuilder0.toString();
    }

    @Override
    public Object invoke(Object object0, Method method0, Object[] arr_object) {
        boolean z = true;
        if(method0.equals(PortProxyBuilder.equals)) {
            if(object0 != arr_object[0]) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if(method0.equals(PortProxyBuilder.hashCode)) {
            return System.identityHashCode(object0);
        }
        if(method0.equals(PortProxyBuilder.toString)) {
            return object0.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(object0));
        }
        String s = method0.getDeclaringClass().getName();
        DartImplementation portProxyBuilder$DartImplementation0 = (DartImplementation)this.implementations.get(s);
        String s1 = PortProxyBuilder.getDescriptor(method0);
        boolean z1 = this.asyncMethods.contains(s1);
        boolean z2 = PortProxyBuilder.isOnMainThread() && this.constructedOnMainThread;
        Object[] arr_object1 = PortProxyBuilder._invoke(portProxyBuilder$DartImplementation0.port, this.isolateId, portProxyBuilder$DartImplementation0.pointer, object0, s1, arr_object, !z1, z2);
        if(z1) {
            return null;
        }
        PortProxyBuilder._cleanUp(((long)(((Long)arr_object1[0]))));
        Object object1 = arr_object1[1];
        if(object1 instanceof DartException) {
            Throwable throwable0 = ((DartException)object1).cause;
            if(throwable0 != null) {
                throw throwable0;
            }
            throw (DartException)object1;
        }
        return object1;
    }

    // 去混淆评级： 低(20)
    private static boolean isOnMainThread() {
        try {
            if(Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return true;
            }
        }
        catch(Exception unused_ex) {
        }
        return false;
    }
}

