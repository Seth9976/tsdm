package org.apache.tika.metadata.filter;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.utils.StringUtils;

public class CaptureGroupMetadataFilter extends MetadataFilter implements Initializable {
    private Pattern regex;
    private String regexString;
    private String sourceField;
    private String targetField;

    @Override  // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
        if(StringUtils.isBlank(this.sourceField)) {
            throw new TikaConfigException("Must specify a \'sourceField\'");
        }
        if(StringUtils.isBlank(this.targetField)) {
            throw new TikaConfigException("Must specify a \'targetField\'");
        }
    }

    @Override  // org.apache.tika.metadata.filter.MetadataFilter
    public void filter(Metadata metadata0) {
        String s = metadata0.get(this.sourceField);
        if(!StringUtils.isBlank(s)) {
            Matcher matcher0 = this.regex.matcher(s);
            if(matcher0.find()) {
                metadata0.set(this.targetField, matcher0.group(1));
            }
        }
    }

    public String getRegex() {
        return this.regexString;
    }

    public String getSourceField() {
        return this.sourceField;
    }

    public String getTargetField() {
        return this.targetField;
    }

    @Override  // org.apache.tika.config.Initializable
    public void initialize(Map map0) {
        try {
            this.regex = Pattern.compile(this.regexString);
        }
        catch(PatternSyntaxException patternSyntaxException0) {
            throw new TikaConfigException("Couldn\'t parse regex", patternSyntaxException0);
        }
    }

    @Field
    public void setRegex(String s) {
        this.regexString = s;
    }

    @Field
    public void setSourceField(String s) {
        this.sourceField = s;
    }

    @Field
    public void setTargetField(String s) {
        this.targetField = s;
    }
}

