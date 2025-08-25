package y;

import D.g;
import G0.j;
import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import z.a;

public abstract class b {
    public static final float[][] a;
    public static final float[][] b;
    public static final float[] c;
    public static final float[][] d;

    static {
        b.a = new float[][]{new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
        b.b = new float[][]{new float[]{1.862068f, -1.011255f, 0.149187f}, new float[]{0.387527f, 0.621447f, -0.008974f}, new float[]{-0.015842f, -0.034123f, 1.049964f}};
        b.c = new float[]{95.046997f, 100.0f, 108.883003f};
        b.d = new float[][]{new float[]{0.412339f, 0.357621f, 0.18051f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.019321f, 0.119164f, 0.950345f}};
    }

    public static int a(Context context0, int v, int v1) {
        TypedValue typedValue0 = new TypedValue();
        context0.getTheme().resolveAttribute(v, typedValue0, true);
        return typedValue0.resourceId == 0 ? v1 : v;
    }

    public static j b(TypedArray typedArray0, XmlPullParser xmlPullParser0, Resources.Theme resources$Theme0, String s, int v) {
        if(xmlPullParser0.getAttributeValue("http://schemas.android.com/apk/res/android", s) != null) {
            TypedValue typedValue0 = new TypedValue();
            typedArray0.getValue(v, typedValue0);
            if(typedValue0.type >= 28 && typedValue0.type <= 0x1F) {
                return new j(null, null, typedValue0.data);
            }
            Resources resources0 = typedArray0.getResources();
            int v1 = typedArray0.getResourceId(v, 0);
            try {
                j j0 = j.c(resources0, v1, resources$Theme0);
                return j0 == null ? new j(null, null, 0) : j0;
            }
            catch(Exception exception0) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", exception0);
                return new j(null, null, 0);
            }
        }
        return new j(null, null, 0);
    }

    public static String c(TypedArray typedArray0, XmlResourceParser xmlResourceParser0, String s, int v) {
        return b.d(xmlResourceParser0, s) ? typedArray0.getString(v) : null;
    }

    public static boolean d(XmlPullParser xmlPullParser0, String s) {
        return xmlPullParser0.getAttributeValue("http://schemas.android.com/apk/res/android", s) != null;
    }

    public static int e(float f) {
        if(f < 1.0f) {
            return 0xFF000000;
        }
        if(f > 99.0f) {
            return -1;
        }
        float f1 = (f + 16.0f) / 116.0f;
        float f2 = f1 * f1 * f1;
        float f3 = f2 > 0.008856f ? f2 : (f1 * 116.0f - 16.0f) / 903.296326f;
        if(f2 <= 0.008856f) {
            f2 = (f1 * 116.0f - 16.0f) / 903.296326f;
        }
        return a.a(f3 * b.c[0], (f > 8.0f ? f1 * f1 * f1 : f / 903.296326f) * b.c[1], f2 * b.c[2]);
    }

    public static float f(int v) {
        return ((float)v) / 255.0f <= 0.04045f ? ((float)v) / 255.0f / 12.92f * 100.0f : ((float)Math.pow((((float)v) / 255.0f + 0.055f) / 1.055f, 2.4)) * 100.0f;
    }

    public static TypedArray g(Resources resources0, Resources.Theme resources$Theme0, AttributeSet attributeSet0, int[] arr_v) {
        return resources$Theme0 == null ? resources0.obtainAttributes(attributeSet0, arr_v) : resources$Theme0.obtainStyledAttributes(attributeSet0, arr_v, 0, 0);
    }

    public static d h(XmlResourceParser xmlResourceParser0, Resources resources0) {
        do {
            int v = xmlResourceParser0.next();
        }
        while(v != 1 && v != 2);
        if(v != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser0.require(2, null, "font-family");
        if(xmlResourceParser0.getName().equals("font-family")) {
            TypedArray typedArray0 = resources0.obtainAttributes(Xml.asAttributeSet(xmlResourceParser0), v.a.b);
            String s = typedArray0.getString(0);
            String s1 = typedArray0.getString(5);
            String s2 = typedArray0.getString(6);
            String s3 = typedArray0.getString(2);
            int v1 = typedArray0.getResourceId(1, 0);
            int v2 = typedArray0.getInteger(3, 1);
            int v3 = typedArray0.getInteger(4, 500);
            String s4 = typedArray0.getString(7);
            typedArray0.recycle();
            if(s != null && s1 != null && s2 != null) {
                while(xmlResourceParser0.next() != 3) {
                    b.j(xmlResourceParser0);
                }
                List list0 = b.i(resources0, v1);
                if(s3 != null) {
                    g g0 = new g(s, s1, s3, list0);
                    return new y.g(new g(s, s1, s2, list0), g0, v2, v3, s4);
                }
                return new y.g(new g(s, s1, s2, list0), null, v2, v3, s4);
            }
            ArrayList arrayList0 = new ArrayList();
            while(xmlResourceParser0.next() != 3) {
                if(xmlResourceParser0.getEventType() != 2) {
                }
                else if(xmlResourceParser0.getName().equals("font")) {
                    TypedArray typedArray1 = resources0.obtainAttributes(Xml.asAttributeSet(xmlResourceParser0), v.a.c);
                    int v4 = typedArray1.getInt((typedArray1.hasValue(8) ? 8 : 1), 400);
                    boolean z = 1 == typedArray1.getInt((typedArray1.hasValue(6) ? 6 : 2), 0);
                    int v5 = typedArray1.hasValue(9) ? 9 : 3;
                    String s5 = typedArray1.getString((typedArray1.hasValue(7) ? 7 : 4));
                    int v6 = typedArray1.getInt(v5, 0);
                    int v7 = typedArray1.hasValue(5) ? 5 : 0;
                    int v8 = typedArray1.getResourceId(v7, 0);
                    String s6 = typedArray1.getString(v7);
                    typedArray1.recycle();
                    while(xmlResourceParser0.next() != 3) {
                        b.j(xmlResourceParser0);
                    }
                    arrayList0.add(new f(v4, v6, v8, s6, s5, z));
                }
                else {
                    b.j(xmlResourceParser0);
                }
            }
            return arrayList0.isEmpty() ? null : new e(((f[])arrayList0.toArray(new f[0])));
        }
        b.j(xmlResourceParser0);
        return null;
    }

    public static List i(Resources resources0, int v) {
        if(v == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArray0 = resources0.obtainTypedArray(v);
        try {
            if(typedArray0.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            List list1 = new ArrayList();
            if(typedArray0.getType(0) == 1) {
                for(int v2 = 0; v2 < typedArray0.length(); ++v2) {
                    int v3 = typedArray0.getResourceId(v2, 0);
                    if(v3 != 0) {
                        String[] arr_s = resources0.getStringArray(v3);
                        ArrayList arrayList0 = new ArrayList();
                        for(int v4 = 0; v4 < arr_s.length; ++v4) {
                            arrayList0.add(Base64.decode(arr_s[v4], 0));
                        }
                        ((ArrayList)list1).add(arrayList0);
                    }
                }
            }
            else {
                String[] arr_s1 = resources0.getStringArray(v);
                ArrayList arrayList1 = new ArrayList();
                for(int v5 = 0; v5 < arr_s1.length; ++v5) {
                    arrayList1.add(Base64.decode(arr_s1[v5], 0));
                }
                ((ArrayList)list1).add(arrayList1);
            }
            return list1;
        }
        finally {
            typedArray0.recycle();
        }
    }

    public static void j(XmlResourceParser xmlResourceParser0) {
        int v = 1;
        while(v > 0) {
            switch(xmlResourceParser0.next()) {
                case 2: {
                    ++v;
                    break;
                }
                case 3: {
                    --v;
                }
            }
        }
    }

    public static float k() [...] // Inlined contents
}

