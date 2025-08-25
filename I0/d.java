package i0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import n1.y;
import y1.a;
import z1.i;
import z1.k;
import z1.t;
import z1.u;

public final class d extends k implements a {
    public final int j;
    public final e k;

    public d(e e0, int v) {
        this.j = v;
        this.k = e0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        Class class4;
        e e0 = this.k;
        boolean z = true;
        switch(this.j) {
            case 0: {
                Class class2 = e0.a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                i.d(class2, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                Method method1 = class2.getMethod("getBounds");
                Method method2 = class2.getMethod("getType");
                Method method3 = class2.getMethod("getState");
                i.d(method1, "getBoundsMethod");
                u u0 = t.a;
                if(y.g(method1, u0.b(Rect.class)) && Modifier.isPublic(method1.getModifiers())) {
                    i.d(method2, "getTypeMethod");
                    Class class3 = Integer.TYPE;
                    if(y.g(method2, u0.b(class3)) && Modifier.isPublic(method2.getModifiers())) {
                        i.d(method3, "getStateMethod");
                        return y.g(method3, u0.b(class3)) && Modifier.isPublic(method3.getModifiers());
                    }
                    return false;
                }
                return false;
            }
            case 1: {
                try {
                    class4 = null;
                    class4 = e0.b.c();
                }
                catch(ClassNotFoundException unused_ex) {
                }
                if(class4 == null) {
                    return false;
                }
                Class class5 = e0.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                i.d(class5, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method4 = class5.getMethod("addWindowLayoutInfoListener", Activity.class, class4);
                Method method5 = class5.getMethod("removeWindowLayoutInfoListener", class4);
                i.d(method4, "addListenerMethod");
                if(Modifier.isPublic(method4.getModifiers())) {
                    i.d(method5, "removeListenerMethod");
                    return Modifier.isPublic(method5.getModifiers());
                }
                return false;
            }
            case 2: {
                Class class6 = e0.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                i.d(class6, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method method6 = class6.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method method7 = class6.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                i.d(method6, "addListenerMethod");
                if(Modifier.isPublic(method6.getModifiers())) {
                    i.d(method7, "removeListenerMethod");
                    return Modifier.isPublic(method7.getModifiers());
                }
                return false;
            }
            default: {
                Class class0 = e0.c.a.loadClass("androidx.window.extensions.WindowExtensions");
                i.d(class0, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                Method method0 = class0.getMethod("getWindowLayoutComponent");
                Class class1 = e0.a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                i.d(class1, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                i.d(method0, "getWindowLayoutComponentMethod");
                if(!Modifier.isPublic(method0.getModifiers()) || !method0.getReturnType().equals(class1)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }
    }
}

