package H;

import A.d;
import G.j;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;

public final class f {
    public final AccessibilityNodeInfo a;
    public static int b;

    public f(AccessibilityNodeInfo accessibilityNodeInfo0) {
        this.a = accessibilityNodeInfo0;
    }

    public final ArrayList a(String s) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        ArrayList arrayList0 = accessibilityNodeInfo0.getExtras().getIntegerArrayList(s);
        if(arrayList0 == null) {
            arrayList0 = new ArrayList();
            accessibilityNodeInfo0.getExtras().putIntegerArrayList(s, arrayList0);
        }
        return arrayList0;
    }

    public static String b(int v) {
        switch(v) {
            case 1: {
                return "ACTION_FOCUS";
            }
            case 2: {
                return "ACTION_CLEAR_FOCUS";
            }
            case 4: {
                return "ACTION_SELECT";
            }
            case 8: {
                return "ACTION_CLEAR_SELECTION";
            }
            case 16: {
                return "ACTION_CLICK";
            }
            case 0x20: {
                return "ACTION_LONG_CLICK";
            }
            case 0x40: {
                return "ACTION_ACCESSIBILITY_FOCUS";
            }
            case 0x80: {
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            }
            case 0x100: {
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            }
            case 0x200: {
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            }
            case 0x400: {
                return "ACTION_NEXT_HTML_ELEMENT";
            }
            case 0x800: {
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            }
            case 0x1000: {
                return "ACTION_SCROLL_FORWARD";
            }
            case 0x2000: {
                return "ACTION_SCROLL_BACKWARD";
            }
            case 0x4000: {
                return "ACTION_COPY";
            }
            case 0x8000: {
                return "ACTION_PASTE";
            }
            case 0x10000: {
                return "ACTION_CUT";
            }
            case 0x20000: {
                return "ACTION_SET_SELECTION";
            }
            case 0x40000: {
                return "ACTION_EXPAND";
            }
            case 0x80000: {
                return "ACTION_COLLAPSE";
            }
            case 0x200000: {
                return "ACTION_SET_TEXT";
            }
            case 0x1020036: {
                return "ACTION_SHOW_ON_SCREEN";
            }
            case 0x1020037: {
                return "ACTION_SCROLL_TO_POSITION";
            }
            case 0x1020038: {
                return "ACTION_SCROLL_UP";
            }
            case 0x1020039: {
                return "ACTION_SCROLL_LEFT";
            }
            case 0x102003A: {
                return "ACTION_SCROLL_DOWN";
            }
            case 0x102003B: {
                return "ACTION_SCROLL_RIGHT";
            }
            case 0x102003C: {
                return "ACTION_CONTEXT_CLICK";
            }
            case 0x102003D: {
                return "ACTION_SET_PROGRESS";
            }
            case 0x1020042: {
                return "ACTION_MOVE_WINDOW";
            }
            case 0x1020044: {
                return "ACTION_SHOW_TOOLTIP";
            }
            case 0x1020045: {
                return "ACTION_HIDE_TOOLTIP";
            }
            case 0x1020046: {
                return "ACTION_PAGE_UP";
            }
            case 0x1020047: {
                return "ACTION_PAGE_DOWN";
            }
            case 0x1020048: {
                return "ACTION_PAGE_LEFT";
            }
            case 0x1020049: {
                return "ACTION_PAGE_RIGHT";
            }
            case 0x102004A: {
                return "ACTION_PRESS_AND_HOLD";
            }
            case 0x1020054: {
                return "ACTION_IME_ENTER";
            }
            case 0x1020055: {
                return "ACTION_DRAG_START";
            }
            case 0x1020056: {
                return "ACTION_DRAG_DROP";
            }
            case 0x1020057: {
                return "ACTION_DRAG_CANCEL";
            }
            case 0x102005E: {
                return "ACTION_SCROLL_IN_DIRECTION";
            }
            default: {
                return "ACTION_UNKNOWN";
            }
        }
    }

    public final boolean c(int v) {
        Bundle bundle0 = this.a.getExtras();
        return bundle0 != null && (bundle0.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & v) == v;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfo0 = ((f)object0).a;
        return this.a == null ? accessibilityNodeInfo0 == null : this.a.equals(accessibilityNodeInfo0);
    }

    @Override
    public final int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public final String toString() {
        CharSequence charSequence0;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        Rect rect0 = new Rect();
        AccessibilityNodeInfo accessibilityNodeInfo0 = this.a;
        accessibilityNodeInfo0.getBoundsInParent(rect0);
        stringBuilder0.append("; boundsInParent: " + rect0);
        accessibilityNodeInfo0.getBoundsInScreen(rect0);
        stringBuilder0.append("; boundsInScreen: " + rect0);
        if(Build.VERSION.SDK_INT >= 34) {
            j.c(accessibilityNodeInfo0, rect0);
        }
        else {
            Rect rect1 = (Rect)accessibilityNodeInfo0.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
            if(rect1 != null) {
                rect0.set(rect1.left, rect1.top, rect1.right, rect1.bottom);
            }
        }
        stringBuilder0.append("; boundsInWindow: " + rect0);
        stringBuilder0.append("; packageName: ");
        stringBuilder0.append(accessibilityNodeInfo0.getPackageName());
        stringBuilder0.append("; className: ");
        stringBuilder0.append(accessibilityNodeInfo0.getClassName());
        stringBuilder0.append("; text: ");
        if(this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty()) {
            charSequence0 = accessibilityNodeInfo0.getText();
        }
        else {
            ArrayList arrayList0 = this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            ArrayList arrayList1 = this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            ArrayList arrayList2 = this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            ArrayList arrayList3 = this.a("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            charSequence0 = new SpannableString(TextUtils.substring(accessibilityNodeInfo0.getText(), 0, accessibilityNodeInfo0.getText().length()));
            for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
                ((SpannableString)charSequence0).setSpan(new a(((int)(((Integer)arrayList3.get(v1)))), this, accessibilityNodeInfo0.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((int)(((Integer)arrayList0.get(v1)))), ((int)(((Integer)arrayList1.get(v1)))), ((int)(((Integer)arrayList2.get(v1)))));
            }
        }
        stringBuilder0.append(charSequence0);
        stringBuilder0.append("; error: ");
        stringBuilder0.append(accessibilityNodeInfo0.getError());
        stringBuilder0.append("; maxTextLength: ");
        stringBuilder0.append(accessibilityNodeInfo0.getMaxTextLength());
        stringBuilder0.append("; stateDescription: ");
        int v2 = Build.VERSION.SDK_INT;
        stringBuilder0.append((v2 < 30 ? accessibilityNodeInfo0.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY") : d.c(accessibilityNodeInfo0)));
        stringBuilder0.append("; contentDescription: ");
        stringBuilder0.append(accessibilityNodeInfo0.getContentDescription());
        stringBuilder0.append("; tooltipText: ");
        stringBuilder0.append((v2 < 28 ? accessibilityNodeInfo0.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY") : accessibilityNodeInfo0.getTooltipText()));
        stringBuilder0.append("; viewIdResName: ");
        stringBuilder0.append(accessibilityNodeInfo0.getViewIdResourceName());
        stringBuilder0.append("; uniqueId: ");
        stringBuilder0.append((v2 < 33 ? accessibilityNodeInfo0.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY") : e.a(accessibilityNodeInfo0)));
        stringBuilder0.append("; checkable: ");
        stringBuilder0.append(accessibilityNodeInfo0.isCheckable());
        stringBuilder0.append("; checked: ");
        stringBuilder0.append(accessibilityNodeInfo0.isChecked());
        stringBuilder0.append("; focusable: ");
        stringBuilder0.append(accessibilityNodeInfo0.isFocusable());
        stringBuilder0.append("; focused: ");
        stringBuilder0.append(accessibilityNodeInfo0.isFocused());
        stringBuilder0.append("; selected: ");
        stringBuilder0.append(accessibilityNodeInfo0.isSelected());
        stringBuilder0.append("; clickable: ");
        stringBuilder0.append(accessibilityNodeInfo0.isClickable());
        stringBuilder0.append("; longClickable: ");
        stringBuilder0.append(accessibilityNodeInfo0.isLongClickable());
        stringBuilder0.append("; contextClickable: ");
        stringBuilder0.append((v2 < 23 ? false : accessibilityNodeInfo0.isContextClickable()));
        stringBuilder0.append("; enabled: ");
        stringBuilder0.append(accessibilityNodeInfo0.isEnabled());
        stringBuilder0.append("; password: ");
        stringBuilder0.append(accessibilityNodeInfo0.isPassword());
        stringBuilder0.append("; scrollable: " + accessibilityNodeInfo0.isScrollable());
        stringBuilder0.append("; containerTitle: ");
        stringBuilder0.append((v2 < 34 ? accessibilityNodeInfo0.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY") : j.d(accessibilityNodeInfo0)));
        stringBuilder0.append("; granularScrollingSupported: ");
        stringBuilder0.append(this.c(0x4000000));
        stringBuilder0.append("; importantForAccessibility: ");
        stringBuilder0.append((v2 < 24 ? true : accessibilityNodeInfo0.isImportantForAccessibility()));
        stringBuilder0.append("; visible: ");
        stringBuilder0.append(accessibilityNodeInfo0.isVisibleToUser());
        stringBuilder0.append("; isTextSelectable: ");
        stringBuilder0.append((v2 < 33 ? this.c(0x800000) : e.b(accessibilityNodeInfo0)));
        stringBuilder0.append("; accessibilityDataSensitive: ");
        stringBuilder0.append((v2 < 34 ? this.c(0x40) : j.g(accessibilityNodeInfo0)));
        stringBuilder0.append("; [");
        List list0 = accessibilityNodeInfo0.getActionList();
        ArrayList arrayList4 = new ArrayList();
        int v3 = list0.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            arrayList4.add(new H.d(list0.get(v4), 0, null));
        }
        for(int v = 0; v < arrayList4.size(); ++v) {
            H.d d0 = (H.d)arrayList4.get(v);
            String s = f.b(((AccessibilityNodeInfo.AccessibilityAction)d0.a).getId());
            if(s.equals("ACTION_UNKNOWN")) {
                Object object0 = d0.a;
                if(((AccessibilityNodeInfo.AccessibilityAction)object0).getLabel() != null) {
                    s = ((AccessibilityNodeInfo.AccessibilityAction)object0).getLabel().toString();
                }
            }
            stringBuilder0.append(s);
            if(v != arrayList4.size() - 1) {
                stringBuilder0.append(", ");
            }
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }
}

