package i0;

import G.A;
import G.C;
import G.N;
import H.b;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import m0.a;
import n1.g;
import z1.i;

public final class o implements m {
    public static final int b;

    static {
        new ArrayList(new g(new Integer[]{1, 2, 4, 8, 16, 0x20, 0x40, 0x80}, true));
    }

    public static k a(Activity activity0) {
        N n0;
        Rect rect0;
        int v = 0;
        int v1 = Build.VERSION.SDK_INT;
        if(v1 >= 30) {
            rect0 = ((WindowManager)b.j(activity0)).getCurrentWindowMetrics().getBounds();
            i.d(rect0, "wm.currentWindowMetrics.bounds");
        }
        else if(v1 >= 29) {
            Configuration configuration0 = activity0.getResources().getConfiguration();
            try {
                Field field0 = Configuration.class.getDeclaredField("windowConfiguration");
                field0.setAccessible(true);
                Object object0 = field0.get(configuration0);
                Object object1 = object0.getClass().getDeclaredMethod("getBounds").invoke(object0);
                i.c(object1, "null cannot be cast to non-null type android.graphics.Rect");
                rect0 = new Rect(((Rect)object1));
            }
            catch(NoSuchFieldException noSuchFieldException0) {
                Log.w("o", noSuchFieldException0);
                rect0 = o.b(activity0);
            }
            catch(NoSuchMethodException noSuchMethodException0) {
                Log.w("o", noSuchMethodException0);
                rect0 = o.b(activity0);
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.w("o", illegalAccessException0);
                rect0 = o.b(activity0);
            }
            catch(InvocationTargetException invocationTargetException0) {
                Log.w("o", invocationTargetException0);
                rect0 = o.b(activity0);
            }
        }
        else if(v1 >= 28) {
            rect0 = o.b(activity0);
        }
        else if(v1 >= 24) {
            rect0 = new Rect();
            Display display0 = activity0.getWindowManager().getDefaultDisplay();
            display0.getRectSize(rect0);
            if(!activity0.isInMultiWindowMode()) {
                Point point0 = new Point();
                display0.getRealSize(point0);
                Resources resources0 = activity0.getResources();
                int v2 = resources0.getIdentifier("navigation_bar_height", "dimen", "android");
                if(v2 > 0) {
                    v = resources0.getDimensionPixelSize(v2);
                }
                int v3 = rect0.bottom + v;
                if(v3 == point0.y) {
                    rect0.bottom = v3;
                }
                else {
                    int v4 = rect0.right + v;
                    if(v4 == point0.x) {
                        rect0.right = v4;
                    }
                }
            }
        }
        else {
            Display display1 = activity0.getWindowManager().getDefaultDisplay();
            i.d(display1, "defaultDisplay");
            Point point1 = new Point();
            display1.getRealSize(point1);
            Rect rect1 = new Rect();
            int v5 = point1.x;
            if(v5 == 0) {
                display1.getRectSize(rect1);
            }
            else {
                int v6 = point1.y;
                if(v6 == 0) {
                    display1.getRectSize(rect1);
                }
                else {
                    rect1.right = v5;
                    rect1.bottom = v6;
                }
            }
            rect0 = rect1;
        }
        int v7 = Build.VERSION.SDK_INT;
        if(v7 >= 30) {
            n0 = a.a.a(activity0);
            return new k(new f0.b(rect0), n0);
        }
        C c0 = v7 >= 29 ? new C() : new A();
        n0 = c0.b();
        i.d(n0, "{\n            WindowInse…ilder().build()\n        }");
        return new k(new f0.b(rect0), n0);
    }

    public static Rect b(Activity activity0) {
        DisplayCutout displayCutout0;
        Rect rect0 = new Rect();
        Configuration configuration0 = activity0.getResources().getConfiguration();
        try {
            Field field0 = Configuration.class.getDeclaredField("windowConfiguration");
            field0.setAccessible(true);
            Object object0 = field0.get(configuration0);
            if(activity0.isInMultiWindowMode()) {
                Object object1 = object0.getClass().getDeclaredMethod("getBounds").invoke(object0);
                i.c(object1, "null cannot be cast to non-null type android.graphics.Rect");
                rect0.set(((Rect)object1));
            }
            else {
                Object object2 = object0.getClass().getDeclaredMethod("getAppBounds").invoke(object0);
                i.c(object2, "null cannot be cast to non-null type android.graphics.Rect");
                rect0.set(((Rect)object2));
            }
            goto label_32;
        }
        catch(NoSuchFieldException noSuchFieldException0) {
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            Log.w("o", noSuchMethodException0);
            activity0.getWindowManager().getDefaultDisplay().getRectSize(rect0);
            goto label_32;
        }
        catch(IllegalAccessException illegalAccessException0) {
            Log.w("o", illegalAccessException0);
            activity0.getWindowManager().getDefaultDisplay().getRectSize(rect0);
            goto label_32;
        }
        catch(InvocationTargetException invocationTargetException0) {
            goto label_30;
        }
        Log.w("o", noSuchFieldException0);
        activity0.getWindowManager().getDefaultDisplay().getRectSize(rect0);
        goto label_32;
    label_30:
        Log.w("o", invocationTargetException0);
        activity0.getWindowManager().getDefaultDisplay().getRectSize(rect0);
    label_32:
        Display display0 = activity0.getWindowManager().getDefaultDisplay();
        Point point0 = new Point();
        i.d(display0, "currentDisplay");
        display0.getRealSize(point0);
        if(!activity0.isInMultiWindowMode()) {
            Resources resources0 = activity0.getResources();
            int v = resources0.getIdentifier("navigation_bar_height", "dimen", "android");
            int v1 = v <= 0 ? 0 : resources0.getDimensionPixelSize(v);
            int v2 = rect0.bottom + v1;
            if(v2 == point0.y) {
                rect0.bottom = v2;
            }
            else {
                int v3 = rect0.right + v1;
                if(v3 == point0.x) {
                    rect0.right = v3;
                }
                else if(rect0.left == v1) {
                    rect0.left = 0;
                }
            }
        }
        if((rect0.width() < point0.x || rect0.height() < point0.y) && !activity0.isInMultiWindowMode()) {
            try {
                Constructor constructor0 = Class.forName("android.view.DisplayInfo").getConstructor();
                constructor0.setAccessible(true);
                Object object3 = constructor0.newInstance();
                Method method0 = display0.getClass().getDeclaredMethod("getDisplayInfo", object3.getClass());
                method0.setAccessible(true);
                method0.invoke(display0, object3);
                Field field1 = object3.getClass().getDeclaredField("displayCutout");
                field1.setAccessible(true);
                Object object4 = field1.get(object3);
                if(n.p(object4)) {
                    displayCutout0 = (DisplayCutout)object4;
                }
                else {
                    goto label_80;
                }
                goto label_81;
            }
            catch(ClassNotFoundException classNotFoundException0) {
                Log.w("o", classNotFoundException0);
            }
            catch(NoSuchMethodException noSuchMethodException1) {
                Log.w("o", noSuchMethodException1);
            }
            catch(NoSuchFieldException noSuchFieldException1) {
                Log.w("o", noSuchFieldException1);
            }
            catch(IllegalAccessException illegalAccessException1) {
                Log.w("o", illegalAccessException1);
            }
            catch(InvocationTargetException invocationTargetException1) {
                Log.w("o", invocationTargetException1);
            }
            catch(InstantiationException instantiationException0) {
                Log.w("o", instantiationException0);
            }
        label_80:
            displayCutout0 = null;
        label_81:
            if(displayCutout0 != null) {
                if(rect0.left == displayCutout0.getSafeInsetLeft()) {
                    rect0.left = 0;
                }
                if(point0.x - rect0.right == displayCutout0.getSafeInsetRight()) {
                    int v4 = rect0.right;
                    rect0.right = displayCutout0.getSafeInsetRight() + v4;
                }
                if(rect0.top == displayCutout0.getSafeInsetTop()) {
                    rect0.top = 0;
                }
                if(point0.y - rect0.bottom == displayCutout0.getSafeInsetBottom()) {
                    int v5 = rect0.bottom;
                    rect0.bottom = displayCutout0.getSafeInsetBottom() + v5;
                }
            }
        }
        return rect0;
    }
}

