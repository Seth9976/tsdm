package v0;

import j..util.Objects;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import x0.d;
import x0.j;

public final class l extends h {
    public final Serializable i;

    public l(Boolean boolean0) {
        Objects.requireNonNull(boolean0);
        this.i = boolean0;
    }

    public l(Number number0) {
        Objects.requireNonNull(number0);
        this.i = number0;
    }

    public l(String s) {
        Objects.requireNonNull(s);
        this.i = s;
    }

    // 去混淆评级： 低(20)
    @Override  // v0.h
    public final boolean d() {
        return this.i instanceof Boolean ? ((Boolean)this.i).booleanValue() : Boolean.parseBoolean(this.l());
    }

    @Override
    public final boolean equals(Object object0) {
        if(this != object0) {
            if(object0 != null) {
                Class class0 = object0.getClass();
                if(l.class == class0) {
                    Serializable serializable0 = this.i;
                    Serializable serializable1 = ((l)object0).i;
                    if(serializable0 == null) {
                        return serializable1 == null;
                    }
                    if(l.p(this) && l.p(((l)object0))) {
                        return serializable0 instanceof BigInteger || serializable1 instanceof BigInteger ? this.m().equals(((l)object0).m()) : this.o().longValue() == ((l)object0).o().longValue();
                    }
                    if(serializable0 instanceof Number && serializable1 instanceof Number) {
                        if(serializable0 instanceof BigDecimal && serializable1 instanceof BigDecimal) {
                            return (serializable0 instanceof BigDecimal ? ((BigDecimal)serializable0) : d.j(this.l())).compareTo((serializable1 instanceof BigDecimal ? ((BigDecimal)serializable1) : d.j(((l)object0).l()))) == 0;
                        }
                        double f = this.n();
                        double f1 = ((l)object0).n();
                        return f == f1 || Double.isNaN(f) && Double.isNaN(f1);
                    }
                    return serializable0.equals(serializable1);
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final int hashCode() {
        long v;
        Serializable serializable0 = this.i;
        if(serializable0 == null) {
            return 0x1F;
        }
        if(l.p(this)) {
            v = this.o().longValue();
            return (int)(v ^ v >>> 0x20);
        }
        if(serializable0 instanceof Number) {
            v = Double.doubleToLongBits(this.o().doubleValue());
            return (int)(v ^ v >>> 0x20);
        }
        return serializable0.hashCode();
    }

    @Override  // v0.h
    public final String l() {
        Serializable serializable0 = this.i;
        if(serializable0 instanceof String) {
            return (String)serializable0;
        }
        if(serializable0 instanceof Number) {
            return this.o().toString();
        }
        if(!(serializable0 instanceof Boolean)) {
            throw new AssertionError("Unexpected value type: " + serializable0.getClass());
        }
        return ((Boolean)serializable0).toString();
    }

    public final BigInteger m() {
        Serializable serializable0 = this.i;
        if(serializable0 instanceof BigInteger) {
            return (BigInteger)serializable0;
        }
        if(l.p(this)) {
            return BigInteger.valueOf(this.o().longValue());
        }
        String s = this.l();
        d.d(s);
        return new BigInteger(s);
    }

    // 去混淆评级： 低(20)
    public final double n() {
        return this.i instanceof Number ? this.o().doubleValue() : Double.parseDouble(this.l());
    }

    public final Number o() {
        Serializable serializable0 = this.i;
        if(serializable0 instanceof Number) {
            return (Number)serializable0;
        }
        if(!(serializable0 instanceof String)) {
            throw new UnsupportedOperationException("Primitive is neither a number nor a string");
        }
        return new j(((String)serializable0));
    }

    // 去混淆评级： 中等(60)
    public static boolean p(l l0) {
        return l0.i instanceof Number && (((Number)l0.i) instanceof BigInteger || ((Number)l0.i) instanceof Long || ((Number)l0.i) instanceof Integer || ((Number)l0.i) instanceof Short || ((Number)l0.i) instanceof Byte);
    }
}

