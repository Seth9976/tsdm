package H;

import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;

public final class d {
    public final Object a;
    public final int b;
    public static final d c;
    public static final d d;
    public static final d e;
    public static final d f;

    static {
        new d(null, 1, null);
        new d(null, 2, null);
        new d(null, 4, null);
        new d(null, 8, null);
        new d(null, 16, null);
        new d(null, 0x20, null);
        new d(null, 0x40, null);
        new d(null, 0x80, null);
        new d(null, 0x100, g.class);
        new d(null, 0x200, g.class);
        new d(null, 0x400, h.class);
        new d(null, 0x800, h.class);
        d.c = new d(null, 0x1000, null);
        d.d = new d(null, 0x2000, null);
        new d(null, 0x4000, null);
        new d(null, 0x8000, null);
        new d(null, 0x10000, null);
        new d(null, 0x20000, l.class);
        new d(null, 0x40000, null);
        new d(null, 0x80000, null);
        new d(null, 0x100000, null);
        new d(null, 0x200000, m.class);
        int v = Build.VERSION.SDK_INT;
        new d((v < 23 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN), 0x1020036, null);
        new d((v < 23 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION), 0x1020037, j.class);
        d.e = new d((v < 23 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP), 0x1020038, null);
        new d((v < 23 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT), 0x1020039, null);
        d.f = new d((v < 23 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN), 0x102003A, null);
        new d((v < 23 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT), 0x102003B, null);
        new d((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP), 0x1020046, null);
        new d((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN), 0x1020047, null);
        new d((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT), 0x1020048, null);
        new d((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT), 0x1020049, null);
        new d((v < 23 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK), 0x102003C, null);
        new d((v < 24 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS), 0x102003D, k.class);
        new d((v < 26 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW), 0x1020042, i.class);
        new d((v < 28 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP), 0x1020044, null);
        new d((v < 28 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP), 0x1020045, null);
        new d((v < 30 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD), 0x102004A, null);
        new d((v < 30 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER), 0x1020054, null);
        new d((v < 0x20 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START), 0x1020055, null);
        new d((v < 0x20 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP), 0x1020056, null);
        new d((v < 0x20 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL), 0x1020057, null);
        new d((v < 33 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS), 0x1020058, null);
        new d((v < 34 ? null : G.j.a()), 0x102005E, null);
    }

    public d(Object object0, int v, Class class0) {
        this.b = v;
        if(object0 == null) {
            this.a = new AccessibilityNodeInfo.AccessibilityAction(v, null);
            return;
        }
        this.a = object0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(!(object0 instanceof d)) {
            return false;
        }
        Object object1 = ((d)object0).a;
        return this.a == null ? object1 == null : this.a.equals(object1);
    }

    @Override
    public final int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AccessibilityActionCompat: ");
        String s = f.b(this.b);
        if(s.equals("ACTION_UNKNOWN")) {
            Object object0 = this.a;
            if(((AccessibilityNodeInfo.AccessibilityAction)object0).getLabel() != null) {
                s = ((AccessibilityNodeInfo.AccessibilityAction)object0).getLabel().toString();
            }
        }
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }
}

