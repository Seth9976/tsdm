package org.apache.tika.config;

import d2.b;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.tika.exception.TikaConfigException;

public class ParamField {
    public static final String DEFAULT = "#default";
    private static final Map PRIMITIVE_MAP;
    private Field field;
    private final String name;
    private final boolean required;
    private Method setter;
    private final Class type;

    static {
        ParamField.PRIMITIVE_MAP = new HashMap() {
            {
                this.put(Integer.TYPE, Integer.class);
                this.put(Short.TYPE, Short.class);
                this.put(Boolean.TYPE, Boolean.class);
                this.put(Long.TYPE, Long.class);
                this.put(Float.TYPE, Float.class);
                this.put(Double.TYPE, Double.class);
            }
        };
    }

    public ParamField(AccessibleObject accessibleObject0) {
        if(accessibleObject0 instanceof Field) {
            this.field = (Field)accessibleObject0;
        }
        else {
            this.setter = (Method)accessibleObject0;
        }
        org.apache.tika.config.Field field0 = (org.apache.tika.config.Field)accessibleObject0.getAnnotation(org.apache.tika.config.Field.class);
        this.required = field0.required();
        this.name = this.retrieveParamName(field0);
        this.type = this.retrieveType();
    }

    public void assignValue(Object object0, Object object1) {
        Field field0 = this.field;
        if(field0 != null) {
            field0.set(object0, object1);
            return;
        }
        this.setter.invoke(object0, object1);
    }

    public Field getField() {
        return this.field;
    }

    public String getName() {
        return this.name;
    }

    public Method getSetter() {
        return this.setter;
    }

    public Class getType() {
        return this.type;
    }

    public boolean isRequired() {
        return this.required;
    }

    private String retrieveParamName(org.apache.tika.config.Field field0) {
        if(field0.name().equals("#default")) {
            Field field1 = this.field;
            if(field1 != null) {
                return field1.getName();
            }
            String s = this.setter.getName();
            return !s.startsWith("set") || s.length() <= 3 ? this.setter.getName() : b.d(s.substring(3, 4).toLowerCase(Locale.ROOT), s.substring(4));
        }
        return field0.name();
    }

    private Class retrieveType() {
        Class class0;
        Field field0 = this.field;
        if(field0 == null) {
            Class[] arr_class = this.setter.getParameterTypes();
            if(arr_class.length != 1) {
                throw new TikaConfigException((this.setter.getName().startsWith("get") ? b.e("Invalid setter method. Must have one and only one parameter. Perhaps the annotation is misplaced on ", this.setter.getName(), " while a set\'X\' is expected?") : "Invalid setter method. Must have one and only one parameter. "));
            }
            class0 = arr_class[0];
        }
        else {
            class0 = field0.getType();
        }
        if(class0.isPrimitive()) {
            return ParamField.PRIMITIVE_MAP.containsKey(class0) ? ((Class)ParamField.PRIMITIVE_MAP.get(class0)) : class0;
        }
        return class0;
    }

    @Override
    public String toString() {
        return "ParamField{name=\'" + this.name + "\', type=" + this.type + ", required=" + this.required + "}";
    }
}

