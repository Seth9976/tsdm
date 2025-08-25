package io.flutter.plugin.editing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public abstract class h {
    public static Intent b(Context context0, BroadcastReceiver broadcastReceiver0, IntentFilter intentFilter0, int v) {
        return context0.registerReceiver(broadcastReceiver0, intentFilter0, null, null, v);
    }

    public static BufferedReader d(Path path0) {
        return Files.newBufferedReader(path0, StandardCharsets.UTF_8);
    }

    public static Path i(String s, Path path0) {
        return path0.resolve(s);
    }
}

