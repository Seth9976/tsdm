package org.apache.tika.utils;

import j..time.temporal.ChronoUnit;
import j..util.DesugarCalendar;
import j..util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

public class DateUtils {
    public static final TimeZone MIDDAY;
    public static final TimeZone UTC;
    private final List iso8601InputFormats;

    static {
        DateUtils.UTC = DesugarTimeZone.getTimeZone("UTC");
        DateUtils.MIDDAY = DesugarTimeZone.getTimeZone("GMT-12:00");
    }

    public DateUtils() {
        this.iso8601InputFormats = this.loadDateFormats();
    }

    private static DateFormat createDateFormat(String s, TimeZone timeZone0) {
        DateFormat dateFormat0 = new SimpleDateFormat(s, new DateFormatSymbols(Locale.US));
        if(timeZone0 != null) {
            dateFormat0.setTimeZone(timeZone0);
        }
        return dateFormat0;
    }

    private static String doFormatDate(Calendar calendar0) {
        return DesugarCalendar.toInstant(calendar0).truncatedTo(ChronoUnit.SECONDS).toString();
    }

    public static String formatDate(Calendar calendar0) {
        return DateUtils.doFormatDate(calendar0);
    }

    public static String formatDate(Date date0) {
        Calendar calendar0 = Calendar.getInstance(DateUtils.UTC, Locale.US);
        calendar0.setTime(date0);
        return DateUtils.doFormatDate(calendar0);
    }

    public static String formatDateUnknownTimezone(Date date0) {
        Calendar calendar0 = Calendar.getInstance(TimeZone.getDefault(), Locale.US);
        calendar0.setTime(date0);
        String s = DateUtils.formatDate(calendar0);
        return s.substring(0, s.length() - 1);
    }

    private List loadDateFormats() {
        List list0 = new ArrayList();
        ((ArrayList)list0).add(DateUtils.createDateFormat("yyyy-MM-dd\'T\'HH:mm:ss\'Z\'", DateUtils.UTC));
        ((ArrayList)list0).add(DateUtils.createDateFormat("yyyy-MM-dd\'T\'HH:mm:ssZ", null));
        ((ArrayList)list0).add(DateUtils.createDateFormat("yyyy-MM-dd\'T\'HH:mm:ss", null));
        ((ArrayList)list0).add(DateUtils.createDateFormat("yyyy-MM-dd\' \'HH:mm:ss\'Z\'", DateUtils.UTC));
        ((ArrayList)list0).add(DateUtils.createDateFormat("yyyy-MM-dd\' \'HH:mm:ssZ", null));
        ((ArrayList)list0).add(DateUtils.createDateFormat("yyyy-MM-dd\' \'HH:mm:ss", null));
        ((ArrayList)list0).add(DateUtils.createDateFormat("yyyy-MM-dd", DateUtils.MIDDAY));
        ((ArrayList)list0).add(DateUtils.createDateFormat("yyyy:MM:dd", DateUtils.MIDDAY));
        return list0;
    }

    public Date tryToParse(String s) {
        int v = s.length();
        if(s.charAt(v - 3) == 58 && (s.charAt(v - 6) == 43 || s.charAt(v - 6) == 45)) {
            s = s.substring(0, v - 3) + s.substring(v - 2);
        }
        for(Object object0: this.iso8601InputFormats) {
            DateFormat dateFormat0 = (DateFormat)object0;
            try {
                return dateFormat0.parse(s);
            }
            catch(ParseException unused_ex) {
            }
        }
        return null;
    }
}

