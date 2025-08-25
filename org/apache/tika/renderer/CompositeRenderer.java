package org.apache.tika.renderer;

import j..util.DesugarCollections;
import j..util.concurrent.ConcurrentHashMap;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.config.ServiceLoader;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.utils.ServiceLoaderUtils;

public class CompositeRenderer implements Initializable, Renderer {
    private Map rendererMap;

    public CompositeRenderer(List list0) {
        this.rendererMap = new HashMap();
        ConcurrentHashMap concurrentHashMap0 = new ConcurrentHashMap();
        ParseContext parseContext0 = new ParseContext();
        for(Object object0: list0) {
            Renderer renderer0 = (Renderer)object0;
            for(Object object1: renderer0.getSupportedTypes(parseContext0)) {
                concurrentHashMap0.put(((MediaType)object1), renderer0);
            }
        }
        this.rendererMap = DesugarCollections.unmodifiableMap(concurrentHashMap0);
    }

    public CompositeRenderer(ServiceLoader serviceLoader0) {
        this(CompositeRenderer.getDefaultRenderers(serviceLoader0));
    }

    @Override  // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
    }

    private static List getDefaultRenderers(ServiceLoader serviceLoader0) {
        List list0 = serviceLoader0.loadStaticServiceProviders(Renderer.class);
        ServiceLoaderUtils.sortLoadedClasses(list0);
        return list0;
    }

    public Renderer getLeafRenderer(MediaType mediaType0) {
        return (Renderer)this.rendererMap.get(mediaType0);
    }

    @Override  // org.apache.tika.renderer.Renderer
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.rendererMap.keySet();
    }

    @Override  // org.apache.tika.config.Initializable
    public void initialize(Map map0) {
    }

    @Override  // org.apache.tika.renderer.Renderer
    public RenderResults render(InputStream inputStream0, Metadata metadata0, ParseContext parseContext0, RenderRequest[] arr_renderRequest) {
        String s = metadata0.get(TikaCoreProperties.TYPE);
        if(s == null) {
            throw new TikaException("need to specify file type in metadata");
        }
        MediaType mediaType0 = MediaType.parse(s);
        if(mediaType0 == null) {
            throw new TikaException("can\'t parse mediaType: " + s);
        }
        Renderer renderer0 = (Renderer)this.rendererMap.get(mediaType0);
        if(renderer0 == null) {
            throw new TikaException("I regret I can\'t find a renderer for " + mediaType0);
        }
        return renderer0.render(inputStream0, metadata0, parseContext0, arr_renderRequest);
    }
}

