package org.apache.tika.fork;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.sax.AbstractRecursiveParserWrapperHandler;
import org.apache.tika.sax.ContentHandlerFactory;
import org.apache.tika.sax.RecursiveParserWrapperHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

class RecursiveMetadataContentHandlerProxy extends RecursiveParserWrapperHandler implements ForkProxy {
    public static final byte COMPLETE = 5;
    public static final byte EMBEDDED_DOCUMENT = 1;
    public static final byte HANDLER_AND_METADATA = 3;
    public static final byte MAIN_DOCUMENT = 2;
    public static final byte METADATA_ONLY = 4;
    private transient DataOutputStream output;
    private final int resource;
    private static final long serialVersionUID = 737511106054617524L;

    public RecursiveMetadataContentHandlerProxy(int v, ContentHandlerFactory contentHandlerFactory0) {
        super(contentHandlerFactory0);
        this.resource = v;
    }

    private void doneSending() {
        try {
            this.output.flush();
        }
        catch(IOException iOException0) {
            throw new SAXException("Unexpected fork proxy problem", iOException0);
        }
    }

    @Override  // org.apache.tika.sax.RecursiveParserWrapperHandler
    public void endDocument(ContentHandler contentHandler0, Metadata metadata0) {
        if(this.hasHitMaximumEmbeddedResources()) {
            metadata0.set(AbstractRecursiveParserWrapperHandler.EMBEDDED_RESOURCE_LIMIT_REACHED, "true");
        }
        this.proxyBackToClient(2, contentHandler0, metadata0);
    }

    @Override  // org.apache.tika.sax.RecursiveParserWrapperHandler
    public void endEmbeddedDocument(ContentHandler contentHandler0, Metadata metadata0) {
        this.proxyBackToClient(1, contentHandler0, metadata0);
    }

    @Override  // org.apache.tika.fork.ForkProxy
    public void init(DataInputStream dataInputStream0, DataOutputStream dataOutputStream0) {
        this.output = dataOutputStream0;
    }

    private void proxyBackToClient(int v, ContentHandler contentHandler0, Metadata metadata0) {
        byte[] arr_b;
        try {
            this.output.write(3);
            this.output.writeByte(this.resource);
            this.output.writeByte(v);
            if(contentHandler0 instanceof Serializable) {
                try {
                    arr_b = null;
                    boolean z = false;
                    arr_b = this.serialize(contentHandler0);
                    z = true;
                }
                catch(NotSerializableException unused_ex) {
                }
                if(z) {
                    this.output.write(3);
                    this.sendBytes(arr_b);
                    this.send(metadata0);
                    this.output.writeByte(5);
                    return;
                }
            }
            metadata0.set(TikaCoreProperties.TIKA_CONTENT, contentHandler0.toString());
            this.output.writeByte(4);
            this.send(metadata0);
            this.output.writeByte(5);
        }
        catch(IOException iOException0) {
            throw new SAXException(iOException0);
        }
        finally {
            this.doneSending();
        }
    }

    private void send(Object object0) {
        this.sendBytes(this.serialize(object0));
    }

    private void sendBytes(byte[] arr_b) {
        this.output.writeInt(arr_b.length);
        this.output.write(arr_b);
        this.output.flush();
    }

    private byte[] serialize(Object object0) {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try(ObjectOutputStream objectOutputStream0 = new ObjectOutputStream(byteArrayOutputStream0)) {
            objectOutputStream0.writeObject(object0);
            objectOutputStream0.flush();
            return byteArrayOutputStream0.toByteArray();
        }
    }
}

