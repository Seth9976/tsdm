package G0;

import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader.TileMode;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.Xml;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;
import v.a;
import y.b;
import y.c;

public final class j implements h {
    public int a;
    public Object b;
    public Object c;

    public j(Shader shader0, ColorStateList colorStateList0, int v) {
        this.b = shader0;
        this.c = colorStateList0;
        this.a = v;
    }

    @Override  // G0.h
    public void a(e e0, Runnable runnable0) {
        ((Handler)this.c).post(runnable0);
    }

    @Override  // G0.h
    public void b() {
        HandlerThread handlerThread0 = (HandlerThread)this.b;
        if(handlerThread0 != null) {
            handlerThread0.quit();
            this.b = null;
            this.c = null;
        }
    }

    public static j c(Resources resources0, int v, Resources.Theme resources$Theme0) {
        float f8;
        int v6;
        float f6;
        XmlResourceParser xmlResourceParser0 = resources0.getXml(v);
        AttributeSet attributeSet0 = Xml.asAttributeSet(xmlResourceParser0);
        do {
            int v1 = xmlResourceParser0.next();
        }
        while(v1 != 1 && v1 != 2);
        if(v1 != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String s = xmlResourceParser0.getName();
        s.getClass();
        if(!s.equals("gradient")) {
            if(!s.equals("selector")) {
                throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": unsupported complex color tag " + s);
            }
            ColorStateList colorStateList0 = c.b(resources0, xmlResourceParser0, attributeSet0, resources$Theme0);
            return new j(null, colorStateList0, colorStateList0.getDefaultColor());
        }
        String s1 = xmlResourceParser0.getName();
        if(s1.equals("gradient")) {
            TypedArray typedArray0 = b.g(resources0, resources$Theme0, attributeSet0, a.d);
            float f = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") == null ? 0.0f : typedArray0.getFloat(8, 0.0f);
            float f1 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") == null ? 0.0f : typedArray0.getFloat(9, 0.0f);
            float f2 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") == null ? 0.0f : typedArray0.getFloat(10, 0.0f);
            float f3 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") == null ? 0.0f : typedArray0.getFloat(11, 0.0f);
            float f4 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") == null ? 0.0f : typedArray0.getFloat(3, 0.0f);
            float f5 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") == null ? 0.0f : typedArray0.getFloat(4, 0.0f);
            int v2 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "type") == null ? 0 : typedArray0.getInt(2, 0);
            int v3 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") == null ? 0 : typedArray0.getColor(0, 0);
            boolean z = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
            int v4 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") == null ? 0 : typedArray0.getColor(7, 0);
            int v5 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") == null ? 0 : typedArray0.getColor(1, 0);
            if(xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") == null) {
                f6 = f;
                v6 = 0;
            }
            else {
                f6 = f;
                v6 = typedArray0.getInt(6, 0);
            }
            float f7 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") == null ? 0.0f : typedArray0.getFloat(5, 0.0f);
            typedArray0.recycle();
            int v7 = xmlResourceParser0.getDepth();
            ArrayList arrayList0 = new ArrayList(20);
            ArrayList arrayList1 = new ArrayList(20);
            while(true) {
                int v8 = xmlResourceParser0.next();
                if(v8 == 1) {
                    f8 = f2;
                    break;
                }
                int v9 = xmlResourceParser0.getDepth();
                f8 = f2;
                if(v9 < v7 + 1 && v8 == 3) {
                    break;
                }
                if(v8 == 2 && (v9 <= v7 + 1 && xmlResourceParser0.getName().equals("item"))) {
                    TypedArray typedArray1 = b.g(resources0, resources$Theme0, attributeSet0, a.e);
                    if(!typedArray1.hasValue(0) || !typedArray1.hasValue(1)) {
                        throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": <item> tag requires a \'color\' attribute and a \'offset\' attribute!");
                    }
                    int v10 = typedArray1.getColor(0, 0);
                    float f9 = typedArray1.getFloat(1, 0.0f);
                    typedArray1.recycle();
                    arrayList1.add(v10);
                    arrayList0.add(f9);
                }
                f2 = f8;
            }
            e2.c c0 = arrayList1.size() <= 0 ? null : new e2.c(arrayList1, arrayList0);
            if(c0 == null) {
                c0 = z ? new e2.c(v3, v4, v5) : new e2.c(v3, v5);
            }
            switch(v2) {
                case 1: {
                    if(f7 > 0.0f) {
                        switch(v6) {
                            case 1: {
                                return new j(new RadialGradient(f4, f5, f7, ((int[])c0.j), ((float[])c0.k), Shader.TileMode.REPEAT), null, 0);
                            }
                            case 2: {
                                return new j(new RadialGradient(f4, f5, f7, ((int[])c0.j), ((float[])c0.k), Shader.TileMode.MIRROR), null, 0);
                            }
                            default: {
                                return new j(new RadialGradient(f4, f5, f7, ((int[])c0.j), ((float[])c0.k), Shader.TileMode.CLAMP), null, 0);
                            }
                        }
                    }
                    throw new XmlPullParserException("<gradient> tag requires \'gradientRadius\' attribute with radial type");
                }
                case 2: {
                    return new j(new SweepGradient(f4, f5, ((int[])c0.j), ((float[])c0.k)), null, 0);
                }
                default: {
                    switch(v6) {
                        case 1: {
                            return new j(new LinearGradient(f6, f1, f8, f3, ((int[])c0.j), ((float[])c0.k), Shader.TileMode.REPEAT), null, 0);
                        }
                        case 2: {
                            return new j(new LinearGradient(f6, f1, f8, f3, ((int[])c0.j), ((float[])c0.k), Shader.TileMode.MIRROR), null, 0);
                        }
                        default: {
                            return new j(new LinearGradient(f6, f1, f8, f3, ((int[])c0.j), ((float[])c0.k), Shader.TileMode.CLAMP), null, 0);
                        }
                    }
                }
            }
        }
        throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": invalid gradient color tag " + s1);
    }

    public boolean d() {
        if(((Shader)this.b) == null) {
            ColorStateList colorStateList0 = (ColorStateList)this.c;
            return colorStateList0 != null && colorStateList0.isStateful();
        }
        return false;
    }

    @Override  // G0.h
    public void start() {
        HandlerThread handlerThread0 = new HandlerThread("Sqflite", this.a);
        this.b = handlerThread0;
        handlerThread0.start();
        this.c = new Handler(((HandlerThread)this.b).getLooper());
    }
}

