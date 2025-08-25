package j1;

import c1.b;
import java.util.ArrayList;
import java.util.List;

public final class c implements b {
    public final int i;
    public final a j;

    public c(a a0, int v) {
        this.i = v;
        this.j = a0;
        super();
    }

    @Override  // c1.b
    public final void B(Object object0, L0.a a0) {
        switch(this.i) {
            case 0: {
                ArrayList arrayList1 = new ArrayList();
                String s1 = (String)((ArrayList)object0).get(0);
                try {
                    arrayList1.add(0, Boolean.valueOf(this.j.i.edit().remove(s1).commit()));
                }
                catch(Throwable throwable1) {
                    arrayList1 = android.support.v4.media.session.a.V(throwable1);
                }
                a0.c(arrayList1);
                return;
            }
            case 1: {
                ArrayList arrayList2 = new ArrayList();
                String s2 = (String)((ArrayList)object0).get(0);
                Boolean boolean0 = (Boolean)((ArrayList)object0).get(1);
                try {
                    arrayList2.add(0, Boolean.valueOf(this.j.i.edit().putBoolean(s2, boolean0.booleanValue()).commit()));
                }
                catch(Throwable throwable2) {
                    arrayList2 = android.support.v4.media.session.a.V(throwable2);
                }
                a0.c(arrayList2);
                return;
            }
            case 2: {
                ArrayList arrayList3 = new ArrayList();
                String s3 = (String)((ArrayList)object0).get(0);
                String s4 = (String)((ArrayList)object0).get(1);
                try {
                    arrayList3.add(0, this.j.c(s3, s4));
                }
                catch(Throwable throwable3) {
                    arrayList3 = android.support.v4.media.session.a.V(throwable3);
                }
                a0.c(arrayList3);
                return;
            }
            case 3: {
                ArrayList arrayList4 = new ArrayList();
                String s5 = (String)((ArrayList)object0).get(0);
                Long long0 = (Long)((ArrayList)object0).get(1);
                try {
                    arrayList4.add(0, Boolean.valueOf(this.j.i.edit().putLong(s5, ((long)long0)).commit()));
                }
                catch(Throwable throwable4) {
                    arrayList4 = android.support.v4.media.session.a.V(throwable4);
                }
                a0.c(arrayList4);
                return;
            }
            case 4: {
                ArrayList arrayList5 = new ArrayList();
                String s6 = (String)((ArrayList)object0).get(0);
                Double double0 = (Double)((ArrayList)object0).get(1);
                try {
                    this.j.getClass();
                    arrayList5.add(0, Boolean.valueOf(this.j.i.edit().putString(s6, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + Double.toString(((double)double0))).commit()));
                }
                catch(Throwable throwable5) {
                    arrayList5 = android.support.v4.media.session.a.V(throwable5);
                }
                a0.c(arrayList5);
                return;
            }
            case 5: {
                ArrayList arrayList6 = new ArrayList();
                String s7 = (String)((ArrayList)object0).get(0);
                String s8 = (String)((ArrayList)object0).get(1);
                try {
                    arrayList6.add(0, Boolean.valueOf(this.j.i.edit().putString(s7, s8).commit()));
                }
                catch(Throwable throwable6) {
                    arrayList6 = android.support.v4.media.session.a.V(throwable6);
                }
                a0.c(arrayList6);
                return;
            }
            case 6: {
                ArrayList arrayList7 = new ArrayList();
                String s9 = (String)((ArrayList)object0).get(0);
                List list1 = (List)((ArrayList)object0).get(1);
                try {
                    arrayList7.add(0, Boolean.valueOf(this.j.i.edit().putString(s9, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + this.j.j.h(list1)).commit()));
                }
                catch(Throwable throwable7) {
                    arrayList7 = android.support.v4.media.session.a.V(throwable7);
                }
                a0.c(arrayList7);
                return;
            }
            case 7: {
                ArrayList arrayList8 = new ArrayList();
                String s10 = (String)((ArrayList)object0).get(0);
                List list2 = (List)((ArrayList)object0).get(1);
                try {
                    arrayList8.add(0, this.j.a(s10, list2));
                }
                catch(Throwable throwable8) {
                    arrayList8 = android.support.v4.media.session.a.V(throwable8);
                }
                a0.c(arrayList8);
                return;
            }
            default: {
                ArrayList arrayList0 = new ArrayList();
                String s = (String)((ArrayList)object0).get(0);
                List list0 = (List)((ArrayList)object0).get(1);
                try {
                    arrayList0.add(0, this.j.b(s, list0));
                }
                catch(Throwable throwable0) {
                    arrayList0 = android.support.v4.media.session.a.V(throwable0);
                }
                a0.c(arrayList0);
            }
        }
    }
}

