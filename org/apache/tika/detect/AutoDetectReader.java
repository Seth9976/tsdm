package org.apache.tika.detect;

import j..io.BufferedReaderRetargetInterface;
import j..io.DesugarBufferedReader;
import j..util.stream.Stream.Wrapper;
import j..util.stream.Stream;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import org.apache.tika.config.LoadErrorHandler;
import org.apache.tika.config.ServiceLoader;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaType;
import org.apache.tika.utils.CharsetUtils;
import org.xml.sax.InputSource;

public class AutoDetectReader extends BufferedReader implements BufferedReaderRetargetInterface {
    private static final EncodingDetector DEFAULT_DETECTOR;
    private static final ServiceLoader DEFAULT_LOADER;
    private final Charset charset;

    static {
        ServiceLoader serviceLoader0 = new ServiceLoader(AutoDetectReader.class.getClassLoader());
        AutoDetectReader.DEFAULT_LOADER = serviceLoader0;
        AutoDetectReader.DEFAULT_DETECTOR = new CompositeEncodingDetector(serviceLoader0.loadServiceProviders(EncodingDetector.class));
    }

    public AutoDetectReader(InputStream inputStream0) {
        this(inputStream0, new Metadata());
    }

    private AutoDetectReader(InputStream inputStream0, Charset charset0) {
        super(new InputStreamReader(inputStream0, charset0));
        this.charset = charset0;
        this.mark(1);
        if(this.read() != 0xFEFF) {
            this.reset();
        }
    }

    public AutoDetectReader(InputStream inputStream0, Metadata metadata0) {
        this(inputStream0, metadata0, AutoDetectReader.DEFAULT_DETECTOR);
    }

    public AutoDetectReader(InputStream inputStream0, Metadata metadata0, ServiceLoader serviceLoader0) {
        this(AutoDetectReader.getBuffered(inputStream0), metadata0, new CompositeEncodingDetector(serviceLoader0.loadServiceProviders(EncodingDetector.class)), serviceLoader0.getLoadErrorHandler());
    }

    public AutoDetectReader(InputStream inputStream0, Metadata metadata0, EncodingDetector encodingDetector0) {
        this(AutoDetectReader.getBuffered(inputStream0), metadata0, encodingDetector0, AutoDetectReader.DEFAULT_LOADER.getLoadErrorHandler());
    }

    private AutoDetectReader(InputStream inputStream0, Metadata metadata0, EncodingDetector encodingDetector0, LoadErrorHandler loadErrorHandler0) {
        this(inputStream0, AutoDetectReader.detect(inputStream0, metadata0, encodingDetector0, loadErrorHandler0));
    }

    public InputSource asInputSource() {
        InputSource inputSource0 = new InputSource(this);
        inputSource0.setEncoding(this.charset.name());
        return inputSource0;
    }

    private static Charset detect(InputStream inputStream0, Metadata metadata0, EncodingDetector encodingDetector0, LoadErrorHandler loadErrorHandler0) {
        try {
            Charset charset0 = encodingDetector0.detect(inputStream0, metadata0);
            if(charset0 != null) {
                return charset0;
            }
        }
        catch(NoClassDefFoundError noClassDefFoundError0) {
            loadErrorHandler0.handleLoadError(encodingDetector0.getClass().getName(), noClassDefFoundError0);
        }
        MediaType mediaType0 = MediaType.parse(metadata0.get("Content-Type"));
        if(mediaType0 != null) {
            String s = (String)mediaType0.getParameters().get("charset");
            if(s != null) {
                try {
                    Charset charset1 = CharsetUtils.forName(s);
                    metadata0.set(TikaCoreProperties.DETECTED_ENCODING, charset1.name());
                    metadata0.set(TikaCoreProperties.ENCODING_DETECTOR, "AutoDetectReader-charset-metadata-fallback");
                    return charset1;
                }
                catch(IllegalArgumentException unused_ex) {
                }
            }
        }
        throw new TikaException("Failed to detect the character encoding of a document");
    }

    private static InputStream getBuffered(InputStream inputStream0) {
        return inputStream0.markSupported() ? inputStream0 : new BufferedInputStream(inputStream0);
    }

    public Charset getCharset() {
        return this.charset;
    }

    @Override  // j$.io.BufferedReaderRetargetInterface
    public final Stream lines() {
        return DesugarBufferedReader.lines(this);
    }

    @Override
    public final java.util.stream.Stream lines() {
        return Stream.Wrapper.convert(this.lines());
    }
}

