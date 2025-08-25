package org.apache.tika.pipes.pipesiterator.fs;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;

public abstract class a {
    public static String a(Matcher matcher0) {
        return matcher0.group("mainOrganization");
    }

    public static Path d(FileAttribute[] arr_fileAttribute) {
        return Files.createTempFile("TIKA_streamstore_", ".tmp", arr_fileAttribute);
    }

    public static boolean g(Object object0) {
        return object0 instanceof Path;
    }

    public static boolean h(Process process0) {
        return process0.waitFor(500L, TimeUnit.MILLISECONDS);
    }

    public static boolean i(Process process0, long v) {
        return process0.waitFor(v, TimeUnit.MILLISECONDS);
    }

    public static String j(Matcher matcher0) {
        return matcher0.group("identifier");
    }

    public static String k(Matcher matcher0) {
        return matcher0.group("separator");
    }

    public static String l(Matcher matcher0) {
        return matcher0.group("secondOrganization");
    }
}

