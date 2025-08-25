package com.dexterous.flutterlocalnotifications;

import g.a;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import v0.e;
import v0.s;
import v0.t;

@a
public final class RuntimeTypeAdapterFactory implements t {
    private final Class baseType;
    private final Map labelToSubtype;
    private final Map subtypeToLabel;
    private final String typeFieldName;

    private RuntimeTypeAdapterFactory(Class class0, String s) {
        this.labelToSubtype = new LinkedHashMap();
        this.subtypeToLabel = new LinkedHashMap();
        if(s == null || class0 == null) {
            throw null;
        }
        this.baseType = class0;
        this.typeFieldName = s;
    }

    @Override  // v0.t
    public s create(e e0, C0.a a0) {
        if(a0.a != this.baseType) {
            return null;
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        LinkedHashMap linkedHashMap1 = new LinkedHashMap();
        for(Object object0: this.labelToSubtype.entrySet()) {
            s s0 = e0.d(this, new C0.a(((Class)((Map.Entry)object0).getValue())));
            linkedHashMap0.put(((String)((Map.Entry)object0).getKey()), s0);
            linkedHashMap1.put(((Class)((Map.Entry)object0).getValue()), s0);
        }
        return new h(this, linkedHashMap0, linkedHashMap1).a();
    }

    public static RuntimeTypeAdapterFactory of(Class class0) {
        return new RuntimeTypeAdapterFactory(class0, "type");
    }

    public static RuntimeTypeAdapterFactory of(Class class0, String s) {
        return new RuntimeTypeAdapterFactory(class0, s);
    }

    public RuntimeTypeAdapterFactory registerSubtype(Class class0) {
        return this.registerSubtype(class0, class0.getSimpleName());
    }

    public RuntimeTypeAdapterFactory registerSubtype(Class class0, String s) {
        if(class0 == null || s == null) {
            throw null;
        }
        if(this.subtypeToLabel.containsKey(class0) || this.labelToSubtype.containsKey(s)) {
            throw new IllegalArgumentException("types and labels must be unique");
        }
        this.labelToSubtype.put(s, class0);
        this.subtypeToLabel.put(class0, s);
        return this;
    }
}

