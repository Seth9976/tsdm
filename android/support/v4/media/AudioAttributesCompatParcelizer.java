package android.support.v4.media;

import androidx.media.AudioAttributesCompat;
import d0.a;

public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
    @Override  // androidx.media.AudioAttributesCompatParcelizer
    public static AudioAttributesCompat read(a a0) {
        return androidx.media.AudioAttributesCompatParcelizer.read(a0);
    }

    @Override  // androidx.media.AudioAttributesCompatParcelizer
    public static void write(AudioAttributesCompat audioAttributesCompat0, a a0) {
        androidx.media.AudioAttributesCompatParcelizer.write(audioAttributesCompat0, a0);
    }
}

