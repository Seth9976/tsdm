package org.apache.tika.embedder;

import F0.j;
import d3.e;
import e3.c;
import j..util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.apache.tika.parser.ParseContext;

public class ExternalEmbedder implements Embedder {
    public static final String METADATA_COMMAND_ARGUMENTS_SERIALIZED_TOKEN = "${METADATA_SERIALIZED}";
    public static final String METADATA_COMMAND_ARGUMENTS_TOKEN = "${METADATA}";
    private String[] command;
    private String commandAppendOperator;
    private String commandAssignmentDelimeter;
    private String commandAssignmentOperator;
    private Map metadataCommandArguments;
    private boolean quoteAssignmentValues;
    private static final long serialVersionUID = 0xD8BDFAC2F71ACB4FL;
    private Set supportedEmbedTypes;
    private final TemporaryResources tmp;

    public ExternalEmbedder() {
        this.tmp = new TemporaryResources();
        this.supportedEmbedTypes = Collections.EMPTY_SET;
        this.metadataCommandArguments = null;
        this.command = new String[]{"sed", "-e", "$a\\\n${METADATA_SERIALIZED}", "${INPUT}"};
        this.commandAssignmentOperator = "=";
        this.commandAssignmentDelimeter = ", ";
        this.commandAppendOperator = "=";
        this.quoteAssignmentValues = false;
    }

    public static boolean check(String s, int[] arr_v) {
        return ExternalEmbedder.check(new String[]{s}, arr_v);
    }

    public static boolean check(String[] arr_s, int[] arr_v) {
        if(arr_v.length == 0) {
            arr_v = new int[]{0x7F};
        }
        try {
            int v = (arr_s.length == 1 ? Runtime.getRuntime().exec(arr_s[0]) : Runtime.getRuntime().exec(arr_s)).waitFor();
            for(int v1 = 0; true; ++v1) {
                if(v1 >= arr_v.length) {
                    return true;
                }
                if(v == arr_v[v1]) {
                    break;
                }
            }
        }
        catch(IOException | InterruptedException unused_ex) {
        }
        return false;
    }

    @Override  // org.apache.tika.embedder.Embedder
    public void embed(Metadata metadata0, InputStream inputStream0, OutputStream outputStream0, ParseContext parseContext0) {
        boolean z = this.metadataCommandArguments != null && !this.metadataCommandArguments.isEmpty();
        TikaInputStream tikaInputStream0 = TikaInputStream.get(inputStream0);
        File file0 = null;
        List list0 = z ? this.getCommandMetadataSegments(metadata0) : null;
        String[] arr_s = this.command;
        ArrayList arrayList0 = new ArrayList();
        boolean z1 = false;
        boolean z2 = false;
        boolean z3 = true;
        boolean z4 = true;
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            if(s.contains("${INPUT}")) {
                s = s.replace("${INPUT}", tikaInputStream0.getFile().toString());
                z3 = false;
            }
            if(s.contains("${OUTPUT}")) {
                File file1 = this.tmp.createTemporaryFile();
                s = s.replace("${OUTPUT}", file1.toString());
                file0 = file1;
                z4 = false;
            }
            if(s.contains("${METADATA_SERIALIZED}")) {
                z1 = true;
            }
            if(s.contains("${METADATA}")) {
                if(z) {
                    arrayList0.addAll(list0);
                }
                z2 = true;
            }
            else {
                arrayList0.add(s);
            }
        }
        if(z) {
            if(z1) {
                int v1 = 0;
                for(Object object0: arrayList0) {
                    String s1 = (String)object0;
                    if(s1.contains("${METADATA_SERIALIZED}")) {
                        arrayList0.set(v1, s1.replace("${METADATA_SERIALIZED}", ExternalEmbedder.serializeMetadata(list0)));
                    }
                    ++v1;
                }
            }
            else if(!z2) {
                arrayList0.addAll(list0);
            }
        }
        Process process0 = arrayList0.toArray().length == 1 ? Runtime.getRuntime().exec(((String[])arrayList0.toArray(new String[0]))[0]) : Runtime.getRuntime().exec(((String[])arrayList0.toArray(new String[0])));
        new e();  // 初始化器: La3/d;-><init>()V
        c c0 = new c();
        try {
            this.sendStdErrToOutputStream(process0, c0);
            if(z3) {
                this.sendInputStreamToStdIn(inputStream0, process0);
            }
            else {
                process0.getOutputStream().close();
            }
            if(z4) {
                this.sendStdOutToOutputStream(process0, outputStream0);
            }
            else {
                this.tmp.dispose();
                try {
                    process0.waitFor();
                }
                catch(InterruptedException unused_ex) {
                }
                Z2.c.b(TikaInputStream.get(file0), outputStream0);
                goto label_72;
            label_61:
                if(z4) {
                    goto label_62;
                }
                else {
                    goto label_64;
                }
                goto label_65;
            }
            goto label_72;
        }
        catch(Throwable throwable0) {
            goto label_61;
        }
        try {
        label_62:
            process0.waitFor();
        }
        catch(InterruptedException unused_ex) {
        }
        goto label_65;
        try {
        label_64:
            file0.delete();
        }
        catch(Exception unused_ex) {
        }
    label_65:
        if(!z3) {
            Z2.c.a(tikaInputStream0);
        }
        Z2.c.a(outputStream0);
        Z2.c.a(c0);
        if(process0.exitValue() != 0) {
            throw new TikaException("There was an error executing the command line\nExecutable Command:\n\n" + arrayList0 + "\nExecutable Error:\n\n" + new String(c0.b(), "UTF-8"));
        }
        throw throwable0;
    label_72:
        if(z4) {
            try {
                process0.waitFor();
            }
            catch(InterruptedException unused_ex) {
            }
        }
        else {
            try {
                file0.delete();
            }
            catch(Exception unused_ex) {
            }
        }
        if(!z3) {
            Z2.c.a(tikaInputStream0);
        }
        Z2.c.a(outputStream0);
        Z2.c.a(c0);
        if(process0.exitValue() != 0) {
            throw new TikaException("There was an error executing the command line\nExecutable Command:\n\n" + arrayList0 + "\nExecutable Error:\n\n" + new String(c0.b(), "UTF-8"));
        }
        return;
    }

    public String[] getCommand() {
        return this.command;
    }

    public String getCommandAppendOperator() {
        return this.commandAppendOperator;
    }

    public String getCommandAssignmentDelimeter() {
        return this.commandAssignmentDelimeter;
    }

    public String getCommandAssignmentOperator() {
        return this.commandAssignmentOperator;
    }

    public List getCommandMetadataSegments(Metadata metadata0) {
        int v5;
        String[] arr_s3;
        List list0 = new ArrayList();
        if(metadata0 != null && metadata0.names() != null) {
            String[] arr_s = metadata0.names();
            int v = arr_s.length;
            for(int v1 = 0; v1 < v; ++v1) {
                String s = arr_s[v1];
                for(Object object0: this.getMetadataCommandArguments().keySet()) {
                    Property property0 = (Property)object0;
                    if(s.equals(property0.getName())) {
                        String[] arr_s1 = (String[])this.getMetadataCommandArguments().get(property0);
                        if(arr_s1 != null) {
                            int v2 = arr_s1.length;
                            int v3 = 0;
                            while(v3 < v2) {
                                String s1 = arr_s1[v3];
                                if(metadata0.isMultiValued(s)) {
                                    String[] arr_s2 = metadata0.getValues(s);
                                    int v4 = 0;
                                    while(true) {
                                        arr_s3 = arr_s;
                                        if(v4 >= arr_s2.length) {
                                            break;
                                        }
                                        String s2 = arr_s2[v4];
                                        if(this.quoteAssignmentValues) {
                                            s2 = "\'" + s2 + "\'";
                                        }
                                        ((ArrayList)list0).add(s1 + this.commandAppendOperator + s2);
                                        ++v4;
                                        arr_s = arr_s3;
                                    }
                                    v5 = v;
                                }
                                else {
                                    arr_s3 = arr_s;
                                    v5 = v;
                                    String s3 = metadata0.get(s);
                                    if(this.quoteAssignmentValues) {
                                        s3 = "\'" + s3 + "\'";
                                    }
                                    ((ArrayList)list0).add(s1 + this.commandAssignmentOperator + s3);
                                }
                                ++v3;
                                arr_s = arr_s3;
                                v = v5;
                            }
                        }
                    }
                }
            }
        }
        return list0;
    }

    public Map getMetadataCommandArguments() {
        return this.metadataCommandArguments;
    }

    public Set getSupportedEmbedTypes() {
        return this.supportedEmbedTypes;
    }

    @Override  // org.apache.tika.embedder.Embedder
    public Set getSupportedEmbedTypes(ParseContext parseContext0) {
        return this.getSupportedEmbedTypes();
    }

    public boolean isQuoteAssignmentValues() {
        return this.quoteAssignmentValues;
    }

    private static void lambda$multiThreadedStreamCopy$0(InputStream inputStream0, OutputStream outputStream0) {
        try {
            Z2.c.b(inputStream0, outputStream0);
        }
        catch(IOException iOException0) {
            System.out.println("ERROR: " + iOException0.getMessage());
        }
    }

    private void multiThreadedStreamCopy(InputStream inputStream0, OutputStream outputStream0) {
        new Thread(new j(inputStream0, outputStream0, 4)).start();
    }

    private void sendInputStreamToStdIn(InputStream inputStream0, Process process0) {
        this.multiThreadedStreamCopy(inputStream0, process0.getOutputStream());
    }

    private void sendStdErrToOutputStream(Process process0, OutputStream outputStream0) {
        this.multiThreadedStreamCopy(process0.getErrorStream(), outputStream0);
    }

    private void sendStdOutToOutputStream(Process process0, OutputStream outputStream0) {
        try {
            Z2.c.b(process0.getInputStream(), outputStream0);
        }
        catch(IOException iOException0) {
            System.out.println("ERROR: " + iOException0.getMessage());
        }
    }

    public static String serializeMetadata(List list0) {
        return list0 == null ? "" : Arrays.toString(list0.toArray());
    }

    public void setCommand(String[] arr_s) {
        this.command = arr_s;
    }

    public void setCommandAppendOperator(String s) {
        this.commandAppendOperator = s;
    }

    public void setCommandAssignmentDelimeter(String s) {
        this.commandAssignmentDelimeter = s;
    }

    public void setCommandAssignmentOperator(String s) {
        this.commandAssignmentOperator = s;
    }

    public void setMetadataCommandArguments(Map map0) {
        this.metadataCommandArguments = map0;
    }

    public void setQuoteAssignmentValues(boolean z) {
        this.quoteAssignmentValues = z;
    }

    public void setSupportedEmbedTypes(Set set0) {
        this.supportedEmbedTypes = DesugarCollections.unmodifiableSet(new HashSet(set0));
    }
}

