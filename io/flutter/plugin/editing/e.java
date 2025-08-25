package io.flutter.plugin.editing;

import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import b1.p;
import java.util.ArrayList;

public final class e extends SpannableStringBuilder {
    public int i;
    public int j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public String n;
    public String o;
    public int p;
    public int q;
    public int r;
    public int s;
    public final c t;

    public e(p p0, View view0) {
        this.i = 0;
        this.j = 0;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = new c(view0, this);
        if(p0 != null) {
            this.f(p0);
        }
    }

    public final void a(d d0) {
        if(this.j > 0) {
            Log.e("ListenableEditingState", "adding a listener " + d0.toString() + " in a listener callback");
        }
        if(this.i > 0) {
            Log.w("ListenableEditingState", "a listener was added to EditingState while a batch edit was in progress");
            this.l.add(d0);
            return;
        }
        this.k.add(d0);
    }

    public final void b() {
        ++this.i;
        if(this.j > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        if(this.i == 1 && !this.k.isEmpty()) {
            this.o = this.toString();
            this.p = Selection.getSelectionStart(this);
            this.q = Selection.getSelectionEnd(this);
            this.r = BaseInputConnection.getComposingSpanStart(this);
            this.s = BaseInputConnection.getComposingSpanEnd(this);
        }
    }

    public final void c() {
        int v = this.i;
        if(v == 0) {
            Log.e("ListenableEditingState", "endBatchEdit called without a matching beginBatchEdit");
            return;
        }
        ArrayList arrayList0 = this.k;
        ArrayList arrayList1 = this.l;
        if(v == 1) {
            for(Object object0: arrayList1) {
                ++this.j;
                ((d)object0).a(true);
                --this.j;
            }
            if(!arrayList0.isEmpty()) {
                boolean z = this.toString().equals(this.o);
                boolean z1 = false;
                boolean z2 = this.p != Selection.getSelectionStart(this) || this.q != Selection.getSelectionEnd(this);
                if(this.r != BaseInputConnection.getComposingSpanStart(this) || this.s != BaseInputConnection.getComposingSpanEnd(this)) {
                    z1 = true;
                }
                this.d(!z, z2, z1);
            }
        }
        arrayList0.addAll(arrayList1);
        arrayList1.clear();
        --this.i;
    }

    public final void d(boolean z, boolean z1, boolean z2) {
        if(z || z1 || z2) {
            for(Object object0: this.k) {
                ++this.j;
                ((d)object0).a(z);
                --this.j;
            }
        }
    }

    public final void e(d d0) {
        if(this.j > 0) {
            Log.e("ListenableEditingState", "removing a listener " + d0.toString() + " in a listener callback");
        }
        this.k.remove(d0);
        if(this.i > 0) {
            this.l.remove(d0);
        }
    }

    public final void f(p p0) {
        this.b();
        this.replace(0, this.length(), p0.a);
        int v = p0.b;
        if(v >= 0) {
            Selection.setSelection(this, v, p0.c);
        }
        else {
            Selection.removeSelection(this);
        }
        int v1 = p0.d;
        if(v1 >= 0) {
            int v2 = p0.e;
            if(v1 < v2) {
                this.t.setComposingRegion(v1, v2);
            }
            else {
                BaseInputConnection.removeComposingSpans(this);
            }
        }
        else {
            BaseInputConnection.removeComposingSpans(this);
        }
        this.m.clear();
        this.c();
    }

    @Override  // android.text.SpannableStringBuilder
    public final Editable replace(int v, int v1, CharSequence charSequence0, int v2, int v3) {
        return this.replace(v, v1, charSequence0, v2, v3);
    }

    @Override  // android.text.SpannableStringBuilder
    public final SpannableStringBuilder replace(int v, int v1, CharSequence charSequence0, int v2, int v3) {
        if(this.j > 0) {
            Log.e("ListenableEditingState", "editing state should not be changed in a listener callback");
        }
        String s = this.toString();
        int v4 = v1 - v;
        int v5 = v4 == v3 - v2 ? 0 : 1;
        for(int v6 = 0; v6 < v4 && v5 == 0; ++v6) {
            v5 = this.charAt(v + v6) == charSequence0.charAt(v2 + v6) ? 0 : 1;
        }
        if(v5 != 0) {
            this.n = null;
        }
        int v7 = Selection.getSelectionStart(this);
        int v8 = Selection.getSelectionEnd(this);
        int v9 = BaseInputConnection.getComposingSpanStart(this);
        int v10 = BaseInputConnection.getComposingSpanEnd(this);
        SpannableStringBuilder spannableStringBuilder0 = super.replace(v, v1, charSequence0, v2, v3);
        int v11 = Selection.getSelectionStart(this);
        int v12 = Selection.getSelectionEnd(this);
        int v13 = BaseInputConnection.getComposingSpanStart(this);
        int v14 = BaseInputConnection.getComposingSpanEnd(this);
        g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g0.e = v11;
        g0.f = v12;
        g0.g = v13;
        g0.h = v14;
        g0.a = s;
        g0.b = charSequence0.toString();
        g0.c = v;
        g0.d = v1;
        this.m.add(g0);
        if(this.i > 0) {
            return spannableStringBuilder0;
        }
        this.d(((boolean)v5), Selection.getSelectionStart(this) != v7 || Selection.getSelectionEnd(this) != v8, BaseInputConnection.getComposingSpanStart(this) != v9 || BaseInputConnection.getComposingSpanEnd(this) != v10);
        return spannableStringBuilder0;
    }

    @Override  // android.text.SpannableStringBuilder
    public final void setSpan(Object object0, int v, int v1, int v2) {
        super.setSpan(object0, v, v1, v2);
        int v3 = Selection.getSelectionStart(this);
        int v4 = Selection.getSelectionEnd(this);
        int v5 = BaseInputConnection.getComposingSpanStart(this);
        int v6 = BaseInputConnection.getComposingSpanEnd(this);
        g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g0.e = v3;
        g0.f = v4;
        g0.g = v5;
        g0.h = v6;
        g0.a = this.toString();
        g0.b = "";
        g0.c = -1;
        g0.d = -1;
        this.m.add(g0);
    }

    @Override  // android.text.SpannableStringBuilder
    public final String toString() {
        String s = this.n;
        if(s != null) {
            return s;
        }
        String s1 = super.toString();
        this.n = s1;
        return s1;
    }
}

