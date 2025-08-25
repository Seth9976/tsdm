package org.apache.tika.utils;

import j..util.DesugarArrays;
import j..util.Objects;
import j..util.stream.Stream;
import java.io.InputStream;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.parser.Parser;
import org.apache.tika.parser.ParserDecorator;

public class ParserUtils {
    public static final Property EMBEDDED_PARSER;

    static {
        ParserUtils.EMBEDDED_PARSER = Property.internalText("X-TIKA:EXCEPTION:embedded_parser");
    }

    public static Metadata cloneMetadata(Metadata metadata0) {
        Metadata metadata1 = new Metadata();
        String[] arr_s = metadata0.names();
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            if(metadata0.isMultiValued(s)) {
                String[] arr_s1 = metadata0.getValues(s);
                for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                    metadata1.add(s, arr_s1[v1]);
                }
            }
            else {
                metadata1.set(s, metadata0.get(s));
            }
        }
        return metadata1;
    }

    public static InputStream ensureStreamReReadable(InputStream inputStream0, TemporaryResources temporaryResources0, Metadata metadata0) {
        if(inputStream0 instanceof RereadableInputStream) {
            return inputStream0;
        }
        InputStream inputStream1 = TikaInputStream.cast(inputStream0);
        if(inputStream1 == null) {
            inputStream1 = TikaInputStream.get(inputStream0, temporaryResources0, metadata0);
        }
        if(((TikaInputStream)inputStream1).getInputStreamFactory() != null) {
            return inputStream1;
        }
        ((TikaInputStream)inputStream1).getFile();
        ((TikaInputStream)inputStream1).mark(-1);
        return inputStream1;
    }

    // 去混淆评级： 低(20)
    public static String getParserClassname(Parser parser0) {
        return parser0 instanceof ParserDecorator ? ((ParserDecorator)parser0).getWrappedParser().getClass().getName() : parser0.getClass().getName();
    }

    public static void recordParserDetails(String s, Metadata metadata0) {
        Property property0 = TikaCoreProperties.TIKA_PARSED_BY;
        String[] arr_s = metadata0.getValues(property0);
        if(arr_s != null && arr_s.length != 0) {
            Stream stream0 = DesugarArrays.stream(arr_s);
            Objects.requireNonNull(s);
            if(stream0.noneMatch(new a(s))) {
                metadata0.add(property0, s);
            }
            return;
        }
        metadata0.add(property0, s);
    }

    public static void recordParserDetails(Parser parser0, Metadata metadata0) {
        ParserUtils.recordParserDetails(ParserUtils.getParserClassname(parser0), metadata0);
    }

    public static void recordParserFailure(Parser parser0, Throwable throwable0, Metadata metadata0) {
        String s = ExceptionUtils.getStackTrace(throwable0);
        metadata0.add(TikaCoreProperties.EMBEDDED_EXCEPTION, s);
        String s1 = ParserUtils.getParserClassname(parser0);
        metadata0.add(ParserUtils.EMBEDDED_PARSER, s1);
    }

    public static InputStream streamResetForReRead(InputStream inputStream0, TemporaryResources temporaryResources0) {
        if(inputStream0 instanceof RereadableInputStream) {
            ((RereadableInputStream)inputStream0).rewind();
            return inputStream0;
        }
        if(((TikaInputStream)inputStream0).getInputStreamFactory() != null) {
            return TikaInputStream.get(((TikaInputStream)inputStream0).getInputStreamFactory(), temporaryResources0);
        }
        ((TikaInputStream)inputStream0).reset();
        ((TikaInputStream)inputStream0).mark(-1);
        return (TikaInputStream)inputStream0;
    }
}

