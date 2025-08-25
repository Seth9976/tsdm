package com.dexterous.flutterlocalnotifications;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Locale.LanguageRange;

public abstract class a {
    public static void C() {
    }

    public static NotificationChannel c(Object object0) [...] // Inlined contents

    public static NotificationChannel d(String s, CharSequence charSequence0, int v) {
        return new NotificationChannel(s, charSequence0, v);
    }

    public static NotificationChannelGroup e(String s, String s1) {
        return new NotificationChannelGroup(s, s1);
    }

    public static AutofillManager g(Object object0) {
        return (AutofillManager)object0;
    }

    public static AutofillValue i(Object object0) {
        return (AutofillValue)object0;
    }

    public static Path n(FileAttribute[] arr_fileAttribute) {
        return Files.createTempFile("tika-external2-", "", arr_fileAttribute);
    }

    public static Locale.LanguageRange o(String s) {
        return new Locale.LanguageRange(s);
    }

    public static void q() {
    }

    public static void z() {
    }
}

