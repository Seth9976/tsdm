package io.flutter.view;

import android.os.Build.VERSION;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityRecord;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class l {
    public final Method a;
    public final Method b;
    public final Method c;
    public final Method d;
    public final Field e;
    public final Method f;

    public l() {
        Field field0;
        Method method5;
        Method method4;
        Method method3;
        Method method2;
        Method method1;
        Class class0 = AccessibilityNodeInfo.class;
        super();
        Method method0 = null;
        try {
            method1 = class0.getMethod("getSourceNodeId");
        }
        catch(NoSuchMethodException unused_ex) {
            Log.w("AccessibilityBridge", "can\'t invoke AccessibilityNodeInfo#getSourceNodeId with reflection");
            method1 = null;
        }
        try {
            method2 = AccessibilityRecord.class.getMethod("getSourceNodeId");
        }
        catch(NoSuchMethodException unused_ex) {
            Log.w("AccessibilityBridge", "can\'t invoke AccessibiiltyRecord#getSourceNodeId with reflection");
            method2 = null;
        }
        Class class1 = Integer.TYPE;
        if(Build.VERSION.SDK_INT <= 26) {
            try {
                method3 = class0.getMethod("getParentNodeId");
            }
            catch(NoSuchMethodException unused_ex) {
                Log.w("AccessibilityBridge", "can\'t invoke getParentNodeId with reflection");
                method3 = null;
            }
            try {
                method4 = class0.getMethod("getChildId", class1);
            }
            catch(NoSuchMethodException unused_ex) {
                Log.w("AccessibilityBridge", "can\'t invoke getChildId with reflection");
                method4 = null;
            }
            method5 = null;
            field0 = null;
            method0 = method3;
        }
        else {
            try {
                field0 = class0.getDeclaredField("mChildNodeIds");
                field0.setAccessible(true);
                method5 = Class.forName("android.util.LongArray").getMethod("get", class1);
                method4 = null;
            }
            catch(NoSuchFieldException | ClassNotFoundException | NoSuchMethodException | NullPointerException unused_ex) {
                Log.w("AccessibilityBridge", "can\'t access childNodeIdsField with reflection");
                method4 = null;
                method5 = null;
                field0 = null;
            }
        }
        this.a = method1;
        this.b = method0;
        this.c = method2;
        this.d = method4;
        this.e = field0;
        this.f = method5;
    }

    public static Long a(l l0, AccessibilityRecord accessibilityRecord0) {
        Method method0 = l0.c;
        if(method0 != null) {
            try {
                return (Long)method0.invoke(accessibilityRecord0);
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.w("AccessibilityBridge", "Failed to access the getRecordSourceNodeId method.", illegalAccessException0);
                return null;
            }
            catch(InvocationTargetException invocationTargetException0) {
                Log.w("AccessibilityBridge", "The getRecordSourceNodeId method threw an exception when invoked.", invocationTargetException0);
                return null;
            }
        }
        return null;
    }

    public static boolean b(int v, long v1) {
        return (v1 & 1L << v) != 0L;
    }
}

