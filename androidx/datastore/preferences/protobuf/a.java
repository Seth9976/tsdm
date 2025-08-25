package androidx.datastore.preferences.protobuf;

import java.io.IOException;

public class A extends IOException {
    public boolean i;

    public static A a() {
        return new A("Protocol message had invalid UTF-8.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
    }

    public static z b() {
        return new z("Protocol message tag had invalid wire type.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
    }

    public static A c() {
        return new A("CodedInputStream encountered a malformed varint.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
    }

    public static A d() {
        return new A("CodedInputStream encountered an embedded string or message which claimed to have negative size.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
    }

    public static A e() {
        return new A("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
    }
}

