package io.flutter.plugin.editing;

import I1.u;
import L0.a;
import S0.p;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.DynamicLayout;
import android.text.Editable;
import android.text.Layout.Alignment;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo.Builder;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public final class b extends BaseInputConnection implements d {
    public final p a;
    public final int b;
    public final a c;
    public final e d;
    public final EditorInfo e;
    public ExtractedTextRequest f;
    public boolean g;
    public CursorAnchorInfo.Builder h;
    public final ExtractedText i;
    public final InputMethodManager j;
    public final DynamicLayout k;
    public final b1.e l;
    public final u m;
    public int n;

    public b(p p0, int v, a a0, u u0, e e0, EditorInfo editorInfo0) {
        FlutterJNI flutterJNI0 = new FlutterJNI();
        super(p0, true);
        this.g = false;
        this.i = new ExtractedText();
        this.n = 0;
        this.a = p0;
        this.b = v;
        this.c = a0;
        this.d = e0;
        e0.a(this);
        this.e = editorInfo0;
        this.m = u0;
        this.l = new b1.e(flutterJNI0, 19);
        this.k = new DynamicLayout(e0, new TextPaint(), 0x7FFFFFFF, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.j = (InputMethodManager)p0.getContext().getSystemService("input_method");
    }

    @Override  // io.flutter.plugin.editing.d
    public final void a(boolean z) {
        this.d.getClass();
        int v = Selection.getSelectionStart(this.d);
        int v1 = Selection.getSelectionEnd(this.d);
        int v2 = BaseInputConnection.getComposingSpanStart(this.d);
        int v3 = BaseInputConnection.getComposingSpanEnd(this.d);
        this.j.updateSelection(this.a, v, v1, v2, v3);
        ExtractedTextRequest extractedTextRequest0 = this.f;
        InputMethodManager inputMethodManager0 = this.j;
        p p0 = this.a;
        if(extractedTextRequest0 != null) {
            inputMethodManager0.updateExtractedText(p0, extractedTextRequest0.token, this.c(extractedTextRequest0));
        }
        if(this.g) {
            inputMethodManager0.updateCursorAnchorInfo(p0, this.b());
        }
    }

    public final CursorAnchorInfo b() {
        CursorAnchorInfo.Builder cursorAnchorInfo$Builder0 = this.h;
        if(cursorAnchorInfo$Builder0 == null) {
            this.h = new CursorAnchorInfo.Builder();
        }
        else {
            cursorAnchorInfo$Builder0.reset();
        }
        CursorAnchorInfo.Builder cursorAnchorInfo$Builder1 = this.h;
        e e0 = this.d;
        e0.getClass();
        int v = Selection.getSelectionStart(e0);
        e0.getClass();
        cursorAnchorInfo$Builder1.setSelectionRange(v, Selection.getSelectionEnd(e0));
        e0.getClass();
        int v1 = BaseInputConnection.getComposingSpanStart(e0);
        e0.getClass();
        int v2 = BaseInputConnection.getComposingSpanEnd(e0);
        if(v1 >= 0 && v2 > v1) {
            this.h.setComposingText(v1, e0.toString().subSequence(v1, v2));
            return this.h.build();
        }
        this.h.setComposingText(-1, "");
        return this.h.build();
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean beginBatchEdit() {
        this.d.b();
        ++this.n;
        return super.beginBatchEdit();
    }

    public final ExtractedText c(ExtractedTextRequest extractedTextRequest0) {
        ExtractedText extractedText0 = this.i;
        extractedText0.startOffset = 0;
        extractedText0.partialStartOffset = -1;
        extractedText0.partialEndOffset = -1;
        e e0 = this.d;
        e0.getClass();
        extractedText0.selectionStart = Selection.getSelectionStart(e0);
        e0.getClass();
        extractedText0.selectionEnd = Selection.getSelectionEnd(e0);
        if(extractedTextRequest0 == null || (extractedTextRequest0.flags & 1) == 0) {
            e0 = e0.toString();
        }
        extractedText0.text = e0;
        return extractedText0;
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final void closeConnection() {
        super.closeConnection();
        this.d.e(this);
        while(this.n > 0) {
            this.endBatchEdit();
            --this.n;
        }
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo0, int v, Bundle bundle0) {
        int v1;
        InputStream inputStream0;
        if(Build.VERSION.SDK_INT >= 25 && (v & 1) != 0) {
            try {
                inputContentInfo0.requestPermission();
            }
            catch(Exception unused_ex) {
                return false;
            }
            if(inputContentInfo0.getDescription().getMimeTypeCount() > 0) {
                inputContentInfo0.requestPermission();
                Uri uri0 = inputContentInfo0.getContentUri();
                String s = inputContentInfo0.getDescription().getMimeType(0);
                Context context0 = this.a.getContext();
                if(uri0 != null) {
                    try {
                        inputStream0 = context0.getContentResolver().openInputStream(uri0);
                    }
                    catch(FileNotFoundException unused_ex) {
                        inputContentInfo0.releasePermission();
                        return false;
                    }
                    if(inputStream0 != null) {
                        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
                        byte[] arr_b = new byte[0x10000];
                        while(true) {
                            try {
                                v1 = -1;
                                v1 = inputStream0.read(arr_b);
                            }
                            catch(IOException unused_ex) {
                            }
                            if(v1 == -1) {
                                break;
                            }
                            byteArrayOutputStream0.write(arr_b, 0, v1);
                        }
                        byte[] arr_b1 = byteArrayOutputStream0.toByteArray();
                        HashMap hashMap0 = new HashMap();
                        hashMap0.put("mimeType", s);
                        hashMap0.put("data", arr_b1);
                        hashMap0.put("uri", uri0.toString());
                        this.c.getClass();
                        List list0 = Arrays.asList(new Object[]{this.b, "TextInputAction.commitContent", hashMap0});
                        ((c1.p)this.c.j).a("TextInputClient.performAction", list0, null);
                        inputContentInfo0.releasePermission();
                        return true;
                    }
                }
                inputContentInfo0.releasePermission();
            }
        }
        return false;
    }

    public final boolean d(boolean z, boolean z1) {
        int v36;
        int v21;
        int v17;
        int v13;
        e e0 = this.d;
        int v = Selection.getSelectionStart(e0);
        int v1 = Selection.getSelectionEnd(e0);
        int v2 = 0;
        if(v >= 0 && v1 >= 0) {
            b1.e e1 = this.l;
            if(z) {
                e1.getClass();
                if(v1 > 1) {
                    int v3 = Character.codePointBefore(e0, v1);
                    int v4 = Character.charCount(v3);
                    int v5 = v1 - v4;
                    if(v5 == 0) {
                        goto label_98;
                    }
                    else if(v3 != 10) {
                        FlutterJNI flutterJNI0 = (FlutterJNI)e1.j;
                        if(flutterJNI0.isCodePointRegionalIndicator(v3)) {
                            int v6 = Character.codePointBefore(e0, v5);
                            int v7 = v5 - Character.charCount(v6);
                            int v8;
                            for(v8 = 1; v7 > 0 && flutterJNI0.isCodePointRegionalIndicator(v6); ++v8) {
                                v6 = Character.codePointBefore(e0, v7);
                                v7 -= Character.charCount(v6);
                            }
                            if(v8 % 2 == 0) {
                                v4 += 2;
                            }
                            goto label_96;
                        }
                        else if(v3 == 0x20E3) {
                            int v9 = Character.codePointBefore(e0, v5);
                            int v10 = v5 - Character.charCount(v9);
                            if(v10 > 0 && flutterJNI0.isCodePointVariantSelector(v9)) {
                                int v11 = Character.codePointBefore(e0, v10);
                                if(b1.e.r(v11)) {
                                    v4 += Character.charCount(v11) + Character.charCount(v9);
                                }
                            }
                            else if(b1.e.r(v9)) {
                                v4 += Character.charCount(v9);
                            }
                            goto label_96;
                        }
                        else if(v3 == 0xE007F) {
                            int v12 = Character.codePointBefore(e0, v5);
                            v5 -= Character.charCount(v12);
                            v3 = v12;
                            while(v5 > 0 && 0xE0020 <= v3 && v3 <= 0xE007E) {
                                v4 += Character.charCount(v3);
                                v3 = Character.codePointBefore(e0, v5);
                                v5 -= Character.charCount(v3);
                            }
                            if(flutterJNI0.isCodePointEmoji(v3)) {
                                v4 += Character.charCount(v3);
                                goto label_54;
                            }
                            else {
                                v13 = v1 - 2;
                            }
                        }
                        else {
                        label_54:
                            if(flutterJNI0.isCodePointVariantSelector(v3)) {
                                v3 = Character.codePointBefore(e0, v5);
                                if(flutterJNI0.isCodePointEmoji(v3)) {
                                    v4 += Character.charCount(v3);
                                    v5 -= v4;
                                    goto label_59;
                                }
                            }
                            else {
                            label_59:
                                if(flutterJNI0.isCodePointEmoji(v3)) {
                                    int v14 = 0;
                                    boolean z2 = false;
                                    while(true) {
                                        if(z2) {
                                            v4 = Character.charCount(v3) + v14 + 1 + v4;
                                            z2 = false;
                                        }
                                        if(flutterJNI0.isCodePointEmojiModifier(v3)) {
                                            int v15 = Character.codePointBefore(e0, v5);
                                            int v16 = v5 - Character.charCount(v15);
                                            if(v16 <= 0 || !flutterJNI0.isCodePointVariantSelector(v15)) {
                                                v17 = 0;
                                            }
                                            else {
                                                v15 = Character.codePointBefore(e0, v16);
                                                if(!flutterJNI0.isCodePointEmoji(v15)) {
                                                    break;
                                                }
                                                v17 = Character.charCount(v15);
                                            }
                                            if(!flutterJNI0.isCodePointEmojiModifierBase(v15)) {
                                                break;
                                            }
                                            v4 += Character.charCount(v15) + v17;
                                            break;
                                        }
                                        if(v5 > 0) {
                                            int v18 = Character.codePointBefore(e0, v5);
                                            v5 -= Character.charCount(v18);
                                            if(v18 == 0x200D) {
                                                int v19 = Character.codePointBefore(e0, v5);
                                                v5 -= Character.charCount(v19);
                                                if(v5 <= 0 || !flutterJNI0.isCodePointVariantSelector(v19)) {
                                                    v3 = v19;
                                                    z2 = true;
                                                    goto label_94;
                                                }
                                                else {
                                                    int v20 = Character.codePointBefore(e0, v5);
                                                    v14 = Character.charCount(v20);
                                                    v5 -= Character.charCount(v20);
                                                    v3 = v20;
                                                    z2 = true;
                                                    goto label_95;
                                                }
                                                goto label_93;
                                            }
                                            else {
                                            label_93:
                                                v3 = v18;
                                            }
                                        }
                                    label_94:
                                        v14 = 0;
                                    label_95:
                                        if(v5 == 0 || !z2 || !flutterJNI0.isCodePointEmoji(v3)) {
                                            break;
                                        }
                                    }
                                }
                            }
                        label_96:
                            v13 = v1 - v4;
                        }
                    }
                    else if(Character.codePointBefore(e0, v5) == 13) {
                        ++v4;
                        goto label_96;
                    }
                    else {
                        goto label_96;
                    }
                }
                else {
                label_98:
                    v13 = 0;
                }
                v21 = Math.max(v13, 0);
            }
            else {
                e1.getClass();
                int v22 = e0.length();
                if(v1 >= v22 - 1) {
                    v2 = v22;
                }
                else {
                    int v23 = Character.codePointAt(e0, v1);
                    int v24 = Character.charCount(v23);
                    int v25 = v1 + v24;
                    if(v25 != 0) {
                        if(v23 != 10) {
                            FlutterJNI flutterJNI1 = (FlutterJNI)e1.j;
                            if(!flutterJNI1.isCodePointRegionalIndicator(v23)) {
                                if(b1.e.r(v23)) {
                                    v24 += Character.charCount(v23);
                                }
                                if(v23 == 0x20E3) {
                                    int v27 = Character.codePointBefore(e0, v25);
                                    int v28 = Character.charCount(v27) + v25;
                                    if(v28 < v22 && flutterJNI1.isCodePointVariantSelector(v27)) {
                                        int v29 = Character.codePointAt(e0, v28);
                                        if(b1.e.r(v29)) {
                                            v24 += Character.charCount(v29) + Character.charCount(v27);
                                        }
                                    }
                                    else if(b1.e.r(v27)) {
                                        v24 += Character.charCount(v27);
                                    }
                                }
                                else if(flutterJNI1.isCodePointEmoji(v23)) {
                                    int v30 = 0;
                                    boolean z3 = false;
                                    while(true) {
                                        if(z3) {
                                            v24 = Character.charCount(v23) + v30 + 1 + v24;
                                            z3 = false;
                                        }
                                        if(flutterJNI1.isCodePointEmojiModifier(v23)) {
                                            break;
                                        }
                                        if(v25 < v22) {
                                            int v31 = Character.codePointAt(e0, v25);
                                            int v32 = Character.charCount(v31) + v25;
                                            if(v31 == 0x20E3) {
                                                int v33 = Character.codePointBefore(e0, v32);
                                                int v34 = Character.charCount(v33) + v32;
                                                if(v34 < v22 && flutterJNI1.isCodePointVariantSelector(v33)) {
                                                    int v35 = Character.codePointAt(e0, v34);
                                                    if(!b1.e.r(v35)) {
                                                        break;
                                                    }
                                                    v24 += Character.charCount(v35) + Character.charCount(v33);
                                                    break;
                                                }
                                                if(!b1.e.r(v33)) {
                                                    break;
                                                }
                                                v24 += Character.charCount(v33);
                                                break;
                                            }
                                            if(flutterJNI1.isCodePointEmojiModifier(v31)) {
                                                v36 = Character.charCount(v31);
                                            }
                                            else if(flutterJNI1.isCodePointVariantSelector(v31)) {
                                                v36 = Character.charCount(v31);
                                            }
                                            else {
                                                goto label_168;
                                            }
                                            v24 += v36;
                                            break;
                                        label_168:
                                            if(v31 == 0x200D) {
                                                int v37 = Character.codePointAt(e0, v32);
                                                int v38 = Character.charCount(v37) + v32;
                                                if(v38 >= v22 || !flutterJNI1.isCodePointVariantSelector(v37)) {
                                                    v23 = v37;
                                                    v25 = v38;
                                                    z3 = true;
                                                    goto label_184;
                                                }
                                                else {
                                                    int v39 = Character.codePointAt(e0, v38);
                                                    v30 = Character.charCount(v39);
                                                    v25 = Character.charCount(v39) + v38;
                                                    v23 = v39;
                                                    z3 = true;
                                                    goto label_185;
                                                }
                                                goto label_182;
                                            }
                                            else {
                                            label_182:
                                                v23 = v31;
                                                v25 = v32;
                                            }
                                        }
                                    label_184:
                                        v30 = 0;
                                    label_185:
                                        if(v25 >= v22 || !z3 || !flutterJNI1.isCodePointEmoji(v23)) {
                                            break;
                                        }
                                    }
                                }
                            label_186:
                                v2 = v1 + v24;
                            }
                            else if(v25 < v22 - 1 && flutterJNI1.isCodePointRegionalIndicator(Character.codePointAt(e0, v25))) {
                                int v26 = v1;
                                while(v26 > 0 && flutterJNI1.isCodePointRegionalIndicator(Character.codePointBefore(e0, v1))) {
                                    v26 -= Character.charCount(Character.codePointBefore(e0, v1));
                                    ++v2;
                                }
                                if(v2 % 2 == 0) {
                                    v24 += 2;
                                }
                                goto label_186;
                            }
                            else {
                                v2 = v25;
                            }
                        }
                        else if(Character.codePointAt(e0, v25) == 13) {
                            ++v24;
                            goto label_186;
                        }
                        else {
                            goto label_186;
                        }
                    }
                }
                v21 = Math.min(v2, e0.length());
            }
            if(v == v1 && !z1) {
                this.setSelection(v21, v21);
                return true;
            }
            this.setSelection(v, v21);
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean deleteSurroundingText(int v, int v1) {
        this.d.getClass();
        return Selection.getSelectionStart(this.d) == -1 ? true : super.deleteSurroundingText(v, v1);
    }

    public final boolean e(boolean z, boolean z1) {
        e e0 = this.d;
        int v = Selection.getSelectionStart(e0);
        int v1 = Selection.getSelectionEnd(e0);
        boolean z2 = false;
        if(v >= 0 && v1 >= 0) {
            if(v == v1 && !z1) {
                z2 = true;
            }
            this.beginBatchEdit();
            DynamicLayout dynamicLayout0 = this.k;
            if(z2) {
                if(z) {
                    Selection.moveUp(e0, dynamicLayout0);
                }
                else {
                    Selection.moveDown(e0, dynamicLayout0);
                }
                int v2 = Selection.getSelectionStart(e0);
                this.setSelection(v2, v2);
            }
            else {
                if(z) {
                    Selection.extendUp(e0, dynamicLayout0);
                }
                else {
                    Selection.extendDown(e0, dynamicLayout0);
                }
                this.setSelection(Selection.getSelectionStart(e0), Selection.getSelectionEnd(e0));
            }
            this.endBatchEdit();
            return true;
        }
        return false;
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean endBatchEdit() {
        boolean z = super.endBatchEdit();
        --this.n;
        this.d.c();
        return z;
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.d;
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest0, int v) {
        this.f = (v & 1) == 0 ? null : extractedTextRequest0;
        return this.c(extractedTextRequest0);
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean performContextMenuAction(int v) {
        this.beginBatchEdit();
        boolean z = true;
        e e0 = this.d;
        if(v == 0x102001F) {
            this.setSelection(0, e0.length());
        }
        else {
            p p0 = this.a;
            if(v == 0x1020020) {
                int v1 = Selection.getSelectionStart(e0);
                int v2 = Selection.getSelectionEnd(e0);
                if(v1 != v2) {
                    int v3 = Math.min(v1, v2);
                    int v4 = Math.max(v1, v2);
                    CharSequence charSequence0 = e0.subSequence(v3, v4);
                    ((ClipboardManager)p0.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", charSequence0));
                    e0.delete(v3, v4);
                    this.setSelection(v3, v3);
                }
            }
            else {
                switch(v) {
                    case 0x1020021: {
                        int v5 = Selection.getSelectionStart(e0);
                        int v6 = Selection.getSelectionEnd(e0);
                        if(v5 != v6) {
                            CharSequence charSequence1 = e0.subSequence(Math.min(v5, v6), Math.max(v5, v6));
                            ((ClipboardManager)p0.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", charSequence1));
                        }
                        break;
                    }
                    case 0x1020022: {
                        ClipData clipData0 = ((ClipboardManager)p0.getContext().getSystemService("clipboard")).getPrimaryClip();
                        if(clipData0 != null) {
                            CharSequence charSequence2 = clipData0.getItemAt(0).coerceToText(p0.getContext());
                            int v7 = Math.max(0, Selection.getSelectionStart(e0));
                            int v8 = Math.max(0, Selection.getSelectionEnd(e0));
                            int v9 = Math.min(v7, v8);
                            int v10 = Math.max(v7, v8);
                            if(v9 != v10) {
                                e0.delete(v9, v10);
                            }
                            e0.insert(v9, charSequence2);
                            int v11 = charSequence2.length();
                            this.setSelection(v11 + v9, v11 + v9);
                        }
                        break;
                    }
                    default: {
                        z = false;
                    }
                }
            }
        }
        this.endBatchEdit();
        return z;
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean performEditorAction(int v) {
        int v1 = this.b;
        a a0 = this.c;
        switch(v) {
            case 0: {
                a0.getClass();
                List list1 = Arrays.asList(new Serializable[]{v1, "TextInputAction.unspecified"});
                ((c1.p)a0.j).a("TextInputClient.performAction", list1, null);
                return true;
            }
            case 1: {
                a0.getClass();
                List list2 = Arrays.asList(new Serializable[]{v1, "TextInputAction.newline"});
                ((c1.p)a0.j).a("TextInputClient.performAction", list2, null);
                return true;
            }
            case 2: {
                a0.getClass();
                List list3 = Arrays.asList(new Serializable[]{v1, "TextInputAction.go"});
                ((c1.p)a0.j).a("TextInputClient.performAction", list3, null);
                return true;
            }
            case 3: {
                a0.getClass();
                List list4 = Arrays.asList(new Serializable[]{v1, "TextInputAction.search"});
                ((c1.p)a0.j).a("TextInputClient.performAction", list4, null);
                return true;
            }
            case 4: {
                a0.getClass();
                List list5 = Arrays.asList(new Serializable[]{v1, "TextInputAction.send"});
                ((c1.p)a0.j).a("TextInputClient.performAction", list5, null);
                return true;
            }
            case 5: {
                a0.getClass();
                List list6 = Arrays.asList(new Serializable[]{v1, "TextInputAction.next"});
                ((c1.p)a0.j).a("TextInputClient.performAction", list6, null);
                return true;
            }
            case 7: {
                a0.getClass();
                List list7 = Arrays.asList(new Serializable[]{v1, "TextInputAction.previous"});
                ((c1.p)a0.j).a("TextInputClient.performAction", list7, null);
                return true;
            }
            default: {
                a0.getClass();
                List list0 = Arrays.asList(new Serializable[]{v1, "TextInputAction.done"});
                ((c1.p)a0.j).a("TextInputClient.performAction", list0, null);
                return true;
            }
        }
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean performPrivateCommand(String s, Bundle bundle0) {
        a a0 = this.c;
        a0.getClass();
        HashMap hashMap0 = new HashMap();
        hashMap0.put("action", s);
        if(bundle0 != null) {
            HashMap hashMap1 = new HashMap();
            for(Object object0: bundle0.keySet()) {
                String s1 = (String)object0;
                Object object1 = bundle0.get(s1);
                if(object1 instanceof byte[]) {
                    hashMap1.put(s1, bundle0.getByteArray(s1));
                }
                else if(object1 instanceof Byte) {
                    hashMap1.put(s1, bundle0.getByte(s1));
                }
                else if(object1 instanceof char[]) {
                    hashMap1.put(s1, bundle0.getCharArray(s1));
                }
                else if(object1 instanceof Character) {
                    hashMap1.put(s1, Character.valueOf(bundle0.getChar(s1)));
                }
                else if(object1 instanceof CharSequence[]) {
                    hashMap1.put(s1, bundle0.getCharSequenceArray(s1));
                }
                else if(object1 instanceof CharSequence) {
                    hashMap1.put(s1, bundle0.getCharSequence(s1));
                }
                else if(object1 instanceof float[]) {
                    hashMap1.put(s1, bundle0.getFloatArray(s1));
                }
                else if(object1 instanceof Float) {
                    hashMap1.put(s1, bundle0.getFloat(s1));
                }
            }
            hashMap0.put("data", hashMap1);
        }
        List list0 = Arrays.asList(new Serializable[]{this.b, hashMap0});
        ((c1.p)a0.j).a("TextInputClient.performPrivateCommand", list0, null);
        return true;
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean requestCursorUpdates(int v) {
        if((v & 1) != 0) {
            CursorAnchorInfo cursorAnchorInfo0 = this.b();
            this.j.updateCursorAnchorInfo(this.a, cursorAnchorInfo0);
        }
        this.g = (v & 2) != 0;
        return true;
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent0) {
        return this.m.F(keyEvent0);
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean setComposingText(CharSequence charSequence0, int v) {
        this.beginBatchEdit();
        boolean z = charSequence0.length() == 0 ? super.commitText(charSequence0, v) : super.setComposingText(charSequence0, v);
        this.endBatchEdit();
        return z;
    }

    @Override  // android.view.inputmethod.BaseInputConnection
    public final boolean setSelection(int v, int v1) {
        this.beginBatchEdit();
        boolean z = super.setSelection(v, v1);
        this.endBatchEdit();
        return z;
    }
}

