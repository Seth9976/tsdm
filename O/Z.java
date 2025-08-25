package o;

import android.os.LocaleList;
import android.widget.TextView;

public abstract class z {
    public static LocaleList a(String s) {
        return LocaleList.forLanguageTags(s);
    }

    public static void b(TextView textView0, LocaleList localeList0) {
        textView0.setTextLocales(localeList0);
    }
}

