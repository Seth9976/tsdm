package org.apache.tika.utils;

import D.c;
import j..util.List.-EL;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.apache.tika.config.ServiceLoader;

public class ServiceLoaderUtils {
    public static Object newInstance(Class class0, ServiceLoader serviceLoader0) {
        try {
            return class0.getDeclaredConstructor(ServiceLoader.class).newInstance(serviceLoader0);
        }
        catch(NoSuchMethodException unused_ex) {
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new RuntimeException(invocationTargetException0);
        }
        catch(InstantiationException | IllegalAccessException exception0) {
            throw new RuntimeException(exception0);
        }
        try {
            return class0.getDeclaredConstructor().newInstance();
        }
        catch(InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException exception0) {
            throw new RuntimeException(exception0);
        }
    }

    public static Object newInstance(String s) {
        return ServiceLoaderUtils.newInstance(s, ServiceLoader.class.getClassLoader());
    }

    public static Object newInstance(String s, ClassLoader classLoader0) {
        try {
            return Class.forName(s, true, classLoader0).getDeclaredConstructor().newInstance();
        }
        catch(ClassNotFoundException | InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException exception0) {
            throw new RuntimeException(exception0);
        }
    }

    public static void sortLoadedClasses(List list0) {
        List.-EL.sort(list0, new c(3));
    }
}

