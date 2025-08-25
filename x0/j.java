package x0;

public final class j extends Number {
    public final String i;

    public j(String s) {
        this.i = s;
    }

    @Override
    public final double doubleValue() {
        return Double.parseDouble(this.i);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? this.i.equals(((j)object0).i) : false;
    }

    @Override
    public final float floatValue() {
        return Float.parseFloat(this.i);
    }

    @Override
    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override
    public final int intValue() {
        String s;
        try {
            s = this.i;
            return Integer.parseInt(s);
        }
        catch(NumberFormatException unused_ex) {
            try {
                return (int)Long.parseLong(s);
            }
            catch(NumberFormatException unused_ex) {
                return d.j(s).intValue();
            }
        }
    }

    @Override
    public final long longValue() {
        String s;
        try {
            s = this.i;
            return Long.parseLong(s);
        }
        catch(NumberFormatException unused_ex) {
            return d.j(s).longValue();
        }
    }

    @Override
    public final String toString() {
        return this.i;
    }
}

