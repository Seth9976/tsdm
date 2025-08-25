package org.apache.tika.detect;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;

public abstract class TrainedModelDetector implements Detector {
    private final Map MODEL_MAP;
    private static final long serialVersionUID = 1L;

    public TrainedModelDetector() {
        this.MODEL_MAP = new HashMap();
        this.loadDefaultModels(this.getClass().getClassLoader());
    }

    @Override  // org.apache.tika.detect.Detector
    public MediaType detect(InputStream inputStream0, Metadata metadata0) {
        if(inputStream0 != null) {
            inputStream0.mark(0x7FFFFFFF);
            float[] arr_f = this.readByteFrequencies(inputStream0);
            MediaType mediaType0 = MediaType.OCTET_STREAM;
            float f = 0.5f;
            for(Object object0: this.MODEL_MAP.entrySet()) {
                MediaType mediaType1 = (MediaType)((Map.Entry)object0).getKey();
                float f1 = ((TrainedModel)((Map.Entry)object0).getValue()).predict(arr_f);
                if(f < f1) {
                    f = f1;
                    mediaType0 = mediaType1;
                }
            }
            inputStream0.reset();
            return mediaType0;
        }
        return null;
    }

    public int getMinLength() [...] // Inlined contents

    public void loadDefaultModels(File file0) {
        this.loadDefaultModels(file0.toPath());
    }

    public abstract void loadDefaultModels(InputStream arg1);

    public abstract void loadDefaultModels(ClassLoader arg1);

    public void loadDefaultModels(Path path0) {
        try(InputStream inputStream0 = Files.newInputStream(path0, new OpenOption[0])) {
            this.loadDefaultModels(inputStream0);
            if(inputStream0 != null) {
            }
        }
        catch(IOException iOException0) {
            throw new RuntimeException("Unable to read the default media type registry", iOException0);
        }
    }

    public float[] readByteFrequencies(InputStream inputStream0) {
        ReadableByteChannel readableByteChannel0 = Channels.newChannel(inputStream0);
        float[] arr_f = new float[0x101];
        arr_f[0] = 1.0f;
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(0x1400);
        int v = readableByteChannel0.read(byteBuffer0);
        float f = -1.0f;
        while(v != -1) {
            byteBuffer0.flip();
            while(byteBuffer0.hasRemaining()) {
                int v1 = byteBuffer0.get();
                int v2 = v1 + 1;
                if(v1 < 0) {
                    v2 = v1 + 0x101;
                }
                ++arr_f[v2];
                f = Math.max(f, arr_f[v2]);
            }
            ByteBuffer byteBuffer1 = (ByteBuffer)byteBuffer0.clear();
            v = readableByteChannel0.read(byteBuffer0);
        }
        for(int v3 = 1; v3 < 0x101; ++v3) {
            float f1 = arr_f[v3] / f;
            arr_f[v3] = f1;
            arr_f[v3] = (float)Math.sqrt(f1);
        }
        return arr_f;
    }

    public void registerModels(MediaType mediaType0, TrainedModel trainedModel0) {
        this.MODEL_MAP.put(mediaType0, trainedModel0);
    }

    private void writeHisto(float[] arr_f) {
        try(BufferedWriter bufferedWriter0 = a.b(new TemporaryResources().createTempFile(), new OpenOption[0])) {
            for(int v = 0; true; ++v) {
                if(v >= arr_f.length) {
                    break;
                }
                bufferedWriter0.write(arr_f[v] + "\t");
            }
            bufferedWriter0.write("\r\n");
        }
    }
}

