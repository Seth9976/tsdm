package org.apache.tika.fork;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.sax.AbstractRecursiveParserWrapperHandler;
import org.apache.tika.sax.RecursiveParserWrapperHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

class RecursiveMetadataContentHandlerResource implements ForkResource {
    private static final ContentHandler DEFAULT_HANDLER;
    private final AbstractRecursiveParserWrapperHandler handler;

    static {
        RecursiveMetadataContentHandlerResource.DEFAULT_HANDLER = new DefaultHandler();
    }

    public RecursiveMetadataContentHandlerResource(RecursiveParserWrapperHandler recursiveParserWrapperHandler0) {
        this.handler = recursiveParserWrapperHandler0;
    }

    private void internalProcess(DataInputStream dataInputStream0) {
        int v = dataInputStream0.readByte();
        int v1 = dataInputStream0.readByte();
        ContentHandler contentHandler0 = RecursiveMetadataContentHandlerResource.DEFAULT_HANDLER;
        if(v1 == 3) {
            contentHandler0 = (ContentHandler)this.readObject(dataInputStream0);
        }
        else if(v1 == 4) {
        }
        else {
            throw new IllegalArgumentException("Expected HANDLER_AND_METADATA or METADATA_ONLY, but got:" + v1);
        }
        Metadata metadata0 = (Metadata)this.readObject(dataInputStream0);
        if(v == 1) {
            this.handler.endEmbeddedDocument(contentHandler0, metadata0);
        }
        else if(v == 2) {
            this.handler.endDocument(contentHandler0, metadata0);
        }
        else {
            throw new IllegalArgumentException("Expected either 0x01 or 0x02, but got: " + v);
        }
        int v2 = dataInputStream0.readByte();
        if(v2 != 5) {
            throw new IOException("Expected the \'complete\' signal, but got: " + v2);
        }
    }

    @Override  // org.apache.tika.fork.ForkResource
    public Throwable process(DataInputStream dataInputStream0, DataOutputStream dataOutputStream0) {
        try {
            this.internalProcess(dataInputStream0);
            return null;
        }
        catch(SAXException throwable0) {
            return throwable0;
        }
    }

    private Object readObject(DataInputStream dataInputStream0) {
        try {
            return ForkObjectInputStream.readObject(dataInputStream0, this.getClass().getClassLoader());
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new IOException(classNotFoundException0);
        }
    }
}

