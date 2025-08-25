package com.dexterous.flutterlocalnotifications.models.styles;

import g.a;

@a
public class BigTextStyleInformation extends DefaultStyleInformation {
    public String bigText;
    public String contentTitle;
    public Boolean htmlFormatBigText;
    public Boolean htmlFormatContentTitle;
    public Boolean htmlFormatSummaryText;
    public String summaryText;

    public BigTextStyleInformation(Boolean boolean0, Boolean boolean1, String s, Boolean boolean2, String s1, Boolean boolean3, String s2, Boolean boolean4) {
        super(boolean0, boolean1);
        this.bigText = s;
        this.htmlFormatBigText = boolean2;
        this.contentTitle = s1;
        this.htmlFormatContentTitle = boolean3;
        this.summaryText = s2;
        this.htmlFormatSummaryText = boolean4;
    }
}

