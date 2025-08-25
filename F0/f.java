package f0;

import F1.a;
import O2.p;
import android.util.Log;
import d2.b;
import java.util.ArrayList;
import java.util.List;
import n1.m;
import n1.u;
import s3.h;
import z1.i;

public final class f extends h {
    public final Object h;
    public final String i;
    public final int j;
    public final a k;

    public f(Object object0, String s, f0.a a0, int v) {
        i.e(object0, "value");
        List list0;
        b.i(v, "verificationMode");
        super();
        this.h = object0;
        this.i = s;
        this.j = v;
        String s1 = h.n(object0, s);
        i.e(s1, "message");
        a a1 = new a(s1);  // 初始化器: Ljava/lang/Exception;-><init>(Ljava/lang/String;)V
        StackTraceElement[] arr_stackTraceElement = a1.getStackTrace();
        i.d(arr_stackTraceElement, "stackTrace");
        int v1 = arr_stackTraceElement.length - 2 >= 0 ? arr_stackTraceElement.length - 2 : 0;
        if(v1 == 0) {
            list0 = u.i;
        }
        else if(v1 >= arr_stackTraceElement.length) {
            list0 = n1.i.N(arr_stackTraceElement);
        }
        else if(v1 == 1) {
            list0 = m.j(arr_stackTraceElement[arr_stackTraceElement.length - 1]);
        }
        else {
            ArrayList arrayList0 = new ArrayList(v1);
            for(int v2 = arr_stackTraceElement.length - v1; v2 < arr_stackTraceElement.length; ++v2) {
                arrayList0.add(arr_stackTraceElement[v2]);
            }
            list0 = arrayList0;
        }
        a1.setStackTrace(((StackTraceElement[])list0.toArray(new StackTraceElement[0])));
        this.k = a1;
    }

    @Override  // s3.h
    public final h D(String s, y1.b b0) {
        return this;
    }

    @Override  // s3.h
    public final Object d() {
        switch(P.i.b(this.j)) {
            case 0: {
                throw this.k;
            }
            case 1: {
                String s = h.n(this.h, this.i);
                i.e(s, "message");
                Log.d("f", s);
                return null;
            }
            case 2: {
                return null;
            }
            default: {
                throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
            }
        }
    }
}

