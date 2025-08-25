package r;

import android.os.LocaleList;

public abstract class b {
    public static String a() {
        LocaleList localeList0 = LocaleList.getAdjustedDefault();
        return localeList0.size() <= 0 ? null : localeList0.get(0).toLanguageTag();
    }
}

