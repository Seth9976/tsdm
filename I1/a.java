package i1;

import android.content.Context;
import c1.b;
import java.io.File;
import java.util.ArrayList;

public final class a implements b {
    public final int i;
    public final d j;

    public a(d d0, int v) {
        this.i = v;
        this.j = d0;
        super();
    }

    @Override  // c1.b
    public final void B(Object object0, L0.a a0) {
        switch(this.i) {
            case 0: {
                ArrayList arrayList1 = new ArrayList();
                try {
                    arrayList1.add(0, this.j.i.getCacheDir().getPath());
                }
                catch(Throwable throwable1) {
                    arrayList1 = android.support.v4.media.session.a.U(throwable1);
                }
                a0.c(arrayList1);
                return;
            }
            case 1: {
                ArrayList arrayList2 = new ArrayList();
                try {
                    Context context0 = this.j.i;
                    File file0 = context0.getFilesDir();
                    if(file0 == null) {
                        file0 = new File(android.support.v4.media.session.a.C(context0), "files");
                    }
                    arrayList2.add(0, file0.getPath());
                }
                catch(Throwable throwable2) {
                    arrayList2 = android.support.v4.media.session.a.U(throwable2);
                }
                a0.c(arrayList2);
                return;
            }
            case 2: {
                ArrayList arrayList3 = new ArrayList();
                try {
                    Context context1 = this.j.i;
                    File file1 = context1.getDir("flutter", 0);
                    if(file1 == null) {
                        file1 = new File(android.support.v4.media.session.a.C(context1), "app_flutter");
                    }
                    arrayList3.add(0, file1.getPath());
                }
                catch(Throwable throwable3) {
                    arrayList3 = android.support.v4.media.session.a.U(throwable3);
                }
                a0.c(arrayList3);
                return;
            }
            case 3: {
                ArrayList arrayList4 = new ArrayList();
                try {
                    arrayList4.add(0, this.j.i.getCacheDir().getPath());
                }
                catch(Throwable throwable4) {
                    arrayList4 = android.support.v4.media.session.a.U(throwable4);
                }
                a0.c(arrayList4);
                return;
            }
            case 4: {
                ArrayList arrayList5 = new ArrayList();
                try {
                    String s = null;
                    File file2 = this.j.i.getExternalFilesDir(null);
                    if(file2 != null) {
                        s = file2.getAbsolutePath();
                    }
                    arrayList5.add(0, s);
                }
                catch(Throwable throwable5) {
                    arrayList5 = android.support.v4.media.session.a.U(throwable5);
                }
                a0.c(arrayList5);
                return;
            }
            case 5: {
                ArrayList arrayList6 = new ArrayList();
                try {
                    this.j.getClass();
                    ArrayList arrayList7 = new ArrayList();
                    File[] arr_file = this.j.i.getExternalCacheDirs();
                    for(int v = 0; v < arr_file.length; ++v) {
                        File file3 = arr_file[v];
                        if(file3 != null) {
                            arrayList7.add(file3.getAbsolutePath());
                        }
                    }
                    arrayList6.add(0, arrayList7);
                }
                catch(Throwable throwable6) {
                    arrayList6 = android.support.v4.media.session.a.U(throwable6);
                }
                a0.c(arrayList6);
                return;
            }
            default: {
                ArrayList arrayList0 = new ArrayList();
                c c0 = (c)((ArrayList)object0).get(0);
                try {
                    arrayList0.add(0, this.j.a(c0));
                }
                catch(Throwable throwable0) {
                    arrayList0 = android.support.v4.media.session.a.U(throwable0);
                }
                a0.c(arrayList0);
            }
        }
    }
}

