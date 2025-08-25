package io.flutter.plugin.editing;

import A2.m;
import G.h;
import L0.a;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.text.Selection;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import b1.n;
import b1.p;
import io.flutter.plugin.platform.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class j implements d {
    public final View a;
    public final InputMethodManager b;
    public final AutofillManager c;
    public final a d;
    public h e;
    public n f;
    public SparseArray g;
    public e h;
    public boolean i;
    public b j;
    public final i k;
    public final io.flutter.plugin.platform.h l;
    public Rect m;
    public final ImeSyncDeferringInsetsCallback n;
    public p o;
    public boolean p;

    public j(View view0, a a0, b1.e e0, i i0, io.flutter.plugin.platform.h h0) {
        this.e = new h(1, 0);
        this.a = view0;
        this.h = new e(null, view0);
        this.b = (InputMethodManager)view0.getContext().getSystemService("input_method");
        int v = Build.VERSION.SDK_INT;
        this.c = v >= 26 ? com.dexterous.flutterlocalnotifications.a.g(view0.getContext().getSystemService(AutofillManager.class)) : null;
        if(v >= 30) {
            ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback0 = new ImeSyncDeferringInsetsCallback(view0);
            this.n = imeSyncDeferringInsetsCallback0;
            imeSyncDeferringInsetsCallback0.install();
        }
        this.d = a0;
        a0.k = new b1.e(this, 20);
        ((c1.p)a0.j).a("TextInputClient.requestExistingInputState", null, null);
        this.k = i0;
        i0.e = this;
        this.l = h0;
        h0.getClass();
    }

    @Override  // io.flutter.plugin.editing.d
    public final void a(boolean z) {
        if(z) {
            String s = this.h.toString();
            if(Build.VERSION.SDK_INT >= 26) {
                AutofillManager autofillManager0 = this.c;
                if(autofillManager0 != null && this.g != null) {
                    int v = ((String)this.f.j.j).hashCode();
                    AutofillValue autofillValue0 = AutofillValue.forText(s);
                    autofillManager0.notifyValueChanged(this.a, v, autofillValue0);
                }
            }
        }
        e e0 = this.h;
        e0.getClass();
        int v1 = Selection.getSelectionStart(e0);
        e e1 = this.h;
        e1.getClass();
        int v2 = Selection.getSelectionEnd(e1);
        e e2 = this.h;
        e2.getClass();
        int v3 = BaseInputConnection.getComposingSpanStart(e2);
        e e3 = this.h;
        e3.getClass();
        int v4 = BaseInputConnection.getComposingSpanEnd(e3);
        e e4 = this.h;
        e4.getClass();
        ArrayList arrayList0 = new ArrayList(e4.m);
        e4.m.clear();
        if(this.o != null && (!this.h.toString().equals(this.o.a) || (v1 != this.o.b || v2 != this.o.c || v3 != this.o.d || v4 != this.o.e))) {
            this.h.toString();
            a a0 = this.d;
            if(this.f.e) {
                int v5 = this.e.c;
                a0.getClass();
                HashMap hashMap0 = new HashMap();
                JSONArray jSONArray0 = new JSONArray();
                for(Object object0: arrayList0) {
                    g g0 = (g)object0;
                    g0.getClass();
                    JSONObject jSONObject0 = new JSONObject();
                    try {
                        jSONObject0.put("oldText", g0.a.toString());
                        jSONObject0.put("deltaText", g0.b.toString());
                        jSONObject0.put("deltaStart", g0.c);
                        jSONObject0.put("deltaEnd", g0.d);
                        jSONObject0.put("selectionBase", g0.e);
                        jSONObject0.put("selectionExtent", g0.f);
                        jSONObject0.put("composingBase", g0.g);
                        jSONObject0.put("composingExtent", g0.h);
                    }
                    catch(JSONException jSONException0) {
                        Log.e("TextEditingDelta", "unable to create JSONObject: " + jSONException0);
                    }
                    jSONArray0.put(jSONObject0);
                }
                hashMap0.put("deltas", jSONArray0);
                List list0 = Arrays.asList(new Serializable[]{v5, hashMap0});
                ((c1.p)a0.j).a("TextInputClient.updateEditingStateWithDeltas", list0, null);
                this.h.m.clear();
            }
            else {
                int v6 = this.e.c;
                String s1 = this.h.toString();
                a0.getClass();
                List list1 = Arrays.asList(new Serializable[]{v6, a.l(s1, v1, v2, v3, v4)});
                ((c1.p)a0.j).a("TextInputClient.updateEditingState", list1, null);
            }
            this.o = new p(this.h.toString(), v1, v2, v3, v4);
            return;
        }
        this.h.m.clear();
    }

    public final void b() {
        this.k.e = null;
        this.l.getClass();
        this.d.k = null;
        this.c();
        this.h.e(this);
        ImeSyncDeferringInsetsCallback imeSyncDeferringInsetsCallback0 = this.n;
        if(imeSyncDeferringInsetsCallback0 != null) {
            imeSyncDeferringInsetsCallback0.remove();
        }
    }

    public final void c() {
        if(Build.VERSION.SDK_INT >= 26) {
            AutofillManager autofillManager0 = this.c;
            if(autofillManager0 != null) {
                n n0 = this.f;
                if(n0 != null) {
                    m m0 = n0.j;
                    if(m0 != null && this.g != null) {
                        autofillManager0.notifyViewExited(this.a, ((String)m0.j).hashCode());
                    }
                }
            }
        }
    }

    public final void d(n n0) {
        if(Build.VERSION.SDK_INT >= 26) {
            if(n0 != null) {
                m m0 = n0.j;
                if(m0 != null) {
                    SparseArray sparseArray0 = new SparseArray();
                    this.g = sparseArray0;
                    n[] arr_n = n0.l;
                    if(arr_n == null) {
                        sparseArray0.put(((String)m0.j).hashCode(), n0);
                        return;
                    }
                    for(int v = 0; v < arr_n.length; ++v) {
                        n n1 = arr_n[v];
                        m m1 = n1.j;
                        if(m1 != null) {
                            SparseArray sparseArray1 = this.g;
                            String s = (String)m1.j;
                            sparseArray1.put(s.hashCode(), n1);
                            AutofillValue autofillValue0 = AutofillValue.forText(((p)m1.l).a);
                            this.c.notifyValueChanged(this.a, s.hashCode(), autofillValue0);
                        }
                    }
                    return;
                }
            }
            this.g = null;
        }
    }
}

