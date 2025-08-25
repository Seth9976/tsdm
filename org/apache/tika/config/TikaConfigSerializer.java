package org.apache.tika.config;

import j..util.Objects;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.apache.tika.detect.CompositeDetector;
import org.apache.tika.detect.CompositeEncodingDetector;
import org.apache.tika.detect.DefaultDetector;
import org.apache.tika.detect.DefaultEncodingDetector;
import org.apache.tika.detect.Detector;
import org.apache.tika.detect.EncodingDetector;
import org.apache.tika.language.translate.DefaultTranslator;
import org.apache.tika.language.translate.Translator;
import org.apache.tika.mime.MediaType;
import org.apache.tika.parser.CompositeParser;
import org.apache.tika.parser.DefaultParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.parser.ParserDecorator;
import org.apache.tika.parser.multiple.AbstractMultipleParser;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import q3.b;
import q3.d;

public class TikaConfigSerializer {
    static class MethodTuple {
        Method method;
        String name;
        Class singleParam;

        public MethodTuple(String s, Method method0, Class class0) {
            this.name = s;
            this.method = method0;
            this.singleParam = class0;
        }

        // 去混淆评级： 低(40)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && this.name.equals(((MethodTuple)object0).name) && this.method.equals(((MethodTuple)object0).method) && this.singleParam.equals(((MethodTuple)object0).singleParam);
        }

        @Override
        public int hashCode() {
            return Objects.hash(new Object[]{this.name, this.method, this.singleParam});
        }
    }

    static class MethodTuples {
        Map tuples;

        private MethodTuples() {
            this.tuples = new TreeMap();
        }

        public MethodTuples(int v) {
        }

        public void add(MethodTuple tikaConfigSerializer$MethodTuple0) {
            Set set0 = (Set)this.tuples.get(tikaConfigSerializer$MethodTuple0.name);
            if(set0 == null) {
                set0 = new HashSet();
                this.tuples.put(tikaConfigSerializer$MethodTuple0.name, set0);
            }
            set0.add(tikaConfigSerializer$MethodTuple0);
        }

        public int getSize() {
            return this.tuples.size();
        }
    }

    public static enum Mode {
        MINIMAL,
        CURRENT,
        STATIC,
        STATIC_FULL;

    }

    private static final b LOG;
    private static Map PRIMITIVES;

    static {
        TikaConfigSerializer.LOG = d.b(TikaConfigSerializer.class);
        HashMap hashMap0 = new HashMap();
        TikaConfigSerializer.PRIMITIVES = hashMap0;
        hashMap0.put(Integer.class, "int");
        TikaConfigSerializer.PRIMITIVES.put(Integer.TYPE, "int");
        TikaConfigSerializer.PRIMITIVES.put(String.class, "string");
        TikaConfigSerializer.PRIMITIVES.put(Boolean.class, "bool");
        TikaConfigSerializer.PRIMITIVES.put(Boolean.TYPE, "bool");
        TikaConfigSerializer.PRIMITIVES.put(Float.class, "float");
        TikaConfigSerializer.PRIMITIVES.put(Float.TYPE, "float");
        TikaConfigSerializer.PRIMITIVES.put(Double.class, "double");
        TikaConfigSerializer.PRIMITIVES.put(Double.TYPE, "double");
        TikaConfigSerializer.PRIMITIVES.put(Long.class, "long");
        TikaConfigSerializer.PRIMITIVES.put(Long.TYPE, "long");
        TikaConfigSerializer.PRIMITIVES.put(Map.class, "map");
        TikaConfigSerializer.PRIMITIVES.put(List.class, "list");
    }

    private static void addDetectors(Mode tikaConfigSerializer$Mode0, Element element0, Document document0, TikaConfig tikaConfig0) {
        Detector detector0 = tikaConfig0.getDetector();
        if(tikaConfigSerializer$Mode0 == Mode.MINIMAL && detector0 instanceof DefaultDetector) {
            element0.appendChild(document0.createComment("for example: <detectors><detector class=\"org.apache.tika.detector.MimeTypes\"></detectors>"));
            return;
        }
        Element element1 = document0.createElement("detectors");
        if((tikaConfigSerializer$Mode0 != Mode.CURRENT || !(detector0 instanceof DefaultDetector)) && detector0 instanceof CompositeDetector) {
            for(Object object0: ((CompositeDetector)detector0).getDetectors()) {
                Element element3 = document0.createElement("detector");
                element3.setAttribute("class", ((Detector)object0).getClass().getCanonicalName());
                TikaConfigSerializer.serializeParams(document0, element3, ((Detector)object0));
                element1.appendChild(element3);
            }
        }
        else {
            Element element2 = document0.createElement("detector");
            element2.setAttribute("class", detector0.getClass().getCanonicalName());
            element1.appendChild(element2);
        }
        element0.appendChild(element1);
    }

    private static void addEncodingDetectors(Mode tikaConfigSerializer$Mode0, Element element0, Document document0, TikaConfig tikaConfig0) {
        EncodingDetector encodingDetector0 = tikaConfig0.getEncodingDetector();
        if(tikaConfigSerializer$Mode0 == Mode.MINIMAL && encodingDetector0 instanceof DefaultEncodingDetector) {
            element0.appendChild(document0.createComment("for example: <encodingDetectors><encodingDetector class=\"org.apache.tika.detect.DefaultEncodingDetector\"></encodingDetectors>"));
            return;
        }
        Element element1 = document0.createElement("encodingDetectors");
        if((tikaConfigSerializer$Mode0 != Mode.CURRENT || !(encodingDetector0 instanceof DefaultEncodingDetector)) && encodingDetector0 instanceof CompositeEncodingDetector) {
            for(Object object0: ((CompositeEncodingDetector)encodingDetector0).getDetectors()) {
                Element element3 = document0.createElement("encodingDetector");
                element3.setAttribute("class", ((EncodingDetector)object0).getClass().getCanonicalName());
                TikaConfigSerializer.serializeParams(document0, element3, ((EncodingDetector)object0));
                element1.appendChild(element3);
            }
        }
        else {
            Element element2 = document0.createElement("encodingDetector");
            element2.setAttribute("class", encodingDetector0.getClass().getCanonicalName());
            element1.appendChild(element2);
        }
        element0.appendChild(element1);
    }

    private static void addExecutorService(Mode tikaConfigSerializer$Mode0, Element element0, Document document0, TikaConfig tikaConfig0) {
    }

    private static void addList(Element element0, Document document0, MethodTuple tikaConfigSerializer$MethodTuple0, List list0) {
        for(Object object0: list0) {
            Element element1 = document0.createElement("string");
            element1.setTextContent(((String)object0));
            element0.appendChild(element1);
        }
    }

    private static void addMap(Element element0, Document document0, MethodTuple tikaConfigSerializer$MethodTuple0, Map map0) {
        for(Object object0: new TreeMap(map0).entrySet()) {
            Element element1 = document0.createElement("string");
            element1.setAttribute("key", ((String)((Map.Entry)object0).getKey()));
            element1.setAttribute("value", ((String)((Map.Entry)object0).getValue()));
            element0.appendChild(element1);
        }
    }

    private static void addMimeComment(Mode tikaConfigSerializer$Mode0, Element element0, Document document0) {
        element0.appendChild(document0.createComment("for example: <mimeTypeRepository resource=\"/org/apache/tika/mime/tika-mimetypes.xml\"/>"));
    }

    private static Element addParser(Mode tikaConfigSerializer$Mode0, Element element0, Document document0, Parser parser0, ParserDecorator parserDecorator0) {
        ParseContext parseContext0 = new ParseContext();
        TreeSet treeSet0 = new TreeSet();
        TreeSet treeSet1 = new TreeSet();
        if(parserDecorator0 != null) {
            TreeSet treeSet2 = new TreeSet(parserDecorator0.getSupportedTypes(parseContext0));
            treeSet0.addAll(treeSet2);
            for(Object object0: parser0.getSupportedTypes(parseContext0)) {
                MediaType mediaType0 = (MediaType)object0;
                if(!treeSet2.contains(mediaType0)) {
                    treeSet1.add(mediaType0);
                }
                treeSet0.remove(mediaType0);
            }
        }
        else if(tikaConfigSerializer$Mode0 == Mode.STATIC_FULL) {
            treeSet0.addAll(parser0.getSupportedTypes(parseContext0));
        }
        String s = parser0.getClass().getCanonicalName();
        Element element1 = document0.createElement("parser");
        element1.setAttribute("class", s);
        element0.appendChild(element1);
        TikaConfigSerializer.serializeParams(document0, element1, parser0);
        for(Object object1: treeSet0) {
            Element element2 = document0.createElement("mime");
            element2.appendChild(document0.createTextNode(((MediaType)object1).toString()));
            element1.appendChild(element2);
        }
        for(Object object2: treeSet1) {
            Element element3 = document0.createElement("mime-exclude");
            element3.appendChild(document0.createTextNode(((MediaType)object2).toString()));
            element1.appendChild(element3);
        }
        return element1;
    }

    private static void addParser(Mode tikaConfigSerializer$Mode0, Element element0, Document document0, Parser parser0) {
        ParserDecorator parserDecorator0;
        if(!(parser0 instanceof ParserDecorator) || !parser0.getClass().getName().startsWith("org.apache.tika.parser.ParserDecorator$")) {
            parserDecorator0 = null;
        }
        else {
            Parser parser1 = ((ParserDecorator)parser0).getWrappedParser();
            parserDecorator0 = (ParserDecorator)parser0;
            parser0 = parser1;
        }
        List list0 = Collections.EMPTY_LIST;
        int v = 1;
        if(tikaConfigSerializer$Mode0 != Mode.CURRENT || !(parser0 instanceof DefaultParser)) {
            if(parser0 instanceof CompositeParser) {
                list0 = ((CompositeParser)parser0).getAllComponentParsers();
                v = true ^ parser0.getClass().equals(CompositeParser.class);
                if(parser0 instanceof DefaultParser && (tikaConfigSerializer$Mode0 == Mode.STATIC || tikaConfigSerializer$Mode0 == Mode.STATIC_FULL)) {
                    v = 0;
                }
            }
            else if(parser0 instanceof AbstractMultipleParser) {
                list0 = ((AbstractMultipleParser)parser0).getAllParsers();
            }
        }
        if(v != 0) {
            element0 = TikaConfigSerializer.addParser(tikaConfigSerializer$Mode0, element0, document0, parser0, parserDecorator0);
        }
        for(Object object0: list0) {
            TikaConfigSerializer.addParser(tikaConfigSerializer$Mode0, element0, document0, ((Parser)object0));
        }
    }

    private static void addParsers(Mode tikaConfigSerializer$Mode0, Element element0, Document document0, TikaConfig tikaConfig0) {
        Parser parser0 = tikaConfig0.getParser();
        Mode tikaConfigSerializer$Mode1 = Mode.MINIMAL;
        if(tikaConfigSerializer$Mode0 == tikaConfigSerializer$Mode1 && parser0 instanceof DefaultParser) {
            return;
        }
        if(tikaConfigSerializer$Mode0 == tikaConfigSerializer$Mode1) {
            tikaConfigSerializer$Mode0 = Mode.CURRENT;
        }
        Element element1 = document0.createElement("parsers");
        element0.appendChild(element1);
        TikaConfigSerializer.addParser(tikaConfigSerializer$Mode0, element1, document0, parser0);
    }

    private static void addServiceLoader(Mode tikaConfigSerializer$Mode0, Element element0, Document document0, TikaConfig tikaConfig0) {
        ServiceLoader serviceLoader0 = tikaConfig0.getServiceLoader();
        if(tikaConfigSerializer$Mode0 == Mode.MINIMAL && serviceLoader0.isDynamic() && serviceLoader0.getLoadErrorHandler() == LoadErrorHandler.IGNORE) {
            return;
        }
        Element element1 = document0.createElement("service-loader");
        element1.setAttribute("dynamic", Boolean.toString(serviceLoader0.isDynamic()));
        element1.setAttribute("loadErrorHandler", serviceLoader0.getLoadErrorHandler().toString());
        element0.appendChild(element1);
    }

    private static void addTranslator(Mode tikaConfigSerializer$Mode0, Element element0, Document document0, TikaConfig tikaConfig0) {
        Translator translator0 = tikaConfig0.getTranslator();
        if(tikaConfigSerializer$Mode0 == Mode.MINIMAL && translator0 instanceof DefaultTranslator) {
            element0.appendChild(document0.createComment("for example: <translator class=\"org.apache.tika.language.translate.GoogleTranslator\"/>"));
            return;
        }
        if(translator0 instanceof DefaultTranslator && (tikaConfigSerializer$Mode0 == Mode.STATIC || tikaConfigSerializer$Mode0 == Mode.STATIC_FULL)) {
            translator0 = ((DefaultTranslator)translator0).getTranslator();
        }
        if(translator0 != null) {
            Element element1 = document0.createElement("translator");
            element1.setAttribute("class", translator0.getClass().getCanonicalName());
            element0.appendChild(element1);
            return;
        }
        element0.appendChild(document0.createComment("No translators available"));
    }

    private static Method findGetter(MethodTuple tikaConfigSerializer$MethodTuple0, Object object0) {
        Matcher matcher0 = Pattern.compile("\\A(?:get|is)([A-Z].+)\\Z").matcher("");
        Method[] arr_method = object0.getClass().getMethods();
        for(int v = 0; v < arr_method.length; ++v) {
            Method method0 = arr_method[v];
            if(object0.getClass().getName().contains("PDF")) {
                System.out.println(method0.getName());
            }
            if(matcher0.reset(method0.getName()).find()) {
                if(object0.getClass().getName().contains("PDF")) {
                    System.out.println("2: " + method0.getName());
                }
                String s = matcher0.group(1);
                if(tikaConfigSerializer$MethodTuple0.name.equals(s)) {
                    Class class0 = method0.getReturnType();
                    if(tikaConfigSerializer$MethodTuple0.singleParam.equals(class0)) {
                        return method0;
                    }
                }
            }
        }
        return null;
    }

    // 去混淆评级： 低(20)
    private static String methodToParamName(String s) {
        return StringUtils.isBlank(s) ? s : d2.b.d(s.substring(0, 1).toLowerCase(Locale.US), s.substring(1));
    }

    private static MethodTuple pickBestSetter(Set set0) {
        Iterator iterator0 = set0.iterator();
        return iterator0.hasNext() ? iterator0.next() : null;
    }

    private static void processNonPrimitive(String s, Set set0, Set set1, Document document0, Element element0, Object object0) {
        for(Object object1: set0) {
            MethodTuple tikaConfigSerializer$MethodTuple0 = (MethodTuple)object1;
            for(Object object2: set1) {
                MethodTuple tikaConfigSerializer$MethodTuple1 = (MethodTuple)object2;
                if(!tikaConfigSerializer$MethodTuple0.singleParam.equals(tikaConfigSerializer$MethodTuple1.singleParam)) {
                    continue;
                }
                TikaConfigSerializer.serializeObject(s, document0, element0, tikaConfigSerializer$MethodTuple0, tikaConfigSerializer$MethodTuple1, object0);
                return;
            }
            if(false) {
                break;
            }
        }
    }

    public static void serialize(TikaConfig tikaConfig0, Mode tikaConfigSerializer$Mode0, Writer writer0, Charset charset0) {
        Document document0 = XMLReaderUtils.getDocumentBuilder().newDocument();
        Element element0 = document0.createElement("properties");
        document0.appendChild(element0);
        TikaConfigSerializer.addMimeComment(tikaConfigSerializer$Mode0, element0, document0);
        TikaConfigSerializer.addServiceLoader(tikaConfigSerializer$Mode0, element0, document0, tikaConfig0);
        TikaConfigSerializer.addEncodingDetectors(tikaConfigSerializer$Mode0, element0, document0, tikaConfig0);
        TikaConfigSerializer.addTranslator(tikaConfigSerializer$Mode0, element0, document0, tikaConfig0);
        TikaConfigSerializer.addDetectors(tikaConfigSerializer$Mode0, element0, document0, tikaConfig0);
        TikaConfigSerializer.addParsers(tikaConfigSerializer$Mode0, element0, document0, tikaConfig0);
        Transformer transformer0 = XMLReaderUtils.getTransformer();
        transformer0.setOutputProperty("indent", "yes");
        transformer0.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        transformer0.setOutputProperty("encoding", charset0.name());
        transformer0.transform(new DOMSource(document0), new StreamResult(writer0));
    }

    private static void serializeNonPrimitives(Document document0, Element element0, Object object0, MethodTuples tikaConfigSerializer$MethodTuples0, MethodTuples tikaConfigSerializer$MethodTuples1) {
        for(Object object1: tikaConfigSerializer$MethodTuples0.tuples.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object1;
            Object object2 = tikaConfigSerializer$MethodTuples1.tuples.get(map$Entry0.getKey());
            TikaConfigSerializer.processNonPrimitive(((String)map$Entry0.getKey()), ((Set)map$Entry0.getValue()), ((Set)object2), document0, element0, object0);
            if(!tikaConfigSerializer$MethodTuples1.tuples.containsKey(map$Entry0.getKey())) {
                Object object3 = map$Entry0.getKey();
                Class class0 = object0.getClass();
                TikaConfigSerializer.LOG.z(object3, class0, "no getter for setter non-primitive: {} in {}");
            }
        }
    }

    private static void serializeObject(String s, Document document0, Element element0, MethodTuple tikaConfigSerializer$MethodTuple0, MethodTuple tikaConfigSerializer$MethodTuple1, Object object0) {
        Object object1;
        try {
            object1 = tikaConfigSerializer$MethodTuple1.method.invoke(object0);
        }
        catch(IllegalAccessException | InvocationTargetException illegalAccessException0) {
            Class class0 = object0.getClass();
            TikaConfigSerializer.LOG.i("couldn\'t get " + s + " on " + class0, illegalAccessException0);
            return;
        }
        if(object1 == null) {
            String s1 = tikaConfigSerializer$MethodTuple1.name;
            Class class1 = object0.getClass();
            TikaConfigSerializer.LOG.z(s1, class1, "Getter {} on {} returned null");
        }
        Element element1 = document0.createElement(s);
        element1.setAttribute("class", object1.getClass().getCanonicalName());
        element0.appendChild(element1);
        TikaConfigSerializer.serializeParams(document0, element0, object1);
    }

    public static void serializeParams(Document document0, Element element0, Object object0) {
        Matcher matcher0 = Pattern.compile("\\Aset([A-Z].*)").matcher("");
        Matcher matcher1 = Pattern.compile("\\A(?:get|is)([A-Z].+)\\Z").matcher("");
        MethodTuples tikaConfigSerializer$MethodTuples0 = new MethodTuples(0);
        MethodTuples tikaConfigSerializer$MethodTuples1 = new MethodTuples(0);
        MethodTuples tikaConfigSerializer$MethodTuples2 = new MethodTuples(0);
        MethodTuples tikaConfigSerializer$MethodTuples3 = new MethodTuples(0);
        Method[] arr_method = object0.getClass().getMethods();
        for(int v = 0; v < arr_method.length; ++v) {
            Method method0 = arr_method[v];
            Class[] arr_class = method0.getParameterTypes();
            if(!matcher0.reset(method0.getName()).find()) {
                if(matcher1.reset(method0.getName()).find() && arr_class.length == 0) {
                    String s3 = TikaConfigSerializer.methodToParamName(matcher1.group(1));
                    if(TikaConfigSerializer.PRIMITIVES.containsKey(method0.getReturnType())) {
                        tikaConfigSerializer$MethodTuples3.add(new MethodTuple(s3, method0, method0.getReturnType()));
                    }
                    else {
                        tikaConfigSerializer$MethodTuples2.add(new MethodTuple(s3, method0, method0.getReturnType()));
                    }
                }
            }
            else if(!Modifier.isPublic(method0.getModifiers())) {
                String s = method0.getName();
                Class class0 = object0.getClass();
                TikaConfigSerializer.LOG.o("inaccessible setter: {} in {}", s, class0);
            }
            else if(method0.getAnnotation(Field.class) != null) {
                if(arr_class.length == 1) {
                    String s2 = TikaConfigSerializer.methodToParamName(matcher0.group(1));
                    if(TikaConfigSerializer.PRIMITIVES.containsKey(arr_class[0])) {
                        tikaConfigSerializer$MethodTuples1.add(new MethodTuple(s2, method0, arr_class[0]));
                    }
                    else {
                        tikaConfigSerializer$MethodTuples0.add(new MethodTuple(s2, method0, arr_class[0]));
                    }
                }
                else {
                    String s1 = method0.getName();
                    TikaConfigSerializer.LOG.t("setter with wrong number of params " + s1 + " " + arr_class.length);
                }
            }
        }
        TikaConfigSerializer.serializePrimitives(document0, element0, object0, tikaConfigSerializer$MethodTuples1, tikaConfigSerializer$MethodTuples3);
        TikaConfigSerializer.serializeNonPrimitives(document0, element0, object0, tikaConfigSerializer$MethodTuples0, tikaConfigSerializer$MethodTuples2);
    }

    private static void serializePrimitives(Document document0, Element element0, Object object0, MethodTuples tikaConfigSerializer$MethodTuples0, MethodTuples tikaConfigSerializer$MethodTuples1) {
        Object object6;
        Map.Entry map$Entry1;
        Element element1;
        if(object0 instanceof AbstractMultipleParser) {
            element1 = document0.createElement("params");
            Element element2 = document0.createElement("param");
            element2.setAttribute("name", "metadataPolicy");
            element2.setAttribute("value", ((AbstractMultipleParser)object0).getMetadataPolicy().toString());
            element1.appendChild(element2);
            element0.appendChild(element1);
        }
        else {
            element1 = null;
        }
        Element element3 = element1;
        for(Object object1: tikaConfigSerializer$MethodTuples0.tuples.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object1;
            if(tikaConfigSerializer$MethodTuples1.tuples.containsKey(map$Entry0.getKey())) {
                Set set0 = (Set)tikaConfigSerializer$MethodTuples1.tuples.get(map$Entry0.getKey());
                Set set1 = (Set)map$Entry0.getValue();
                MethodTuple tikaConfigSerializer$MethodTuple0 = null;
                for(Object object3: set0) {
                    MethodTuple tikaConfigSerializer$MethodTuple1 = (MethodTuple)object3;
                    Iterator iterator2 = set1.iterator();
                    while(true) {
                        if(iterator2.hasNext()) {
                            Object object4 = iterator2.next();
                            map$Entry1 = map$Entry0;
                            if(tikaConfigSerializer$MethodTuple1.singleParam.equals(((MethodTuple)object4).singleParam)) {
                                tikaConfigSerializer$MethodTuple0 = tikaConfigSerializer$MethodTuple1;
                                break;
                            }
                            else {
                                map$Entry0 = map$Entry1;
                                continue;
                            }
                        }
                        map$Entry1 = map$Entry0;
                        break;
                    }
                    map$Entry0 = map$Entry1;
                }
                if(tikaConfigSerializer$MethodTuple0 == null) {
                    Object object5 = map$Entry0.getKey();
                    TikaConfigSerializer.LOG.a(object5, "Could not find getter to match setter for: {}");
                }
                else {
                    try {
                        object6 = tikaConfigSerializer$MethodTuple0.method.invoke(object0);
                    }
                    catch(IllegalAccessException illegalAccessException0) {
                        TikaConfigSerializer.LOG.p("couldn\'t invoke " + tikaConfigSerializer$MethodTuple0, illegalAccessException0);
                        continue;
                    }
                    catch(InvocationTargetException invocationTargetException0) {
                        TikaConfigSerializer.LOG.p("couldn\'t invoke " + tikaConfigSerializer$MethodTuple0, invocationTargetException0);
                        continue;
                    }
                    if(object6 == null) {
                        String s = tikaConfigSerializer$MethodTuple0.name;
                        Class class1 = object0.getClass();
                        TikaConfigSerializer.LOG.m("null value: {} in {}", s, class1);
                    }
                    String s1 = object6 == null ? "" : object6.toString();
                    Element element4 = document0.createElement("param");
                    element4.setAttribute("name", tikaConfigSerializer$MethodTuple0.name);
                    element4.setAttribute("type", ((String)TikaConfigSerializer.PRIMITIVES.get(tikaConfigSerializer$MethodTuple0.singleParam)));
                    if(List.class.isAssignableFrom(tikaConfigSerializer$MethodTuple0.singleParam)) {
                        TikaConfigSerializer.addList(element4, document0, tikaConfigSerializer$MethodTuple0, ((List)object6));
                    }
                    else if(Map.class.isAssignableFrom(tikaConfigSerializer$MethodTuple0.singleParam)) {
                        TikaConfigSerializer.addMap(element4, document0, tikaConfigSerializer$MethodTuple0, ((Map)object6));
                    }
                    else {
                        element4.setTextContent(s1);
                    }
                    if(element3 == null) {
                        Element element5 = document0.createElement("params");
                        element0.appendChild(element5);
                        element3 = element5;
                    }
                    element3.appendChild(element4);
                }
            }
            else {
                Object object2 = map$Entry0.getKey();
                Class class0 = object0.getClass();
                TikaConfigSerializer.LOG.u("no getter for setter: {} in {}", object2, class0);
            }
        }
    }
}

