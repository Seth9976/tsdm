package org.apache.tika.fork;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;

class ForkObjectInputStream extends ObjectInputStream {
    private final ClassLoader loader;

    public ForkObjectInputStream(InputStream inputStream0, ClassLoader classLoader0) {
        super(inputStream0);
        this.loader = classLoader0;
    }

    public static Object readObject(DataInputStream dataInputStream0, ClassLoader classLoader0) {
        byte[] arr_b = new byte[dataInputStream0.readInt()];
        dataInputStream0.readFully(arr_b);
        return new ForkObjectInputStream(new ByteArrayInputStream(arr_b), classLoader0).readObject();
    }

    @Override
    public Class resolveClass(ObjectStreamClass objectStreamClass0) {
        return Class.forName(objectStreamClass0.getName(), false, this.loader);
    }

    public static void sendObject(Object object0, DataOutputStream dataOutputStream0) {
        ByteArrayOutputStream byteArrayOutputStream0;
        byteArrayOutputStream0 = new ByteArrayOutputStream();
        try(ObjectOutputStream objectOutputStream0 = new ObjectOutputStream(byteArrayOutputStream0)) {
            objectOutputStream0.writeObject(object0);
        }
        byte[] arr_b = byteArrayOutputStream0.toByteArray();
        dataOutputStream0.writeInt(arr_b.length);
        dataOutputStream0.write(arr_b);
    }
}

