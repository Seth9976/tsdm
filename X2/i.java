package X2;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;

public class i extends f {
    @Override  // X2.f
    public e b(l l0) {
        z1.i.e(l0, "path");
        File file0 = l0.e();
        boolean z = file0.isFile();
        boolean z1 = file0.isDirectory();
        long v = file0.lastModified();
        long v1 = file0.length();
        return z || z1 || v != 0L || v1 != 0L || file0.exists() ? new e(z, z1, v1, null, v, null) : null;
    }

    public void c(l l0, l l1) {
        z1.i.e(l1, "target");
        if(!l0.e().renameTo(l1.e())) {
            throw new IOException("failed to move " + l0 + " to " + l1);
        }
    }

    public final void d(l l0) {
        if(Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file0 = l0.e();
        if(!file0.delete() && file0.exists()) {
            throw new IOException("failed to delete " + l0);
        }
    }

    public final h e(l l0) {
        return new h(false, new RandomAccessFile(l0.e(), "r"));
    }

    public final t f(l l0) {
        z1.i.e(l0, "file");
        return new g(new FileInputStream(l0.e()));
    }

    @Override
    public String toString() {
        return "JvmSystemFileSystem";
    }
}

