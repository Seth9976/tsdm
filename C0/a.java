package c0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import java.util.ArrayList;
import n1.B;
import y.b;
import z.d;

public abstract class a {
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;
    public static final int[] e;
    public static final int[] f;
    public static final int[] g;
    public static final int[] h;
    public static final int[] i;
    public static final int[] j;
    public static final int[] k;

    static {
        a.a = new int[]{0x1010003, 0x1010121, 0x1010155, 0x1010159, 0x101031F, 0x10103EA, 0x10103FB, 0x1010402, 0x1010403};
        a.b = new int[]{0x1010003, 0x10101B5, 0x10101B6, 0x1010324, 0x1010325, 0x1010326, 0x101045A, 0x101045B};
        a.c = new int[]{0x1010003, 0x1010404, 0x1010405, 0x1010406, 0x1010407, 0x1010408, 0x1010409, 0x101040A, 0x101040B, 0x101040C, 0x101040D, 0x10104CB, 0x10104CC, 0x101051E};
        a.d = new int[]{0x1010003, 0x1010405, 0x101051E};
        a.e = new int[]{0x1010199};
        a.f = new int[]{0x1010003, 0x10101CD};
        a.g = new int[]{0x1010141, 0x1010198, 0x10101BE, 0x10101BF, 0x10101C0, 0x10102DE, 0x10102DF, 0x10102E0};
        a.h = new int[]{0x10102E2};
        a.i = new int[]{0x10102DE, 0x10102DF, 0x10102E0, 0x10102E1};
        a.j = new int[]{0x1010024, 0x1010141, 0x10102E0, 0x10104D8};
        a.k = new int[]{0x10102E1, 0x1010405, 0x1010474, 0x1010475};
    }

    public static Animator a(Context context0, Resources resources0, Resources.Theme resources$Theme0, XmlResourceParser xmlResourceParser0, AttributeSet attributeSet0, AnimatorSet animatorSet0, int v) {
        PropertyValuesHolder[] arr_propertyValuesHolder;
        PropertyValuesHolder propertyValuesHolder0;
        int v19;
        Keyframe keyframe4;
        Keyframe keyframe3;
        ArrayList arrayList5;
        Keyframe keyframe0;
        int v8;
        ArrayList arrayList4;
        int v6;
        AttributeSet attributeSet2;
        ArrayList arrayList1;
        int v3;
        ValueAnimator valueAnimator0;
        int v1 = xmlResourceParser0.getDepth();
        Animator animator0 = null;
        ArrayList arrayList0 = null;
        while(true) {
            int v2 = xmlResourceParser0.next();
            boolean z = false;
            if(v2 == 3 && xmlResourceParser0.getDepth() <= v1 || v2 == 1) {
                break;
            }
            if(v2 == 2) {
                String s = xmlResourceParser0.getName();
                if(s.equals("objectAnimator")) {
                    valueAnimator0 = new ObjectAnimator();
                    a.d(context0, resources0, resources$Theme0, attributeSet0, ((ObjectAnimator)valueAnimator0), xmlResourceParser0);
                    animator0 = valueAnimator0;
                    v3 = v1;
                    arrayList1 = arrayList0;
                }
                else if(s.equals("animator")) {
                    valueAnimator0 = a.d(context0, resources0, resources$Theme0, attributeSet0, null, xmlResourceParser0);
                    animator0 = valueAnimator0;
                    v3 = v1;
                    arrayList1 = arrayList0;
                }
                else if(s.equals("set")) {
                    AnimatorSet animatorSet1 = new AnimatorSet();
                    TypedArray typedArray0 = b.g(resources0, resources$Theme0, attributeSet0, a.h);
                    a.a(context0, resources0, resources$Theme0, xmlResourceParser0, attributeSet0, animatorSet1, (xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "ordering") == null ? 0 : typedArray0.getInt(0, 0)));
                    animator0 = animatorSet1;
                    typedArray0.recycle();
                    v3 = v1;
                    arrayList1 = arrayList0;
                }
                else {
                    if(!s.equals("propertyValuesHolder")) {
                        throw new RuntimeException("Unknown animator name: " + xmlResourceParser0.getName());
                    }
                    AttributeSet attributeSet1 = Xml.asAttributeSet(xmlResourceParser0);
                    ArrayList arrayList2 = null;
                alab2:
                    while(true) {
                        switch(xmlResourceParser0.getEventType()) {
                            case 2: {
                                if(xmlResourceParser0.getName().equals("propertyValuesHolder")) {
                                    TypedArray typedArray1 = b.g(resources0, resources$Theme0, attributeSet1, a.i);
                                    String s1 = b.c(typedArray1, xmlResourceParser0, "propertyName", 3);
                                    int v4 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "valueType") == null ? 4 : typedArray1.getInt(2, 4);
                                    attributeSet2 = attributeSet1;
                                    int v5 = v4;
                                    ArrayList arrayList3 = null;
                                alab1:
                                    while(true) {
                                        v6 = v1;
                                        switch(xmlResourceParser0.next()) {
                                            case 1: 
                                            case 3: {
                                                break alab1;
                                            }
                                            default: {
                                                if(xmlResourceParser0.getName().equals("keyframe")) {
                                                    int[] arr_v = a.j;
                                                    arrayList4 = arrayList0;
                                                    if(v5 == 4) {
                                                        TypedArray typedArray2 = b.g(resources0, resources$Theme0, Xml.asAttributeSet(xmlResourceParser0), arr_v);
                                                        TypedValue typedValue0 = b.d(xmlResourceParser0, "value") ? typedArray2.peekValue(0) : null;
                                                        int v7 = typedValue0 == null || !a.c(typedValue0.type) ? 0 : 3;
                                                        typedArray2.recycle();
                                                        v5 = v7;
                                                    }
                                                    TypedArray typedArray3 = b.g(resources0, resources$Theme0, Xml.asAttributeSet(xmlResourceParser0), arr_v);
                                                    float f = b.d(xmlResourceParser0, "fraction") ? typedArray3.getFloat(3, -1.0f) : -1.0f;
                                                    TypedValue typedValue1 = b.d(xmlResourceParser0, "value") ? typedArray3.peekValue(0) : null;
                                                    boolean z1 = typedValue1 != null;
                                                    if(v5 != 4) {
                                                        v8 = v5;
                                                    }
                                                    else if(!z1 || !a.c(typedValue1.type)) {
                                                        v8 = 0;
                                                    }
                                                    else {
                                                        v8 = 3;
                                                    }
                                                    if(z1) {
                                                        switch(v8) {
                                                            case 0: {
                                                                keyframe0 = Keyframe.ofFloat(f, (xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "value") == null ? 0.0f : typedArray3.getFloat(0, 0.0f)));
                                                                break;
                                                            }
                                                            case 1: 
                                                            case 3: {
                                                                keyframe0 = Keyframe.ofInt(f, (xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "value") == null ? 0 : typedArray3.getInt(0, 0)));
                                                                break;
                                                            }
                                                            default: {
                                                                keyframe0 = null;
                                                            }
                                                        }
                                                    }
                                                    else {
                                                        keyframe0 = v8 == 0 ? Keyframe.ofFloat(f) : Keyframe.ofInt(f);
                                                    }
                                                    int v9 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") == null ? 0 : typedArray3.getResourceId(1, 0);
                                                    if(v9 > 0) {
                                                        keyframe0.setInterpolator(AnimationUtils.loadInterpolator(context0, v9));
                                                    }
                                                    typedArray3.recycle();
                                                    if(keyframe0 != null) {
                                                        if(arrayList3 == null) {
                                                            arrayList3 = new ArrayList();
                                                        }
                                                        arrayList3.add(keyframe0);
                                                    }
                                                    xmlResourceParser0.next();
                                                }
                                                else {
                                                    arrayList4 = arrayList0;
                                                }
                                                v1 = v6;
                                                arrayList0 = arrayList4;
                                            }
                                        }
                                    }
                                    arrayList5 = arrayList0;
                                    if(arrayList3 == null) {
                                        propertyValuesHolder0 = null;
                                    }
                                    else {
                                        int v10 = arrayList3.size();
                                        if(v10 > 0) {
                                            Keyframe keyframe1 = (Keyframe)arrayList3.get(0);
                                            Keyframe keyframe2 = (Keyframe)arrayList3.get(v10 - 1);
                                            float f1 = keyframe2.getFraction();
                                            int v11 = v10;
                                            Class class0 = Integer.TYPE;
                                            Class class1 = Float.TYPE;
                                            float f2 = f1;
                                            if(f2 < 1.0f) {
                                                if(f2 < 0.0f) {
                                                    keyframe2.setFraction(1.0f);
                                                }
                                                else {
                                                    int v12 = arrayList3.size();
                                                    if(keyframe2.getType() == class1) {
                                                        keyframe3 = Keyframe.ofFloat(1.0f);
                                                    }
                                                    else {
                                                        keyframe3 = keyframe2.getType() == class0 ? Keyframe.ofInt(1.0f) : Keyframe.ofObject(1.0f);
                                                    }
                                                    arrayList3.add(v12, keyframe3);
                                                    ++v11;
                                                }
                                            }
                                            float f3 = keyframe1.getFraction();
                                            if(f3 != 0.0f) {
                                                if(f3 < 0.0f) {
                                                    keyframe1.setFraction(0.0f);
                                                }
                                                else {
                                                    if(keyframe1.getType() == class1) {
                                                        keyframe4 = Keyframe.ofFloat(0.0f);
                                                    }
                                                    else {
                                                        keyframe4 = keyframe1.getType() == class0 ? Keyframe.ofInt(0.0f) : Keyframe.ofObject(0.0f);
                                                    }
                                                    arrayList3.add(0, keyframe4);
                                                    ++v11;
                                                }
                                            }
                                            int v13 = v11;
                                            Keyframe[] arr_keyframe = new Keyframe[v13];
                                            arrayList3.toArray(arr_keyframe);
                                            int v14 = 0;
                                            while(v14 < v13) {
                                                Keyframe keyframe5 = arr_keyframe[v14];
                                                if(keyframe5.getFraction() < 0.0f) {
                                                    if(v14 == 0) {
                                                        keyframe5.setFraction(0.0f);
                                                    }
                                                    else {
                                                        int v15 = v13 - 1;
                                                        if(v14 == v15) {
                                                            keyframe5.setFraction(1.0f);
                                                        }
                                                        else {
                                                            int v16 = v14 + 1;
                                                            int v17 = v14;
                                                            while(v16 < v15 && arr_keyframe[v16].getFraction() < 0.0f) {
                                                                v17 = v16;
                                                                ++v16;
                                                            }
                                                            float f4 = (arr_keyframe[v17 + 1].getFraction() - arr_keyframe[v14 - 1].getFraction()) / ((float)(v17 - v14 + 2));
                                                            for(int v18 = v14; v18 <= v17; ++v18) {
                                                                arr_keyframe[v18].setFraction(arr_keyframe[v18 - 1].getFraction() + f4);
                                                            }
                                                            v19 = v13;
                                                            goto label_148;
                                                        }
                                                    }
                                                }
                                                v19 = v13;
                                            label_148:
                                                ++v14;
                                                v13 = v19;
                                            }
                                            propertyValuesHolder0 = PropertyValuesHolder.ofKeyframe(s1, arr_keyframe);
                                            if(v5 == 3) {
                                                propertyValuesHolder0.setEvaluator(g.a);
                                            }
                                        }
                                        else {
                                            propertyValuesHolder0 = null;
                                        }
                                    }
                                    if(propertyValuesHolder0 == null) {
                                        propertyValuesHolder0 = a.b(typedArray1, v4, 0, 1, s1);
                                    }
                                    if(propertyValuesHolder0 != null) {
                                        if(arrayList2 == null) {
                                            arrayList2 = new ArrayList();
                                        }
                                        arrayList2.add(propertyValuesHolder0);
                                    }
                                    typedArray1.recycle();
                                }
                                else {
                                    attributeSet2 = attributeSet1;
                                    v6 = v1;
                                    arrayList5 = arrayList0;
                                }
                                xmlResourceParser0.next();
                                attributeSet1 = attributeSet2;
                                v1 = v6;
                                arrayList0 = arrayList5;
                                break;
                            }
                            case 1: 
                            case 3: {
                                break alab2;
                            }
                            default: {
                                xmlResourceParser0.next();
                            }
                        }
                    }
                    v3 = v1;
                    arrayList1 = arrayList0;
                    if(arrayList2 == null) {
                        arr_propertyValuesHolder = null;
                    }
                    else {
                        int v20 = arrayList2.size();
                        arr_propertyValuesHolder = new PropertyValuesHolder[v20];
                        for(int v21 = 0; v21 < v20; ++v21) {
                            arr_propertyValuesHolder[v21] = (PropertyValuesHolder)arrayList2.get(v21);
                        }
                    }
                    if(arr_propertyValuesHolder != null && animator0 instanceof ValueAnimator) {
                        ((ValueAnimator)animator0).setValues(arr_propertyValuesHolder);
                    }
                    z = true;
                }
                if(animatorSet0 == null || z) {
                    arrayList0 = arrayList1;
                }
                else {
                    arrayList0 = arrayList1 == null ? new ArrayList() : arrayList1;
                    arrayList0.add(animator0);
                }
                v1 = v3;
            }
        }
        if(animatorSet0 != null && arrayList0 != null) {
            Animator[] arr_animator = new Animator[arrayList0.size()];
            int v22 = 0;
            for(Object object0: arrayList0) {
                arr_animator[v22] = (Animator)object0;
                ++v22;
            }
            if(v == 0) {
                animatorSet0.playTogether(arr_animator);
                return animator0;
            }
            animatorSet0.playSequentially(arr_animator);
        }
        return animator0;
    }

    public static PropertyValuesHolder b(TypedArray typedArray0, int v, int v1, int v2, String s) {
        int v7;
        int v6;
        int v5;
        PropertyValuesHolder propertyValuesHolder1;
        TypedValue typedValue0 = typedArray0.peekValue(v1);
        int v3 = typedValue0 == null ? typedValue0.type : 0;
        TypedValue typedValue1 = typedArray0.peekValue(v2);
        int v4 = typedValue1 == null ? typedValue1.type : 0;
        if(v == 4) {
            v = (typedValue0 == null || !a.c(v3)) && (typedValue1 == null || !a.c(v4)) ? 0 : 3;
        }
        PropertyValuesHolder propertyValuesHolder0 = null;
        if(v == 2) {
            String s1 = typedArray0.getString(v1);
            String s2 = typedArray0.getString(v2);
            d[] arr_d = B.g(s1);
            d[] arr_d1 = B.g(s2);
            if(arr_d != null || arr_d1 != null) {
                if(arr_d != null) {
                    f f0 = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
                    if(arr_d1 != null) {
                        if(!B.c(arr_d, arr_d1)) {
                            throw new InflateException(" Can\'t morph from " + s1 + " to " + s2);
                        }
                        return PropertyValuesHolder.ofObject(s, f0, new Object[]{arr_d, arr_d1});
                    }
                    return PropertyValuesHolder.ofObject(s, f0, new Object[]{arr_d});
                }
                return arr_d1 == null ? null : PropertyValuesHolder.ofObject(s, new f(), new Object[]{arr_d1});  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            return null;
        }
        g g0 = v == 3 ? g.a : null;
        if(v == 0) {
            if(typedValue0 == null) {
                propertyValuesHolder1 = PropertyValuesHolder.ofFloat(s, new float[]{(v4 == 5 ? typedArray0.getDimension(v2, 0.0f) : typedArray0.getFloat(v2, 0.0f))});
            }
            else {
                float f1 = v3 == 5 ? typedArray0.getDimension(v1, 0.0f) : typedArray0.getFloat(v1, 0.0f);
                propertyValuesHolder1 = typedValue1 == null ? PropertyValuesHolder.ofFloat(s, new float[]{f1}) : PropertyValuesHolder.ofFloat(s, new float[]{f1, (v4 == 5 ? typedArray0.getDimension(v2, 0.0f) : typedArray0.getFloat(v2, 0.0f))});
            }
            propertyValuesHolder0 = propertyValuesHolder1;
        }
        else if(typedValue0 != null) {
            if(v3 == 5) {
                v5 = (int)typedArray0.getDimension(v1, 0.0f);
            }
            else {
                v5 = a.c(v3) ? typedArray0.getColor(v1, 0) : typedArray0.getInt(v1, 0);
            }
            if(typedValue1 == null) {
                propertyValuesHolder0 = PropertyValuesHolder.ofInt(s, new int[]{v5});
            }
            else {
                if(v4 == 5) {
                    v6 = (int)typedArray0.getDimension(v2, 0.0f);
                }
                else {
                    v6 = a.c(v4) ? typedArray0.getColor(v2, 0) : typedArray0.getInt(v2, 0);
                }
                propertyValuesHolder0 = PropertyValuesHolder.ofInt(s, new int[]{v5, v6});
            }
        }
        else if(typedValue1 != null) {
            if(v4 == 5) {
                v7 = (int)typedArray0.getDimension(v2, 0.0f);
            }
            else {
                v7 = a.c(v4) ? typedArray0.getColor(v2, 0) : typedArray0.getInt(v2, 0);
            }
            propertyValuesHolder0 = PropertyValuesHolder.ofInt(s, new int[]{v7});
        }
        if(propertyValuesHolder0 != null && g0 != null) {
            propertyValuesHolder0.setEvaluator(g0);
        }
        return propertyValuesHolder0;
    }

    public static boolean c(int v) {
        return v >= 28 && v <= 0x1F;
    }

    public static ValueAnimator d(Context context0, Resources resources0, Resources.Theme resources$Theme0, AttributeSet attributeSet0, ObjectAnimator objectAnimator0, XmlResourceParser xmlResourceParser0) {
        ValueAnimator valueAnimator2;
        PropertyValuesHolder propertyValuesHolder1;
        ValueAnimator valueAnimator1;
        int v = 0;
        TypedArray typedArray0 = b.g(resources0, resources$Theme0, attributeSet0, a.g);
        TypedArray typedArray1 = b.g(resources0, resources$Theme0, attributeSet0, a.k);
        ValueAnimator valueAnimator0 = objectAnimator0 == null ? new ValueAnimator() : objectAnimator0;
        int v1 = b.d(xmlResourceParser0, "duration") ? typedArray0.getInt(1, 300) : 300;
        int v2 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "startOffset") == null ? 0 : typedArray0.getInt(2, 0);
        int v3 = xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "valueType") == null ? 4 : typedArray0.getInt(7, 4);
        if(xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "valueFrom") != null && xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "valueTo") != null) {
            if(v3 == 4) {
                TypedValue typedValue0 = typedArray0.peekValue(5);
                int v4 = typedValue0 == null ? typedValue0.type : 0;
                TypedValue typedValue1 = typedArray0.peekValue(6);
                boolean z = typedValue1 != null;
                v3 = (typedValue0 == null || !a.c(v4)) && (!z || !a.c((z ? typedValue1.type : 0))) ? 0 : 3;
            }
            PropertyValuesHolder propertyValuesHolder0 = a.b(typedArray0, v3, 5, 6, "");
            if(propertyValuesHolder0 != null) {
                valueAnimator0.setValues(new PropertyValuesHolder[]{propertyValuesHolder0});
            }
        }
        valueAnimator0.setDuration(((long)v1));
        valueAnimator0.setStartDelay(((long)v2));
        valueAnimator0.setRepeatCount((xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "repeatCount") == null ? 0 : typedArray0.getInt(3, 0)));
        valueAnimator0.setRepeatMode((xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "repeatMode") == null ? 1 : typedArray0.getInt(4, 1)));
        if(typedArray1 == null) {
            valueAnimator1 = valueAnimator0;
        }
        else {
            String s = b.c(typedArray1, xmlResourceParser0, "pathData", 1);
            if(s == null) {
                valueAnimator1 = valueAnimator0;
                ((ObjectAnimator)valueAnimator0).setPropertyName(b.c(typedArray1, xmlResourceParser0, "propertyName", 0));
            }
            else {
                String s1 = b.c(typedArray1, xmlResourceParser0, "propertyXName", 2);
                String s2 = b.c(typedArray1, xmlResourceParser0, "propertyYName", 3);
                if(s1 == null && s2 == null) {
                    throw new InflateException(typedArray1.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path path0 = new Path();
                d[] arr_d = B.g(s);
                try {
                    d.b(arr_d, path0);
                }
                catch(RuntimeException runtimeException0) {
                    throw new RuntimeException("Error in parsing " + s, runtimeException0);
                }
                PathMeasure pathMeasure0 = new PathMeasure(path0, false);
                ArrayList arrayList0 = new ArrayList();
                arrayList0.add(0.0f);
                float f = 0.0f;
                do {
                    f += pathMeasure0.getLength();
                    arrayList0.add(f);
                }
                while(pathMeasure0.nextContour());
                PathMeasure pathMeasure1 = new PathMeasure(path0, false);
                int v5 = Math.min(100, ((int)(f / 0.5f)) + 1);
                float[] arr_f = new float[v5];
                float[] arr_f1 = new float[v5];
                float[] arr_f2 = new float[2];
                valueAnimator1 = valueAnimator0;
                float f1 = 0.0f;
                int v7 = 0;
                for(int v6 = 0; true; ++v6) {
                    propertyValuesHolder1 = null;
                    if(v6 >= v5) {
                        break;
                    }
                    pathMeasure1.getPosTan(f1 - ((float)(((Float)arrayList0.get(v7)))), arr_f2, null);
                    arr_f[v6] = arr_f2[0];
                    arr_f1[v6] = arr_f2[1];
                    f1 += f / ((float)(v5 - 1));
                    if(v7 + 1 < arrayList0.size() && f1 > ((float)(((Float)arrayList0.get(v7 + 1))))) {
                        pathMeasure1.nextContour();
                        ++v7;
                    }
                }
                PropertyValuesHolder propertyValuesHolder2 = s1 == null ? null : PropertyValuesHolder.ofFloat(s1, arr_f);
                if(s2 != null) {
                    propertyValuesHolder1 = PropertyValuesHolder.ofFloat(s2, arr_f1);
                }
                if(propertyValuesHolder2 == null) {
                    ((ObjectAnimator)valueAnimator0).setValues(new PropertyValuesHolder[]{propertyValuesHolder1});
                }
                else if(propertyValuesHolder1 == null) {
                    ((ObjectAnimator)valueAnimator0).setValues(new PropertyValuesHolder[]{propertyValuesHolder2});
                }
                else {
                    ((ObjectAnimator)valueAnimator0).setValues(new PropertyValuesHolder[]{propertyValuesHolder2, propertyValuesHolder1});
                }
            }
        }
        if(xmlResourceParser0.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null) {
            v = typedArray0.getResourceId(0, 0);
        }
        if(v > 0) {
            valueAnimator2 = valueAnimator1;
            valueAnimator2.setInterpolator(AnimationUtils.loadInterpolator(context0, v));
        }
        else {
            valueAnimator2 = valueAnimator1;
        }
        typedArray0.recycle();
        if(typedArray1 != null) {
            typedArray1.recycle();
        }
        return valueAnimator2;
    }
}

