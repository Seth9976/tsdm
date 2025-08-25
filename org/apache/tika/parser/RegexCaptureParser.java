package org.apache.tika.parser;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaType;
import org.xml.sax.ContentHandler;

public class RegexCaptureParser implements Initializable, Parser {
    private static final Set SUPPORTED_TYPES;
    private Map captureMap;
    private Map matchMap;
    private boolean writeContent;

    static {
        RegexCaptureParser.SUPPORTED_TYPES = Collections.singleton(MediaType.TEXT_PLAIN);
    }

    public RegexCaptureParser() {
        this.captureMap = new HashMap();
        this.matchMap = new HashMap();
        this.writeContent = false;
    }

    @Override  // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return RegexCaptureParser.SUPPORTED_TYPES;
    }

    @Override  // org.apache.tika.config.Initializable
    public void initialize(Map map0) {
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        try(BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, StandardCharsets.UTF_8))) {
            String s = bufferedReader0.readLine();
            HashMap hashMap0 = new HashMap();
            Iterator iterator0 = this.captureMap.entrySet().iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object0 = iterator0.next();
                hashMap0.put(((String)((Map.Entry)object0).getKey()), ((Pattern)((Map.Entry)object0).getValue()).matcher(""));
            }
            HashMap hashMap1 = new HashMap();
            Iterator iterator1 = this.matchMap.entrySet().iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    break;
                }
                Object object1 = iterator1.next();
                hashMap1.put(((String)((Map.Entry)object1).getKey()), ((Pattern)((Map.Entry)object1).getValue()).matcher(""));
            }
            HashMap hashMap2 = new HashMap();
            while(true) {
                if(s == null) {
                    break;
                }
                Iterator iterator2 = hashMap0.entrySet().iterator();
                while(true) {
                    if(!iterator2.hasNext()) {
                        break;
                    }
                    Object object2 = iterator2.next();
                    Map.Entry map$Entry0 = (Map.Entry)object2;
                    Matcher matcher0 = (Matcher)map$Entry0.getValue();
                    if(matcher0.reset(s).find()) {
                        String s1 = matcher0.group(1);
                        Set set0 = (Set)hashMap2.get(map$Entry0.getKey());
                        if(set0 == null) {
                            set0 = new LinkedHashSet();
                            hashMap2.put(((String)map$Entry0.getKey()), set0);
                        }
                        set0.add(s1);
                    }
                }
                Iterator iterator3 = hashMap1.entrySet().iterator();
                while(true) {
                    if(!iterator3.hasNext()) {
                        break;
                    }
                    Object object3 = iterator3.next();
                    Map.Entry map$Entry1 = (Map.Entry)object3;
                    if(((Matcher)map$Entry1.getValue()).reset(s).find()) {
                        metadata0.set(((String)map$Entry1.getKey()), "true");
                    }
                }
                if(this.writeContent) {
                    char[] arr_c = s.toCharArray();
                    contentHandler0.characters(arr_c, 0, arr_c.length);
                }
                s = bufferedReader0.readLine();
            }
            Iterator iterator4 = hashMap2.entrySet().iterator();
            while(true) {
                if(!iterator4.hasNext()) {
                    break;
                }
                Object object4 = iterator4.next();
                Map.Entry map$Entry2 = (Map.Entry)object4;
                Iterator iterator5 = ((Set)map$Entry2.getValue()).iterator();
                while(true) {
                    if(!iterator5.hasNext()) {
                        break;
                    }
                    Object object5 = iterator5.next();
                    metadata0.add(((String)map$Entry2.getKey()), ((String)object5));
                }
            }
        }
    }

    @Field
    public void setCaptureMap(Map map0) {
        for(Object object0: map0.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            Pattern pattern0 = Pattern.compile(((String)((Map.Entry)object0).getValue()));
            this.captureMap.put(s, pattern0);
        }
    }

    @Field
    public void setMatchMap(Map map0) {
        for(Object object0: map0.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            Pattern pattern0 = Pattern.compile(((String)((Map.Entry)object0).getValue()));
            this.matchMap.put(s, pattern0);
        }
    }

    @Field
    public void setWriteContent(boolean z) {
        this.writeContent = z;
    }
}

