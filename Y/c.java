package y;

import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;
import v.a;

public abstract class c {
    public static final ThreadLocal a;

    static {
        c.a = new ThreadLocal();
    }

    public static ColorStateList a(Resources resources0, XmlResourceParser xmlResourceParser0, Resources.Theme resources$Theme0) {
        AttributeSet attributeSet0 = Xml.asAttributeSet(xmlResourceParser0);
        do {
            int v = xmlResourceParser0.next();
        }
        while(v != 1 && v != 2);
        if(v != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        return c.b(resources0, xmlResourceParser0, attributeSet0, resources$Theme0);
    }

    public static ColorStateList b(Resources resources0, XmlResourceParser xmlResourceParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) {
        int v10;
        int[] arr_v3;
        int v15;
        int v14;
        float f15;
        float f;
        int v5;
        TypedValue typedValue1;
        String s = xmlResourceParser0.getName();
        if(!s.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": invalid color state list tag " + s);
        }
        int v = xmlResourceParser0.getDepth() + 1;
        int[][] arr2_v = new int[20][];
        int[] arr_v = new int[20];
        int v1 = 0;
        int v2;
        while((v2 = xmlResourceParser0.next()) != 1) {
            int v3 = xmlResourceParser0.getDepth();
            if(v3 < v && v2 == 3) {
                break;
            }
            if(v2 == 2 && v3 <= v && xmlResourceParser0.getName().equals("item")) {
                TypedArray typedArray0 = resources$Theme0 == null ? resources0.obtainAttributes(attributeSet0, a.a) : resources$Theme0.obtainStyledAttributes(attributeSet0, a.a, 0, 0);
                int v4 = typedArray0.getResourceId(0, -1);
                if(v4 == -1) {
                    v5 = typedArray0.getColor(0, 0xFFFF00FF);
                }
                else {
                    ThreadLocal threadLocal0 = c.a;
                    TypedValue typedValue0 = (TypedValue)threadLocal0.get();
                    if(typedValue0 == null) {
                        typedValue1 = new TypedValue();
                        threadLocal0.set(typedValue1);
                    }
                    else {
                        typedValue1 = typedValue0;
                    }
                    resources0.getValue(v4, typedValue1, true);
                    if(typedValue1.type < 28 || typedValue1.type > 0x1F) {
                        try {
                            v5 = c.a(resources0, resources0.getXml(v4), resources$Theme0).getDefaultColor();
                        }
                        catch(Exception unused_ex) {
                            v5 = typedArray0.getColor(0, 0xFFFF00FF);
                        }
                    }
                }
                if(typedArray0.hasValue(1)) {
                    f = typedArray0.getFloat(1, 1.0f);
                }
                else {
                    f = typedArray0.hasValue(3) ? typedArray0.getFloat(3, 1.0f) : 1.0f;
                }
                float f1 = Build.VERSION.SDK_INT < 0x1F || !typedArray0.hasValue(2) ? typedArray0.getFloat(4, -1.0f) : typedArray0.getFloat(2, -1.0f);
                typedArray0.recycle();
                int v6 = attributeSet0.getAttributeCount();
                int[] arr_v1 = new int[v6];
                int v7 = 0;
                for(int v8 = 0; v8 < v6; ++v8) {
                    int v9 = attributeSet0.getAttributeNameResource(v8);
                    if(v9 != 0x10101A5 && v9 != 0x101031F && v9 != 0x7F03002F && v9 != 0x7F0300C4) {  // attr:alpha
                        if(!attributeSet0.getAttributeBooleanValue(v8, false)) {
                            v9 = -v9;
                        }
                        arr_v1[v7] = v9;
                        ++v7;
                    }
                }
                int[] arr_v2 = StateSet.trimStateSet(arr_v1, v7);
                boolean z = f1 >= 0.0f && f1 <= 100.0f;
                if(f != 1.0f || z) {
                    int v11 = 0xFF;
                    int v12 = (int)(((float)Color.alpha(v5)) * f + 0.5f);
                    if(v12 < 0) {
                        v11 = 0;
                    }
                    else if(v12 <= 0xFF) {
                        v11 = v12;
                    }
                    if(z) {
                        y.a a0 = y.a.a(v5);
                        l l0 = l.k;
                        float f2 = a0.b;
                        if(((double)f2) >= 1.0 && ((double)Math.round(f1)) > 0.0 && ((double)Math.round(f1)) < 100.0) {
                            float f3 = a0.a < 0.0f ? 0.0f : Math.min(360.0f, a0.a);
                            float f4 = f2;
                            y.a a1 = null;
                            boolean z1 = true;
                            float f5 = 0.0f;
                            while(true) {
                                if(Math.abs(f5 - f2) >= 0.4f) {
                                    float f6 = 1000.0f;
                                    float f7 = 1000.0f;
                                    float f8 = 0.0f;
                                    float f9 = 100.0f;
                                    y.a a2 = null;
                                    while(true) {
                                        if(Math.abs(f8 - f9) > 0.01f) {
                                            float f10 = (f9 - f8) / 2.0f + f8;
                                            arr_v3 = arr_v2;
                                            int v13 = y.a.b(f10, f4, f3).c(l.k);
                                            float f11 = b.f(Color.red(v13));
                                            float f12 = b.f(Color.green(v13));
                                            float f13 = b.f(Color.blue(v13));
                                            float[] arr_f = b.d[1];
                                            float f14 = (f13 * arr_f[2] + (f12 * arr_f[1] + f11 * arr_f[0])) / 100.0f;
                                            if(f14 <= 0.008856f) {
                                                f15 = f14 * 903.296326f;
                                                v14 = v13;
                                            }
                                            else {
                                                v14 = v13;
                                                f15 = ((float)Math.cbrt(f14)) * 116.0f - 16.0f;
                                            }
                                            float f16 = Math.abs(f1 - f15);
                                            if(f16 < 0.2f) {
                                                y.a a3 = y.a.a(v14);
                                                y.a a4 = y.a.b(a3.c, a3.b, f3);
                                                float f17 = a3.d - a4.d;
                                                float f18 = a3.e - a4.e;
                                                float f19 = a3.f - a4.f;
                                                y.a a5 = a3;
                                                v10 = v;
                                                float f20 = (float)(Math.pow(Math.sqrt(f19 * f19 + (f18 * f18 + f17 * f17)), 0.63) * 1.41);
                                                if(f20 <= 1.0f) {
                                                    f7 = f20;
                                                    f6 = f16;
                                                    a2 = a5;
                                                }
                                            }
                                            else {
                                                v10 = v;
                                            }
                                            if(f6 == 0.0f && f7 == 0.0f) {
                                                break;
                                            }
                                            else {
                                                if(f15 < f1) {
                                                    f8 = f10;
                                                }
                                                else {
                                                    f9 = f10;
                                                }
                                                arr_v2 = arr_v3;
                                                v = v10;
                                                continue;
                                            }
                                        }
                                        arr_v3 = arr_v2;
                                        v10 = v;
                                        break;
                                    }
                                    if(z1) {
                                        if(a2 == null) {
                                            f4 = (f2 - f5) / 2.0f + f5;
                                            arr_v2 = arr_v3;
                                            v = v10;
                                            z1 = false;
                                            continue;
                                        }
                                        else {
                                            v5 = a2.c(l0);
                                            goto label_151;
                                        }
                                        goto label_131;
                                    }
                                    else {
                                    label_131:
                                        if(a2 == null) {
                                            f2 = f4;
                                        }
                                        else {
                                            a1 = a2;
                                            f5 = f4;
                                        }
                                        f4 = (f2 - f5) / 2.0f + f5;
                                        arr_v2 = arr_v3;
                                        v = v10;
                                        continue;
                                    }
                                }
                                arr_v3 = arr_v2;
                                v10 = v;
                                if(a1 == null) {
                                    v5 = b.e(f1);
                                    goto label_151;
                                }
                                else {
                                    v15 = a1.c(l0);
                                    break;
                                }
                                goto label_149;
                            }
                            v5 = v15;
                        }
                        else {
                            arr_v3 = arr_v2;
                            v10 = v;
                            v5 = b.e(f1);
                        }
                    }
                    else {
                    label_149:
                        arr_v3 = arr_v2;
                        v10 = v;
                    }
                label_151:
                    v5 = 0xFFFFFF & v5 | v11 << 24;
                }
                else {
                    arr_v3 = arr_v2;
                    v10 = v;
                }
                int v16 = 8;
                if(v1 + 1 > arr_v.length) {
                    int[] arr_v4 = new int[(v1 > 4 ? v1 * 2 : 8)];
                    System.arraycopy(arr_v, 0, arr_v4, 0, v1);
                    arr_v = arr_v4;
                }
                arr_v[v1] = v5;
                if(v1 + 1 > arr2_v.length) {
                    Class class0 = arr2_v.getClass().getComponentType();
                    if(v1 > 4) {
                        v16 = v1 * 2;
                    }
                    Object[] arr_object = (Object[])Array.newInstance(class0, v16);
                    System.arraycopy(arr2_v, 0, arr_object, 0, v1);
                    arr2_v = arr_object;
                }
                arr2_v[v1] = arr_v3;
                ++v1;
                v = v10;
            }
        }
        int[] arr_v5 = new int[v1];
        int[][] arr2_v1 = new int[v1][];
        System.arraycopy(arr_v, 0, arr_v5, 0, v1);
        System.arraycopy(arr2_v, 0, arr2_v1, 0, v1);
        return new ColorStateList(arr2_v1, arr_v5);
    }
}

