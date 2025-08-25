package org.apache.tika.utils;

import j..util.concurrent.ConcurrentHashMap;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.UUID;
import m3.o;
import org.apache.tika.pipes.pipesiterator.fs.a;

public class ProcessUtils {
    private static final ConcurrentHashMap PROCESS_MAP;

    static {
        ProcessUtils.PROCESS_MAP = new ConcurrentHashMap();
        Runtime.getRuntime().addShutdownHook(new Thread(new o(2)));
    }

    public static String escapeCommandLine(String s) [...] // 潜在的解密器

    public static FileProcessResult execute(ProcessBuilder processBuilder0, long v, int v1, int v2) {
        FileProcessResult fileProcessResult0;
        int v5;
        String s1;
        Process process0;
        String s = null;
        try {
            process0 = processBuilder0.start();
        }
        catch(Throwable throwable0) {
            s1 = null;
            goto label_53;
        }
        try {
            s = ProcessUtils.register(process0);
            StreamGobbler streamGobbler0 = new StreamGobbler(process0.getInputStream(), v1);
            StreamGobbler streamGobbler1 = new StreamGobbler(process0.getErrorStream(), v2);
            Thread thread0 = new Thread(streamGobbler0);
            thread0.start();
            Thread thread1 = new Thread(streamGobbler1);
            thread1.start();
            boolean z = false;
            long v3 = -1L;
            try {
                z = a.i(process0, v);
                v3 = 0L;
                if(z) {
                    v5 = process0.exitValue();
                    thread0.join(1000L);
                    thread1.join(1000L);
                }
                else {
                    v5 = -1;
                    process0.destroyForcibly();
                    thread0.join(1000L);
                    thread1.join(1000L);
                    if(a.h(process0)) {
                        try {
                            v5 = process0.exitValue();
                        }
                        catch(IllegalThreadStateException unused_ex) {
                        }
                    }
                }
            }
            catch(InterruptedException unused_ex) {
                thread0.interrupt();
                thread1.interrupt();
                v5 = -1000;
            }
            finally {
                thread0.interrupt();
                thread1.interrupt();
            }
            fileProcessResult0 = new FileProcessResult();
            fileProcessResult0.processTimeMillis = v3;
            fileProcessResult0.stderrLength = streamGobbler1.getStreamLength();
            fileProcessResult0.stdoutLength = streamGobbler0.getStreamLength();
            fileProcessResult0.isTimeout = !z;
            fileProcessResult0.exitValue = v5;
            fileProcessResult0.stdout = StringUtils.joinWith("\n", streamGobbler0.getLines());
            fileProcessResult0.stderr = StringUtils.joinWith("\n", streamGobbler1.getLines());
            fileProcessResult0.stdoutTruncated = streamGobbler0.getIsTruncated();
            fileProcessResult0.stderrTruncated = streamGobbler1.getIsTruncated();
            goto label_58;
        }
        catch(Throwable throwable0) {
            String s2 = s;
            s = process0;
            s1 = s2;
        }
    label_53:
        if(s != null) {
            ((Process)s).destroyForcibly();
        }
        if(s1 != null) {
            ProcessUtils.release(s1);
        }
        throw throwable0;
    label_58:
        process0.destroyForcibly();
        if(s != null) {
            ProcessUtils.release(s);
        }
        return fileProcessResult0;
    }

    public static FileProcessResult execute(ProcessBuilder processBuilder0, long v, Path path0, int v1) {
        FileProcessResult fileProcessResult0;
        int v3;
        boolean z;
        String s1;
        Process process0;
        if(!Files.isDirectory(path0.getParent(), new LinkOption[0])) {
            Files.createDirectories(path0.getParent(), new FileAttribute[0]);
        }
        processBuilder0.redirectOutput(path0.toFile());
        String s = null;
        try {
            process0 = processBuilder0.start();
        }
        catch(Throwable throwable0) {
            s1 = null;
            goto label_42;
        }
        try {
            s = ProcessUtils.register(process0);
            StreamGobbler streamGobbler0 = new StreamGobbler(process0.getErrorStream(), v1);
            Thread thread0 = new Thread(streamGobbler0);
            thread0.start();
            long v2 = -1L;
            try {
                z = false;
                z = a.i(process0, v);
                v2 = 0L;
                if(z) {
                    v3 = process0.exitValue();
                    thread0.join(1000L);
                }
                else {
                    process0.destroyForcibly();
                    thread0.join(1000L);
                    v3 = -1;
                }
            }
            catch(InterruptedException unused_ex) {
                v3 = -1000;
            }
            while(true) {
            label_24:
                fileProcessResult0 = new FileProcessResult();
                fileProcessResult0.processTimeMillis = v2;
                fileProcessResult0.stderrLength = streamGobbler0.getStreamLength();
                fileProcessResult0.stdoutLength = Files.size(path0);
                fileProcessResult0.isTimeout = !z;
                fileProcessResult0.exitValue = v3;
                fileProcessResult0.stdout = "";
                fileProcessResult0.stderr = StringUtils.joinWith("\n", streamGobbler0.getLines());
                fileProcessResult0.stdoutTruncated = false;
                fileProcessResult0.stderrTruncated = streamGobbler0.getIsTruncated();
                goto label_46;
                try {
                label_36:
                    String s2 = s;
                    s = process0;
                    s1 = s2;
                    goto label_42;
                }
                catch(InterruptedException unused_ex) {
                }
                break;
            }
        }
        catch(Throwable throwable0) {
            goto label_36;
        }
        v3 = -1000;
        goto label_24;
    label_42:
        if(s != null) {
            ((Process)s).destroyForcibly();
        }
        ProcessUtils.release(s1);
        throw throwable0;
    label_46:
        process0.destroyForcibly();
        ProcessUtils.release(s);
        return fileProcessResult0;
    }

    private static void lambda$static$0() {
        org.apache.tika.mime.a a0 = new org.apache.tika.mime.a(2);
        ProcessUtils.PROCESS_MAP.forEachValue(1L, a0);
    }

    private static String register(Process process0) {
        String s = UUID.randomUUID().toString();
        ProcessUtils.PROCESS_MAP.put(s, process0);
        return s;
    }

    private static Process release(String s) {
        return (Process)ProcessUtils.PROCESS_MAP.remove(s);
    }

    // 去混淆评级： 低(40)
    public static String unescapeCommandLine(String s) {
        return !s.contains(" ") || !SystemUtils.IS_OS_WINDOWS || !s.startsWith("\"") || !s.endsWith("\"") ? s : s.substring(1, s.length() - 1);
    }
}

