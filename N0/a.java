package N0;

public final class a extends Throwable {
    public final String i;
    public final String j;
    public final String k;

    public a(String s, String s1, String s2) {
        this.i = s;
        this.j = s1;
        this.k = s2;
    }

    @Override
    public final String getMessage() {
        return this.j;
    }
}

