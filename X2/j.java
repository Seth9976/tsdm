package X2;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import z2.d;

public final class j extends i {
    @Override  // X2.i
    public final e b(l l0) {
        BasicFileAttributes basicFileAttributes0;
        z1.i.e(l0, "path");
        Path path0 = l0.f();
        Long long0 = null;
        try {
            basicFileAttributes0 = Files.readAttributes(path0, BasicFileAttributes.class, new LinkOption[]{LinkOption.NOFOLLOW_LINKS});
        }
        catch(NoSuchFileException | FileSystemException unused_ex) {
            return null;
        }
        Path path1 = basicFileAttributes0.isSymbolicLink() ? Files.readSymbolicLink(path0) : null;
        boolean z = basicFileAttributes0.isRegularFile();
        boolean z1 = basicFileAttributes0.isDirectory();
        if(path1 != null) {
            d.b(path1.toString(), false);
        }
        Long long1 = basicFileAttributes0.size();
        FileTime fileTime0 = basicFileAttributes0.creationTime();
        Long long2 = fileTime0 == null ? null : j.g(fileTime0);
        FileTime fileTime1 = basicFileAttributes0.lastModifiedTime();
        Long long3 = fileTime1 == null ? null : j.g(fileTime1);
        FileTime fileTime2 = basicFileAttributes0.lastAccessTime();
        if(fileTime2 != null) {
            long0 = j.g(fileTime2);
        }
        return new e(z, z1, long1, long2, long3, long0);
    }

    @Override  // X2.i
    public final void c(l l0, l l1) {
        z1.i.e(l1, "target");
        try {
            Files.move(l0.f(), l1.f(), new CopyOption[]{StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING});
        }
        catch(NoSuchFileException noSuchFileException0) {
            throw new FileNotFoundException(noSuchFileException0.getMessage());
        }
        catch(UnsupportedOperationException unused_ex) {
            throw new IOException("atomic move not supported");
        }
    }

    public static Long g(FileTime fileTime0) {
        long v = fileTime0.toMillis();
        return v == 0L ? null : v;
    }

    @Override  // X2.i
    public final String toString() {
        return "NioSystemFileSystem";
    }
}

