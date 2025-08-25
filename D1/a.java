package d1;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build.VERSION;
import android.os.LocaleList;
import b1.e;
import c1.p;
import java.util.ArrayList;
import java.util.Locale;

public final class a {
    public final L0.a a;
    public final Context b;

    public a(Context context0, L0.a a0) {
        e e0 = new e(this, 15);
        this.b = context0;
        this.a = a0;
        a0.k = e0;
    }

    public static Locale a(String s) {
        String s3;
        String[] arr_s = s.replace('_', '-').split("-", -1);
        String s1 = arr_s[0];
        String s2 = "";
        int v = 1;
        if(arr_s.length <= 1 || arr_s[1].length() != 4) {
            s3 = "";
        }
        else {
            s3 = arr_s[1];
            v = 2;
        }
        if(arr_s.length > v && arr_s[v].length() >= 2 && arr_s[v].length() <= 3) {
            s2 = arr_s[v];
        }
        return new Locale(s1, s2, s3);
    }

    public final void b(Configuration configuration0) {
        ArrayList arrayList0 = new ArrayList();
        if(Build.VERSION.SDK_INT >= 24) {
            LocaleList localeList0 = configuration0.getLocales();
            int v = localeList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                arrayList0.add(localeList0.get(v1));
            }
        }
        else {
            arrayList0.add(configuration0.locale);
        }
        L0.a a0 = this.a;
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: arrayList0) {
            ((Locale)object0).getLanguage();
            ((Locale)object0).getCountry();
            ((Locale)object0).getVariant();
            arrayList1.add(((Locale)object0).getLanguage());
            arrayList1.add(((Locale)object0).getCountry());
            arrayList1.add(((Locale)object0).getScript());
            arrayList1.add(((Locale)object0).getVariant());
        }
        ((p)a0.j).a("setLocale", arrayList1, null);
    }
}

