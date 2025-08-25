package androidx.datastore.preferences.protobuf;

import java.io.File;
import java.io.IOException;
import z1.i;

public class l extends IOException {
    public l(File file0, File file1, String s) {
        StringBuilder stringBuilder0 = new StringBuilder(file0.toString());
        if(file1 != null) {
            stringBuilder0.append(" -> " + file1);
        }
        stringBuilder0.append(": " + s);
        String s1 = stringBuilder0.toString();
        i.d(s1, "toString(...)");
        super(s1);
    }

    public l(IndexOutOfBoundsException indexOutOfBoundsException0) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException0);
    }

    public l(String s, IndexOutOfBoundsException indexOutOfBoundsException0) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + s, indexOutOfBoundsException0);
    }
}

