package org.apache.tika.parser.external;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.tika.config.ServiceLoader;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.parser.CompositeParser;
import org.apache.tika.parser.Parser;

public class ExternalParsersFactory {
    public static void attachExternalParsers(List list0, TikaConfig tikaConfig0) {
        Parser parser0 = tikaConfig0.getParser();
        if(parser0 instanceof CompositeParser) {
            ((CompositeParser)parser0).getParsers();
        }
    }

    public static void attachExternalParsers(TikaConfig tikaConfig0) {
        ExternalParsersFactory.attachExternalParsers(ExternalParsersFactory.create(), tikaConfig0);
    }

    public static List create() {
        return ExternalParsersFactory.create(new ServiceLoader());
    }

    public static List create(String s, ServiceLoader serviceLoader0) {
        return ExternalParsersFactory.create(((URL[])Collections.list(serviceLoader0.findServiceResources(ExternalParsersFactory.class.getPackage().getName().replace('.', '/') + "/" + s)).toArray(new URL[0])));
    }

    public static List create(ServiceLoader serviceLoader0) {
        return ExternalParsersFactory.create("tika-external-parsers.xml", serviceLoader0);
    }

    public static List create(URL[] arr_uRL) {
        List list0 = new ArrayList();
        for(int v = 0; v < arr_uRL.length; ++v) {
            try(InputStream inputStream0 = arr_uRL[v].openStream()) {
                ((ArrayList)list0).addAll(ExternalParsersConfigReader.read(inputStream0));
            }
        }
        return list0;
    }
}

