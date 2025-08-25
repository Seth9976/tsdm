package kotlin;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u001B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0002\b\u0015\b\u0087\u0002\u0018\u00002\u00020\u0001B\\\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000E\b\u0002\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\u000B\u001A\u00020\t\u0012\b\b\u0002\u0010\f\u001A\u00020\t\u0012\b\b\u0002\u0010\r\u001A\u00020\u0003R\u0011\u0010\u0002\u001A\u00020\u00038G¢\u0006\u0006\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u00058G¢\u0006\u0006\u001A\u0004\b\u0010\u0010\u0011R\u001A\u0010\u0006\u001A\u00020\u00058GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b8G¢\u0006\u0006\u001A\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\b8G¢\u0006\u0006\u001A\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000B\u001A\u00020\t8G¢\u0006\u0006\u001A\u0004\b\u0018\u0010\u0019R\u001A\u0010\f\u001A\u00020\t8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001A\u0010\u0013\u001A\u0004\b\u001B\u0010\u0019R\u001A\u0010\r\u001A\u00020\u00038GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001C\u0010\u0013\u001A\u0004\b\u001D\u0010\u000F¨\u0006\u001E"}, d2 = {"Lkotlin/Metadata;", "", "kind", "", "metadataVersion", "", "bytecodeVersion", "data1", "", "", "data2", "extraString", "packageName", "extraInt", "k", "()I", "mv", "()[I", "bv$annotations", "()V", "bv", "d1", "()[Ljava/lang/String;", "d2", "xs", "()Ljava/lang/String;", "pn$annotations", "pn", "xi$annotations", "xi", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 0x30)
public @interface Metadata {
    int[] bv() default {1, 0, 3};

    String[] d1() default {};

    String[] d2() default {};

    int k() default 1;

    int[] mv() default {};

    String pn() default "";

    int xi() default 0;

    String xs() default "";
}

