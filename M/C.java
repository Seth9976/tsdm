package m;

import E1.C;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import h.a;
import java.io.IOException;
import n.i;
import o.Q;
import org.xmlpull.v1.XmlPullParserException;

public final class c extends MenuInflater {
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;
    public static final Class[] e;
    public static final Class[] f;

    static {
        Class[] arr_class = {Context.class};
        c.e = arr_class;
        c.f = arr_class;
    }

    public c(Context context0) {
        super(context0);
        this.c = context0;
        Object[] arr_object = {context0};
        this.a = arr_object;
        this.b = arr_object;
    }

    public static Object a(Object object0) {
        if(object0 instanceof Activity) {
            return object0;
        }
        return object0 instanceof ContextWrapper ? c.a(((ContextWrapper)object0).getBaseContext()) : object0;
    }

    public final void b(XmlResourceParser xmlResourceParser0, AttributeSet attributeSet0, Menu menu0) {
        ColorStateList colorStateList1;
        b b0 = new b(this, menu0);
        int v = xmlResourceParser0.getEventType();
        do {
            if(v == 2) {
                String s = xmlResourceParser0.getName();
                if(!s.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + s);
                }
                v = xmlResourceParser0.next();
                break;
            }
            v = xmlResourceParser0.next();
        }
        while(v != 1);
        boolean z = false;
        String s1 = null;
        boolean z1 = false;
        while(!z1) {
            if(v == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            switch(v) {
                case 2: {
                    if(!z) {
                        String s2 = xmlResourceParser0.getName();
                        c c0 = b0.D;
                        if(s2.equals("group")) {
                            TypedArray typedArray0 = c0.c.obtainStyledAttributes(attributeSet0, a.l);
                            b0.b = typedArray0.getResourceId(1, 0);
                            b0.c = typedArray0.getInt(3, 0);
                            b0.d = typedArray0.getInt(4, 0);
                            b0.e = typedArray0.getInt(5, 0);
                            b0.f = typedArray0.getBoolean(2, true);
                            b0.g = typedArray0.getBoolean(0, true);
                            typedArray0.recycle();
                        }
                        else if(s2.equals("item")) {
                            Context context0 = c0.c;
                            TypedArray typedArray1 = context0.obtainStyledAttributes(attributeSet0, a.m);
                            b0.i = typedArray1.getResourceId(2, 0);
                            b0.j = typedArray1.getInt(5, b0.c) & 0xFFFF0000 | typedArray1.getInt(6, b0.d) & 0xFFFF;
                            b0.k = typedArray1.getText(7);
                            b0.l = typedArray1.getText(8);
                            b0.m = typedArray1.getResourceId(0, 0);
                            String s3 = typedArray1.getString(9);
                            b0.n = s3 == null ? '\u0000' : s3.charAt(0);
                            b0.o = typedArray1.getInt(16, 0x1000);
                            String s4 = typedArray1.getString(10);
                            b0.p = s4 == null ? '\u0000' : s4.charAt(0);
                            b0.q = typedArray1.getInt(20, 0x1000);
                            b0.r = typedArray1.hasValue(11) ? typedArray1.getBoolean(11, false) : b0.e;
                            b0.s = typedArray1.getBoolean(3, false);
                            b0.t = typedArray1.getBoolean(4, b0.f);
                            b0.u = typedArray1.getBoolean(1, b0.g);
                            b0.v = typedArray1.getInt(21, -1);
                            b0.y = typedArray1.getString(12);
                            b0.w = typedArray1.getResourceId(13, 0);
                            b0.x = typedArray1.getString(15);
                            String s5 = typedArray1.getString(14);
                            boolean z2 = s5 != null;
                            if(z2 && b0.w == 0 && b0.x == null) {
                                if(b0.a(s5, c.f, c0.b) != null) {
                                    throw new ClassCastException();
                                }
                            }
                            else if(z2) {
                                Log.w("SupportMenuInflater", "Ignoring attribute \'actionProviderClass\'. Action view already specified.");
                            }
                            b0.z = typedArray1.getText(17);
                            b0.A = typedArray1.getText(22);
                            b0.C = typedArray1.hasValue(19) ? Q.c(typedArray1.getInt(19, -1), b0.C) : null;
                            if(typedArray1.hasValue(18)) {
                                if(typedArray1.hasValue(18)) {
                                    int v1 = typedArray1.getResourceId(18, 0);
                                    if(v1 != 0) {
                                        ColorStateList colorStateList0 = C.z(context0, v1);
                                        if(colorStateList0 != null) {
                                            colorStateList1 = colorStateList0;
                                        }
                                    }
                                }
                                else {
                                    colorStateList1 = typedArray1.getColorStateList(18);
                                }
                                b0.B = colorStateList1;
                            }
                            else {
                                b0.B = null;
                            }
                            typedArray1.recycle();
                            b0.h = false;
                        }
                        else if(s2.equals("menu")) {
                            b0.h = true;
                            SubMenu subMenu0 = b0.a.addSubMenu(b0.b, b0.i, b0.j, b0.k);
                            b0.b(subMenu0.getItem());
                            this.b(xmlResourceParser0, attributeSet0, subMenu0);
                        }
                        else {
                            s1 = s2;
                            z = true;
                        }
                    }
                    break;
                }
                case 3: {
                    String s6 = xmlResourceParser0.getName();
                    if(z && s6.equals(s1)) {
                        z = false;
                        s1 = null;
                    }
                    else if(s6.equals("group")) {
                        b0.b = 0;
                        b0.c = 0;
                        b0.d = 0;
                        b0.e = 0;
                        b0.f = true;
                        b0.g = true;
                    }
                    else if(!s6.equals("item")) {
                        if(s6.equals("menu")) {
                            z1 = true;
                        }
                    }
                    else if(!b0.h) {
                        b0.h = true;
                        b0.b(b0.a.add(b0.b, b0.i, b0.j, b0.k));
                    }
                }
            }
            v = xmlResourceParser0.next();
        }
    }

    @Override  // android.view.MenuInflater
    public final void inflate(int v, Menu menu0) {
        XmlResourceParser xmlResourceParser0;
        if(!(menu0 instanceof i)) {
            super.inflate(v, menu0);
            return;
        }
        try {
            try {
                xmlResourceParser0 = null;
                boolean z = false;
                xmlResourceParser0 = this.c.getResources().getLayout(v);
                AttributeSet attributeSet0 = Xml.asAttributeSet(xmlResourceParser0);
                if(menu0 instanceof i && !((i)menu0).m) {
                    ((i)menu0).s();
                    z = true;
                }
                this.b(xmlResourceParser0, attributeSet0, menu0);
                goto label_24;
            }
            catch(XmlPullParserException xmlPullParserException0) {
            }
            catch(IOException iOException0) {
                throw new InflateException("Error inflating menu XML", iOException0);
            }
            throw new InflateException("Error inflating menu XML", xmlPullParserException0);
        }
        catch(Throwable throwable0) {
        }
        if(z) {
            ((i)menu0).r();
        }
        if(xmlResourceParser0 != null) {
            xmlResourceParser0.close();
        }
        throw throwable0;
    label_24:
        if(z) {
            ((i)menu0).r();
        }
        xmlResourceParser0.close();
    }
}

