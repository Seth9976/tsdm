package org.apache.tika.fork;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;

class InputStreamResource implements ForkResource {
    private final InputStream stream;

    public InputStreamResource(InputStream inputStream0) {
        this.stream = inputStream0;
    }

    @Override  // org.apache.tika.fork.ForkResource
    public Throwable process(DataInputStream dataInputStream0, DataOutputStream dataOutputStream0) {
        int v;
        byte[] arr_b = new byte[dataInputStream0.readInt()];
        try {
            v = this.stream.read(arr_b);
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
            v = -1;
        }
        dataOutputStream0.writeInt(v);
        if(v > 0) {
            dataOutputStream0.write(arr_b, 0, v);
        }
        dataOutputStream0.flush();
        return null;
    }
}

