package org.apache.tika.mime;

class Magic implements Comparable, Clause {
    private final Clause clause;
    private final int priority;
    private final String string;
    private final MimeType type;

    public Magic(MimeType mimeType0, int v, Clause clause0) {
        this.type = mimeType0;
        this.priority = v;
        this.clause = clause0;
        this.string = "[" + v + "/" + clause0 + "]";
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((Magic)object0));
    }

    public int compareTo(Magic magic0) {
        int v = magic0.priority - this.priority == 0 ? magic0.size() - this.size() : magic0.priority - this.priority;
        if(v == 0) {
            v = magic0.type.compareTo(this.type);
        }
        return v == 0 ? magic0.string.compareTo(this.string) : v;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Magic && this.type.equals(((Magic)object0).type) && this.string.equals(((Magic)object0).string);
    }

    @Override  // org.apache.tika.mime.Clause
    public boolean eval(byte[] arr_b) {
        return this.clause.eval(arr_b);
    }

    public int getPriority() {
        return this.priority;
    }

    public MimeType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode() ^ this.string.hashCode();
    }

    @Override  // org.apache.tika.mime.Clause
    public int size() {
        return this.clause.size();
    }

    @Override
    public String toString() {
        return this.string;
    }
}

