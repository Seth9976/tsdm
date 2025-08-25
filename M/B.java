package m;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import n.j;

public final class b {
    public CharSequence A;
    public ColorStateList B;
    public PorterDuff.Mode C;
    public final c D;
    public final Menu a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public CharSequence z;

    public b(c c0, Menu menu0) {
        this.D = c0;
        this.B = null;
        this.C = null;
        this.a = menu0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = true;
        this.g = true;
    }

    public final Object a(String s, Class[] arr_class, Object[] arr_object) {
        try {
            Constructor constructor0 = Class.forName(s, false, this.D.c.getClassLoader()).getConstructor(arr_class);
            constructor0.setAccessible(true);
            return constructor0.newInstance(arr_object);
        }
        catch(Exception exception0) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + s, exception0);
            return null;
        }
    }

    public final void b(MenuItem menuItem0) {
        boolean z = false;
        menuItem0.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int v = this.v;
        if(v >= 0) {
            menuItem0.setShowAsAction(v);
        }
        c c0 = this.D;
        if(this.y != null) {
            if(c0.c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if(c0.d == null) {
                c0.d = c.a(c0.c);
            }
            Object object0 = c0.d;
            String s = this.y;
            a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
            a0.a = object0;
            Class class0 = object0.getClass();
            try {
                a0.b = class0.getMethod(s, a.c);
            }
            catch(Exception exception0) {
                StringBuilder stringBuilder0 = d2.b.h("Couldn\'t resolve menu item onClick handler ", s, " in class ");
                stringBuilder0.append(class0.getName());
                InflateException inflateException0 = new InflateException(stringBuilder0.toString());
                inflateException0.initCause(exception0);
                throw inflateException0;
            }
            menuItem0.setOnMenuItemClickListener(a0);
        }
        if(this.r >= 2 && menuItem0 instanceof j) {
            ((j)menuItem0).x |= 4;
        }
        String s1 = this.x;
        if(s1 != null) {
            menuItem0.setActionView(((View)this.a(s1, c.e, c0.a)));
            z = true;
        }
        int v1 = this.w;
        if(v1 > 0) {
            if(z) {
                Log.w("SupportMenuInflater", "Ignoring attribute \'itemActionViewLayout\'. Action view already specified.");
            }
            else {
                menuItem0.setActionView(v1);
            }
        }
        CharSequence charSequence0 = this.z;
        if(menuItem0 instanceof j) {
            ((j)menuItem0).c(charSequence0);
        }
        else if(Build.VERSION.SDK_INT >= 26) {
            A.b.l(menuItem0, charSequence0);
        }
        CharSequence charSequence1 = this.A;
        if(menuItem0 instanceof j) {
            ((j)menuItem0).e(charSequence1);
        }
        else if(Build.VERSION.SDK_INT >= 26) {
            A.b.t(menuItem0, charSequence1);
        }
        int v2 = this.n;
        int v3 = this.o;
        if(menuItem0 instanceof j) {
            ((j)menuItem0).setAlphabeticShortcut(((char)v2), v3);
        }
        else if(Build.VERSION.SDK_INT >= 26) {
            A.b.i(menuItem0, ((char)v2), v3);
        }
        int v4 = this.p;
        int v5 = this.q;
        if(menuItem0 instanceof j) {
            ((j)menuItem0).setNumericShortcut(((char)v4), v5);
        }
        else if(Build.VERSION.SDK_INT >= 26) {
            A.b.p(menuItem0, ((char)v4), v5);
        }
        PorterDuff.Mode porterDuff$Mode0 = this.C;
        if(porterDuff$Mode0 != null) {
            if(menuItem0 instanceof j) {
                ((j)menuItem0).setIconTintMode(porterDuff$Mode0);
            }
            else if(Build.VERSION.SDK_INT >= 26) {
                A.b.o(menuItem0, porterDuff$Mode0);
            }
        }
        ColorStateList colorStateList0 = this.B;
        if(colorStateList0 != null) {
            if(menuItem0 instanceof j) {
                ((j)menuItem0).setIconTintList(colorStateList0);
                return;
            }
            if(Build.VERSION.SDK_INT >= 26) {
                A.b.n(menuItem0, colorStateList0);
            }
        }
    }
}

