package org.apache.tika.mime;

import java.util.List;

class OrClause implements Clause {
    private final List clauses;

    public OrClause(List list0) {
        this.clauses = list0;
    }

    @Override  // org.apache.tika.mime.Clause
    public boolean eval(byte[] arr_b) {
        for(Object object0: this.clauses) {
            if(((Clause)object0).eval(arr_b)) {
                return true;
            }
            if(false) {
                break;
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
        return "or" + this.clauses;
    }
}

