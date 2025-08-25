package G;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.reflect.Field;
import java.util.List;

public abstract class x {
    public static Field a = null;
    public static boolean b = false;
    public static final n c;

    static {
        x.c = new n();
    }

    public static View.AccessibilityDelegate a(View view0) {
        if(Build.VERSION.SDK_INT >= 29) {
            return v.a(view0);
        }
        if(!x.b) {
            if(x.a == null) {
                try {
                    Field field0 = View.class.getDeclaredField("mAccessibilityDelegate");
                    x.a = field0;
                    field0.setAccessible(true);
                }
                catch(Throwable unused_ex) {
                    x.b = true;
                    return null;
                }
            }
            try {
                Object object0 = x.a.get(view0);
                if(object0 instanceof View.AccessibilityDelegate) {
                    return (View.AccessibilityDelegate)object0;
                }
            }
            catch(Throwable unused_ex) {
                x.b = true;
            }
        }
        return null;
    }

    public static void b(View view0, int v) {
        CharSequence charSequence1;
        AccessibilityManager accessibilityManager0 = (AccessibilityManager)view0.getContext().getSystemService("accessibility");
        if(accessibilityManager0.isEnabled()) {
            int v1 = Build.VERSION.SDK_INT;
            CharSequence charSequence0 = null;
            Class class0 = CharSequence.class;
            if(v1 >= 28) {
                charSequence1 = u.a(view0);
            }
            else {
                charSequence1 = view0.getTag(0x7F0800C2);  // id:tag_accessibility_pane_title
                if(!class0.isInstance(charSequence1)) {
                    charSequence1 = null;
                }
            }
            boolean z = charSequence1 != null && view0.isShown() && view0.getWindowVisibility() == 0;
            int v2 = 0x20;
            if(view0.getAccessibilityLiveRegion() != 0 || z) {
                goto label_38;
            }
            if(v == 0x20) {
                AccessibilityEvent accessibilityEvent0 = AccessibilityEvent.obtain();
                view0.onInitializeAccessibilityEvent(accessibilityEvent0);
                accessibilityEvent0.setEventType(0x20);
                accessibilityEvent0.setContentChangeTypes(0x20);
                accessibilityEvent0.setSource(view0);
                view0.onPopulateAccessibilityEvent(accessibilityEvent0);
                List list0 = accessibilityEvent0.getText();
                if(v1 >= 28) {
                    charSequence0 = u.a(view0);
                }
                else {
                    Object object0 = view0.getTag(0x7F0800C2);  // id:tag_accessibility_pane_title
                    if(class0.isInstance(object0)) {
                        charSequence0 = object0;
                    }
                }
                list0.add(charSequence0);
                accessibilityManager0.sendAccessibilityEvent(accessibilityEvent0);
                return;
            }
            if(view0.getParent() != null) {
                ViewParent viewParent0 = view0.getParent();
                try {
                    viewParent0.notifySubtreeAccessibilityStateChanged(view0, view0, v);
                }
                catch(AbstractMethodError abstractMethodError0) {
                    Log.e("ViewCompat", view0.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", abstractMethodError0);
                }
                return;
            label_38:
                AccessibilityEvent accessibilityEvent1 = AccessibilityEvent.obtain();
                if(!z) {
                    v2 = 0x800;
                }
                accessibilityEvent1.setEventType(v2);
                accessibilityEvent1.setContentChangeTypes(v);
                if(z) {
                    List list1 = accessibilityEvent1.getText();
                    if(v1 >= 28) {
                        charSequence0 = u.a(view0);
                    }
                    else {
                        Object object1 = view0.getTag(0x7F0800C2);  // id:tag_accessibility_pane_title
                        if(class0.isInstance(object1)) {
                            charSequence0 = object1;
                        }
                    }
                    list1.add(charSequence0);
                    if(view0.getImportantForAccessibility() == 0) {
                        view0.setImportantForAccessibility(1);
                    }
                }
                view0.sendAccessibilityEventUnchecked(accessibilityEvent1);
            }
        }
    }

    public static void c(View view0, Context context0, int[] arr_v, AttributeSet attributeSet0, TypedArray typedArray0, int v) {
        if(Build.VERSION.SDK_INT >= 29) {
            v.b(view0, context0, arr_v, attributeSet0, typedArray0, v, 0);
        }
    }

    public static void d(View view0, b b0) {
        if(b0 == null && x.a(view0) instanceof a) {
            b0 = new b();
        }
        if(view0.getImportantForAccessibility() == 0) {
            view0.setImportantForAccessibility(1);
        }
        view0.setAccessibilityDelegate((b0 == null ? null : b0.b));
    }

    public static void e(View view0, CharSequence charSequence0) {
        new m(0x7F0800C2, CharSequence.class, 8, 28, 0).g(view0, charSequence0);  // id:tag_accessibility_pane_title
        n n0 = x.c;
        if(charSequence0 != null) {
            boolean z = view0.isShown() && view0.getWindowVisibility() == 0;
            n0.i.put(view0, Boolean.valueOf(z));
            view0.addOnAttachStateChangeListener(n0);
            if(view0.isAttachedToWindow()) {
                view0.getViewTreeObserver().addOnGlobalLayoutListener(n0);
            }
            return;
        }
        n0.i.remove(view0);
        view0.removeOnAttachStateChangeListener(n0);
        view0.getViewTreeObserver().removeOnGlobalLayoutListener(n0);
    }
}

