package org.apache.tika.parser;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;
import org.apache.tika.config.TikaConfig;

public class AutoDetectParserFactory extends ParserFactory {
    public static final String TIKA_CONFIG_PATH = "tika_config_path";

    public AutoDetectParserFactory(Map map0) {
        super(map0);
    }

    @Override  // org.apache.tika.parser.ParserFactory
    public Parser build() {
        TikaConfig tikaConfig0;
        String s = (String)this.args.remove("tika_config_path");
        if(s == null) {
            tikaConfig0 = null;
        }
        else if(Files.isReadable(Paths.get(s, new String[0]))) {
            tikaConfig0 = new TikaConfig(Paths.get(s, new String[0]));
        }
        else if(this.getClass().getResource(s) == null) {
            tikaConfig0 = null;
        }
        else {
            try(InputStream inputStream0 = this.getClass().getResourceAsStream(s)) {
                tikaConfig0 = new TikaConfig(inputStream0);
            }
        }
        if(tikaConfig0 == null) {
            tikaConfig0 = TikaConfig.getDefaultConfig();
        }
        return new AutoDetectParser(tikaConfig0);
    }
}

