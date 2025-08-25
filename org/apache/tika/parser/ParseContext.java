package org.apache.tika.parser;

import j..util.DesugarCollections;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ParseContext implements Serializable {
    private final Map context;
    private static final long serialVersionUID = 0xADD2D48C07E4F11AL;

    public ParseContext() {
        this.context = new HashMap();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 == null || this.getClass() != object0.getClass() ? false : this.context.equals(((ParseContext)object0).context);
    }

    public Object get(Class class0) {
        return this.context.get(class0.getName());
    }

    public Object get(Class class0, Object object0) {
        Object object1 = this.get(class0);
        return object1 == null ? object0 : object1;
    }

    @Override
    public int hashCode() {
        return this.context.hashCode();
    }

    public boolean isEmpty() {
        return this.context.size() == 0;
    }

    public Set keySet() {
        return DesugarCollections.unmodifiableSet(this.context.keySet());
    }

    public void set(Class class0, Object object0) {
        if(object0 != null) {
            this.context.put(class0.getName(), object0);
            return;
        }
        this.context.remove(class0.getName());
    }
}

