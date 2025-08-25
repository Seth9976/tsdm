package y;

import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.util.SparseArray;
import java.util.WeakHashMap;

public abstract class k {
    public static final ThreadLocal a;
    public static final WeakHashMap b;
    public static final Object c;

    static {
        k.a = new ThreadLocal();
        k.b = new WeakHashMap(0);
        k.c = new Object();
    }

    public static void a(j j0, int v, ColorStateList colorStateList0, Resources.Theme resources$Theme0) {
        synchronized(k.c) {
            WeakHashMap weakHashMap0 = k.b;
            SparseArray sparseArray0 = (SparseArray)weakHashMap0.get(j0);
            if(sparseArray0 == null) {
                sparseArray0 = new SparseArray();
                weakHashMap0.put(j0, sparseArray0);
            }
            sparseArray0.append(v, new i(colorStateList0, j0.a.getConfiguration(), resources$Theme0));
        }
    }
}

