package x0;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.EnumSet;
import v0.i;

public final class f implements o {
    public final int i;
    public final Type j;

    public f(Type type0, int v) {
        this.i = v;
        this.j = type0;
        super();
    }

    @Override  // x0.o
    public final Object b() {
        if(this.i != 0) {
            Type type0 = this.j;
            if(!(type0 instanceof ParameterizedType)) {
                throw new i("Invalid EnumMap type: " + type0.toString());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            Type type1 = ((ParameterizedType)type0).getActualTypeArguments()[0];
            if(!(type1 instanceof Class)) {
                throw new i("Invalid EnumMap type: " + type0.toString());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            return new EnumMap(((Class)type1));
        }
        Type type2 = this.j;
        if(!(type2 instanceof ParameterizedType)) {
            throw new i("Invalid EnumSet type: " + type2.toString());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        Type type3 = ((ParameterizedType)type2).getActualTypeArguments()[0];
        if(!(type3 instanceof Class)) {
            throw new i("Invalid EnumSet type: " + type2.toString());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return EnumSet.noneOf(((Class)type3));
    }
}

