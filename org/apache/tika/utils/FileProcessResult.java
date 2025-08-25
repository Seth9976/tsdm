package org.apache.tika.utils;

public class FileProcessResult {
    int exitValue;
    boolean isTimeout;
    long processTimeMillis;
    String stderr;
    long stderrLength;
    boolean stderrTruncated;
    String stdout;
    long stdoutLength;
    boolean stdoutTruncated;

    public FileProcessResult() {
        this.stderr = "";
        this.stdout = "";
        this.exitValue = -1;
        this.processTimeMillis = -1L;
        this.isTimeout = false;
        this.stdoutLength = -1L;
        this.stderrLength = -1L;
        this.stderrTruncated = false;
        this.stdoutTruncated = false;
    }

    public int getExitValue() {
        return this.exitValue;
    }

    public long getProcessTimeMillis() {
        return this.processTimeMillis;
    }

    public String getStderr() [...] // 潜在的解密器

    public long getStderrLength() {
        return this.stderrLength;
    }

    public String getStdout() [...] // 潜在的解密器

    public long getStdoutLength() {
        return this.stdoutLength;
    }

    public boolean isStderrTruncated() {
        return this.stderrTruncated;
    }

    public boolean isStdoutTruncated() {
        return this.stdoutTruncated;
    }

    public boolean isTimeout() {
        return this.isTimeout;
    }

    public void setExitValue(int v) {
        this.exitValue = v;
    }

    public void setProcessTimeMillis(long v) {
        this.processTimeMillis = v;
    }

    public void setStderr(String s) {
        this.stderr = s;
    }

    public void setStderrLength(long v) {
        this.stderrLength = v;
    }

    public void setStderrTruncated(boolean z) {
        this.stderrTruncated = z;
    }

    public void setStdout(String s) {
        this.stdout = s;
    }

    public void setStdoutLength(long v) {
        this.stdoutLength = v;
    }

    public void setStdoutTruncated(boolean z) {
        this.stdoutTruncated = z;
    }

    public void setTimeout(boolean z) {
        this.isTimeout = z;
    }

    @Override
    public String toString() {
        return "FileProcessResult{stderr=\'" + this.stderr + "\', stdout=\'" + this.stdout + "\', exitValue=" + this.exitValue + ", processTimeMillis=" + this.processTimeMillis + ", isTimeout=" + this.isTimeout + ", stdoutLength=" + this.stdoutLength + ", stderrLength=" + this.stderrLength + ", stderrTruncated=" + this.stderrTruncated + ", stdoutTruncated=" + this.stdoutTruncated + "}";
    }
}

