package com.dexterous.flutterlocalnotifications.models.styles;

import g.a;
import java.util.ArrayList;

@a
public class InboxStyleInformation extends DefaultStyleInformation {
    public String contentTitle;
    public Boolean htmlFormatContentTitle;
    public Boolean htmlFormatLines;
    public Boolean htmlFormatSummaryText;
    public ArrayList lines;
    public String summaryText;

    public InboxStyleInformation(Boolean boolean0, Boolean boolean1, String s, Boolean boolean2, String s1, Boolean boolean3, ArrayList arrayList0, Boolean boolean4) {
        super(boolean0, boolean1);
        this.contentTitle = s;
        this.htmlFormatContentTitle = boolean2;
        this.summaryText = s1;
        this.htmlFormatSummaryText = boolean3;
        this.lines = arrayList0;
        this.htmlFormatLines = boolean4;
    }
}

