package z2;

import N2.m;
import h2.b;
import l2.c;
import m2.h;
import z1.i;

public final class a extends x2.a {
    public static final a m;

    static {
        h h0 = new h();
        b.a(h0);
        i.d(b.a, "packageFqName");
        i.d(b.c, "constructorAnnotation");
        i.d(b.b, "classAnnotation");
        i.d(b.d, "functionAnnotation");
        i.d(b.e, "propertyAnnotation");
        i.d(b.f, "propertyGetterAnnotation");
        i.d(b.g, "propertySetterAnnotation");
        i.d(b.i, "enumEntryAnnotation");
        i.d(b.h, "compileTimeValue");
        i.d(b.j, "parameterAnnotation");
        i.d(b.k, "typeAnnotation");
        i.d(b.l, "typeParameterAnnotation");
        a.m = new a(h0, b.a, b.c, b.b, b.d, b.e, b.f, b.g, b.i, b.h, b.j, b.k, b.l);  // 初始化器: Lx2/a;-><init>(Lm2/h;Lm2/n;Lm2/n;Lm2/n;Lm2/n;Lm2/n;Lm2/n;Lm2/n;Lm2/n;Lm2/n;Lm2/n;Lm2/n;Lm2/n;)V
    }

    public static String a(c c0) {
        String s;
        i.e(c0, "fqName");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(m.Z(c0.b(), '.', '/'));
        stringBuilder0.append('/');
        if(c0.d()) {
            s = "default-package";
        }
        else {
            s = c0.f().b();
            i.d(s, "fqName.shortName().asString()");
        }
        stringBuilder0.append(s + ".kotlin_builtins");
        return stringBuilder0.toString();
    }
}

