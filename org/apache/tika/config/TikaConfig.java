package org.apache.tika.config;

import d2.b;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.tika.concurrent.ConfigurableThreadPoolExecutor;
import org.apache.tika.concurrent.SimpleThreadPoolExecutor;
import org.apache.tika.detect.CompositeDetector;
import org.apache.tika.detect.CompositeEncodingDetector;
import org.apache.tika.detect.DefaultDetector;
import org.apache.tika.detect.DefaultEncodingDetector;
import org.apache.tika.detect.Detector;
import org.apache.tika.detect.EncodingDetector;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.language.translate.DefaultTranslator;
import org.apache.tika.language.translate.Translator;
import org.apache.tika.metadata.filter.MetadataFilter;
import org.apache.tika.metadata.filter.NoOpFilter;
import org.apache.tika.metadata.listfilter.MetadataListFilter;
import org.apache.tika.metadata.listfilter.NoOpListFilter;
import org.apache.tika.mime.MediaType;
import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.mime.MimeTypes;
import org.apache.tika.mime.MimeTypesFactory;
import org.apache.tika.parser.AbstractEncodingDetectorParser;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.AutoDetectParserConfig;
import org.apache.tika.parser.CompositeParser;
import org.apache.tika.parser.DefaultParser;
import org.apache.tika.parser.Parser;
import org.apache.tika.parser.ParserDecorator;
import org.apache.tika.parser.RenderingParser;
import org.apache.tika.parser.multiple.AbstractMultipleParser;
import org.apache.tika.renderer.CompositeRenderer;
import org.apache.tika.renderer.Renderer;
import org.apache.tika.utils.AnnotationUtils;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;
import q3.d;

public class TikaConfig {
    static class DetectorXmlLoader extends XmlLoader {
        private DetectorXmlLoader() {
            super(0);
        }

        public DetectorXmlLoader(int v) {
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(class0, list0, set0, map0, mimeTypes0, serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(list0, mimeTypes0, serviceLoader0);
        }

        public CompositeDetector createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return new CompositeDetector(mimeTypes0.getMediaTypeRegistry(), list0);
        }

        public Detector createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            Detector detector0;
            Class class1 = Collection.class;
            MediaTypeRegistry mediaTypeRegistry0 = mimeTypes0.getMediaTypeRegistry();
            try {
                detector0 = null;
                detector0 = (Detector)class0.getConstructor(MimeTypes.class, ServiceLoader.class, class1).newInstance(mimeTypes0, serviceLoader0, set0);
            }
            catch(NoSuchMethodException unused_ex) {
            }
            Class class2 = MediaTypeRegistry.class;
            Class class3 = List.class;
            if(detector0 == null) {
                try {
                    detector0 = (Detector)class0.getConstructor(class2, class3, class1).newInstance(mediaTypeRegistry0, list0, set0);
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            if(detector0 == null) {
                try {
                    detector0 = (Detector)class0.getConstructor(class2, class3).newInstance(mediaTypeRegistry0, list0);
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            if(detector0 == null) {
                try {
                    return (Detector)class0.getConstructor(class3).newInstance(list0);
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            return detector0;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createDefault(mimeTypes0, serviceLoader0);
        }

        public CompositeDetector createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return TikaConfig.getDefaultDetector(mimeTypes0, serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object decorate(Object object0, Element element0) {
            return this.decorate(((Detector)object0), element0);
        }

        public Detector decorate(Detector detector0, Element element0) {
            return detector0;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Class getLoaderClass() {
            return Detector.class;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getLoaderTagName() {
            return "detector";
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getParentTagName() {
            return "detectors";
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Class class0) {
            return CompositeDetector.class.isAssignableFrom(class0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Object object0) {
            return this.isComposite(((Detector)object0));
        }

        public boolean isComposite(Detector detector0) {
            return detector0 instanceof CompositeDetector;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object preLoadOne(Class class0, String s, MimeTypes mimeTypes0) {
            return this.preLoadOne(class0, s, mimeTypes0);
        }

        public Detector preLoadOne(Class class0, String s, MimeTypes mimeTypes0) {
            return MimeTypes.class.equals(class0) ? mimeTypes0 : null;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean supportsComposite() {
            return true;
        }
    }

    static class EncodingDetectorXmlLoader extends XmlLoader {
        private EncodingDetectorXmlLoader() {
            super(0);
        }

        public EncodingDetectorXmlLoader(int v) {
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(class0, list0, set0, map0, mimeTypes0, serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(list0, mimeTypes0, serviceLoader0);
        }

        public CompositeEncodingDetector createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return new CompositeEncodingDetector(list0);
        }

        public EncodingDetector createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            EncodingDetector encodingDetector0;
            try {
                encodingDetector0 = (EncodingDetector)class0.getConstructor(ServiceLoader.class, Collection.class).newInstance(serviceLoader0, set0);
            }
            catch(NoSuchMethodException unused_ex) {
                TikaConfig.LOG.a(class0, "couldn\'t find constructor for service loader + collection for {}");
                encodingDetector0 = null;
            }
            if(encodingDetector0 == null) {
                try {
                    return (EncodingDetector)class0.getConstructor(List.class).newInstance(list0);
                }
                catch(NoSuchMethodException unused_ex) {
                    TikaConfig.LOG.a(class0, "couldn\'t find constructor for EncodingDetector(List) for {}");
                }
            }
            return encodingDetector0;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createDefault(mimeTypes0, serviceLoader0);
        }

        public EncodingDetector createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return TikaConfig.getDefaultEncodingDetector(serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object decorate(Object object0, Element element0) {
            return this.decorate(((EncodingDetector)object0), element0);
        }

        public EncodingDetector decorate(EncodingDetector encodingDetector0, Element element0) {
            return encodingDetector0;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Class getLoaderClass() {
            return EncodingDetector.class;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getLoaderTagName() {
            return "encodingDetector";
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getParentTagName() {
            return "encodingDetectors";
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Class class0) {
            return CompositeEncodingDetector.class.isAssignableFrom(class0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Object object0) {
            return this.isComposite(((EncodingDetector)object0));
        }

        public boolean isComposite(EncodingDetector encodingDetector0) {
            return encodingDetector0 instanceof CompositeEncodingDetector;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object preLoadOne(Class class0, String s, MimeTypes mimeTypes0) {
            return null;
        }

        public EncodingDetector preLoadOne(Class class0, String s, MimeTypes mimeTypes0) [...] // Inlined contents

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean supportsComposite() {
            return true;
        }
    }

    static class ExecutorServiceXmlLoader extends XmlLoader {
        private ExecutorServiceXmlLoader() {
            super(0);
        }

        public ExecutorServiceXmlLoader(int v) {
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(class0, list0, set0, map0, mimeTypes0, serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(list0, mimeTypes0, serviceLoader0);
        }

        public ConfigurableThreadPoolExecutor createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            throw new InstantiationException("Only one executor service supported");
        }

        public ConfigurableThreadPoolExecutor createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return (ConfigurableThreadPoolExecutor)list0.get(0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createDefault(mimeTypes0, serviceLoader0);
        }

        public ConfigurableThreadPoolExecutor createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return TikaConfig.getDefaultExecutorService();
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object decorate(Object object0, Element element0) {
            return this.decorate(((ConfigurableThreadPoolExecutor)object0), element0);
        }

        public ConfigurableThreadPoolExecutor decorate(ConfigurableThreadPoolExecutor configurableThreadPoolExecutor0, Element element0) {
            Element element1 = TikaConfig.getChild(element0, "max-threads");
            if(element1 != null) {
                configurableThreadPoolExecutor0.setMaximumPoolSize(Integer.parseInt(TikaConfig.getText(element1)));
            }
            Element element2 = TikaConfig.getChild(element0, "core-threads");
            if(element2 != null) {
                configurableThreadPoolExecutor0.setCorePoolSize(Integer.parseInt(TikaConfig.getText(element2)));
            }
            return configurableThreadPoolExecutor0;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Class getLoaderClass() {
            return ConfigurableThreadPoolExecutor.class;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getLoaderTagName() {
            return "executor-service";
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getParentTagName() {
            return null;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Class class0) {
            return false;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Object object0) {
            return this.isComposite(((ConfigurableThreadPoolExecutor)object0));
        }

        public boolean isComposite(ConfigurableThreadPoolExecutor configurableThreadPoolExecutor0) {
            return false;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object loadOne(Element element0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.loadOne(element0, mimeTypes0, serviceLoader0);
        }

        public ConfigurableThreadPoolExecutor loadOne(Element element0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return (ConfigurableThreadPoolExecutor)super.loadOne(element0, mimeTypes0, serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object preLoadOne(Class class0, String s, MimeTypes mimeTypes0) {
            return null;
        }

        public ConfigurableThreadPoolExecutor preLoadOne(Class class0, String s, MimeTypes mimeTypes0) [...] // Inlined contents

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean supportsComposite() {
            return false;
        }
    }

    static class ParserXmlLoader extends XmlLoader {
        private final EncodingDetector encodingDetector;
        private final Renderer renderer;

        private ParserXmlLoader(EncodingDetector encodingDetector0, Renderer renderer0) {
            super(0);
            this.encodingDetector = encodingDetector0;
            this.renderer = renderer0;
        }

        public ParserXmlLoader(EncodingDetector encodingDetector0, Renderer renderer0, int v) {
            this(encodingDetector0, renderer0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(class0, list0, set0, map0, mimeTypes0, serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(list0, mimeTypes0, serviceLoader0);
        }

        public CompositeParser createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return new CompositeParser(mimeTypes0.getMediaTypeRegistry(), list0);
        }

        public Parser createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            Parser parser0;
            Class class1 = EncodingDetector.class;
            Class class2 = ServiceLoader.class;
            Class class3 = Collection.class;
            Class class4 = MediaTypeRegistry.class;
            MediaTypeRegistry mediaTypeRegistry0 = mimeTypes0.getMediaTypeRegistry();
            try {
                parser0 = null;
                parser0 = (Parser)class0.getConstructor(class4, class2, class3, class1, Renderer.class).newInstance(mediaTypeRegistry0, serviceLoader0, set0, this.encodingDetector, this.renderer);
            }
            catch(NoSuchMethodException unused_ex) {
            }
            if(parser0 == null) {
                try {
                    parser0 = (Parser)class0.getConstructor(class4, class2, class3, class1).newInstance(mediaTypeRegistry0, serviceLoader0, set0, this.encodingDetector);
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            if(parser0 == null) {
                try {
                    parser0 = (Parser)class0.getConstructor(class4, class2, class3).newInstance(mediaTypeRegistry0, serviceLoader0, set0);
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            Class class5 = List.class;
            if(parser0 == null) {
                try {
                    parser0 = (Parser)class0.getConstructor(class4, class5, class3).newInstance(mediaTypeRegistry0, list0, set0);
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            if(parser0 == null) {
                try {
                    parser0 = (Parser)class0.getConstructor(class4, class3, Map.class).newInstance(mediaTypeRegistry0, list0, map0);
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            if(parser0 == null) {
                try {
                    parser0 = (Parser)class0.getConstructor(class4, class5).newInstance(mediaTypeRegistry0, list0);
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            if(parser0 == null && ParserDecorator.class.isAssignableFrom(class0)) {
                try {
                    CompositeParser compositeParser0 = list0.size() != 1 || !set0.isEmpty() || !(list0.get(0) instanceof CompositeParser) ? new CompositeParser(mediaTypeRegistry0, list0, set0) : ((CompositeParser)list0.get(0));
                    return (Parser)class0.getConstructor(Parser.class).newInstance(compositeParser0);
                }
                catch(NoSuchMethodException unused_ex) {
                }
            }
            return parser0;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createDefault(mimeTypes0, serviceLoader0);
        }

        public CompositeParser createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return TikaConfig.getDefaultParser(mimeTypes0, serviceLoader0, this.encodingDetector, this.renderer);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object decorate(Object object0, Element element0) {
            return this.decorate(((Parser)object0), element0);
        }

        public Parser decorate(Parser parser0, Element element0) {
            Set set0 = TikaConfig.mediaTypesListFromDomElement(element0, "mime");
            if(!set0.isEmpty()) {
                parser0 = ParserDecorator.withTypes(parser0, set0);
            }
            Set set1 = TikaConfig.mediaTypesListFromDomElement(element0, "mime-exclude");
            return set1.isEmpty() ? parser0 : ParserDecorator.withoutTypes(parser0, set1);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Class getLoaderClass() {
            return Parser.class;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getLoaderTagName() {
            return "parser";
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getParentTagName() {
            return "parsers";
        }

        // 去混淆评级： 低(30)
        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Class class0) {
            return CompositeParser.class.isAssignableFrom(class0) || AbstractMultipleParser.class.isAssignableFrom(class0) || ParserDecorator.class.isAssignableFrom(class0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Object object0) {
            return this.isComposite(((Parser)object0));
        }

        public boolean isComposite(Parser parser0) {
            return parser0 instanceof CompositeParser;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object newInstance(Class class0) {
            return this.newInstance(class0);
        }

        public Parser newInstance(Class class0) {
            Parser parser0 = AbstractEncodingDetectorParser.class.isAssignableFrom(class0) ? ((Parser)class0.getConstructor(EncodingDetector.class).newInstance(this.encodingDetector)) : ((Parser)class0.getDeclaredConstructor().newInstance());
            if(parser0 instanceof RenderingParser) {
                ((RenderingParser)parser0).setRenderer(this.renderer);
            }
            return parser0;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object preLoadOne(Class class0, String s, MimeTypes mimeTypes0) {
            return this.preLoadOne(class0, s, mimeTypes0);
        }

        public Parser preLoadOne(Class class0, String s, MimeTypes mimeTypes0) {
            if(AutoDetectParser.class.isAssignableFrom(class0)) {
                throw new TikaException("AutoDetectParser not supported in a <parser> configuration element: " + s);
            }
            return null;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean supportsComposite() {
            return true;
        }
    }

    static class RendererXmlLoader extends XmlLoader {
        private RendererXmlLoader() {
            super(0);
        }

        public RendererXmlLoader(int v) {
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(class0, list0, set0, map0, mimeTypes0, serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(list0, mimeTypes0, serviceLoader0);
        }

        public Renderer createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            Renderer renderer0;
            try {
                renderer0 = (Renderer)class0.getConstructor(ServiceLoader.class, Collection.class).newInstance(serviceLoader0, set0);
            }
            catch(NoSuchMethodException unused_ex) {
                TikaConfig.LOG.a(null, "couldn\'t find constructor for service loader + collection for {}");
                renderer0 = null;
            }
            if(renderer0 == null) {
                try {
                    return (Renderer)class0.getConstructor(List.class).newInstance(list0);
                }
                catch(NoSuchMethodException unused_ex) {
                    TikaConfig.LOG.a(class0, "couldn\'t find constructor for Renderer(List) for {}");
                }
            }
            return renderer0;
        }

        public Renderer createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return new CompositeRenderer(list0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createDefault(mimeTypes0, serviceLoader0);
        }

        public Renderer createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return TikaConfig.getDefaultRenderer(serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object decorate(Object object0, Element element0) {
            return this.decorate(((Renderer)object0), element0);
        }

        public Renderer decorate(Renderer renderer0, Element element0) {
            return renderer0;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Class getLoaderClass() {
            return Renderer.class;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getLoaderTagName() {
            return "renderer";
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getParentTagName() {
            return "renderers";
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Class class0) {
            return CompositeRenderer.class.isAssignableFrom(class0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Object object0) {
            return this.isComposite(((Renderer)object0));
        }

        public boolean isComposite(Renderer renderer0) {
            return renderer0 instanceof CompositeRenderer;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object preLoadOne(Class class0, String s, MimeTypes mimeTypes0) {
            return null;
        }

        public Renderer preLoadOne(Class class0, String s, MimeTypes mimeTypes0) [...] // Inlined contents

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean supportsComposite() {
            return true;
        }
    }

    static class TranslatorXmlLoader extends XmlLoader {
        private TranslatorXmlLoader() {
            super(0);
        }

        public TranslatorXmlLoader(int v) {
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(class0, list0, set0, map0, mimeTypes0, serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createComposite(list0, mimeTypes0, serviceLoader0);
        }

        public Translator createComposite(Class class0, List list0, Set set0, Map map0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            throw new InstantiationException("Only one translator supported");
        }

        public Translator createComposite(List list0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return (Translator)list0.get(0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return this.createDefault(mimeTypes0, serviceLoader0);
        }

        public Translator createDefault(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            return TikaConfig.getDefaultTranslator(serviceLoader0);
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object decorate(Object object0, Element element0) {
            return this.decorate(((Translator)object0), element0);
        }

        public Translator decorate(Translator translator0, Element element0) {
            return translator0;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Class getLoaderClass() {
            return Translator.class;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getLoaderTagName() {
            return "translator";
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public String getParentTagName() {
            return null;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Class class0) {
            return false;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean isComposite(Object object0) {
            return this.isComposite(((Translator)object0));
        }

        public boolean isComposite(Translator translator0) {
            return false;
        }

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public Object preLoadOne(Class class0, String s, MimeTypes mimeTypes0) {
            return null;
        }

        public Translator preLoadOne(Class class0, String s, MimeTypes mimeTypes0) [...] // Inlined contents

        @Override  // org.apache.tika.config.TikaConfig$XmlLoader
        public boolean supportsComposite() {
            return false;
        }
    }

    static abstract class XmlLoader {
        protected static final String PARAMS_TAG_NAME = "params";

        private XmlLoader() {
        }

        public XmlLoader(int v) {
        }

        public abstract Object createComposite(Class arg1, List arg2, Set arg3, Map arg4, MimeTypes arg5, ServiceLoader arg6);

        public abstract Object createComposite(List arg1, MimeTypes arg2, ServiceLoader arg3);

        public abstract Object createDefault(MimeTypes arg1, ServiceLoader arg2);

        public abstract Object decorate(Object arg1, Element arg2);

        public abstract Class getLoaderClass();

        public abstract String getLoaderTagName();

        public Map getParams(Element element0) {
            Map map0 = new HashMap();
            for(Node node0 = element0.getFirstChild(); node0 != null; node0 = node0.getNextSibling()) {
                if("params".equals(node0.getNodeName())) {
                    if(!node0.hasChildNodes()) {
                        break;
                    }
                    NodeList nodeList0 = node0.getChildNodes();
                    for(int v = 0; v < nodeList0.getLength(); ++v) {
                        Node node1 = nodeList0.item(v);
                        if(node1.getNodeType() == 1) {
                            Param param0 = Param.load(node1);
                            ((HashMap)map0).put(param0.getName(), param0);
                        }
                    }
                    return map0;
                }
            }
            return map0;
        }

        public abstract String getParentTagName();

        public abstract boolean isComposite(Class arg1);

        public abstract boolean isComposite(Object arg1);

        public Object loadOne(Element element0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            String s2;
            HashSet hashSet0;
            int v7;
            Object object1;
            Map map0;
            Object object0;
            Class class0;
            InitializableProblemHandler initializableProblemHandler0;
            String s = element0.getAttribute("class");
            int v = s.length();
            int v1 = 0;
            while(v1 < v) {
                int v2 = s.codePointAt(v1);
                if(!Character.isWhitespace(v2)) {
                    String s1 = element0.getAttribute("initializableProblemHandler");
                    int v3 = s1.length();
                    for(int v4 = 0; true; v4 += Character.charCount(v5)) {
                        if(v4 >= v3) {
                            initializableProblemHandler0 = serviceLoader0.getInitializableProblemHandler();
                            break;
                        }
                        int v5 = s1.codePointAt(v4);
                        if(!Character.isWhitespace(v5)) {
                            initializableProblemHandler0 = TikaConfig.getInitializableProblemHandler(s1);
                            break;
                        }
                    }
                    try {
                        class0 = serviceLoader0.getServiceClass(this.getLoaderClass(), s);
                        object0 = this.preLoadOne(class0, s, mimeTypes0);
                        if(object0 != null) {
                            return object0;
                        }
                        map0 = this.getParams(element0);
                        goto label_26;
                    }
                    catch(ClassNotFoundException classNotFoundException0) {
                        goto label_66;
                    }
                    catch(IllegalAccessException illegalAccessException0) {
                        throw new TikaException("Unable to access a " + this.getLoaderTagName() + " class: " + s, illegalAccessException0);
                    }
                    catch(InvocationTargetException invocationTargetException0) {
                        throw new TikaException("Unable to create a " + this.getLoaderTagName() + " class: " + s, invocationTargetException0);
                    }
                    catch(InstantiationException instantiationException0) {
                        throw new TikaException("Unable to instantiate a " + this.getLoaderTagName() + " class: " + s, instantiationException0);
                    }
                    catch(NoSuchMethodException noSuchMethodException0) {
                        throw new TikaException("Unable to find the right constructor for " + this.getLoaderTagName() + " class: " + s, noSuchMethodException0);
                    }
                    return object0;
                    try {
                        map0 = this.getParams(element0);
                        goto label_26;
                    }
                    catch(Exception exception0) {
                        try {
                            try {
                                throw new TikaConfigException(exception0.getMessage(), exception0);
                            label_26:
                                if(!this.isComposite(class0)) {
                                    object1 = this.newInstance(class0);
                                    goto label_47;
                                }
                                ArrayList arrayList0 = new ArrayList();
                                NodeList nodeList0 = element0.getElementsByTagName(this.getLoaderTagName());
                                if(nodeList0.getLength() > 0) {
                                    for(int v6 = 0; v6 < nodeList0.getLength(); ++v6) {
                                        Object object2 = this.loadOne(((Element)nodeList0.item(v6)), mimeTypes0, serviceLoader0);
                                        if(object2 != null) {
                                            arrayList0.add(object2);
                                        }
                                    }
                                }
                                v7 = 0;
                                hashSet0 = new HashSet();
                                NodeList nodeList1 = element0.getElementsByTagName(this.getLoaderTagName() + "-exclude");
                                if(nodeList1.getLength() <= 0) {
                                    goto label_44;
                                }
                                while(true) {
                                label_43:
                                    if(v7 >= nodeList1.getLength()) {
                                    label_44:
                                        object1 = this.createComposite(class0, arrayList0, hashSet0, map0, mimeTypes0, serviceLoader0);
                                        if(object1 == null) {
                                            object1 = this.newInstance(class0);
                                        }
                                    label_47:
                                        AnnotationUtils.assignFieldParams(object1, map0);
                                        if(object1 instanceof Initializable) {
                                            ((Initializable)object1).initialize(map0);
                                            ((Initializable)object1).checkInitialization(initializableProblemHandler0);
                                        }
                                        return this.decorate(object1, element0);
                                    }
                                    s2 = ((Element)nodeList1.item(v7)).getAttribute("class");
                                    break;
                                }
                            }
                            catch(ClassNotFoundException classNotFoundException0) {
                                goto label_66;
                            }
                            try {
                                hashSet0.add(serviceLoader0.getServiceClass(this.getLoaderClass(), s2));
                                ++v7;
                                goto label_43;
                            }
                            catch(ClassNotFoundException unused_ex) {
                                try {
                                    throw new TikaConfigException("Class not found in -exclude list: " + s2);
                                }
                                catch(ClassNotFoundException classNotFoundException0) {
                                }
                            }
                        }
                        catch(IllegalAccessException illegalAccessException0) {
                            throw new TikaException("Unable to access a " + this.getLoaderTagName() + " class: " + s, illegalAccessException0);
                        }
                        catch(InvocationTargetException invocationTargetException0) {
                            throw new TikaException("Unable to create a " + this.getLoaderTagName() + " class: " + s, invocationTargetException0);
                        }
                        catch(InstantiationException instantiationException0) {
                            throw new TikaException("Unable to instantiate a " + this.getLoaderTagName() + " class: " + s, instantiationException0);
                        }
                        catch(NoSuchMethodException noSuchMethodException0) {
                            throw new TikaException("Unable to find the right constructor for " + this.getLoaderTagName() + " class: " + s, noSuchMethodException0);
                        }
                    }
                label_66:
                    if(serviceLoader0.getLoadErrorHandler() == LoadErrorHandler.THROW) {
                        throw new TikaConfigException("Unable to find a " + this.getLoaderTagName() + " class: " + s, classNotFoundException0);
                    }
                    serviceLoader0.getLoadErrorHandler().handleLoadError(s, classNotFoundException0);
                    return null;
                }
                v1 += Character.charCount(v2);
            }
            throw new TikaConfigException("class attribute must not be empty: " + element0);
        }

        public Object loadOverall(Element element0, MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: TikaConfig.getTopLevelElementChildren(element0, this.getParentTagName(), this.getLoaderTagName())) {
                Object object1 = this.loadOne(((Element)object0), mimeTypes0, serviceLoader0);
                if(object1 != null) {
                    arrayList0.add(object1);
                }
            }
            if(arrayList0.isEmpty()) {
                return this.createDefault(mimeTypes0, serviceLoader0);
            }
            if(arrayList0.size() == 1) {
                Object object2 = arrayList0.get(0);
                return this.isComposite(object2) ? object2 : this.createComposite(arrayList0, mimeTypes0, serviceLoader0);
            }
            if(!this.supportsComposite()) {
                throw new TikaConfigException(b.e("Composite not supported for ", this.getParentTagName(), ". Must specify only one child!"));
            }
            return this.createComposite(arrayList0, mimeTypes0, serviceLoader0);
        }

        public Object newInstance(Class class0) {
            return class0.getDeclaredConstructor().newInstance();
        }

        public abstract Object preLoadOne(Class arg1, String arg2, MimeTypes arg3);

        public abstract boolean supportsComposite();
    }

    public static int DEFAULT_MAX_JSON_STRING_FIELD_LENGTH = 20000000;
    private static final q3.b LOG = null;
    private static int MAX_JSON_STRING_FIELD_LENGTH = 0;
    public static String MAX_JSON_STRING_FIELD_LENGTH_ELEMENT_NAME = "maxJsonStringFieldLength";
    protected static final AtomicInteger TIMES_INSTANTIATED;
    private final AutoDetectParserConfig autoDetectParserConfig;
    private final CompositeDetector detector;
    private final EncodingDetector encodingDetector;
    private final ExecutorService executorService;
    private final MetadataFilter metadataFilter;
    private final MetadataListFilter metadataListFilter;
    private final MimeTypes mimeTypes;
    private final CompositeParser parser;
    private final Renderer renderer;
    private final ServiceLoader serviceLoader;
    private static final Map strategyMap;
    private final Translator translator;

    static {
        TikaConfig.TIMES_INSTANTIATED = new AtomicInteger();
        TikaConfig.LOG = d.b(TikaConfig.class);
        HashMap hashMap0 = new HashMap();
        TikaConfig.strategyMap = hashMap0;
        hashMap0.put("", InitializableProblemHandler.DEFAULT);
        hashMap0.put("IGNORE", InitializableProblemHandler.IGNORE);
        hashMap0.put("INFO", InitializableProblemHandler.INFO);
        hashMap0.put("WARN", InitializableProblemHandler.WARN);
        hashMap0.put("THROW", InitializableProblemHandler.THROW);
        TikaConfig.MAX_JSON_STRING_FIELD_LENGTH = TikaConfig.DEFAULT_MAX_JSON_STRING_FIELD_LENGTH;
    }

    public TikaConfig() {
        String s = System.getProperty("tika.config");
        if(!StringUtils.isBlank(s)) {
            TikaConfig.LOG.j("loading tika config from system property \'tika.config\'");
        }
        if(StringUtils.isBlank(s)) {
            s = System.getenv("TIKA_CONFIG");
            if(!StringUtils.isBlank(s)) {
                TikaConfig.LOG.j("loading tika config from environment variable \'TIKA_CONFIG\'");
            }
        }
        if(StringUtils.isBlank(s)) {
            TikaConfig.LOG.j("loading tika config from defaults; no config file specified");
            ServiceLoader serviceLoader0 = new ServiceLoader();
            this.serviceLoader = serviceLoader0;
            MimeTypes mimeTypes0 = TikaConfig.getDefaultMimeTypes(ServiceLoader.getContextClassLoader());
            this.mimeTypes = mimeTypes0;
            CompositeEncodingDetector compositeEncodingDetector0 = TikaConfig.getDefaultEncodingDetector(serviceLoader0);
            this.encodingDetector = compositeEncodingDetector0;
            CompositeRenderer compositeRenderer0 = TikaConfig.getDefaultRenderer(serviceLoader0);
            this.renderer = compositeRenderer0;
            this.parser = TikaConfig.getDefaultParser(mimeTypes0, serviceLoader0, compositeEncodingDetector0, compositeRenderer0);
            this.detector = TikaConfig.getDefaultDetector(mimeTypes0, serviceLoader0);
            this.translator = TikaConfig.getDefaultTranslator(serviceLoader0);
            this.executorService = TikaConfig.getDefaultExecutorService();
            this.metadataFilter = new NoOpFilter();
            this.metadataListFilter = new NoOpListFilter();
            this.autoDetectParserConfig = AutoDetectParserConfig.DEFAULT;
        }
        else {
            ServiceLoader serviceLoader1 = new ServiceLoader();
            TikaConfig.LOG.j("loading tika config from: " + s);
            try(InputStream inputStream0 = TikaConfig.getConfigInputStream(s, serviceLoader1)) {
                Element element0 = XMLReaderUtils.buildDOM(inputStream0).getDocumentElement();
                this.updateXMLReaderUtils(element0);
                ServiceLoader serviceLoader2 = TikaConfig.serviceLoaderFromDomElement(element0, serviceLoader1.getLoader());
                this.serviceLoader = serviceLoader2;
                DetectorXmlLoader tikaConfig$DetectorXmlLoader0 = new DetectorXmlLoader(0);
                EncodingDetectorXmlLoader tikaConfig$EncodingDetectorXmlLoader0 = new EncodingDetectorXmlLoader(0);
                RendererXmlLoader tikaConfig$RendererXmlLoader0 = new RendererXmlLoader(0);
                TranslatorXmlLoader tikaConfig$TranslatorXmlLoader0 = new TranslatorXmlLoader(0);
                ExecutorServiceXmlLoader tikaConfig$ExecutorServiceXmlLoader0 = new ExecutorServiceXmlLoader(0);
                MimeTypes mimeTypes1 = TikaConfig.typesFromDomElement(element0);
                this.mimeTypes = mimeTypes1;
                EncodingDetector encodingDetector0 = (EncodingDetector)tikaConfig$EncodingDetectorXmlLoader0.loadOverall(element0, mimeTypes1, serviceLoader2);
                this.encodingDetector = encodingDetector0;
                Renderer renderer0 = (Renderer)tikaConfig$RendererXmlLoader0.loadOverall(element0, mimeTypes1, serviceLoader2);
                this.renderer = renderer0;
                this.parser = (CompositeParser)new ParserXmlLoader(encodingDetector0, renderer0, 0).loadOverall(element0, mimeTypes1, serviceLoader2);
                this.detector = (CompositeDetector)tikaConfig$DetectorXmlLoader0.loadOverall(element0, mimeTypes1, serviceLoader2);
                this.translator = (Translator)tikaConfig$TranslatorXmlLoader0.loadOverall(element0, mimeTypes1, serviceLoader2);
                this.executorService = (ExecutorService)tikaConfig$ExecutorServiceXmlLoader0.loadOverall(element0, mimeTypes1, serviceLoader2);
                this.metadataFilter = MetadataFilter.load(element0, true);
                this.metadataListFilter = MetadataListFilter.load(element0, true);
                this.autoDetectParserConfig = AutoDetectParserConfig.load(element0);
                this.setMaxJsonStringFieldLength(element0);
            }
            catch(SAXException sAXException0) {
                throw new TikaException("Specified Tika configuration has syntax errors: " + s, sAXException0);
            }
        }
        TikaConfig.TIMES_INSTANTIATED.incrementAndGet();
    }

    public TikaConfig(File file0) {
        this(XMLReaderUtils.buildDOM(file0.toPath()));
    }

    public TikaConfig(File file0, ServiceLoader serviceLoader0) {
        this(XMLReaderUtils.buildDOM(file0.toPath()), serviceLoader0);
    }

    public TikaConfig(InputStream inputStream0) {
        this(XMLReaderUtils.buildDOM(inputStream0));
    }

    public TikaConfig(ClassLoader classLoader0) {
        ServiceLoader serviceLoader0 = new ServiceLoader(classLoader0);
        this.serviceLoader = serviceLoader0;
        MimeTypes mimeTypes0 = TikaConfig.getDefaultMimeTypes(classLoader0);
        this.mimeTypes = mimeTypes0;
        this.detector = TikaConfig.getDefaultDetector(mimeTypes0, serviceLoader0);
        CompositeEncodingDetector compositeEncodingDetector0 = TikaConfig.getDefaultEncodingDetector(serviceLoader0);
        this.encodingDetector = compositeEncodingDetector0;
        CompositeRenderer compositeRenderer0 = TikaConfig.getDefaultRenderer(serviceLoader0);
        this.renderer = compositeRenderer0;
        this.parser = TikaConfig.getDefaultParser(mimeTypes0, serviceLoader0, compositeEncodingDetector0, compositeRenderer0);
        this.translator = TikaConfig.getDefaultTranslator(serviceLoader0);
        this.executorService = TikaConfig.getDefaultExecutorService();
        this.metadataFilter = new NoOpFilter();
        this.metadataListFilter = new NoOpListFilter();
        this.autoDetectParserConfig = AutoDetectParserConfig.DEFAULT;
        TikaConfig.TIMES_INSTANTIATED.incrementAndGet();
    }

    public TikaConfig(String s) {
        this(Paths.get(s, new String[0]));
    }

    public TikaConfig(URL uRL0) {
        this(uRL0, ServiceLoader.getContextClassLoader());
    }

    public TikaConfig(URL uRL0, ClassLoader classLoader0) {
        this(XMLReaderUtils.buildDOM(uRL0.toString()).getDocumentElement(), classLoader0);
    }

    public TikaConfig(URL uRL0, ServiceLoader serviceLoader0) {
        this(XMLReaderUtils.buildDOM(uRL0.toString()).getDocumentElement(), serviceLoader0);
    }

    public TikaConfig(Path path0) {
        this(XMLReaderUtils.buildDOM(path0));
    }

    public TikaConfig(Path path0, ServiceLoader serviceLoader0) {
        this(XMLReaderUtils.buildDOM(path0), serviceLoader0);
    }

    public TikaConfig(Document document0) {
        this(document0.getDocumentElement());
    }

    public TikaConfig(Document document0, ServiceLoader serviceLoader0) {
        this(document0.getDocumentElement(), serviceLoader0);
    }

    public TikaConfig(Element element0) {
        this(element0, TikaConfig.serviceLoaderFromDomElement(element0, null));
    }

    public TikaConfig(Element element0, ClassLoader classLoader0) {
        this(element0, TikaConfig.serviceLoaderFromDomElement(element0, classLoader0));
    }

    private TikaConfig(Element element0, ServiceLoader serviceLoader0) {
        DetectorXmlLoader tikaConfig$DetectorXmlLoader0 = new DetectorXmlLoader(0);
        TranslatorXmlLoader tikaConfig$TranslatorXmlLoader0 = new TranslatorXmlLoader(0);
        ExecutorServiceXmlLoader tikaConfig$ExecutorServiceXmlLoader0 = new ExecutorServiceXmlLoader(0);
        EncodingDetectorXmlLoader tikaConfig$EncodingDetectorXmlLoader0 = new EncodingDetectorXmlLoader(0);
        RendererXmlLoader tikaConfig$RendererXmlLoader0 = new RendererXmlLoader(0);
        this.updateXMLReaderUtils(element0);
        MimeTypes mimeTypes0 = TikaConfig.typesFromDomElement(element0);
        this.mimeTypes = mimeTypes0;
        this.detector = (CompositeDetector)tikaConfig$DetectorXmlLoader0.loadOverall(element0, mimeTypes0, serviceLoader0);
        EncodingDetector encodingDetector0 = (EncodingDetector)tikaConfig$EncodingDetectorXmlLoader0.loadOverall(element0, mimeTypes0, serviceLoader0);
        this.encodingDetector = encodingDetector0;
        Renderer renderer0 = (Renderer)tikaConfig$RendererXmlLoader0.loadOverall(element0, mimeTypes0, serviceLoader0);
        this.renderer = renderer0;
        this.parser = (CompositeParser)new ParserXmlLoader(encodingDetector0, renderer0, 0).loadOverall(element0, mimeTypes0, serviceLoader0);
        this.translator = (Translator)tikaConfig$TranslatorXmlLoader0.loadOverall(element0, mimeTypes0, serviceLoader0);
        this.executorService = (ExecutorService)tikaConfig$ExecutorServiceXmlLoader0.loadOverall(element0, mimeTypes0, serviceLoader0);
        this.metadataFilter = MetadataFilter.load(element0, true);
        this.metadataListFilter = MetadataListFilter.load(element0, true);
        this.autoDetectParserConfig = AutoDetectParserConfig.load(element0);
        this.serviceLoader = serviceLoader0;
        this.setMaxJsonStringFieldLength(element0);
        TikaConfig.TIMES_INSTANTIATED.incrementAndGet();
    }

    public AutoDetectParserConfig getAutoDetectParserConfig() {
        return this.autoDetectParserConfig;
    }

    private static Element getChild(Element element0, String s) {
        for(Node node0 = element0.getFirstChild(); node0 != null; node0 = node0.getNextSibling()) {
            if(node0.getNodeType() == 1 && s.equals(node0.getNodeName())) {
                return (Element)node0;
            }
        }
        return null;
    }

    private static InputStream getConfigInputStream(String s, ServiceLoader serviceLoader0) {
        InputStream inputStream0;
        try {
            inputStream0 = new URI(s).toURL().openStream();
        }
        catch(IOException | URISyntaxException unused_ex) {
            inputStream0 = null;
        }
        if(inputStream0 == null) {
            inputStream0 = serviceLoader0.getResourceAsStream(s);
        }
        if(inputStream0 == null) {
            Path path0 = Paths.get(s, new String[0]);
            if(Files.isRegularFile(path0, new LinkOption[0])) {
                inputStream0 = Files.newInputStream(path0, new OpenOption[0]);
            }
        }
        if(inputStream0 == null) {
            throw new TikaException("Specified Tika configuration not found: " + s);
        }
        return inputStream0;
    }

    public static TikaConfig getDefaultConfig() {
        try {
            return new TikaConfig();
        }
        catch(IOException iOException0) {
            throw new RuntimeException("Unable to read default configuration", iOException0);
        }
        catch(TikaException tikaException0) {
            throw new RuntimeException("Unable to access default configuration", tikaException0);
        }
    }

    public static CompositeDetector getDefaultDetector(MimeTypes mimeTypes0, ServiceLoader serviceLoader0) {
        return new DefaultDetector(mimeTypes0, serviceLoader0);
    }

    public static CompositeEncodingDetector getDefaultEncodingDetector(ServiceLoader serviceLoader0) {
        return new DefaultEncodingDetector(serviceLoader0);
    }

    private static ConfigurableThreadPoolExecutor getDefaultExecutorService() {
        return new SimpleThreadPoolExecutor();
    }

    private static MimeTypes getDefaultMimeTypes(ClassLoader classLoader0) {
        return MimeTypes.getDefaultMimeTypes(classLoader0);
    }

    private static CompositeParser getDefaultParser(MimeTypes mimeTypes0, ServiceLoader serviceLoader0, EncodingDetector encodingDetector0, Renderer renderer0) {
        return new DefaultParser(mimeTypes0.getMediaTypeRegistry(), serviceLoader0, encodingDetector0, renderer0);
    }

    public static CompositeRenderer getDefaultRenderer(ServiceLoader serviceLoader0) {
        return new CompositeRenderer(serviceLoader0);
    }

    private static Translator getDefaultTranslator(ServiceLoader serviceLoader0) {
        return new DefaultTranslator(serviceLoader0);
    }

    public Detector getDetector() {
        return this.detector;
    }

    public EncodingDetector getEncodingDetector() {
        return this.encodingDetector;
    }

    public ExecutorService getExecutorService() {
        return this.executorService;
    }

    private static InitializableProblemHandler getInitializableProblemHandler(String s) {
        InitializableProblemHandler initializableProblemHandler0 = (InitializableProblemHandler)TikaConfig.strategyMap.get(s.toUpperCase(Locale.US));
        if(initializableProblemHandler0 == null) {
            throw new TikaConfigException("Couldn\'t parse non-null \'" + s + "\'. Must be one of \'ignore\', \'info\', \'warn\' or \'throw\'");
        }
        return initializableProblemHandler0;
    }

    public static int getMaxJsonStringFieldLength() {
        return TikaConfig.MAX_JSON_STRING_FIELD_LENGTH;
    }

    public MediaTypeRegistry getMediaTypeRegistry() {
        return this.mimeTypes.getMediaTypeRegistry();
    }

    public MetadataFilter getMetadataFilter() {
        return this.metadataFilter;
    }

    public MetadataListFilter getMetadataListFilter() {
        return this.metadataListFilter;
    }

    public MimeTypes getMimeRepository() {
        return this.mimeTypes;
    }

    public Parser getParser() {
        return this.parser;
    }

    public ServiceLoader getServiceLoader() {
        return this.serviceLoader;
    }

    private static String getText(Node node0) {
        switch(node0.getNodeType()) {
            case 1: {
                StringBuilder stringBuilder0 = new StringBuilder();
                NodeList nodeList0 = node0.getChildNodes();
                for(int v = 0; v < nodeList0.getLength(); ++v) {
                    stringBuilder0.append(TikaConfig.getText(nodeList0.item(v)));
                }
                return stringBuilder0.toString();
            }
            case 3: {
                return node0.getNodeValue();
            }
            default: {
                return "";
            }
        }
    }

    private static List getTopLevelElementChildren(Element element0, String s, String s1) {
        if(s != null) {
            NodeList nodeList0 = element0.getElementsByTagName(s);
            if(nodeList0.getLength() > 1) {
                throw new TikaException("Properties may not contain multiple " + s + " entries");
            }
            element0 = nodeList0.getLength() == 1 ? nodeList0.item(0) : null;
        }
        if(element0 != null) {
            NodeList nodeList1 = element0.getChildNodes();
            List list0 = new ArrayList();
            for(int v = 0; v < nodeList1.getLength(); ++v) {
                Node node0 = nodeList1.item(v);
                if(node0 instanceof Element && s1.equals(((Element)node0).getTagName())) {
                    ((ArrayList)list0).add(((Element)node0));
                }
            }
            return list0;
        }
        return Collections.EMPTY_LIST;
    }

    public Translator getTranslator() {
        return this.translator;
    }

    private static Set mediaTypesListFromDomElement(Element element0, String s) {
        NodeList nodeList0 = element0.getChildNodes();
        Set set0 = null;
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(node0 instanceof Element && s.equals(((Element)node0).getTagName())) {
                String s1 = TikaConfig.getText(((Element)node0));
                MediaType mediaType0 = MediaType.parse(s1);
                if(mediaType0 == null) {
                    throw new TikaException("Invalid media type name: " + s1);
                }
                if(set0 == null) {
                    set0 = new HashSet();
                }
                set0.add(mediaType0);
                continue;
            }
        }
        return set0 == null ? Collections.EMPTY_SET : set0;
    }

    public static void mustNotBeEmpty(String s, String s1) {
        if(StringUtils.isBlank(s1)) {
            throw new IllegalArgumentException("parameter \'" + s + "\' must be set in the config file");
        }
    }

    public static void mustNotBeEmpty(String s, Path path0) {
        if(path0 == null) {
            throw new IllegalArgumentException("parameter \'" + s + "\' must be set in the config file");
        }
    }

    private static ServiceLoader serviceLoaderFromDomElement(Element element0, ClassLoader classLoader0) {
        Element element1 = TikaConfig.getChild(element0, "service-loader");
        if(element1 != null) {
            boolean z = Boolean.parseBoolean(element1.getAttribute("dynamic"));
            LoadErrorHandler loadErrorHandler0 = LoadErrorHandler.THROW;
            String s = element1.getAttribute("loadErrorHandler");
            LoadErrorHandler loadErrorHandler1 = LoadErrorHandler.WARN;
            if("WARN".equalsIgnoreCase(s)) {
                loadErrorHandler0 = loadErrorHandler1;
            }
            else if(!loadErrorHandler0.toString().equalsIgnoreCase(s)) {
                loadErrorHandler1 = LoadErrorHandler.IGNORE;
                if("IGNORE".equalsIgnoreCase(s)) {
                    loadErrorHandler0 = loadErrorHandler1;
                }
            }
            InitializableProblemHandler initializableProblemHandler0 = TikaConfig.getInitializableProblemHandler(element1.getAttribute("initializableProblemHandler"));
            if(classLoader0 == null) {
                classLoader0 = ServiceLoader.getContextClassLoader();
            }
            return new ServiceLoader(classLoader0, loadErrorHandler0, initializableProblemHandler0, z);
        }
        return classLoader0 == null ? new ServiceLoader() : new ServiceLoader(classLoader0);
    }

    private void setMaxJsonStringFieldLength(Element element0) {
        NodeList nodeList0 = element0.getChildNodes();
        for(int v = 0; v < nodeList0.getLength(); ++v) {
            Node node0 = nodeList0.item(v);
            if(node0.getNodeName().equals("maxJsonStringFieldLength")) {
                try {
                    TikaConfig.MAX_JSON_STRING_FIELD_LENGTH = Integer.parseInt(node0.getTextContent());
                    return;
                }
                catch(NumberFormatException numberFormatException0) {
                    throw new TikaConfigException("maxJsonStringFieldLength is not an integer", numberFormatException0);
                }
            }
        }
    }

    private static MimeTypes typesFromDomElement(Element element0) {
        Element element1 = TikaConfig.getChild(element0, "mimeTypeRepository");
        return element1 == null || !element1.hasAttribute("resource") ? TikaConfig.getDefaultMimeTypes(null) : MimeTypesFactory.create(element1.getAttribute("resource"));
    }

    private void updateXMLReaderUtils(Element element0) {
        Element element1 = TikaConfig.getChild(element0, "xml-reader-utils");
        if(element1 != null) {
            if(element1.hasAttribute("maxEntityExpansions")) {
                XMLReaderUtils.setMaxEntityExpansions(Integer.parseInt(element1.getAttribute("maxEntityExpansions")));
            }
            if(element1.hasAttribute("poolSize")) {
                XMLReaderUtils.setPoolSize(Integer.parseInt(element1.getAttribute("poolSize")));
            }
        }
    }
}

