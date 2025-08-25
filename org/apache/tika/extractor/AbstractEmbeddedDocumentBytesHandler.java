package org.apache.tika.extractor;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.apache.tika.io.FilenameUtils;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.pipes.extractor.EmbeddedDocumentBytesConfig.SUFFIX_STRATEGY;
import org.apache.tika.pipes.extractor.EmbeddedDocumentBytesConfig;
import org.apache.tika.utils.StringUtils;

public abstract class AbstractEmbeddedDocumentBytesHandler implements EmbeddedDocumentBytesHandler {
    List ids;

    public AbstractEmbeddedDocumentBytesHandler() {
        this.ids = new ArrayList();
    }

    @Override  // org.apache.tika.extractor.EmbeddedDocumentBytesHandler
    public void add(int v, Metadata metadata0, InputStream inputStream0) {
        this.ids.add(v);
    }

    public String getEmitKey(String s, int v, EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig0, Metadata metadata0) {
        String s1 = embeddedDocumentBytesConfig0.getZeroPadName() <= 0 ? Integer.toString(v) : StringUtils.leftPad(Integer.toString(v), embeddedDocumentBytesConfig0.getZeroPadName(), "0");
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        stringBuilder0.append("/");
        stringBuilder0.append(FilenameUtils.getName(s));
        stringBuilder0.append("-");
        stringBuilder0.append(s1);
        if(embeddedDocumentBytesConfig0.getSuffixStrategy().equals(SUFFIX_STRATEGY.EXISTING)) {
            stringBuilder0.append(FilenameUtils.getSuffixFromPath(metadata0.get("resourceName")).toLowerCase(Locale.US));
        }
        return stringBuilder0.toString();
    }

    @Override  // org.apache.tika.extractor.EmbeddedDocumentBytesHandler
    public List getIds() {
        return this.ids;
    }
}

