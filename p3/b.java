package p3;

import android.os.AsyncTask;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

public final class b extends ThreadPoolExecutor {
    public static final int i;
    public static final int j;
    public static final p.b k;
    public static final ArrayBlockingQueue l;

    static {
        int v = Runtime.getRuntime().availableProcessors();
        b.i = Math.max(2, Math.min(v - 1, 4));
        b.j = v * 2 + 1;
        b.k = new p.b(1);
        b.l = new ArrayBlockingQueue(0x80);
    }

    @Override
    public final void execute(Runnable runnable0) {
        try {
            super.execute(runnable0);
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            HashMap hashMap0 = new HashMap();
            Runnable[] arr_runnable = (Runnable[])this.getQueue().toArray(new Runnable[0]);
            for(int v = 0; v < arr_runnable.length; ++v) {
                Runnable runnable1 = arr_runnable[v];
                Class class0 = runnable1.getClass();
                try {
                    if(class0 == a.class) {
                        throw new ClassCastException();
                    }
                    if(class0.getEnclosingClass() == AsyncTask.class) {
                        Field field0 = class0.getDeclaredField("this$0");
                        field0.setAccessible(true);
                        class0 = field0.get(runnable1).getClass();
                    }
                }
                catch(NoSuchFieldException | IllegalAccessException unused_ex) {
                }
                String s = class0.getName();
                hashMap0.put(s, ((int)((hashMap0.containsKey(s) ? ((int)(((Integer)hashMap0.get(s)))) : 0) + 1)));
            }
            StringBuilder stringBuilder0 = new StringBuilder();
            for(Object object0: hashMap0.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(((int)(((Integer)map$Entry0.getValue()))) > 0x20) {
                    stringBuilder0.append(((String)map$Entry0.getKey()));
                    stringBuilder0.append(' ');
                }
            }
            throw new RejectedExecutionException("Prominent classes in AsyncTask: " + (stringBuilder0.length() == 0 ? "NO CLASSES FOUND" : stringBuilder0.toString()), rejectedExecutionException0);
        }
    }
}

