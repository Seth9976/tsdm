package androidx.media;

import android.media.AudioAttributes;
import d0.a;

public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(a a0) {
        AudioAttributesImplApi26 audioAttributesImplApi260 = new AudioAttributesImplApi26();
        audioAttributesImplApi260.a = (AudioAttributes)a0.g(audioAttributesImplApi260.a, 1);
        audioAttributesImplApi260.b = a0.f(audioAttributesImplApi260.b, 2);
        return audioAttributesImplApi260;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi260, a a0) {
        a0.getClass();
        a0.k(audioAttributesImplApi260.a, 1);
        a0.j(audioAttributesImplApi260.b, 2);
    }
}

