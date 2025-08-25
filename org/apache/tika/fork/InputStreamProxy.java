package org.apache.tika.fork;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;

class InputStreamProxy extends InputStream implements ForkProxy {
    private transient DataInputStream input;
    private transient DataOutputStream output;
    private final int resource;
    private static final long serialVersionUID = 0x3C61A42CE64773B6L;

    public InputStreamProxy(int v) {
        this.resource = v;
    }

    @Override  // org.apache.tika.fork.ForkProxy
    public void init(DataInputStream dataInputStream0, DataOutputStream dataOutputStream0) {
        this.input = dataInputStream0;
        this.output = dataOutputStream0;
    }

    @Override
    public int read() {
        this.output.writeByte(3);
        this.output.writeByte(this.resource);
        this.output.writeInt(1);
        this.output.flush();
        int v = this.input.readInt();
        return v == 1 ? this.input.readUnsignedByte() : v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        this.output.writeByte(3);
        this.output.writeByte(this.resource);
        this.output.writeInt(v1);
        this.output.flush();
        int v2 = this.input.readInt();
        if(v2 > 0) {
            this.input.readFully(arr_b, v, v2);
        }
        return v2;
    }
}

