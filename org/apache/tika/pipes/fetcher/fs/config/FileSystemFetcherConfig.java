package org.apache.tika.pipes.fetcher.fs.config;

import org.apache.tika.pipes.fetcher.config.AbstractConfig;

public class FileSystemFetcherConfig extends AbstractConfig {
    private String basePath;
    private boolean extractFileSystemMetadata;

    public String getBasePath() {
        return this.basePath;
    }

    public boolean isExtractFileSystemMetadata() {
        return this.extractFileSystemMetadata;
    }

    public FileSystemFetcherConfig setBasePath(String s) {
        this.basePath = s;
        return this;
    }

    public FileSystemFetcherConfig setExtractFileSystemMetadata(boolean z) {
        this.extractFileSystemMetadata = z;
        return this;
    }
}

