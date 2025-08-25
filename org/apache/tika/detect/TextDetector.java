package org.apache.tika.detect;

import java.io.InputStream;
import java.util.Arrays;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;

public class TextDetector implements Detector {
    private static final int DEFAULT_NUMBER_OF_BYTES_TO_TEST = 0x200;
    private static final boolean[] IS_CONTROL_BYTE = null;
    private final int bytesToTest;
    private static final long serialVersionUID = 4774601079503507765L;

    static {
        boolean[] arr_z = new boolean[0x20];
        TextDetector.IS_CONTROL_BYTE = arr_z;
        Arrays.fill(arr_z, true);
        arr_z[9] = false;
        arr_z[10] = false;
        arr_z[12] = false;
        arr_z[13] = false;
        arr_z[27] = false;
    }

    public TextDetector() {
        this(0x200);
    }

    public TextDetector(int v) {
        this.bytesToTest = v;
    }

    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        if(inputStream0 == null) {
            return MediaType.OCTET_STREAM;
        }
        inputStream0.mark(this.bytesToTest);
        try {
            TextStatistics textStatistics0 = new TextStatistics();
            byte[] arr_b = new byte[0x400];
            int v = inputStream0.read(arr_b, 0, Math.min(this.bytesToTest, 0x400));
            int v1 = 0;
            while(v != -1 && v1 < this.bytesToTest) {
                textStatistics0.addData(arr_b, 0, v);
                v1 += v;
                v = inputStream0.read(arr_b, 0, Math.min(this.bytesToTest - v1, 0x400));
            }
            if(!textStatistics0.isMostlyAscii() && !textStatistics0.looksLikeUTF8()) {
                goto label_17;
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
        }
        inputStream0.reset();
        throw throwable0;
    label_17:
        inputStream0.reset();
        return MediaType.OCTET_STREAM;
    label_19:
        inputStream0.reset();
        return MediaType.TEXT_PLAIN;
    }
}

