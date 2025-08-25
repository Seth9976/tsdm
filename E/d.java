package E;

import android.graphics.ImageDecoder;
import android.text.PrecomputedText.Params.Builder;
import android.text.PrecomputedText;
import android.text.TextPaint;

public abstract class d {
    public static PrecomputedText.Params.Builder k(TextPaint textPaint0) {
        return new PrecomputedText.Params.Builder(textPaint0);
    }

    public static void u(ImageDecoder imageDecoder0) {
        imageDecoder0.setAllocator(1);
    }

    public static boolean z(CharSequence charSequence0) {
        return charSequence0 instanceof PrecomputedText;
    }
}

