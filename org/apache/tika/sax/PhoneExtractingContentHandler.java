package org.apache.tika.sax;

import java.util.Arrays;
import org.apache.tika.metadata.Metadata;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class PhoneExtractingContentHandler extends ContentHandlerDecorator {
    private static final String PHONE_NUMBERS = "phonenumbers";
    private final Metadata metadata;
    private final StringBuilder stringBuilder;

    public PhoneExtractingContentHandler() {
        this(new DefaultHandler(), new Metadata());
    }

    public PhoneExtractingContentHandler(ContentHandler contentHandler0, Metadata metadata0) {
        super(contentHandler0);
        this.metadata = metadata0;
        this.stringBuilder = new StringBuilder();
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void characters(char[] arr_c, int v, int v1) {
        try {
            String s = new String(Arrays.copyOfRange(arr_c, v, v + v1));
            this.stringBuilder.append(s);
            super.characters(arr_c, v, v1);
        }
        catch(SAXException sAXException0) {
            this.handleException(sAXException0);
        }
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void endDocument() {
        super.endDocument();
        for(Object object0: CleanPhoneText.extractPhoneNumbers(this.stringBuilder.toString())) {
            this.metadata.add("phonenumbers", ((String)object0));
        }
    }
}

