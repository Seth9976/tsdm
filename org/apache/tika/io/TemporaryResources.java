package org.apache.tika.io;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.LinkedList;
import org.apache.tika.detect.a;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.utils.StringUtils;
import q3.b;
import q3.d;

public class TemporaryResources implements Closeable {
    private static final b LOG;
    private final LinkedList resources;
    private Path tempFileDir;

    static {
        TemporaryResources.LOG = d.b(TemporaryResources.class);
    }

    public TemporaryResources() {
        this.resources = new LinkedList();
        this.tempFileDir = null;
    }

    public void addResource(Closeable closeable0) {
        this.resources.addFirst(closeable0);
    }

    @Override
    public void close() {
        Throwable throwable0 = null;
        for(Object object0: this.resources) {
            Closeable closeable0 = (Closeable)object0;
            try {
                closeable0.close();
            }
            catch(IOException iOException0) {
                if(throwable0 == null) {
                    throwable0 = iOException0;
                    continue;
                }
                throwable0.addSuppressed(iOException0);
            }
        }
        this.resources.clear();
        if(throwable0 != null) {
            throw throwable0;
        }
    }

    public Path createTempFile() {
        return this.createTempFile("");
    }

    public Path createTempFile(String s) {
        if(StringUtils.isBlank(s)) {
            s = ".tmp";
        }
        Path path0 = this.tempFileDir == null ? a.i(s, new FileAttribute[0]) : a.l(this.tempFileDir, s, new FileAttribute[0]);
        this.addResource(new org.apache.tika.io.a(path0));
        return path0;
    }

    public Path createTempFile(Metadata metadata0) {
        String s = metadata0.get("resourceName");
        return StringUtils.isBlank(s) ? this.createTempFile("") : this.createTempFile(FilenameUtils.getSuffixFromPath(s));
    }

    public File createTemporaryFile() {
        return this.createTempFile("").toFile();
    }

    public void dispose() {
        try {
            this.close();
        }
        catch(IOException iOException0) {
            throw new TikaException("Failed to close temporary resources", iOException0);
        }
    }

    public Closeable getResource(Class class0) {
        for(Object object0: this.resources) {
            Closeable closeable0 = (Closeable)object0;
            if(class0.isAssignableFrom(closeable0.getClass())) {
                return closeable0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    private static void lambda$createTempFile$0(Path path0) {
        try {
            Files.delete(path0);
        }
        catch(IOException unused_ex) {
            TemporaryResources.LOG.t("delete tmp file fail, will delete it on exit");
            path0.toFile().deleteOnExit();
        }
    }

    public void setTemporaryFileDirectory(File file0) {
        this.tempFileDir = file0 == null ? null : file0.toPath();
    }

    public void setTemporaryFileDirectory(Path path0) {
        this.tempFileDir = path0;
    }
}

