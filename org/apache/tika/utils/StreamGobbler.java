package org.apache.tika.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class StreamGobbler implements Runnable {
    private final InputStream is;
    boolean isTruncated;
    List lines;
    private final int maxBufferLength;
    long streamLength;

    public StreamGobbler(InputStream inputStream0, int v) {
        this.lines = new ArrayList();
        this.streamLength = 0L;
        this.isTruncated = false;
        this.is = inputStream0;
        this.maxBufferLength = v;
    }

    public boolean getIsTruncated() {
        return this.isTruncated;
    }

    public List getLines() {
        return this.lines;
    }

    public long getStreamLength() {
        return this.streamLength;
    }

    @Override
    public void run() {
        try(BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(this.is, StandardCharsets.UTF_8))) {
            for(String s = bufferedReader0.readLine(); true; s = bufferedReader0.readLine()) {
                if(s == null) {
                    break;
                }
                if(this.maxBufferLength >= 0) {
                    int v = this.maxBufferLength;
                    if(this.streamLength + ((long)s.length()) > ((long)v)) {
                        int v1 = v - ((int)this.streamLength);
                        if(v1 > 0) {
                            this.isTruncated = true;
                            this.lines.add(s.substring(0, Math.min(s.length(), v1)));
                        }
                    }
                    else {
                        this.lines.add(s);
                    }
                }
                this.streamLength += (long)s.length();
            }
        }
        catch(IOException unused_ex) {
        }
    }
}

