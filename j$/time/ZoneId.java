package j$.time;

import j..time.temporal.Temporal;
import j..time.temporal.l;
import j..time.zone.f;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;

public abstract class ZoneId implements Serializable {
    public static final Map a = null;
    private static final long serialVersionUID = 0x798CAB446E6L;

    static {
        Map.Entry[] arr_map$Entry = {b.c("ACT", "Australia/Darwin"), b.c("AET", "Australia/Sydney"), b.c("AGT", "America/Argentina/Buenos_Aires"), b.c("ART", "Africa/Cairo"), b.c("AST", "America/Anchorage"), b.c("BET", "America/Sao_Paulo"), b.c("BST", "Asia/Dhaka"), b.c("CAT", "Africa/Harare"), b.c("CNT", "America/St_Johns"), b.c("CST", "America/Chicago"), b.c("CTT", "Asia/Shanghai"), b.c("EAT", "Africa/Addis_Ababa"), b.c("ECT", "Europe/Paris"), b.c("IET", "America/Indiana/Indianapolis"), b.c("IST", "Asia/Kolkata"), b.c("JST", "Asia/Tokyo"), b.c("MIT", "Pacific/Apia"), b.c("NET", "Asia/Yerevan"), b.c("NST", "Pacific/Auckland"), b.c("PLT", "Asia/Karachi"), b.c("PNT", "America/Phoenix"), b.c("PRT", "America/Puerto_Rico"), b.c("PST", "America/Los_Angeles"), b.c("SST", "Pacific/Guadalcanal"), b.c("VST", "Asia/Ho_Chi_Minh"), b.c("EST", "-05:00"), b.c("MST", "-07:00"), b.c("HST", "-10:00")};
        HashMap hashMap0 = new HashMap(28);
        for(int v = 0; v < 28; ++v) {
            Map.Entry map$Entry0 = arr_map$Entry[v];
            Object object0 = Objects.requireNonNull(map$Entry0.getKey());
            if(hashMap0.put(object0, Objects.requireNonNull(map$Entry0.getValue())) != null) {
                throw new IllegalArgumentException("duplicate key: " + object0);
            }
        }
        ZoneId.a = Collections.unmodifiableMap(hashMap0);
    }

    ZoneId() {
        if(this.getClass() != z.class && this.getClass() != A.class) {
            throw new AssertionError("Invalid subclass");
        }
    }

    public static ZoneId R(Temporal temporal0) {
        ZoneId zoneId0 = (ZoneId)temporal0.B(l.j());
        if(zoneId0 == null) {
            throw new c("Unable to obtain ZoneId from TemporalAccessor: " + temporal0 + " of type " + temporal0.getClass().getName());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return zoneId0;
    }

    public abstract f S();

    static ZoneId T(String s, boolean z) {
        Objects.requireNonNull(s, "zoneId");
        if(s.length() > 1 && !s.startsWith("+") && !s.startsWith("-")) {
            if(!s.startsWith("UTC") && !s.startsWith("GMT")) {
                return s.startsWith("UT") ? ZoneId.V(s, 2, z) : A.X(s, z);
            }
            return ZoneId.V(s, 3, z);
        }
        return z.a0(s);
    }

    public static ZoneId U(String s, z z0) {
        Objects.requireNonNull(s, "prefix");
        Objects.requireNonNull(z0, "offset");
        if(s.isEmpty()) {
            return z0;
        }
        if(!s.equals("GMT") && !s.equals("UTC") && !s.equals("UT")) {
            throw new IllegalArgumentException("prefix should be GMT, UTC or UT, is: " + s);
        }
        if(z0.Z() != 0) {
            s = s + z0.n();
        }
        return new A(s, f.h(z0));
    }

    private static ZoneId V(String s, int v, boolean z) {
        String s1 = s.substring(0, v);
        if(s.length() == v) {
            return ZoneId.U(s1, z.f);
        }
        if(s.charAt(v) != 43 && s.charAt(v) != 45) {
            return A.X(s, z);
        }
        try {
            return ZoneId.U(s1, z.a0(s.substring(v)));
        }
        catch(c c0) {
        }
        throw new c("Invalid ID for offset-based ZoneId: " + s, c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    }

    abstract void W(ObjectOutput arg1);

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof ZoneId ? this.n().equals(((ZoneId)object0).n()) : false;
    }

    @Override
    public int hashCode() {
        return this.n().hashCode();
    }

    public abstract String n();

    public static ZoneId of(String s) {
        return ZoneId.T(s, true);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override
    public String toString() {
        return this.n();
    }

    private Object writeReplace() {
        return new u(7, this);
    }
}

