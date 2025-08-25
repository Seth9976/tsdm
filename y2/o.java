package y2;

import H1.m0;
import H1.p0;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import m1.d;
import m2.l;
import n1.u;
import y1.a;
import z1.i;
import z1.k;

public final class o extends k implements a {
    public final int j;
    public final Object k;
    public final Object l;
    public final int m;

    public o(m0 m00, int v, d d0) {
        this.j = 2;
        this.k = m00;
        this.m = v;
        this.l = d0;
        super(0);
    }

    public o(s s0, l l0, int v, int v1) {
        this.j = v1;
        this.k = s0;
        this.l = l0;
        this.m = v;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        Type type2;
        switch(this.j) {
            case 0: {
                s s0 = (s)this.k;
                v v1 = s0.a(s0.a.c);
                List list0 = v1 == null ? null : n1.l.Z(s0.a.a.e.s(v1, ((l)this.l), this.m));
                return list0 == null ? u.i : list0;
            }
            case 1: {
                s s1 = (s)this.k;
                v v2 = s1.a(s1.a.c);
                List list1 = v2 == null ? null : s1.a.a.e.d(v2, ((l)this.l), this.m);
                return list1 == null ? u.i : list1;
            }
            default: {
                m0 m00 = (m0)this.k;
                Type type0 = null;
                Type type1 = m00.b == null ? null : ((Type)m00.b.d());
                if(type1 instanceof Class) {
                    type2 = ((Class)type1).isArray() ? ((Class)type1).getComponentType() : Object.class;
                    i.d(type2, "{\n                      …                        }");
                    return type2;
                }
                int v = this.m;
                if(type1 instanceof GenericArrayType) {
                    if(v != 0) {
                        throw new p0("Array type has been queried for a non-0th argument: " + m00, 0);
                    }
                    type2 = ((GenericArrayType)type1).getGenericComponentType();
                    i.d(type2, "{\n                      …                        }");
                    return type2;
                }
                if(!(type1 instanceof ParameterizedType)) {
                    throw new p0("Non-generic type has been queried for arguments: " + m00, 0);
                }
                type2 = (Type)((List)((d)this.l).getValue()).get(v);
                if(type2 instanceof WildcardType) {
                    Type[] arr_type = ((WildcardType)type2).getLowerBounds();
                    i.d(arr_type, "argument.lowerBounds");
                    if(arr_type.length != 0) {
                        type0 = arr_type[0];
                    }
                    if(type0 == null) {
                        Type[] arr_type1 = ((WildcardType)type2).getUpperBounds();
                        i.d(arr_type1, "argument.upperBounds");
                        type2 = (Type)n1.i.F(arr_type1);
                    }
                    else {
                        type2 = type0;
                    }
                }
                i.d(type2, "{\n                      …                        }");
                return type2;
            }
        }
    }
}

