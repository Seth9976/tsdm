package org.apache.tika.detect;

import j..util.Objects;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import org.apache.tika.mime.MediaType;
import q3.b;
import q3.d;

public class NNExampleModelDetector extends TrainedModelDetector {
    private static final String EXAMPLE_NNMODEL_FILE = "tika-example.nnmodel";
    private static final b LOG = null;
    private static final long serialVersionUID = 1L;

    static {
        NNExampleModelDetector.LOG = d.b(NNExampleModelDetector.class);
    }

    public NNExampleModelDetector() {
    }

    public NNExampleModelDetector(File file0) {
        this.loadDefaultModels(file0);
    }

    public NNExampleModelDetector(Path path0) {
        this.loadDefaultModels(path0);
    }

    @Override  // org.apache.tika.detect.TrainedModelDetector
    public void loadDefaultModels(InputStream inputStream0) {
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, StandardCharsets.UTF_8));
        NNTrainedModelBuilder nNTrainedModelBuilder0 = new NNTrainedModelBuilder();
        try {
            String s;
            while((s = bufferedReader0.readLine()) != null) {
                String s1 = s.trim();
                if(s1.startsWith("#")) {
                    this.readDescription(nNTrainedModelBuilder0, s1);
                }
                else {
                    this.readNNParams(nNTrainedModelBuilder0, s1);
                    super.registerModels(nNTrainedModelBuilder0.getType(), nNTrainedModelBuilder0.build());
                }
            }
            return;
        }
        catch(IOException iOException0) {
        }
        throw new RuntimeException("Unable to read the default media type registry", iOException0);
    }

    @Override  // org.apache.tika.detect.TrainedModelDetector
    public void loadDefaultModels(ClassLoader classLoader0) {
        Class class0 = TrainedModelDetector.class;
        if(classLoader0 == null) {
            classLoader0 = class0.getClassLoader();
        }
        String s = d2.b.d(class0.getPackage().getName().replace('.', '/'), "/");
        URL uRL0 = classLoader0.getResource(s + "tika-example.nnmodel");
        Objects.requireNonNull(uRL0, "required resource " + s + "tika-example.nnmodel not found");
        try(InputStream inputStream0 = uRL0.openStream()) {
            this.loadDefaultModels(inputStream0);
            if(inputStream0 != null) {
            }
        }
        catch(IOException iOException0) {
            throw new RuntimeException("Unable to read the default media type registry", iOException0);
        }
    }

    private void readDescription(NNTrainedModelBuilder nNTrainedModelBuilder0, String s) {
        String[] arr_s = s.split("\t");
        try {
            MediaType mediaType0 = MediaType.parse(arr_s[1]);
            int v = Integer.parseInt(arr_s[2]);
            int v1 = Integer.parseInt(arr_s[3]);
            int v2 = Integer.parseInt(arr_s[4]);
            nNTrainedModelBuilder0.setNumOfInputs(v);
            nNTrainedModelBuilder0.setNumOfHidden(v1);
            nNTrainedModelBuilder0.setNumOfOutputs(v2);
            nNTrainedModelBuilder0.setType(mediaType0);
        }
        catch(Exception exception0) {
            NNExampleModelDetector.LOG.i("Unable to parse the model configuration", exception0);
            throw new RuntimeException("Unable to parse the model configuration", exception0);
        }
    }

    private void readNNParams(NNTrainedModelBuilder nNTrainedModelBuilder0, String s) {
        String[] arr_s = s.split("\t");
        float[] arr_f = new float[arr_s.length];
        try {
            int v1 = 0;
            for(int v = 0; v < arr_s.length; ++v) {
                arr_f[v1] = Float.parseFloat(arr_s[v]);
                ++v1;
            }
            nNTrainedModelBuilder0.setParams(arr_f);
            return;
        }
        catch(Exception exception0) {
        }
        NNExampleModelDetector.LOG.i("Unable to parse the model configuration", exception0);
        throw new RuntimeException("Unable to parse the model configuration", exception0);
    }
}

