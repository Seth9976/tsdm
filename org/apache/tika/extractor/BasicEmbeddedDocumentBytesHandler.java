package org.apache.tika.extractor;

import S0.s;
import a3.a;
import d3.e;
import d3.f;
import e3.b;
import e3.c;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.pipes.extractor.EmbeddedDocumentBytesConfig;

public class BasicEmbeddedDocumentBytesHandler extends AbstractEmbeddedDocumentBytesHandler {
    private final EmbeddedDocumentBytesConfig config;
    Map docBytes;

    public BasicEmbeddedDocumentBytesHandler(EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig0) {
        this.docBytes = new HashMap();
        this.config = embeddedDocumentBytesConfig0;
    }

    @Override  // org.apache.tika.extractor.AbstractEmbeddedDocumentBytesHandler
    public void add(int v, Metadata metadata0, InputStream inputStream0) {
        byte[] arr_b;
        Map map0;
        super.add(v, metadata0, inputStream0);
        map0 = this.docBytes;
        new e();  // 初始化器: La3/d;-><init>()V
        c c0 = new c();
        try(b b0 = new b(new b(3), new s(c0, 1))) {
            Z2.c.b(inputStream0, b0);
            arr_b = c0.b();
        }
        map0.put(v, arr_b);
    }

    @Override
    public void close() {
    }

    public InputStream getDocument(int v) {
        e e0 = new e();  // 初始化器: La3/d;-><init>()V
        e0.b = new a(((byte[])this.docBytes.get(v)));
        a a0 = e0.b;
        if(a0 == null) {
            throw new IllegalStateException("origin == null");
        }
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(((byte[])a0.b));
        InputStream inputStream0 = new f();  // 初始化器: Ljava/io/InputStream;-><init>()V
        inputStream0.i = byteArrayInputStream0;
        inputStream0.m = -1;
        inputStream0.j = new byte[0x2000];
        return inputStream0;
    }
}

