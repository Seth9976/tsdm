package org.apache.tika.mime;

import java.util.List;

class MinShouldMatchClause implements Clause {
    private final List clauses;
    private final int min;

    public MinShouldMatchClause(int v, List list0) {
        if(list0 == null || list0.size() == 0) {
            throw new IllegalArgumentException("clauses must be not null with size > 0");
        }
        if(v > list0.size()) {
            throw new IllegalArgumentException("min (" + v + ") cannot be > clauses.size (" + list0.size() + ")");
        }
        if(v <= 0) {
            throw new IllegalArgumentException("min cannot be <= 0: " + v);
        }
        this.min = v;
        this.clauses = list0;
    }

    @Override  // org.apache.tika.mime.Clause
    public boolean eval(byte[] arr_b) {
        int v = 0;
        for(Object object0: this.clauses) {
            if(((Clause)object0).eval(arr_b)) {
                ++v;
                if(v >= this.min) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    @Override  // org.apache.tika.mime.Clause
    public int size() {
        int v = 0;
        for(Object object0: this.clauses) {
            v = Math.max(v, ((Clause)object0).size());
        }
        return v;
    }

    @Override
    public String toString() {
        return "minShouldMatch (min: " + this.min + ") " + this.clauses;
    }
}

