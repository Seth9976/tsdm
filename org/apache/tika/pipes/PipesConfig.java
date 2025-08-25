package org.apache.tika.pipes;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import q3.b;
import q3.d;

public class PipesConfig extends PipesConfigBase {
    private static final b LOG;
    private long maxWaitForClientMillis;

    static {
        PipesConfig.LOG = d.b(PipesClient.class);
    }

    private PipesConfig() {
        this.maxWaitForClientMillis = 60000L;
    }

    public long getMaxWaitForClientMillis() {
        return this.maxWaitForClientMillis;
    }

    public static PipesConfig load(InputStream inputStream0) {
        PipesConfig pipesConfig0 = new PipesConfig();
        pipesConfig0.configure("pipes", inputStream0);
        return pipesConfig0;
    }

    public static PipesConfig load(Path path0) {
        PipesConfig pipesConfig0;
        pipesConfig0 = new PipesConfig();
        try(InputStream inputStream0 = Files.newInputStream(path0, new OpenOption[0])) {
            pipesConfig0.configure("pipes", inputStream0);
        }
        if(pipesConfig0.getTikaConfig() == null) {
            PipesConfig.LOG.a(path0, "A separate tikaConfig was not specified in the <pipes/> element in the  config file; will use {} for pipes");
            pipesConfig0.setTikaConfig(path0);
        }
        return pipesConfig0;
    }

    public void setMaxWaitForClientMillis(long v) {
        this.maxWaitForClientMillis = v;
    }
}

