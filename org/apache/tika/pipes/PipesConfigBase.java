package org.apache.tika.pipes;

import j..util.DesugarCollections;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import org.apache.tika.config.ConfigBase;

public class PipesConfigBase extends ConfigBase {
    public static final int DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS = 10000;
    public static final long DEFAULT_MAX_FOR_EMIT_BATCH = 100000L;
    public static final int DEFAULT_NUM_CLIENTS = 4;
    public static final long DEFAULT_SHUTDOWN_CLIENT_AFTER_MILLS = 300000L;
    public static final int DEFAULT_STALE_FETCHER_DELAY_SECONDS = 60;
    public static final int DEFAULT_STALE_FETCHER_TIMEOUT_SECONDS = 600;
    public static final long DEFAULT_STARTUP_TIMEOUT_MILLIS = 240000L;
    public static final long DEFAULT_TIMEOUT_MILLIS = 60000L;
    private List forkedJvmArgs;
    private String javaPath;
    private int maxFilesProcessedPerProcess;
    private long maxForEmitBatchBytes;
    private int numClients;
    private long shutdownClientAfterMillis;
    private long sleepOnStartupTimeoutMillis;
    private int staleFetcherDelaySeconds;
    private int staleFetcherTimeoutSeconds;
    private long startupTimeoutMillis;
    private Path tikaConfig;
    private long timeoutMillis;

    public PipesConfigBase() {
        this.maxForEmitBatchBytes = 100000L;
        this.timeoutMillis = 60000L;
        this.startupTimeoutMillis = 240000L;
        this.sleepOnStartupTimeoutMillis = 240000L;
        this.shutdownClientAfterMillis = 300000L;
        this.numClients = 4;
        this.maxFilesProcessedPerProcess = 10000;
        this.staleFetcherTimeoutSeconds = 600;
        this.staleFetcherDelaySeconds = 60;
        this.forkedJvmArgs = new ArrayList();
        this.javaPath = "java";
    }

    public List getForkedJvmArgs() {
        return new ArrayList(this.forkedJvmArgs);
    }

    public String getJavaPath() [...] // 潜在的解密器

    public int getMaxFilesProcessedPerProcess() {
        return this.maxFilesProcessedPerProcess;
    }

    public long getMaxForEmitBatchBytes() {
        return this.maxForEmitBatchBytes;
    }

    public int getNumClients() {
        return this.numClients;
    }

    public long getShutdownClientAfterMillis() {
        return this.shutdownClientAfterMillis;
    }

    public long getSleepOnStartupTimeoutMillis() {
        return this.sleepOnStartupTimeoutMillis;
    }

    public int getStaleFetcherDelaySeconds() {
        return this.staleFetcherDelaySeconds;
    }

    public int getStaleFetcherTimeoutSeconds() {
        return this.staleFetcherTimeoutSeconds;
    }

    public long getStartupTimeoutMillis() {
        return this.startupTimeoutMillis;
    }

    public Path getTikaConfig() {
        return this.tikaConfig;
    }

    public long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    public void setForkedJvmArgs(List list0) {
        this.forkedJvmArgs = DesugarCollections.unmodifiableList(list0);
    }

    public void setJavaPath(String s) {
        this.javaPath = s;
    }

    public void setMaxFilesProcessedPerProcess(int v) {
        this.maxFilesProcessedPerProcess = v;
    }

    public void setMaxForEmitBatchBytes(long v) {
        this.maxForEmitBatchBytes = v;
    }

    public void setNumClients(int v) {
        this.numClients = v;
    }

    public void setShutdownClientAfterMillis(long v) {
        this.shutdownClientAfterMillis = v;
    }

    public void setSleepOnStartupTimeoutMillis(long v) {
        this.sleepOnStartupTimeoutMillis = v;
    }

    public void setStaleFetcherDelaySeconds(int v) {
        this.staleFetcherDelaySeconds = v;
    }

    public void setStaleFetcherTimeoutSeconds(int v) {
        this.staleFetcherTimeoutSeconds = v;
    }

    public void setStartupTimeoutMillis(long v) {
        this.startupTimeoutMillis = v;
    }

    public void setTikaConfig(String s) {
        this.setTikaConfig(Paths.get(s, new String[0]));
    }

    public void setTikaConfig(Path path0) {
        this.tikaConfig = path0;
    }

    public void setTimeoutMillis(long v) {
        this.timeoutMillis = v;
    }
}

