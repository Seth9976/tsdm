package org.apache.tika.utils;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.exception.TikaException;

public class ExceptionUtils {
    private static final Pattern MSG_PATTERN;

    static {
        ExceptionUtils.MSG_PATTERN = Pattern.compile(":[^\r\n]+");
    }

    public static String getFilteredStackTrace(Throwable throwable0) {
        if(throwable0.getClass().equals(TikaException.class) && throwable0.getCause() != null) {
            throwable0 = throwable0.getCause();
        }
        return ExceptionUtils.getStackTrace(throwable0);
    }

    public static String getStackTrace(Throwable throwable0) {
        StringWriter stringWriter0 = new StringWriter();
        PrintWriter printWriter0 = new PrintWriter(stringWriter0);
        throwable0.printStackTrace(printWriter0);
        try {
            printWriter0.flush();
            stringWriter0.flush();
            printWriter0.close();
            stringWriter0.close();
        }
        catch(IOException unused_ex) {
        }
        return stringWriter0.toString();
    }

    public static String trimMessage(String s) {
        Matcher matcher0 = ExceptionUtils.MSG_PATTERN.matcher(s);
        return matcher0.find() ? matcher0.replaceFirst("") : s;
    }
}

