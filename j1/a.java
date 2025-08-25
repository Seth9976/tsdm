package j1;

import Y0.b;
import Z.n;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.util.Log;
import j..util.Objects;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class a implements b {
    public SharedPreferences i;
    public final n j;

    public a() {
        n n0 = new n(11);
        super();
        this.j = n0;
    }

    public final Boolean a(String s, List list0) {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.i.edit();
        Map map0 = this.i.getAll();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: map0.keySet()) {
            String s1 = (String)object0;
            if(s1.startsWith(s) && (list0 == null || list0.contains(s1))) {
                arrayList0.add(s1);
            }
        }
        for(Object object1: arrayList0) {
            sharedPreferences$Editor0.remove(((String)object1));
        }
        return Boolean.valueOf(sharedPreferences$Editor0.commit());
    }

    public final HashMap b(String s, List list0) {
        HashSet hashSet0 = list0 == null ? null : new HashSet(list0);
        Map map0 = this.i.getAll();
        HashMap hashMap0 = new HashMap();
        for(Object object0: map0.keySet()) {
            String s1 = (String)object0;
            if(s1.startsWith(s) && (hashSet0 == null || hashSet0.contains(s1))) {
                Object object1 = map0.get(s1);
                Objects.requireNonNull(object1);
                n n0 = this.j;
                if(!(object1 instanceof String)) {
                    if(object1 instanceof Set) {
                        ArrayList arrayList0 = new ArrayList(((Set)object1));
                        this.i.edit().remove(s1).putString(s1, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + n0.h(arrayList0)).apply();
                        object1 = arrayList0;
                    }
                }
                else if(!((String)object1).startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                    if(((String)object1).startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy")) {
                        object1 = new BigInteger(((String)object1).substring(44), 36);
                    }
                    else if(((String)object1).startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                        object1 = Double.valueOf(((String)object1).substring(40));
                    }
                }
                else if(!((String)object1).startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                    object1 = n0.g(((String)object1).substring(40));
                }
                hashMap0.put(s1, object1);
            }
        }
        return hashMap0;
    }

    public final Boolean c(String s, String s1) {
        if(s1.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || s1.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") || s1.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
            throw new RuntimeException("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
        }
        return Boolean.valueOf(this.i.edit().putString(s, s1).commit());
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(Y0.a a0) {
        this.i = a0.a.getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            d2.b.o(a0.b, this);
        }
        catch(Exception exception0) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", exception0);
        }
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(Y0.a a0) {
        d2.b.o(a0.b, null);
    }
}

