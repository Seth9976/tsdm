package org.apache.tika.parser;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.apache.tika.metadata.Metadata;

public class ParseRecord {
    private static final int MAX_EXCEPTIONS = 100;
    private static final int MAX_METADATA_LIST_SIZE = 100;
    private static int MAX_PARSERS = 100;
    private static final int MAX_WARNINGS = 100;
    private int depth;
    private final List exceptions;
    private final List metadataList;
    private final Set parsers;
    private final List warnings;
    private boolean writeLimitReached;

    public ParseRecord() {
        this.depth = 0;
        this.parsers = new LinkedHashSet();
        this.exceptions = new ArrayList();
        this.warnings = new ArrayList();
        this.metadataList = new ArrayList();
        this.writeLimitReached = false;
    }

    public void addException(Exception exception0) {
        if(this.exceptions.size() < 100) {
            this.exceptions.add(exception0);
        }
    }

    public void addMetadata(Metadata metadata0) {
        if(this.metadataList.size() < 100) {
            this.metadataList.add(metadata0);
        }
    }

    public void addParserClass(String s) {
        if(this.parsers.size() < ParseRecord.MAX_PARSERS) {
            this.parsers.add(s);
        }
    }

    public void addWarning(String s) {
        if(this.warnings.size() < 100) {
            this.warnings.add(s);
        }
    }

    public void afterParse() {
        --this.depth;
    }

    public void beforeParse() {
        ++this.depth;
    }

    public int getDepth() {
        return this.depth;
    }

    public List getExceptions() {
        return this.exceptions;
    }

    public List getMetadataList() {
        return this.metadataList;
    }

    public String[] getParsers() {
        return (String[])this.parsers.toArray(new String[0]);
    }

    public List getWarnings() {
        return this.warnings;
    }

    public boolean isWriteLimitReached() {
        return this.writeLimitReached;
    }

    public void setWriteLimitReached(boolean z) {
        this.writeLimitReached = z;
    }
}

