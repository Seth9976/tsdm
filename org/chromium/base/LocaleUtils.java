package org.chromium.base;

import android.os.Build.VERSION;
import android.os.LocaleList;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale.Builder;
import java.util.Locale;
import m3.b;
import org.chromium.base.annotations.CalledByNative;

public class LocaleUtils {
    public static String a(Locale locale0) {
        String s = locale0.getLanguage();
        s.getClass();
        switch(s) {
            case "in": {
                s = "id";
                break;
            }
            case "iw": {
                s = "he";
                break;
            }
            case "ji": {
                s = "yi";
                break;
            }
            case "jw": {
                s = "jv";
                break;
            }
            case "tl": {
                s = "fil";
            }
        }
        String s1 = locale0.getCountry();
        if(s.equals("no") && s1.equals("NO") && locale0.getVariant().equals("NY")) {
            return "nn-NO";
        }
        return s1.isEmpty() ? s : s + "-" + s1;
    }

    @CalledByNative
    public static String getDefaultCountryCode() {
        b.a.get().getClass();
        throw new ClassCastException();
    }

    @CalledByNative
    public static String getDefaultLocaleListString() {
        String s1;
        if(Build.VERSION.SDK_INT >= 24) {
            LocaleList localeList0 = LocaleList.getDefault();
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < localeList0.size(); ++v) {
                Locale locale0 = localeList0.get(v);
                String s = locale0.getLanguage();
                s.getClass();
                switch(s) {
                    case "in": {
                        s1 = "id";
                        break;
                    }
                    case "iw": {
                        s1 = "he";
                        break;
                    }
                    case "ji": {
                        s1 = "yi";
                        break;
                    }
                    case "jw": {
                        s1 = "jv";
                        break;
                    }
                    case "tl": {
                        s1 = "fil";
                        break;
                    }
                    default: {
                        s1 = s;
                    }
                }
                if(!s1.equals(s)) {
                    locale0 = new Locale.Builder().setLocale(locale0).setLanguage(s1).build();
                }
                arrayList0.add(LocaleUtils.a(locale0));
            }
            return TextUtils.join(",", arrayList0);
        }
        return LocaleUtils.getDefaultLocaleString();
    }

    @CalledByNative
    public static String getDefaultLocaleString() {
        return LocaleUtils.a(Locale.getDefault());
    }
}

