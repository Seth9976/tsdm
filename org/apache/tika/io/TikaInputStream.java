package org.apache.tika.io;

import d2.b;
import d3.d;
import d3.h;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.FileChannel;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.Blob;
import java.sql.SQLException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.utils.StringUtils;

public class TikaInputStream extends d {
    private static final int BLOB_SIZE_THRESHOLD = 0x100000;
    private static final int MAX_CONSECUTIVE_EOFS = 1000;
    private int consecutiveEOFs;
    private long length;
    private long mark;
    private Object openContainer;
    private Path path;
    private long position;
    private byte[] skipBuffer;
    private InputStreamFactory streamFactory;
    private String suffix;
    private final TemporaryResources tmp;

    @Deprecated
    private TikaInputStream(File file0) {
        super(new BufferedInputStream(new FileInputStream(file0)));
        this.position = 0L;
        this.mark = -1L;
        this.consecutiveEOFs = 0;
        this.suffix = null;
        this.path = file0.toPath();
        this.tmp = new TemporaryResources();
        this.length = file0.length();
        this.suffix = FilenameUtils.getSuffixFromPath(this.path.getFileName().toString());
    }

    private TikaInputStream(InputStream inputStream0, TemporaryResources temporaryResources0, long v, String s) {
        super(inputStream0);
        this.position = 0L;
        this.mark = -1L;
        this.consecutiveEOFs = 0;
        this.path = null;
        this.tmp = temporaryResources0;
        this.length = v;
        this.suffix = s;
    }

    private TikaInputStream(Path path0) {
        super(new BufferedInputStream(Files.newInputStream(path0, new OpenOption[0])));
        this.position = 0L;
        this.mark = -1L;
        this.consecutiveEOFs = 0;
        this.suffix = null;
        this.path = path0;
        this.tmp = new TemporaryResources();
        this.length = Files.size(path0);
        this.suffix = FilenameUtils.getSuffixFromPath(path0.getFileName().toString());
    }

    private TikaInputStream(Path path0, TemporaryResources temporaryResources0, long v) {
        super(new BufferedInputStream(Files.newInputStream(path0, new OpenOption[0])));
        this.position = 0L;
        this.mark = -1L;
        this.consecutiveEOFs = 0;
        this.path = path0;
        this.tmp = temporaryResources0;
        this.length = v;
        this.suffix = FilenameUtils.getSuffixFromPath(path0.getFileName().toString());
    }

    public void addCloseableResource(Closeable closeable0) {
        this.tmp.addResource(closeable0);
    }

    @Override  // d3.c
    public void afterRead(int v) {
        if(v != -1) {
            this.position += (long)v;
            return;
        }
        int v1 = this.consecutiveEOFs + 1;
        this.consecutiveEOFs = v1;
        if(v1 > 1000) {
            throw new IOException("Read too many -1 (EOFs); there could be an infinite loop.If you think your file is not corrupt, please open an issue on Tika\'s JIRA");
        }
    }

    // 去混淆评级： 低(20)
    public static TikaInputStream cast(InputStream inputStream0) {
        return inputStream0 instanceof TikaInputStream ? ((TikaInputStream)inputStream0) : null;
    }

    @Override
    public void close() {
        this.path = null;
        this.mark = -1L;
        this.tmp.addResource(this.in);
        this.tmp.close();
    }

    @Deprecated
    public static TikaInputStream get(File file0) {
        return TikaInputStream.get(file0, new Metadata());
    }

    @Deprecated
    public static TikaInputStream get(File file0, Metadata metadata0) {
        if(StringUtils.isBlank(metadata0.get("resourceName"))) {
            metadata0.set("resourceName", file0.getName());
        }
        metadata0.set("Content-Length", Long.toString(file0.length()));
        return new TikaInputStream(file0);
    }

    public static TikaInputStream get(InputStream inputStream0) {
        return TikaInputStream.get(inputStream0, new TemporaryResources(), null);
    }

    public static TikaInputStream get(InputStream inputStream0, TemporaryResources temporaryResources0, Metadata metadata0) {
        if(inputStream0 == null) {
            throw new NullPointerException("The Stream must not be null");
        }
        if(inputStream0 instanceof TikaInputStream) {
            return (TikaInputStream)inputStream0;
        }
        return inputStream0.markSupported() ? new TikaInputStream(inputStream0, temporaryResources0, -1L, TikaInputStream.getExtension(metadata0)) : new TikaInputStream(new BufferedInputStream(inputStream0), temporaryResources0, -1L, TikaInputStream.getExtension(metadata0));
    }

    public static TikaInputStream get(URI uRI0) {
        return TikaInputStream.get(uRI0, new Metadata());
    }

    public static TikaInputStream get(URI uRI0, Metadata metadata0) {
        if("file".equalsIgnoreCase(uRI0.getScheme())) {
            Path path0 = Paths.get(uRI0);
            return Files.isRegularFile(path0, new LinkOption[0]) ? TikaInputStream.get(path0, metadata0) : TikaInputStream.get(uRI0.toURL(), metadata0);
        }
        return TikaInputStream.get(uRI0.toURL(), metadata0);
    }

    public static TikaInputStream get(URL uRL0) {
        return TikaInputStream.get(uRL0, new Metadata());
    }

    public static TikaInputStream get(URL uRL0, Metadata metadata0) {
        if("file".equalsIgnoreCase(uRL0.getProtocol())) {
            try {
                Path path0 = Paths.get(uRL0.toURI());
                if(Files.isRegularFile(path0, new LinkOption[0])) {
                    return TikaInputStream.get(path0, metadata0);
                }
            }
            catch(URISyntaxException unused_ex) {
            }
        }
        URLConnection uRLConnection0 = uRL0.openConnection();
        String s = uRL0.getPath();
        int v = s.lastIndexOf(0x2F);
        if(v + 1 < s.length()) {
            metadata0.set("resourceName", s.substring(v + 1));
        }
        String s1 = uRLConnection0.getContentType();
        if(s1 != null) {
            metadata0.set("Content-Type", s1);
        }
        String s2 = uRLConnection0.getContentEncoding();
        if(s2 != null) {
            metadata0.set("Content-Encoding", s2);
        }
        int v1 = uRLConnection0.getContentLength();
        if(v1 >= 0) {
            metadata0.set("Content-Length", Integer.toString(v1));
        }
        return new TikaInputStream(new BufferedInputStream(uRLConnection0.getInputStream()), new TemporaryResources(), ((long)v1), TikaInputStream.getExtension(metadata0));
    }

    public static TikaInputStream get(Path path0) {
        return TikaInputStream.get(path0, new Metadata());
    }

    public static TikaInputStream get(Path path0, Metadata metadata0) {
        if(StringUtils.isBlank(metadata0.get("resourceName"))) {
            metadata0.set("resourceName", path0.getFileName().toString());
        }
        metadata0.set("Content-Length", Long.toString(Files.size(path0)));
        return new TikaInputStream(path0);
    }

    public static TikaInputStream get(Path path0, Metadata metadata0, TemporaryResources temporaryResources0) {
        long v = Files.size(path0);
        if(StringUtils.isBlank(metadata0.get("resourceName"))) {
            metadata0.set("resourceName", path0.getFileName().toString());
        }
        metadata0.set("Content-Length", Long.toString(v));
        return new TikaInputStream(path0, temporaryResources0, v);
    }

    public static TikaInputStream get(Blob blob0) {
        return TikaInputStream.get(blob0, new Metadata());
    }

    public static TikaInputStream get(Blob blob0, Metadata metadata0) {
        long v = -1L;
        try {
            v = blob0.length();
            metadata0.set("Content-Length", Long.toString(v));
        }
        catch(SQLException unused_ex) {
        }
        return 0L > v || v > 0x100000L ? new TikaInputStream(new BufferedInputStream(blob0.getBinaryStream()), new TemporaryResources(), v, TikaInputStream.getExtension(metadata0)) : TikaInputStream.get(blob0.getBytes(1L, ((int)v)), metadata0);
    }

    public static TikaInputStream get(InputStreamFactory inputStreamFactory0) {
        return TikaInputStream.get(inputStreamFactory0, new TemporaryResources());
    }

    public static TikaInputStream get(InputStreamFactory inputStreamFactory0, TemporaryResources temporaryResources0) {
        TikaInputStream tikaInputStream0 = TikaInputStream.get(inputStreamFactory0.getInputStream(), temporaryResources0, null);
        tikaInputStream0.streamFactory = inputStreamFactory0;
        return tikaInputStream0;
    }

    public static TikaInputStream get(byte[] arr_b) {
        return TikaInputStream.get(arr_b, new Metadata());
    }

    public static TikaInputStream get(byte[] arr_b, Metadata metadata0) {
        metadata0.set("Content-Length", Integer.toString(arr_b.length));
        h h0 = new h(arr_b);
        TemporaryResources temporaryResources0 = new TemporaryResources();
        String s = TikaInputStream.getExtension(metadata0);
        return new TikaInputStream(h0, temporaryResources0, ((long)arr_b.length), s);
    }

    private static String getExtension(Metadata metadata0) {
        return metadata0 == null ? "" : FilenameUtils.getSuffixFromPath(metadata0.get("resourceName"));
    }

    public File getFile() {
        return this.getPath().toFile();
    }

    public FileChannel getFileChannel() {
        FileChannel fileChannel0 = FileChannel.open(this.getPath(), new OpenOption[0]);
        this.tmp.addResource(fileChannel0);
        return fileChannel0;
    }

    public InputStreamFactory getInputStreamFactory() {
        return this.streamFactory;
    }

    public long getLength() {
        if(this.length == -1L) {
            this.getPath();
        }
        return this.length;
    }

    public Object getOpenContainer() {
        return this.openContainer;
    }

    public Path getPath() {
        return this.getPath(-1);
    }

    public Path getPath(int v) {
        Path path0 = this.path;
        if(path0 != null) {
            return path0;
        }
        if(this.position > 0L) {
            throw new IOException("Stream is already being read");
        }
        Path path1 = this.tmp.createTempFile(this.suffix);
        if(v > -1) {
            try(BoundedInputStream boundedInputStream0 = new BoundedInputStream(((long)v), this)) {
                boundedInputStream0.mark(v);
                try {
                    Files.copy(boundedInputStream0, path1, new CopyOption[]{StandardCopyOption.REPLACE_EXISTING});
                    if(boundedInputStream0.hasHitBound()) {
                        return null;
                    }
                }
                finally {
                    boundedInputStream0.reset();
                }
            }
        }
        else {
            Files.copy(this, path1, new CopyOption[]{StandardCopyOption.REPLACE_EXISTING});
        }
        this.path = path1;
        InputStream inputStream0 = Files.newInputStream(path1, new OpenOption[0]);
        this.tmp.addResource(inputStream0);
        this.in = new BufferedInputStream(inputStream0) {
            @Override
            public void close() {
                this.in.close();
            }
        };
        this.length = Files.size(this.path);
        this.position = 0L;
        this.mark = -1L;
        return this.path;
    }

    public long getPosition() {
        return this.position;
    }

    public boolean hasFile() {
        return this.path != null;
    }

    public boolean hasInputStreamFactory() {
        return this.streamFactory != null;
    }

    public boolean hasLength() {
        return this.length != -1L;
    }

    public static boolean isTikaInputStream(InputStream inputStream0) {
        return inputStream0 instanceof TikaInputStream;
    }

    @Override  // d3.c
    public void mark(int v) {
        super.mark(v);
        this.mark = this.position;
    }

    @Override  // d3.c
    public boolean markSupported() {
        return true;
    }

    public int peek(byte[] arr_b) {
        this.mark(arr_b.length);
        int v = this.read(arr_b);
        int v1 = 0;
        while(v != -1) {
            v1 += v;
            v = v1 < arr_b.length ? this.read(arr_b, v1, arr_b.length - v1) : -1;
        }
        this.reset();
        return v1;
    }

    @Override  // d3.c
    public void reset() {
        super.reset();
        this.position = this.mark;
        this.mark = -1L;
        this.consecutiveEOFs = 0;
    }

    public void setOpenContainer(Object object0) {
        this.openContainer = object0;
        if(object0 instanceof Closeable) {
            this.tmp.addResource(((Closeable)object0));
        }
    }

    @Override  // d3.c
    public long skip(long v) {
        if(this.skipBuffer == null) {
            this.skipBuffer = new byte[0x1000];
        }
        long v1 = IOUtils.skip(this.in, v, this.skipBuffer);
        this.position += v1;
        return v1;
    }

    @Override
    public String toString() {
        String s = this.hasFile() ? "TikaInputStream of " + this.path.toString() : b.j("TikaInputStream of ", this.in.toString());
        return this.openContainer == null ? s : s + " (in " + this.openContainer + ")";
    }
}

