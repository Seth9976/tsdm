package d0;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import s.e;

public abstract class a {
    public final e a;
    public final e b;
    public final e c;

    public a(e e0, e e1, e e2) {
        this.a = e0;
        this.b = e1;
        this.c = e2;
    }

    public abstract b a();

    public final Class b(Class class0) {
        e e0 = this.c;
        Class class1 = (Class)e0.get(class0.getName());
        if(class1 == null) {
            class1 = Class.forName((class0.getPackage().getName() + "." + class0.getSimpleName() + "Parcelizer"), false, class0.getClassLoader());
            e0.put(class0.getName(), class1);
        }
        return class1;
    }

    public final Method c(String s) {
        e e0 = this.a;
        Method method0 = (Method)e0.get(s);
        if(method0 == null) {
            Method method1 = Class.forName(s, true, a.class.getClassLoader()).getDeclaredMethod("read", a.class);
            e0.put(s, method1);
            return method1;
        }
        return method0;
    }

    public final Method d(Class class0) {
        e e0 = this.b;
        Method method0 = (Method)e0.get(class0.getName());
        if(method0 == null) {
            method0 = this.b(class0).getDeclaredMethod("write", class0, a.class);
            e0.put(class0.getName(), method0);
        }
        return method0;
    }

    public abstract boolean e(int arg1);

    public final int f(int v, int v1) {
        return this.e(v1) ? ((b)this).e.readInt() : v;
    }

    public final Parcelable g(Parcelable parcelable0, int v) {
        return this.e(v) ? ((b)this).e.readParcelable(b.class.getClassLoader()) : parcelable0;
    }

    public final c h() {
        String s = ((b)this).e.readString();
        if(s == null) {
            return null;
        }
        b b0 = this.a();
        try {
            return (c)this.c(s).invoke(null, b0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw invocationTargetException0.getCause() instanceof RuntimeException ? ((RuntimeException)invocationTargetException0.getCause()) : new RuntimeException("VersionedParcel encountered InvocationTargetException", invocationTargetException0);
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", noSuchMethodException0);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", classNotFoundException0);
        }
    }

    public abstract void i(int arg1);

    public final void j(int v, int v1) {
        this.i(v1);
        ((b)this).e.writeInt(v);
    }

    public final void k(Parcelable parcelable0, int v) {
        this.i(v);
        ((b)this).e.writeParcelable(parcelable0, 0);
    }

    public final void l(c c0) {
        int v;
        Class class0;
        if(c0 == null) {
            ((b)this).e.writeString(null);
            return;
        }
        try {
            class0 = this.b(c0.getClass());
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new RuntimeException(c0.getClass().getSimpleName() + " does not have a Parcelizer", classNotFoundException0);
        }
        ((b)this).e.writeString(class0.getName());
        b b0 = this.a();
        try {
            this.d(c0.getClass()).invoke(null, c0, b0);
            v = b0.i;
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw invocationTargetException0.getCause() instanceof RuntimeException ? ((RuntimeException)invocationTargetException0.getCause()) : new RuntimeException("VersionedParcel encountered InvocationTargetException", invocationTargetException0);
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", noSuchMethodException0);
        }
        catch(ClassNotFoundException classNotFoundException1) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", classNotFoundException1);
        }
        if(v >= 0) {
            int v1 = b0.d.get(v);
            int v2 = b0.e.dataPosition();
            b0.e.setDataPosition(v1);
            b0.e.writeInt(v2 - v1);
            b0.e.setDataPosition(v2);
        }
    }
}

