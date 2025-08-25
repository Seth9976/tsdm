package org.apache.tika.fork;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import jeb.synthetic.TWR;

class ClassLoaderResource implements ForkResource {
    private final ClassLoader loader;

    public ClassLoaderResource(ClassLoader classLoader0) {
        this.loader = classLoader0;
    }

    @Override  // org.apache.tika.fork.ForkResource
    public Throwable process(DataInputStream dataInputStream0, DataOutputStream dataOutputStream0) {
        int v = dataInputStream0.readByte();
        String s = dataInputStream0.readUTF();
        if(v == 1) {
            InputStream inputStream0 = this.loader.getResourceAsStream(s);
            if(inputStream0 == null) {
                dataOutputStream0.writeBoolean(false);
            }
            else {
                dataOutputStream0.writeBoolean(true);
                this.writeAndCloseStream(dataOutputStream0, inputStream0);
            }
        }
        else if(v == 2) {
            Enumeration enumeration0 = this.loader.getResources(s);
            while(enumeration0.hasMoreElements()) {
                dataOutputStream0.writeBoolean(true);
                this.writeAndCloseStream(dataOutputStream0, ((URL)enumeration0.nextElement()).openStream());
            }
            dataOutputStream0.writeBoolean(false);
        }
        dataOutputStream0.flush();
        return null;
    }

    private void writeAndCloseStream(DataOutputStream dataOutputStream0, InputStream inputStream0) {
        try {
            byte[] arr_b = new byte[0xFFFF];
            while(true) {
                inputStream0 = TWR.getResource$NT(inputStream0);
                TWR.declareResource(inputStream0);
                TWR.useResource$NT(inputStream0);
                int v = inputStream0.read(arr_b);
                if(v == -1) {
                    break;
                }
                TWR.useResource$NT(inputStream0);
                dataOutputStream0.writeShort(v);
                dataOutputStream0.write(arr_b, 0, v);
            }
            TWR.useResource$NT(inputStream0);
            dataOutputStream0.writeShort(0);
        }
        catch(Throwable throwable0) {
            TWR.moot$NT();
            throw throwable0;
        }
    }
}

