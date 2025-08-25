package org.apache.tika.parser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.tika.config.ServiceLoader;
import org.apache.tika.detect.DefaultEncodingDetector;
import org.apache.tika.detect.EncodingDetector;
import org.apache.tika.mime.MediaType;
import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.renderer.CompositeRenderer;
import org.apache.tika.renderer.Renderer;
import org.apache.tika.utils.ServiceLoaderUtils;

public class DefaultParser extends CompositeParser {
    private final transient ServiceLoader loader;
    private static final long serialVersionUID = 0x32218E4A2F8413D0L;

    public DefaultParser() {
        this(MediaTypeRegistry.getDefaultRegistry());
    }

    public DefaultParser(ClassLoader classLoader0) {
        this(MediaTypeRegistry.getDefaultRegistry(), new ServiceLoader(classLoader0));
    }

    public DefaultParser(MediaTypeRegistry mediaTypeRegistry0) {
        this(mediaTypeRegistry0, new ServiceLoader());
    }

    public DefaultParser(MediaTypeRegistry mediaTypeRegistry0, ClassLoader classLoader0) {
        this(mediaTypeRegistry0, new ServiceLoader(classLoader0));
    }

    public DefaultParser(MediaTypeRegistry mediaTypeRegistry0, ServiceLoader serviceLoader0) {
        this(mediaTypeRegistry0, serviceLoader0, Collections.EMPTY_SET, new DefaultEncodingDetector(serviceLoader0), new CompositeRenderer(serviceLoader0));
    }

    public DefaultParser(MediaTypeRegistry mediaTypeRegistry0, ServiceLoader serviceLoader0, Collection collection0) {
        super(mediaTypeRegistry0, DefaultParser.getDefaultParsers(serviceLoader0, new DefaultEncodingDetector(serviceLoader0), new CompositeRenderer(serviceLoader0), collection0));
        this.loader = serviceLoader0;
    }

    public DefaultParser(MediaTypeRegistry mediaTypeRegistry0, ServiceLoader serviceLoader0, Collection collection0, EncodingDetector encodingDetector0, Renderer renderer0) {
        super(mediaTypeRegistry0, DefaultParser.getDefaultParsers(serviceLoader0, encodingDetector0, renderer0, collection0));
        this.loader = serviceLoader0;
    }

    public DefaultParser(MediaTypeRegistry mediaTypeRegistry0, ServiceLoader serviceLoader0, EncodingDetector encodingDetector0, Renderer renderer0) {
        this(mediaTypeRegistry0, serviceLoader0, Collections.EMPTY_SET, encodingDetector0, renderer0);
    }

    @Override  // org.apache.tika.parser.CompositeParser
    public List getAllComponentParsers() {
        List list0 = super.getAllComponentParsers();
        if(this.loader != null) {
            List list1 = new ArrayList(list0);
            ((ArrayList)list1).addAll(this.loader.loadDynamicServiceProviders(Parser.class));
            return list1;
        }
        return list0;
    }

    private static List getDefaultParsers(ServiceLoader serviceLoader0, EncodingDetector encodingDetector0, Renderer renderer0, Collection collection0) {
        List list0 = serviceLoader0.loadStaticServiceProviders(Parser.class, collection0);
        if(encodingDetector0 != null) {
            for(Object object0: list0) {
                DefaultParser.setEncodingDetector(((Parser)object0), encodingDetector0);
            }
        }
        if(renderer0 != null) {
            for(Object object1: list0) {
                DefaultParser.setRenderer(((Parser)object1), renderer0);
            }
        }
        ServiceLoaderUtils.sortLoadedClasses(list0);
        Collections.reverse(list0);
        return list0;
    }

    @Override  // org.apache.tika.parser.CompositeParser
    public Map getParsers(ParseContext parseContext0) {
        Map map0 = super.getParsers(parseContext0);
        if(this.loader != null) {
            MediaTypeRegistry mediaTypeRegistry0 = this.getMediaTypeRegistry();
            List list0 = this.loader.loadDynamicServiceProviders(Parser.class);
            Collections.reverse(list0);
            for(Object object0: list0) {
                Parser parser0 = (Parser)object0;
                for(Object object1: parser0.getSupportedTypes(parseContext0)) {
                    map0.put(mediaTypeRegistry0.normalize(((MediaType)object1)), parser0);
                }
            }
        }
        return map0;
    }

    private static void setEncodingDetector(Parser parser0, EncodingDetector encodingDetector0) {
        if(parser0 instanceof AbstractEncodingDetectorParser) {
            ((AbstractEncodingDetectorParser)parser0).setEncodingDetector(encodingDetector0);
            return;
        }
        if(parser0 instanceof CompositeParser) {
            for(Object object0: ((CompositeParser)parser0).getAllComponentParsers()) {
                DefaultParser.setEncodingDetector(((Parser)object0), encodingDetector0);
            }
            return;
        }
        if(parser0 instanceof ParserDecorator) {
            DefaultParser.setEncodingDetector(((ParserDecorator)parser0).getWrappedParser(), encodingDetector0);
        }
    }

    private static void setRenderer(Parser parser0, Renderer renderer0) {
        if(parser0 instanceof RenderingParser) {
            ((RenderingParser)parser0).setRenderer(renderer0);
            return;
        }
        if(parser0 instanceof CompositeParser) {
            for(Object object0: ((CompositeParser)parser0).getAllComponentParsers()) {
                DefaultParser.setRenderer(((Parser)object0), renderer0);
            }
            return;
        }
        if(parser0 instanceof ParserDecorator) {
            DefaultParser.setRenderer(((ParserDecorator)parser0).getWrappedParser(), renderer0);
        }
    }
}

