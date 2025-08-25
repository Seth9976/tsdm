package androidx.lifecycle;

import N2.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import z1.i;

public abstract class u {
    public static final HashMap a;
    public static final HashMap b;

    static {
        u.a = new HashMap();
        u.b = new HashMap();
    }

    public static void a(Constructor constructor0, q q0) {
        try {
            i.d(constructor0.newInstance(q0), "{\n            constructo…tance(`object`)\n        }");
            throw new ClassCastException();
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException(illegalAccessException0);
        }
        catch(InstantiationException instantiationException0) {
            throw new RuntimeException(instantiationException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new RuntimeException(invocationTargetException0);
        }
    }

    public static int b(Class class0) {
        boolean z;
        Constructor constructor0;
        ArrayList arrayList0;
        int v = 1;
        HashMap hashMap0 = u.a;
        Integer integer0 = (Integer)hashMap0.get(class0);
        if(integer0 != null) {
            return (int)integer0;
        }
        if(class0.getCanonicalName() != null) {
            try {
                arrayList0 = null;
                Package package0 = class0.getPackage();
                String s = class0.getCanonicalName();
                String s1 = package0 == null ? "" : package0.getName();
                i.d(s1, "fullPackage");
                if(s1.length() != 0) {
                    i.d(s, "name");
                    s = s.substring(s1.length() + 1);
                    i.d(s, "this as java.lang.String).substring(startIndex)");
                }
                i.d(s, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String s2 = m.a0(s, ".", "_") + "_LifecycleAdapter";
                if(s1.length() != 0) {
                    s2 = s1 + '.' + s2;
                }
                constructor0 = Class.forName(s2).getDeclaredConstructor(class0);
                if(!constructor0.isAccessible()) {
                    constructor0.setAccessible(true);
                }
            }
            catch(ClassNotFoundException unused_ex) {
                constructor0 = null;
            }
            catch(NoSuchMethodException noSuchMethodException0) {
                throw new RuntimeException(noSuchMethodException0);
            }
            HashMap hashMap1 = u.b;
            if(constructor0 == null) {
                c c0 = c.c;
                HashMap hashMap2 = c0.b;
                Boolean boolean0 = (Boolean)hashMap2.get(class0);
                if(boolean0 == null) {
                    Method[] arr_method = class0.getDeclaredMethods();
                    for(int v1 = 0; true; ++v1) {
                        if(v1 >= arr_method.length) {
                            hashMap2.put(class0, Boolean.FALSE);
                            z = false;
                            break;
                        }
                        if(((v)arr_method[v1].getAnnotation(v.class)) != null) {
                            c0.a(class0, arr_method);
                            z = true;
                            break;
                        }
                    }
                }
                else {
                    z = boolean0.booleanValue();
                }
                if(!z) {
                    Class class1 = class0.getSuperclass();
                    Class class2 = q.class;
                    if(class1 == null || !class2.isAssignableFrom(class1)) {
                    label_59:
                        Class[] arr_class = class0.getInterfaces();
                        i.d(arr_class, "klass.interfaces");
                        for(int v2 = 0; v2 < arr_class.length; ++v2) {
                            Class class3 = arr_class[v2];
                            if(class3 != null && class2.isAssignableFrom(class3)) {
                                i.d(class3, "intrface");
                                if(u.b(class3) == 1) {
                                    hashMap0.put(class0, v);
                                    return v;
                                }
                                if(arrayList0 == null) {
                                    arrayList0 = new ArrayList();
                                }
                                Object object1 = hashMap1.get(class3);
                                i.b(object1);
                                arrayList0.addAll(((Collection)object1));
                            }
                        }
                        if(arrayList0 != null) {
                            hashMap1.put(class0, arrayList0);
                            v = 2;
                        }
                    }
                    else {
                        i.d(class1, "superclass");
                        if(u.b(class1) != 1) {
                            Object object0 = hashMap1.get(class1);
                            i.b(object0);
                            arrayList0 = new ArrayList(((Collection)object0));
                            goto label_59;
                        }
                    }
                }
            }
            else {
                hashMap1.put(class0, n1.m.j(constructor0));
                v = 2;
            }
        }
        hashMap0.put(class0, v);
        return v;
    }
}

