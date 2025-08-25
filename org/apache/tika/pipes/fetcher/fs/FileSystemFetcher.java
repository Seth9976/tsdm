package org.apache.tika.pipes.fetcher.fs;

import io.flutter.plugin.editing.h;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.Date;
import java.util.Map;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.FileSystem;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.pipes.fetcher.AbstractFetcher;
import org.apache.tika.pipes.fetcher.fs.config.FileSystemFetcherConfig;
import q3.b;
import q3.d;

public class FileSystemFetcher extends AbstractFetcher implements Initializable {
    private static final b LOG;
    private Path basePath;
    private boolean extractFileSystemMetadata;

    static {
        FileSystemFetcher.LOG = d.b(FileSystemFetcher.class);
    }

    public FileSystemFetcher() {
        this.basePath = null;
        this.extractFileSystemMetadata = false;
    }

    public FileSystemFetcher(FileSystemFetcherConfig fileSystemFetcherConfig0) {
        this.basePath = null;
        this.extractFileSystemMetadata = false;
        this.setBasePath(fileSystemFetcherConfig0.getBasePath());
        this.setExtractFileSystemMetadata(fileSystemFetcherConfig0.isExtractFileSystemMetadata());
    }

    @Override  // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
        Path path0 = this.basePath;
        if(path0 != null) {
            String s = path0.toString();
            int v = s.length();
            for(int v1 = 0; v1 < v; v1 += Character.charCount(v2)) {
                int v2 = s.codePointAt(v1);
                if(!Character.isWhitespace(v2)) {
                    if(this.basePath.toString().startsWith("http://")) {
                        throw new TikaConfigException("FileSystemFetcher only works with local file systems.  Please use the tika-fetcher-http module for http calls");
                    }
                    if(this.basePath.toString().startsWith("ftp://")) {
                        throw new TikaConfigException("FileSystemFetcher only works with local file systems.  Please consider contributing an ftp fetcher module");
                    }
                    if(this.basePath.toString().startsWith("s3://")) {
                        throw new TikaConfigException("FileSystemFetcher only works with local file systems.  Please use the tika-fetcher-s3 module");
                    }
                    if(this.basePath.toAbsolutePath().toString().contains("\u0000")) {
                        throw new TikaConfigException("base path must not contain \u0000. Seriously, what were you thinking?");
                    }
                    return;
                }
            }
        }
        FileSystemFetcher.LOG.t("\'basePath\' has not been set. This means that client code or clients can read from any file that this process has permissions to read. If you are running tika-server, make absolutely certain that you\'ve locked down access to tika-server and file-permissions for the tika-server process.");
    }

    @Override  // org.apache.tika.pipes.fetcher.Fetcher
    public InputStream fetch(String s, Metadata metadata0, ParseContext parseContext0) {
        Path path1;
        if(s.contains("\u0000")) {
            throw new IllegalArgumentException("Path must not contain \'u0000\'. Please review the life decisions that led you to requesting a file name with this character in it.");
        }
        Path path0 = this.basePath;
        if(path0 == null) {
            path1 = Paths.get(s, new String[0]);
        }
        else {
            path1 = h.i(s, path0);
            if(!path1.toRealPath(new LinkOption[0]).startsWith(this.basePath.toRealPath(new LinkOption[0]))) {
                throw new IllegalArgumentException("fetchKey must resolve to be a descendant of the \'basePath\'");
            }
        }
        metadata0.set(TikaCoreProperties.SOURCE_PATH, s);
        this.updateFileSystemMetadata(path1, metadata0);
        if(!Files.isRegularFile(path1, new LinkOption[0])) {
            if(!(this.basePath == null || Files.isDirectory(this.basePath, new LinkOption[0]))) {
                throw new IOException("BasePath is not a directory: " + this.basePath);
            }
            throw new FileNotFoundException(path1.toAbsolutePath().toString());
        }
        return TikaInputStream.get(path1, metadata0);
    }

    public Path getBasePath() {
        return this.basePath;
    }

    @Override  // org.apache.tika.config.Initializable
    public void initialize(Map map0) {
    }

    public static boolean isDescendant(Path path0, Path path1) {
        return path1.toAbsolutePath().normalize().startsWith(path0.toAbsolutePath().normalize());
    }

    @Field
    public void setBasePath(String s) {
        this.basePath = Paths.get(s, new String[0]);
    }

    @Field
    public void setExtractFileSystemMetadata(boolean z) {
        this.extractFileSystemMetadata = z;
    }

    private void updateFileSystemMetadata(Path path0, Metadata metadata0) {
        if(!this.extractFileSystemMetadata) {
            return;
        }
        BasicFileAttributes basicFileAttributes0 = Files.readAttributes(path0, BasicFileAttributes.class, new LinkOption[0]);
        FileTime fileTime0 = basicFileAttributes0.creationTime();
        this.updateFileTime(FileSystem.CREATED, fileTime0, metadata0);
        FileTime fileTime1 = basicFileAttributes0.lastModifiedTime();
        this.updateFileTime(FileSystem.MODIFIED, fileTime1, metadata0);
        FileTime fileTime2 = basicFileAttributes0.lastAccessTime();
        this.updateFileTime(FileSystem.ACCESSED, fileTime2, metadata0);
    }

    private void updateFileTime(Property property0, FileTime fileTime0, Metadata metadata0) {
        if(fileTime0 == null) {
            return;
        }
        metadata0.set(property0, new Date(fileTime0.toMillis()));
    }
}

