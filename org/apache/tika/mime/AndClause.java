package org.apache.tika.mime;

import d2.b;
import java.util.Arrays;

class AndClause implements Clause {
    private final Clause[] clauses;

    public AndClause(Clause[] arr_clause) {
        this.clauses = arr_clause;
    }

    @Override  // org.apache.tika.mime.Clause
    public boolean eval(byte[] arr_b) {
        Clause[] arr_clause = this.clauses;
        for(int v = 0; v < arr_clause.length; ++v) {
            if(!arr_clause[v].eval(arr_b)) {
                return false;
            }
        }
        return true;
    }

    @Override  // org.apache.tika.mime.Clause
    public int size() {
        Clause[] arr_clause = this.clauses;
        int v1 = 0;
        for(int v = 0; v < arr_clause.length; ++v) {
            v1 += arr_clause[v].size();
        }
        return v1;
    }

    @Override
    public String toString() {
        return b.j("and", Arrays.toString(this.clauses));
    }
}

