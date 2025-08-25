package j$.time.temporal;

import j..time.format.y;
import java.util.HashMap;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class a extends Enum implements q {
    public static final enum a ALIGNED_DAY_OF_WEEK_IN_MONTH;
    public static final enum a ALIGNED_DAY_OF_WEEK_IN_YEAR;
    public static final enum a ALIGNED_WEEK_OF_MONTH;
    public static final enum a ALIGNED_WEEK_OF_YEAR;
    public static final enum a AMPM_OF_DAY;
    public static final enum a CLOCK_HOUR_OF_AMPM;
    public static final enum a CLOCK_HOUR_OF_DAY;
    public static final enum a DAY_OF_MONTH;
    public static final enum a DAY_OF_WEEK;
    public static final enum a DAY_OF_YEAR;
    public static final enum a EPOCH_DAY;
    public static final enum a ERA;
    public static final enum a HOUR_OF_AMPM;
    public static final enum a HOUR_OF_DAY;
    public static final enum a INSTANT_SECONDS;
    public static final enum a MICRO_OF_DAY;
    public static final enum a MICRO_OF_SECOND;
    public static final enum a MILLI_OF_DAY;
    public static final enum a MILLI_OF_SECOND;
    public static final enum a MINUTE_OF_DAY;
    public static final enum a MINUTE_OF_HOUR;
    public static final enum a MONTH_OF_YEAR;
    public static final enum a NANO_OF_DAY;
    public static final enum a NANO_OF_SECOND;
    public static final enum a OFFSET_SECONDS;
    public static final enum a PROLEPTIC_MONTH;
    public static final enum a SECOND_OF_DAY;
    public static final enum a SECOND_OF_MINUTE;
    public static final enum a YEAR;
    public static final enum a YEAR_OF_ERA;
    private final String a;
    private final t b;
    private static final a[] c;

    static {
        if(v > 0x3B9AC9FFL) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t0 = new t(v, v, 0x3B9AC9FFL, 0x3B9AC9FFL);
        a.NANO_OF_SECOND = new a("NANO_OF_SECOND", 0, "NanoOfSecond", ChronoUnit.NANOS, ChronoUnit.SECONDS, t0);
        if(v1 > 0x4E94914EFFFFL) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t1 = new t(v1, v1, 0x4E94914EFFFFL, 0x4E94914EFFFFL);
        a.NANO_OF_DAY = new a("NANO_OF_DAY", 1, "NanoOfDay", ChronoUnit.NANOS, ChronoUnit.DAYS, t1);
        if(v2 > 0xF423FL) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t2 = new t(v2, v2, 0xF423FL, 0xF423FL);
        a.MICRO_OF_SECOND = new a("MICRO_OF_SECOND", 2, "MicroOfSecond", ChronoUnit.MICROS, ChronoUnit.SECONDS, t2);
        if(v3 > 0x141DD75FFFL) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t3 = new t(v3, v3, 0x141DD75FFFL, 0x141DD75FFFL);
        a.MICRO_OF_DAY = new a("MICRO_OF_DAY", 3, "MicroOfDay", ChronoUnit.MICROS, ChronoUnit.DAYS, t3);
        if(v4 > 999L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t4 = new t(v4, v4, 999L, 999L);
        a.MILLI_OF_SECOND = new a("MILLI_OF_SECOND", 4, "MilliOfSecond", ChronoUnit.MILLIS, ChronoUnit.SECONDS, t4);
        if(v5 > 0x5265BFFL) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t5 = new t(v5, v5, 0x5265BFFL, 0x5265BFFL);
        a.MILLI_OF_DAY = new a("MILLI_OF_DAY", 5, "MilliOfDay", ChronoUnit.MILLIS, ChronoUnit.DAYS, t5);
        if(v6 > 59L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t6 = new t(v6, v6, 59L, 59L);
        a.SECOND_OF_MINUTE = new a("SECOND_OF_MINUTE", 6, "SecondOfMinute", ChronoUnit.SECONDS, ChronoUnit.MINUTES, t6, 0);
        if(v7 > 0x1517FL) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t7 = new t(v7, v7, 0x1517FL, 0x1517FL);
        a.SECOND_OF_DAY = new a("SECOND_OF_DAY", 7, "SecondOfDay", ChronoUnit.SECONDS, ChronoUnit.DAYS, t7);
        if(v8 > 59L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t8 = new t(v8, v8, 59L, 59L);
        a.MINUTE_OF_HOUR = new a("MINUTE_OF_HOUR", 8, "MinuteOfHour", ChronoUnit.MINUTES, ChronoUnit.HOURS, t8, 0);
        if(v9 > 0x59FL) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t9 = new t(v9, v9, 0x59FL, 0x59FL);
        a.MINUTE_OF_DAY = new a("MINUTE_OF_DAY", 9, "MinuteOfDay", ChronoUnit.MINUTES, ChronoUnit.DAYS, t9);
        if(v10 > 11L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t10 = new t(v10, v10, 11L, 11L);
        a.HOUR_OF_AMPM = new a("HOUR_OF_AMPM", 10, "HourOfAmPm", ChronoUnit.HOURS, ChronoUnit.HALF_DAYS, t10);
        if(v11 > 12L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t11 = new t(v11, v11, 12L, 12L);
        a.CLOCK_HOUR_OF_AMPM = new a("CLOCK_HOUR_OF_AMPM", 11, "ClockHourOfAmPm", ChronoUnit.HOURS, ChronoUnit.HALF_DAYS, t11);
        if(v12 > 23L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t12 = new t(v12, v12, 23L, 23L);
        a.HOUR_OF_DAY = new a("HOUR_OF_DAY", 12, "HourOfDay", ChronoUnit.HOURS, ChronoUnit.DAYS, t12, 0);
        if(v13 > 24L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t13 = new t(v13, v13, 24L, 24L);
        a.CLOCK_HOUR_OF_DAY = new a("CLOCK_HOUR_OF_DAY", 13, "ClockHourOfDay", ChronoUnit.HOURS, ChronoUnit.DAYS, t13);
        if(v14 > 1L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t14 = new t(v14, v14, 1L, 1L);
        a.AMPM_OF_DAY = new a("AMPM_OF_DAY", 14, "AmPmOfDay", ChronoUnit.HALF_DAYS, ChronoUnit.DAYS, t14, 0);
        if(v15 > 7L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t15 = new t(v15, v15, 7L, 7L);
        a.DAY_OF_WEEK = new a("DAY_OF_WEEK", 15, "DayOfWeek", ChronoUnit.DAYS, ChronoUnit.WEEKS, t15, 0);
        if(v16 > 7L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t16 = new t(v16, v16, 7L, 7L);
        a.ALIGNED_DAY_OF_WEEK_IN_MONTH = new a("ALIGNED_DAY_OF_WEEK_IN_MONTH", 16, "AlignedDayOfWeekInMonth", ChronoUnit.DAYS, ChronoUnit.WEEKS, t16);
        if(v17 > 7L) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        t t17 = new t(v17, v17, 7L, 7L);
        a.ALIGNED_DAY_OF_WEEK_IN_YEAR = new a("ALIGNED_DAY_OF_WEEK_IN_YEAR", 17, "AlignedDayOfWeekInYear", ChronoUnit.DAYS, ChronoUnit.WEEKS, t17);
        if(v18 > 0x1FL) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        t t18 = new t(1L, 1L, v18, 0x1FL);
        a.DAY_OF_MONTH = new a("DAY_OF_MONTH", 18, "DayOfMonth", ChronoUnit.DAYS, ChronoUnit.MONTHS, t18, 0);
        if(v19 > 366L) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        t t19 = new t(1L, 1L, v19, 366L);
        a.DAY_OF_YEAR = new a("DAY_OF_YEAR", 19, "DayOfYear", ChronoUnit.DAYS, ChronoUnit.YEARS, t19);
        t t20 = t.j(0xFFFFFFAAF5CEC326L, 0x550A1B48F7L);
        a.EPOCH_DAY = new a("EPOCH_DAY", 20, "EpochDay", ChronoUnit.DAYS, ChronoUnit.FOREVER, t20);
        t t21 = t.k(4L, 5L);
        a.ALIGNED_WEEK_OF_MONTH = new a("ALIGNED_WEEK_OF_MONTH", 21, "AlignedWeekOfMonth", ChronoUnit.WEEKS, ChronoUnit.MONTHS, t21);
        t t22 = t.j(1L, 53L);
        a.ALIGNED_WEEK_OF_YEAR = new a("ALIGNED_WEEK_OF_YEAR", 22, "AlignedWeekOfYear", ChronoUnit.WEEKS, ChronoUnit.YEARS, t22);
        t t23 = t.j(1L, 12L);
        a.MONTH_OF_YEAR = new a("MONTH_OF_YEAR", 23, "MonthOfYear", ChronoUnit.MONTHS, ChronoUnit.YEARS, t23, 0);
        t t24 = t.j(0xFFFFFFFD34BE880CL, 0x2CB4177FFL);
        a.PROLEPTIC_MONTH = new a("PROLEPTIC_MONTH", 24, "ProlepticMonth", ChronoUnit.MONTHS, ChronoUnit.FOREVER, t24);
        t t25 = t.k(0x3B9AC9FFL, 1000000000L);
        a.YEAR_OF_ERA = new a("YEAR_OF_ERA", 25, "YearOfEra", ChronoUnit.YEARS, ChronoUnit.FOREVER, t25);
        t t26 = t.j(0xFFFFFFFFC4653601L, 0x3B9AC9FFL);
        a.YEAR = new a("YEAR", 26, "Year", ChronoUnit.YEARS, ChronoUnit.FOREVER, t26, 0);
        t t27 = t.j(0L, 1L);
        a.ERA = new a("ERA", 27, "Era", ChronoUnit.ERAS, ChronoUnit.FOREVER, t27, 0);
        t t28 = t.j(0x8000000000000000L, 0x7FFFFFFFFFFFFFFFL);
        a.INSTANT_SECONDS = new a("INSTANT_SECONDS", 28, "InstantSeconds", ChronoUnit.SECONDS, ChronoUnit.FOREVER, t28);
        t t29 = t.j(0xFFFFFFFFFFFF02E0L, 0xFD20L);
        a.OFFSET_SECONDS = new a("OFFSET_SECONDS", 29, "OffsetSeconds", ChronoUnit.SECONDS, ChronoUnit.FOREVER, t29);
        a.c = new a[]{a.NANO_OF_SECOND, a.NANO_OF_DAY, a.MICRO_OF_SECOND, a.MICRO_OF_DAY, a.MILLI_OF_SECOND, a.MILLI_OF_DAY, a.SECOND_OF_MINUTE, a.SECOND_OF_DAY, a.MINUTE_OF_HOUR, a.MINUTE_OF_DAY, a.HOUR_OF_AMPM, a.CLOCK_HOUR_OF_AMPM, a.HOUR_OF_DAY, a.CLOCK_HOUR_OF_DAY, a.AMPM_OF_DAY, a.DAY_OF_WEEK, a.ALIGNED_DAY_OF_WEEK_IN_MONTH, a.ALIGNED_DAY_OF_WEEK_IN_YEAR, a.DAY_OF_MONTH, a.DAY_OF_YEAR, a.EPOCH_DAY, a.ALIGNED_WEEK_OF_MONTH, a.ALIGNED_WEEK_OF_YEAR, a.MONTH_OF_YEAR, a.PROLEPTIC_MONTH, a.YEAR_OF_ERA, a.YEAR, a.ERA, a.INSTANT_SECONDS, a.OFFSET_SECONDS};
    }

    private a(String s, int v, String s1, ChronoUnit chronoUnit0, ChronoUnit chronoUnit1, t t0) {
        super(s, v);
        this.a = s1;
        this.b = t0;
    }

    private a(String s, int v, String s1, ChronoUnit chronoUnit0, ChronoUnit chronoUnit1, t t0, int v1) {
        super(s, v);
        this.a = s1;
        this.b = t0;
    }

    @Override  // j$.time.temporal.q
    public final t B(TemporalAccessor temporalAccessor0) {
        return temporalAccessor0.t(this);
    }

    @Override  // j$.time.temporal.q
    public final boolean D() {
        return this.ordinal() >= a.DAY_OF_WEEK.ordinal() && this.ordinal() <= a.ERA.ordinal();
    }

    public final int R(long v) {
        return this.b.a(v, this);
    }

    public final void S(long v) {
        this.b.b(v, this);
    }

    public final boolean T() {
        return this.ordinal() < a.DAY_OF_WEEK.ordinal();
    }

    @Override  // j$.time.temporal.q
    public final t o() {
        return this.b;
    }

    @Override  // j$.time.temporal.q
    public final TemporalAccessor q(HashMap hashMap0, TemporalAccessor temporalAccessor0, y y0) {
        return null;
    }

    @Override  // j$.time.temporal.q
    public final long s(TemporalAccessor temporalAccessor0) {
        return temporalAccessor0.w(this);
    }

    @Override  // j$.time.temporal.q
    public final boolean t(TemporalAccessor temporalAccessor0) {
        return temporalAccessor0.g(this);
    }

    @Override
    public final String toString() {
        return this.a;
    }

    public static a valueOf(String s) {
        return (a)Enum.valueOf(a.class, s);
    }

    public static a[] values() {
        return (a[])a.c.clone();
    }

    @Override  // j$.time.temporal.q
    public final Temporal w(Temporal temporal0, long v) {
        return temporal0.d(v, this);
    }
}

