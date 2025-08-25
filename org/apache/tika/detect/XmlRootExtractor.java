package org.apache.tika.detect;

import d3.a;
import d3.h;
import java.io.CharConversionException;
import java.io.InputStream;
import java.util.Arrays;
import javax.xml.namespace.QName;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.utils.XMLReaderUtils;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

public class XmlRootExtractor {
    static class ExtractorHandler extends DefaultHandler {
        private QName rootElement;

        private ExtractorHandler() {
            this.rootElement = null;
        }

        public ExtractorHandler(int v) {
        }

        @Override  // org.xml.sax.helpers.DefaultHandler
        public void startElement(String s, String s1, String s2, Attributes attributes0) {
            this.rootElement = new QName(s, s1);
            throw new SAXException("Aborting: root element received");
        }
    }

    static class MalformedCharException extends RuntimeException {
        public MalformedCharException(Exception exception0) {
            super(exception0);
        }
    }

    private static final ParseContext EMPTY_CONTEXT;

    static {
        XmlRootExtractor.EMPTY_CONTEXT = new ParseContext();
    }

    private QName extractRootElement(InputStream inputStream0, boolean z) {
        ExtractorHandler xmlRootExtractor$ExtractorHandler0 = new ExtractorHandler(0);
        try {
            XMLReaderUtils.parseSAX(new a(inputStream0), xmlRootExtractor$ExtractorHandler0, XmlRootExtractor.EMPTY_CONTEXT);  // 初始化器: Ld3/c;-><init>(Ljava/io/InputStream;)V
            return xmlRootExtractor$ExtractorHandler0.rootElement;
        }
        catch(SecurityException securityException0) {
            throw securityException0;
        }
        catch(Exception exception0) {
            if(z && (exception0 instanceof CharConversionException || exception0.getCause() instanceof CharConversionException)) {
                throw new MalformedCharException(exception0);
            }
            return xmlRootExtractor$ExtractorHandler0.rootElement;
        }
    }

    public QName extractRootElement(InputStream inputStream0) {
        return this.extractRootElement(inputStream0, false);
    }

    public QName extractRootElement(byte[] arr_b) {
        while(true) {
            try {
                return this.extractRootElement(new h(arr_b), true);
            }
            catch(MalformedCharException unused_ex) {
            }
            int v = arr_b.length / 2;
            v = v % 2 == 1 ? v - 1 : arr_b.length / 2;
            if(v <= 0) {
                break;
            }
            arr_b = Arrays.copyOf(arr_b, v);
        }
        return null;
    }
}

