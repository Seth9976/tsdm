package K;

import G.b;
import H.d;
import H.f;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;

public final class e extends b {
    @Override  // G.b
    public final void a(View view0, AccessibilityEvent accessibilityEvent0) {
        super.a(view0, accessibilityEvent0);
        accessibilityEvent0.setClassName(ScrollView.class.getName());
        accessibilityEvent0.setScrollable(((NestedScrollView)view0).getScrollRange() > 0);
        accessibilityEvent0.setScrollX(((NestedScrollView)view0).getScrollX());
        accessibilityEvent0.setScrollY(((NestedScrollView)view0).getScrollY());
        accessibilityEvent0.setMaxScrollX(((NestedScrollView)view0).getScrollX());
        accessibilityEvent0.setMaxScrollY(((NestedScrollView)view0).getScrollRange());
    }

    @Override  // G.b
    public final void b(View view0, f f0) {
        AccessibilityNodeInfo accessibilityNodeInfo0 = f0.a;
        this.a.onInitializeAccessibilityNodeInfo(view0, accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName("android.widget.ScrollView");
        if(((NestedScrollView)view0).isEnabled()) {
            int v = ((NestedScrollView)view0).getScrollRange();
            if(v > 0) {
                accessibilityNodeInfo0.setScrollable(true);
                if(((NestedScrollView)view0).getScrollY() > 0) {
                    accessibilityNodeInfo0.addAction(((AccessibilityNodeInfo.AccessibilityAction)d.d.a));
                    accessibilityNodeInfo0.addAction(((AccessibilityNodeInfo.AccessibilityAction)d.e.a));
                }
                if(((NestedScrollView)view0).getScrollY() < v) {
                    accessibilityNodeInfo0.addAction(((AccessibilityNodeInfo.AccessibilityAction)d.c.a));
                    accessibilityNodeInfo0.addAction(((AccessibilityNodeInfo.AccessibilityAction)d.f.a));
                }
            }
        }
    }

    @Override  // G.b
    public final boolean c(View view0, int v, Bundle bundle0) {
        if(super.c(view0, v, bundle0)) {
            return true;
        }
        if(((NestedScrollView)view0).isEnabled()) {
            int v1 = ((NestedScrollView)view0).getHeight();
            Rect rect0 = new Rect();
            if(((NestedScrollView)view0).getMatrix().isIdentity() && ((NestedScrollView)view0).getGlobalVisibleRect(rect0)) {
                v1 = rect0.height();
            }
            switch(v) {
                case 0x2000: 
                case 0x1020038: {
                    int v5 = ((NestedScrollView)view0).getPaddingBottom();
                    int v6 = ((NestedScrollView)view0).getPaddingTop();
                    int v7 = Math.max(((NestedScrollView)view0).getScrollY() - (v1 - v5 - v6), 0);
                    if(v7 != ((NestedScrollView)view0).getScrollY()) {
                        ((NestedScrollView)view0).t(-((NestedScrollView)view0).getScrollX(), v7 - ((NestedScrollView)view0).getScrollY(), true);
                        return true;
                    }
                    break;
                }
                case 0x1000: 
                case 0x102003A: {
                    int v2 = ((NestedScrollView)view0).getPaddingBottom();
                    int v3 = ((NestedScrollView)view0).getPaddingTop();
                    int v4 = Math.min(((NestedScrollView)view0).getScrollY() + (v1 - v2 - v3), ((NestedScrollView)view0).getScrollRange());
                    if(v4 != ((NestedScrollView)view0).getScrollY()) {
                        ((NestedScrollView)view0).t(-((NestedScrollView)view0).getScrollX(), v4 - ((NestedScrollView)view0).getScrollY(), true);
                        return true;
                    }
                    break;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }
}

