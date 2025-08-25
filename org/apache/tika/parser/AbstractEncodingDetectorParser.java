package org.apache.tika.parser;

import org.apache.tika.detect.DefaultEncodingDetector;
import org.apache.tika.detect.EncodingDetector;

public abstract class AbstractEncodingDetectorParser implements Parser {
    private EncodingDetector encodingDetector;

    public AbstractEncodingDetectorParser() {
        this.encodingDetector = new DefaultEncodingDetector();
    }

    public AbstractEncodingDetectorParser(EncodingDetector encodingDetector0) {
        this.encodingDetector = encodingDetector0;
    }

    public EncodingDetector getEncodingDetector() {
        return this.encodingDetector;
    }

    public EncodingDetector getEncodingDetector(ParseContext parseContext0) {
        EncodingDetector encodingDetector0 = (EncodingDetector)parseContext0.get(EncodingDetector.class);
        return encodingDetector0 == null ? this.getEncodingDetector() : encodingDetector0;
    }

    public void setEncodingDetector(EncodingDetector encodingDetector0) {
        this.encodingDetector = encodingDetector0;
    }
}

