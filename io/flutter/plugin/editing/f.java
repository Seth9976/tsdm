package io.flutter.plugin.editing;

import F0.l;
import android.view.textservice.SentenceSuggestionsInfo;
import android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.SuggestionsInfo;
import android.view.textservice.TextInfo;
import android.view.textservice.TextServicesManager;
import b1.e;
import d1.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public final class f implements SpellCheckerSession.SpellCheckerSessionListener {
    public final e a;
    public final TextServicesManager b;
    public SpellCheckerSession c;
    public l d;

    public f(TextServicesManager textServicesManager0, e e0) {
        this.b = textServicesManager0;
        this.a = e0;
        e0.j = this;
    }

    public final void a(String s, String s1, l l0) {
        if(this.d != null) {
            l0.a("error", "Previous spell check request still pending.", null);
            return;
        }
        this.d = l0;
        Locale locale0 = a.a(s);
        if(this.c == null) {
            this.c = this.b.newSpellCheckerSession(null, locale0, this, true);
        }
        TextInfo[] arr_textInfo = {new TextInfo(s1)};
        this.c.getSentenceSuggestions(arr_textInfo, 5);
    }

    @Override  // android.view.textservice.SpellCheckerSession$SpellCheckerSessionListener
    public final void onGetSentenceSuggestions(SentenceSuggestionsInfo[] arr_sentenceSuggestionsInfo) {
        if(arr_sentenceSuggestionsInfo.length == 0) {
            this.d.b(new ArrayList());
            this.d = null;
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        SentenceSuggestionsInfo sentenceSuggestionsInfo0 = arr_sentenceSuggestionsInfo[0];
        if(sentenceSuggestionsInfo0 == null) {
            this.d.b(new ArrayList());
            this.d = null;
            return;
        }
        for(int v = 0; v < sentenceSuggestionsInfo0.getSuggestionsCount(); ++v) {
            SuggestionsInfo suggestionsInfo0 = sentenceSuggestionsInfo0.getSuggestionsInfoAt(v);
            int v1 = suggestionsInfo0.getSuggestionsCount();
            if(v1 > 0) {
                HashMap hashMap0 = new HashMap();
                int v2 = sentenceSuggestionsInfo0.getOffsetAt(v);
                int v3 = sentenceSuggestionsInfo0.getLengthAt(v);
                hashMap0.put("startIndex", v2);
                hashMap0.put("endIndex", ((int)(v3 + v2)));
                ArrayList arrayList1 = new ArrayList();
                boolean z = false;
                for(int v4 = 0; v4 < v1; ++v4) {
                    String s = suggestionsInfo0.getSuggestionAt(v4);
                    if(!s.equals("")) {
                        arrayList1.add(s);
                        z = true;
                    }
                }
                if(z) {
                    hashMap0.put("suggestions", arrayList1);
                    arrayList0.add(hashMap0);
                }
            }
        }
        this.d.b(arrayList0);
        this.d = null;
    }

    @Override  // android.view.textservice.SpellCheckerSession$SpellCheckerSessionListener
    public final void onGetSuggestions(SuggestionsInfo[] arr_suggestionsInfo) {
    }
}

