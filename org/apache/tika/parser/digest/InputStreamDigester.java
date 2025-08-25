package org.apache.tika.parser.digest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.BoundedInputStream;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.DigestingParser.Digester;
import org.apache.tika.parser.DigestingParser.Encoder;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.utils.StringUtils;

public class InputStreamDigester implements Digester {
    private final String algorithm;
    private final String algorithmKeyName;
    private final Encoder encoder;
    private final int markLimit;

    public InputStreamDigester(int v, String s, String s1, Encoder digestingParser$Encoder0) {
        this.algorithm = s;
        this.algorithmKeyName = s1;
        this.encoder = digestingParser$Encoder0;
        this.markLimit = v;
        if(v < 0) {
            throw new IllegalArgumentException("markLimit must be >= 0");
        }
    }

    public InputStreamDigester(int v, String s, Encoder digestingParser$Encoder0) {
        this(v, s, s, digestingParser$Encoder0);
    }

    @Override  // org.apache.tika.parser.DigestingParser$Digester
    public void digest(InputStream inputStream0, Metadata metadata0, ParseContext parseContext0) {
        TikaInputStream tikaInputStream0 = TikaInputStream.cast(inputStream0);
        if(tikaInputStream0 != null && tikaInputStream0.hasFile()) {
            long v = tikaInputStream0.hasFile() ? tikaInputStream0.getLength() : -1L;
            if(v > ((long)this.markLimit)) {
                this.digestFile(tikaInputStream0.getFile(), v, metadata0);
                return;
            }
        }
        BoundedInputStream boundedInputStream0 = new BoundedInputStream(((long)this.markLimit), inputStream0);
        boundedInputStream0.mark(this.markLimit + 1);
        boolean z = this.digestStream(boundedInputStream0, metadata0);
        boundedInputStream0.reset();
        if(z) {
            return;
        }
        if(tikaInputStream0 != null) {
            this.digestFile(tikaInputStream0.getFile(), -1L, metadata0);
            return;
        }
        TemporaryResources temporaryResources0 = new TemporaryResources();
        try {
            this.digestFile(TikaInputStream.get(inputStream0, temporaryResources0, metadata0).getFile(), -1L, metadata0);
        }
        catch(Throwable throwable0) {
            try {
                temporaryResources0.dispose();
            }
            catch(TikaException tikaException0) {
                throw new IOException(tikaException0);
            }
            throw throwable0;
        }
        try {
            temporaryResources0.dispose();
        }
        catch(TikaException tikaException1) {
            throw new IOException(tikaException1);
        }
    }

    private void digestFile(File file0, long v, Metadata metadata0) {
        if(StringUtils.isBlank(metadata0.get("Content-Length"))) {
            if(v < 0L) {
                v = file0.length();
            }
            InputStreamDigester.setContentLength(v, metadata0);
        }
        try(FileInputStream fileInputStream0 = new FileInputStream(file0)) {
            this.digestStream(fileInputStream0, metadata0);
        }
    }

    private boolean digestStream(InputStream inputStream0, Metadata metadata0) {
        MessageDigest messageDigest0 = this.newMessageDigest();
        InputStreamDigester.updateDigest(messageDigest0, inputStream0, metadata0);
        byte[] arr_b = messageDigest0.digest();
        if(inputStream0 instanceof BoundedInputStream && ((BoundedInputStream)inputStream0).hasHitBound()) {
            return false;
        }
        metadata0.set(this.getMetadataKey(), this.encoder.encode(arr_b));
        return true;
    }

    private String getMetadataKey() {
        return "X-TIKA:digest:" + this.algorithmKeyName;
    }

    public Provider getProvider() [...] // Inlined contents

    private MessageDigest newMessageDigest() {
        try {
            return MessageDigest.getInstance(this.algorithm);
        }
        catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
        }
        throw new IllegalArgumentException(noSuchAlgorithmException0);
    }

    private static void setContentLength(long v, Metadata metadata0) {
        if(StringUtils.isBlank(metadata0.get("Content-Length"))) {
            metadata0.set("Content-Length", Long.toString(v));
        }
    }

    private static MessageDigest updateDigest(MessageDigest messageDigest0, InputStream inputStream0, Metadata metadata0) {
        byte[] arr_b = new byte[0x400];
        int v = inputStream0.read(arr_b, 0, 0x400);
        long v1 = 0L;
        while(v > -1) {
            messageDigest0.update(arr_b, 0, v);
            v1 += (long)v;
            v = inputStream0.read(arr_b, 0, 0x400);
        }
        InputStreamDigester.setContentLength(v1, metadata0);
        return messageDigest0;
    }
}

