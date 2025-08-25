package org.apache.tika.detect;

import java.io.InputStream;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.apache.tika.config.Field;
import org.apache.tika.io.BoundedInputStream;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.ExternalProcess;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.external.ExternalParser;
import org.apache.tika.utils.FileProcessResult;
import org.apache.tika.utils.ProcessUtils;
import q3.b;
import q3.d;

public class FileCommandDetector implements Detector {
    private static final String DEFAULT_FILE_COMMAND_PATH = "file";
    private static final long DEFAULT_TIMEOUT_MS = 6000L;
    public static Property FILE_MIME;
    private static boolean HAS_WARNED;
    private static final b LOGGER;
    private String fileCommandPath;
    private Boolean hasFileCommand;
    private int maxBytes;
    private long timeoutMs;
    private boolean useMime;

    static {
        FileCommandDetector.FILE_MIME = Property.externalText("file:mime");
        FileCommandDetector.LOGGER = d.b(FileCommandDetector.class);
        FileCommandDetector.HAS_WARNED = false;
    }

    public FileCommandDetector() {
        this.hasFileCommand = null;
        this.fileCommandPath = "file";
        this.maxBytes = 1000000;
        this.timeoutMs = 6000L;
        this.useMime = false;
    }

    public static boolean checkHasFile() {
        return FileCommandDetector.checkHasFile("file");
    }

    public static boolean checkHasFile(String s) {
        return ExternalParser.check(new String[]{s, "-v"}, new int[0]);
    }

    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        if(this.hasFileCommand == null) {
            this.hasFileCommand = Boolean.valueOf(FileCommandDetector.checkHasFile(this.fileCommandPath));
        }
        if(!this.hasFileCommand.booleanValue()) {
            if(!FileCommandDetector.HAS_WARNED) {
                FileCommandDetector.LOGGER.t("\'file\' command isn\'t working: \'" + this.fileCommandPath + "\'");
                FileCommandDetector.HAS_WARNED = true;
            }
            return MediaType.OCTET_STREAM;
        }
        TikaInputStream tikaInputStream0 = TikaInputStream.cast(inputStream0);
        if(tikaInputStream0 != null) {
            return this.detectOnPath(tikaInputStream0.getPath(), metadata0);
        }
        inputStream0.mark(this.maxBytes);
        try(TemporaryResources temporaryResources0 = new TemporaryResources()) {
            Path path0 = temporaryResources0.createTempFile(metadata0);
            Files.copy(new BoundedInputStream(((long)this.maxBytes), inputStream0), path0, new CopyOption[]{StandardCopyOption.REPLACE_EXISTING});
            return this.detectOnPath(path0, metadata0);
        }
        finally {
            inputStream0.reset();
        }
    }

    private MediaType detectOnPath(Path path0, Metadata metadata0) {
        FileProcessResult fileProcessResult0 = ProcessUtils.execute(new ProcessBuilder(new String[]{ProcessUtils.escapeCommandLine(this.fileCommandPath), "-b", "--mime-type", ProcessUtils.escapeCommandLine(path0.toAbsolutePath().toString())}), this.timeoutMs, 10000, 10000);
        if(fileProcessResult0.isTimeout()) {
            metadata0.set(ExternalProcess.IS_TIMEOUT, true);
            return MediaType.OCTET_STREAM;
        }
        if(fileProcessResult0.getExitValue() != 0) {
            metadata0.set(ExternalProcess.EXIT_VALUE, fileProcessResult0.getExitValue());
            return MediaType.OCTET_STREAM;
        }
        return MediaType.OCTET_STREAM;
    }

    public boolean isUseMime() {
        return this.useMime;
    }

    @Field
    public void setFilePath(String s) {
        this.fileCommandPath = s;
        FileCommandDetector.checkHasFile(s);
    }

    @Field
    public void setMaxBytes(int v) {
        this.maxBytes = v;
    }

    @Field
    public void setTimeoutMs(long v) {
        this.timeoutMs = v;
    }

    @Field
    public void setUseMime(boolean z) {
        this.useMime = z;
    }
}

