package j$.util;

import java.util.NoSuchElementException;

public final class Optional {
    private final Object a;
    private static final Optional b;

    static {
        Optional.b = new Optional();
    }

    private Optional() {
        this.a = null;
    }

    private Optional(Object object0) {
        this.a = Objects.requireNonNull(object0);
    }

    public static Optional a() {
        return Optional.b;
    }

    public static Optional b(Object object0) {
        return new Optional(object0);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof Optional ? Objects.equals(this.a, ((Optional)object0).a) : false;
    }

    public Object get() {
        Object object0 = this.a;
        if(object0 == null) {
            throw new NoSuchElementException("No value present");
        }
        return object0;
    }

    @Override
    public final int hashCode() {
        return Objects.hashCode(this.a);
    }

    public boolean isPresent() {
        return this.a != null;
    }

    public static Optional ofNullable(Object object0) {
        return object0 == null ? Optional.b : new Optional(object0);
    }

    @Override
    public final String toString() {
        return this.a == null ? "Optional.empty" : String.format("Optional[%s]", this.a);
    }
}

