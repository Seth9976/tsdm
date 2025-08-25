package G0;

import E1.C;
import F0.f;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build.VERSION;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import jeb.synthetic.TWR;

public final class e {
    public final boolean a;
    public final String b;
    public final int c;
    public final int d;
    public final Context e;
    public final ArrayList f;
    public final HashMap g;
    public h h;
    public SQLiteDatabase i;
    public int j;
    public int k;
    public Integer l;
    public int m;
    public static Boolean n;

    public e(Context context0, String s, int v, boolean z, int v1) {
        this.f = new ArrayList();
        this.g = new HashMap();
        this.j = 0;
        this.k = 0;
        this.m = 0;
        this.e = context0;
        this.b = s;
        this.a = z;
        this.c = v;
        this.d = v1;
    }

    public final void a() {
        HashMap hashMap0 = this.g;
        if(!hashMap0.isEmpty() && this.d >= 1) {
            Log.d("Sqflite", this.h() + hashMap0.size() + " cursor(s) are left opened");
        }
        this.i.close();
    }

    public final void b(k k0) {
        try {
            int v = k0.a;
            if(a.a(this.d)) {
                Log.d("Sqflite", this.h() + "closing cursor " + v);
            }
            this.g.remove(v);
            k0.c.close();
        }
        catch(Exception unused_ex) {
        }
    }

    public static HashMap c(Cursor cursor0, Integer integer0) {
        Long long0;
        HashMap hashMap0 = null;
        ArrayList arrayList0 = null;
        int v = 0;
        while(cursor0.moveToNext()) {
            if(hashMap0 == null) {
                arrayList0 = new ArrayList();
                hashMap0 = new HashMap();
                v = cursor0.getColumnCount();
                hashMap0.put("columns", Arrays.asList(cursor0.getColumnNames()));
                hashMap0.put("rows", arrayList0);
            }
            ArrayList arrayList1 = new ArrayList(v);
            for(int v1 = 0; v1 < v; ++v1) {
                switch(cursor0.getType(v1)) {
                    case 1: {
                        long0 = cursor0.getLong(v1);
                        break;
                    }
                    case 2: {
                        long0 = cursor0.getDouble(v1);
                        break;
                    }
                    case 3: {
                        long0 = cursor0.getString(v1);
                        break;
                    }
                    case 4: {
                        long0 = cursor0.getBlob(v1);
                        break;
                    }
                    default: {
                        long0 = null;
                    }
                }
                arrayList1.add(long0);
            }
            arrayList0.add(arrayList1);
            if(integer0 != null && arrayList0.size() >= ((int)integer0)) {
                break;
            }
        }
        return hashMap0 == null ? new HashMap() : hashMap0;
    }

    public final boolean d(C c0) {
        Exception exception1;
        Cursor cursor0;
        if(this.g(c0)) {
            if(c0.I()) {
                c0.d(null);
                return true;
            }
            try {
                cursor0 = this.i.rawQuery("SELECT changes(), last_insert_rowid()", null);
            }
            catch(Exception exception0) {
                exception1 = exception0;
                cursor0 = null;
                goto label_33;
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(null, throwable0);
                throw throwable0;
            }
            if(cursor0 != null) {
                try {
                    if(cursor0.getCount() > 0 && cursor0.moveToFirst()) {
                        int v = cursor0.getInt(0);
                        int v1 = this.d;
                        if(v != 0) {
                            long v2 = cursor0.getLong(1);
                            if(v1 >= 1) {
                                Log.d("Sqflite", this.h() + "inserted " + v2);
                            }
                            c0.d(v2);
                            goto label_22;
                        }
                        goto label_24;
                    }
                    goto label_29;
                }
                catch(Exception exception1) {
                    goto label_33;
                }
                catch(Throwable throwable0) {
                    goto label_38;
                }
            label_22:
                cursor0.close();
                return true;
                try {
                label_24:
                    if(v1 >= 1) {
                        Log.d("Sqflite", this.h() + "no changes (id was " + cursor0.getLong(1) + ")");
                    }
                    c0.d(null);
                }
                catch(Exception exception1) {
                    goto label_33;
                }
                catch(Throwable throwable0) {
                    goto label_38;
                }
                cursor0.close();
                return true;
            }
            try {
                try {
                label_29:
                    Log.e("Sqflite", this.h() + "fail to read changes for Insert");
                    c0.d(null);
                    goto label_40;
                }
                catch(Exception exception1) {
                }
            label_33:
                this.i(exception1, c0);
                if(cursor0 != null) {
                    goto label_35;
                }
                return false;
            }
            catch(Throwable throwable0) {
                goto label_38;
            }
        label_35:
            cursor0.close();
            return false;
        label_38:
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        label_40:
            if(cursor0 != null) {
                cursor0.close();
            }
            return true;
        }
        return false;
    }

    public final boolean e(C c0) {
        k k1;
        int v;
        HashMap hashMap0;
        Cursor cursor0;
        k k0;
        Integer integer0 = (Integer)c0.y("cursorPageSize");
        String s = (String)c0.y("sql");
        p p0 = new p(s, ((List)c0.y("arguments")));
        if(this.d >= 1) {
            Log.d("Sqflite", this.h() + p0);
        }
        try {
            try {
                k0 = null;
                cursor0 = null;
                cursor0 = this.i.rawQueryWithFactory(new c(p0), s, a.a, null);
                hashMap0 = e.c(cursor0, integer0);
                if(integer0 != null && !cursor0.isLast() && !cursor0.isAfterLast()) {
                    v = this.m + 1;
                    this.m = v;
                    hashMap0.put("cursorId", v);
                    k1 = new k(v, ((int)integer0), cursor0);
                    goto label_14;
                }
                goto label_21;
            }
            catch(Exception exception0) {
                goto label_24;
            }
            try {
            label_14:
                k0 = k1;
                this.g.put(v, k1);
                k0 = k1;
                goto label_21;
            }
            catch(Exception exception0) {
            }
        }
        catch(Throwable throwable0) {
            goto label_31;
        }
        k0 = k1;
        goto label_24;
        try {
        label_21:
            c0.d(hashMap0);
        }
        catch(Exception exception0) {
            try {
            label_24:
                this.i(exception0, c0);
                if(k0 != null) {
                    this.b(k0);
                }
            }
            catch(Throwable throwable0) {
                goto label_31;
            }
            if(k0 == null && cursor0 != null) {
                cursor0.close();
            }
            return false;
        }
        catch(Throwable throwable0) {
        label_31:
            if(k0 == null && cursor0 != null) {
                cursor0.close();
            }
            throw throwable0;
        }
        if(k0 == null) {
            cursor0.close();
        }
        return true;
    }

    public final boolean f(C c0) {
        Cursor cursor1;
        Cursor cursor0 = null;
        if(this.g(c0)) {
            if(c0.I()) {
                c0.d(null);
                return true;
            }
            try {
                cursor1 = this.i.rawQuery("SELECT changes()", null);
                goto label_9;
            }
            catch(Exception exception0) {
                goto label_21;
                try {
                label_9:
                    if(cursor1 != null && (cursor1.getCount() > 0 && cursor1.moveToFirst())) {
                        int v = cursor1.getInt(0);
                        if(this.d >= 1) {
                            Log.d("Sqflite", this.h() + "changed " + v);
                        }
                        c0.d(v);
                        goto label_14;
                    }
                    goto label_16;
                }
                catch(Exception exception0) {
                    goto label_20;
                }
                catch(Throwable throwable0) {
                    goto label_30;
                }
            label_14:
                cursor1.close();
                return true;
                try {
                label_16:
                    Log.e("Sqflite", this.h() + "fail to read changes for Update/Delete");
                    c0.d(null);
                    goto label_32;
                label_20:
                    cursor0 = cursor1;
                }
                catch(Exception exception0) {
                    goto label_20;
                }
                catch(Throwable throwable0) {
                    goto label_30;
                }
                try {
                label_21:
                    this.i(exception0, c0);
                    goto label_26;
                }
                catch(Throwable throwable0) {
                }
                goto label_24;
            }
            catch(Throwable throwable0) {
            label_24:
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            }
        label_26:
            if(cursor0 != null) {
                cursor0.close();
                return false;
            label_30:
                TWR.safeClose$NT(cursor1, throwable0);
                throw throwable0;
            label_32:
                if(cursor1 != null) {
                    cursor1.close();
                }
                return true;
            }
        }
        return false;
    }

    public final boolean g(C c0) {
        String s = (String)c0.y("sql");
        p p0 = new p(s, ((List)c0.y("arguments")));
        if(this.d >= 1) {
            Log.d("Sqflite", this.h() + p0);
        }
        Object object0 = c0.y("inTransaction");
        Boolean boolean0 = object0 instanceof Boolean ? ((Boolean)object0) : null;
        try {
            SQLiteDatabase sQLiteDatabase0 = this.i;
            ArrayList arrayList0 = new ArrayList();
            List list0 = p0.b;
            if(list0 != null) {
                for(Object object1: list0) {
                    arrayList0.add(p.a(object1));
                }
            }
            sQLiteDatabase0.execSQL(s, arrayList0.toArray(new Object[0]));
            synchronized(this) {
                if(Boolean.TRUE.equals(boolean0)) {
                    ++this.j;
                }
                else if(Boolean.FALSE.equals(boolean0)) {
                    --this.j;
                }
                return true;
            }
        }
        catch(Exception exception0) {
            this.i(exception0, c0);
            return false;
        }
    }

    public final String h() {
        Thread thread0 = Thread.currentThread();
        return "[" + (this.c + "," + thread0.getName() + "(" + thread0.getId() + ")") + "] ";
    }

    public final void i(Exception exception0, C c0) {
        if(exception0 instanceof SQLiteCantOpenDatabaseException) {
            c0.a("open_failed " + this.b, null);
            return;
        }
        if(exception0 instanceof SQLException) {
            String s = exception0.getMessage();
            String s1 = (String)c0.y("sql");
            List list0 = (List)c0.y("arguments");
            if(list0 == null) {
                list0 = new ArrayList();
            }
            HashMap hashMap0 = new HashMap();
            hashMap0.put("sql", s1);
            hashMap0.put("arguments", list0);
            c0.a(s, hashMap0);
            return;
        }
        String s2 = exception0.getMessage();
        String s3 = (String)c0.y("sql");
        List list1 = (List)c0.y("arguments");
        if(list1 == null) {
            list1 = new ArrayList();
        }
        HashMap hashMap1 = new HashMap();
        hashMap1.put("sql", s3);
        hashMap1.put("arguments", list1);
        c0.a(s2, hashMap1);
    }

    public final boolean j() {
        synchronized(this) {
        }
        return this.j > 0;
    }

    public final void k() {
        boolean z = false;
        if(e.n == null) {
            try {
                if((Build.VERSION.SDK_INT < 33 ? this.e.getPackageManager().getApplicationInfo("kzs.th000.tsdm_client", 0x80) : this.e.getPackageManager().getApplicationInfo("kzs.th000.tsdm_client", f.e())).metaData.getBoolean("com.tekartik.sqflite.wal_enabled", false)) {
                    goto label_7;
                }
                goto label_8;
            }
            catch(Exception exception0) {
            }
            exception0.printStackTrace();
            goto label_8;
        label_7:
            z = true;
        label_8:
            e.n = Boolean.valueOf(z);
            if(z && a.a(this.d)) {
                Log.d("Sqflite", this.h() + "[sqflite] WAL enabled");
            }
        }
        this.i = SQLiteDatabase.openDatabase(this.b, null, (e.n.booleanValue() ? 0x30000000 : 0x10000000));
    }

    public final void l(H0.c c0, Runnable runnable0) {
        Integer integer0 = (Integer)c0.y("transactionId");
        Integer integer1 = this.l;
        if(integer1 == null) {
            runnable0.run();
            return;
        }
        ArrayList arrayList0 = this.f;
        if(integer0 != null && (integer0.equals(integer1) || ((int)integer0) == -1)) {
            runnable0.run();
            if(this.l == null && !arrayList0.isEmpty()) {
                this.h.a(this, new F0.k(this, 1));
            }
            return;
        }
        arrayList0.add(new H0.e(runnable0));
    }
}

