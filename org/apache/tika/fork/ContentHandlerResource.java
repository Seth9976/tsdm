package org.apache.tika.fork;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.AttributesImpl;

class ContentHandlerResource implements ForkResource {
    private final ContentHandler handler;

    public ContentHandlerResource(ContentHandler contentHandler0) {
        this.handler = contentHandler0;
    }

    private void internalProcess(DataInputStream dataInputStream0) {
        AttributesImpl attributesImpl0;
        int v = dataInputStream0.readUnsignedByte();
        if(v == 1) {
            this.handler.startDocument();
            return;
        }
        switch(v) {
            case 2: {
                this.handler.endDocument();
                return;
            }
            case 3: {
                String s10 = this.readString(dataInputStream0);
                String s11 = this.readString(dataInputStream0);
                this.handler.startPrefixMapping(s10, s11);
                return;
            }
            default: {
                switch(v) {
                    case 4: {
                        String s = this.readString(dataInputStream0);
                        this.handler.endPrefixMapping(s);
                        return;
                    }
                    case 5: {
                        String s1 = this.readString(dataInputStream0);
                        String s2 = this.readString(dataInputStream0);
                        String s3 = this.readString(dataInputStream0);
                        int v2 = dataInputStream0.readInt();
                        if(v2 >= 0) {
                            attributesImpl0 = new AttributesImpl();
                            for(int v1 = 0; v1 < v2; ++v1) {
                                attributesImpl0.addAttribute(this.readString(dataInputStream0), this.readString(dataInputStream0), this.readString(dataInputStream0), this.readString(dataInputStream0), this.readString(dataInputStream0));
                            }
                        }
                        else {
                            attributesImpl0 = null;
                        }
                        this.handler.startElement(s1, s2, s3, attributesImpl0);
                        return;
                    }
                    case 6: {
                        String s4 = this.readString(dataInputStream0);
                        String s5 = this.readString(dataInputStream0);
                        String s6 = this.readString(dataInputStream0);
                        this.handler.endElement(s4, s5, s6);
                        return;
                    }
                    case 7: {
                        char[] arr_c = this.readCharacters(dataInputStream0);
                        this.handler.characters(arr_c, 0, arr_c.length);
                        return;
                    }
                    case 8: {
                        char[] arr_c1 = this.readCharacters(dataInputStream0);
                        this.handler.characters(arr_c1, 0, arr_c1.length);
                        return;
                    }
                    case 9: {
                        String s7 = this.readString(dataInputStream0);
                        String s8 = this.readString(dataInputStream0);
                        this.handler.processingInstruction(s7, s8);
                        return;
                    }
                    case 10: {
                        String s9 = this.readString(dataInputStream0);
                        this.handler.skippedEntity(s9);
                    }
                }
            }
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

    private char[] readCharacters(DataInputStream dataInputStream0) {
        return this.readStringUTF(dataInputStream0).toCharArray();
    }

    // 去混淆评级： 低(20)
    private String readString(DataInputStream dataInputStream0) {
        return dataInputStream0.readBoolean() ? this.readStringUTF(dataInputStream0) : null;
    }

    private String readStringUTF(DataInputStream dataInputStream0) {
        int v = dataInputStream0.readInt();
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v1 = 0; v1 < v; ++v1) {
            stringBuilder0.append(dataInputStream0.readUTF());
        }
        return stringBuilder0.toString();
    }
}

