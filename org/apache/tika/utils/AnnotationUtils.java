package org.apache.tika.utils;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.tika.config.Field;
import org.apache.tika.config.Param;
import org.apache.tika.config.ParamField;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.exception.TikaConfigException;
import q3.b;
import q3.d;

public class AnnotationUtils {
    private static final b LOG;
    private static final Map PARAM_INFO;

    static {
        AnnotationUtils.LOG = d.b(AnnotationUtils.class);
        AnnotationUtils.PARAM_INFO = new HashMap();
    }

    public static void assignFieldParams(Object object0, Map map0) {
        Class class0 = object0.getClass();
        Map map1 = AnnotationUtils.PARAM_INFO;
        if(!map1.containsKey(class0)) {
            synchronized(TikaConfig.class) {
                if(!map1.containsKey(class0)) {
                    List list0 = AnnotationUtils.collectInfo(class0, Field.class);
                    ArrayList arrayList0 = new ArrayList(list0.size());
                    for(Object object1: list0) {
                        arrayList0.add(new ParamField(((AccessibleObject)object1)));
                    }
                    AnnotationUtils.PARAM_INFO.put(class0, arrayList0);
                }
            }
        }
        for(Object object2: ((List)AnnotationUtils.PARAM_INFO.get(class0))) {
            ParamField paramField0 = (ParamField)object2;
            Param param0 = (Param)map0.get(paramField0.getName());
            if(param0 != null) {
                if(paramField0.getType().isAssignableFrom(param0.getType())) {
                    try {
                        paramField0.assignValue(object0, param0.getValue());
                        continue;
                    }
                    catch(InvocationTargetException invocationTargetException0) {
                        AnnotationUtils.LOG.l(param0.getValue(), param0.getName());
                        if(invocationTargetException0.getCause() != null) {
                            invocationTargetException0 = invocationTargetException0.getCause();
                        }
                        throw new TikaConfigException(invocationTargetException0.getMessage(), invocationTargetException0);
                    }
                    catch(IllegalAccessException illegalAccessException0) {
                        AnnotationUtils.LOG.l(param0.getValue(), param0.getName());
                        throw new TikaConfigException(illegalAccessException0.getMessage(), illegalAccessException0);
                    }
                }
                throw new TikaConfigException(String.format(Locale.ROOT, "Value \'%s\' of type \'%s\' can\'t be assigned to field \'%s\' of defined type \'%s\'", param0.getValue(), param0.getValue().getClass(), paramField0.getName(), paramField0.getType()));
            }
            if(paramField0.isRequired()) {
                throw new TikaConfigException("Param " + paramField0.getName() + " is required for " + object0.getClass().getName() + ", but it is not given in config.");
            }
            AnnotationUtils.LOG.j("Param not supplied, field is not mandatory");
        }
    }

    private static List collectInfo(Class class0, Class class1) {
        ArrayList arrayList0 = new ArrayList();
        List list0 = new ArrayList();
        while(class0 != null && class0 != Object.class) {
            arrayList0.addAll(Arrays.asList(class0.getDeclaredFields()));
            arrayList0.addAll(Arrays.asList(class0.getDeclaredMethods()));
            class0 = class0.getSuperclass();
        }
        for(Object object0: arrayList0) {
            AccessibleObject accessibleObject0 = (AccessibleObject)object0;
            if(accessibleObject0.isAnnotationPresent(class1)) {
                accessibleObject0.setAccessible(true);
                ((ArrayList)list0).add(accessibleObject0);
            }
        }
        return list0;
    }
}

