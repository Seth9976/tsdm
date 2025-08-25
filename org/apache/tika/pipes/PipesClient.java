package org.apache.tika.pipes;

import d3.e;
import d3.g;
import e3.c;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.tika.detect.a;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.pipes.emitter.EmitData;
import org.apache.tika.pipes.emitter.EmitKey;
import org.apache.tika.utils.ProcessUtils;
import org.apache.tika.utils.StringUtils;
import q3.b;
import q3.d;

public class PipesClient implements Closeable {
    private static AtomicInteger CLIENT_COUNTER = null;
    private static final b LOG = null;
    private static final int MAX_BYTES_BEFORE_READY = 20000;
    private static final long WAIT_ON_DESTROY_MS = 10000L;
    private volatile boolean closed;
    private ExecutorService executorService;
    private final Object[] executorServiceLock;
    private int filesProcessed;
    private DataInputStream input;
    private DataOutputStream output;
    private final int pipesClientId;
    private final PipesConfigBase pipesConfig;
    private Process process;

    static {
        PipesClient.LOG = d.b(PipesClient.class);
        PipesClient.CLIENT_COUNTER = new AtomicInteger(0);
    }

    public PipesClient(PipesConfigBase pipesConfigBase0) {
        this.executorServiceLock = new Object[0];
        this.closed = false;
        this.executorService = Executors.newFixedThreadPool(1);
        this.filesProcessed = 0;
        this.pipesConfig = pipesConfigBase0;
        this.pipesClientId = PipesClient.CLIENT_COUNTER.getAndIncrement();
    }

    private PipesResult actuallyProcess(FetchEmitTuple fetchEmitTuple0) {
        long v = System.currentTimeMillis();
        PipesResult[] arr_pipesResult = new PipesResult[1];
        FutureTask futureTask0 = new FutureTask(() -> {
            c c0;
            new e();  // 初始化器: La3/d;-><init>()V
            c0 = new c();
            try(ObjectOutputStream objectOutputStream0 = new ObjectOutputStream(c0)) {
                objectOutputStream0.writeObject(fetchEmitTuple0);
            }
            byte[] arr_b = c0.b();
            this.output.write(STATUS.CALL.getByte());
            this.output.writeInt(arr_b.length);
            this.output.write(arr_b);
            this.output.flush();
            b b0 = PipesClient.LOG;
            if(b0.k()) {
                b0.o("pipesClientId={}: timer -- write tuple: {} ms", this.pipesClientId, ((long)(System.currentTimeMillis() - v)));
            }
            long v1 = System.currentTimeMillis();
            if(Thread.currentThread().isInterrupted()) {
                throw new InterruptedException("thread interrupt");
            }
            PipesResult pipesResult0;
            for(pipesResult0 = this.readResults(fetchEmitTuple0, v); pipesResult0.getStatus().equals(org.apache.tika.pipes.PipesResult.STATUS.INTERMEDIATE_RESULT); pipesResult0 = this.readResults(fetchEmitTuple0, v)) {
                arr_pipesResult[0] = pipesResult0;
            }
            b b1 = PipesClient.LOG;
            if(b1.f()) {
                b1.a(((long)(System.currentTimeMillis() - v1)), "finished reading result in {} ms");
            }
            if(b1.k()) {
                b1.o("pipesClientId={}: timer -- read result: {} ms", this.pipesClientId, ((long)(System.currentTimeMillis() - v1)));
            }
            return pipesResult0.getStatus() == org.apache.tika.pipes.PipesResult.STATUS.OOM ? this.buildFatalResult(pipesResult0, arr_pipesResult) : pipesResult0;
        });
        try {
            if(this.closed) {
                throw new IllegalArgumentException("pipesClientId=" + this.pipesClientId + ": PipesClient closed");
            }
            this.executorService.execute(futureTask0);
            return (PipesResult)futureTask0.get(this.pipesConfig.getTimeoutMillis(), TimeUnit.MILLISECONDS);
        }
        catch(InterruptedException interruptedException0) {
            this.destroyForcibly();
            throw interruptedException0;
        }
        catch(ExecutionException executionException0) {
            b b0 = PipesClient.LOG;
            b0.p("pipesClientId=" + this.pipesClientId + ": execution exception", executionException0);
            long v2 = System.currentTimeMillis() - v;
            this.pauseThenDestroy();
            if(!this.process.isAlive() && 17 == this.process.exitValue()) {
                b0.y("pipesClientId={} server timeout: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return this.buildFatalResult(PipesResult.TIMEOUT, arr_pipesResult);
            }
            a.D(this.process);
            if(this.process.isAlive()) {
                b0.y("pipesClientId={} crash: {} in {} ms with no exit code available", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
            }
            else {
                Integer integer0 = this.process.exitValue();
                b0.y("pipesClientId={} crash: {} in {} ms with exit code {}", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2, integer0});
            }
            return this.buildFatalResult(PipesResult.UNSPECIFIED_CRASH, arr_pipesResult);
        }
        catch(TimeoutException unused_ex) {
            this.destroyForcibly();
            PipesClient.LOG.y("pipesClientId={} client timeout: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), ((long)(System.currentTimeMillis() - v))});
            return this.buildFatalResult(PipesResult.TIMEOUT, arr_pipesResult);
        }
        finally {
            futureTask0.cancel(true);
        }
    }

    private PipesResult buildFatalResult(PipesResult pipesResult0, PipesResult[] arr_pipesResult) {
        if(arr_pipesResult[0] == null) {
            return pipesResult0;
        }
        b b0 = PipesClient.LOG;
        if(b0.k()) {
            b0.s("intermediate result: {}", arr_pipesResult[0].getEmitData());
        }
        ((Metadata)arr_pipesResult[0].getEmitData().getMetadataList().get(0)).set(TikaCoreProperties.PIPES_RESULT, pipesResult0.getStatus().toString());
        return new PipesResult(pipesResult0.getStatus(), arr_pipesResult[0].getEmitData(), true);
    }

    @Override
    public void close() {
        if(this.process != null) {
            try {
                this.destroyForcibly();
            }
            catch(InterruptedException unused_ex) {
            }
        }
        synchronized(this.executorServiceLock) {
            ExecutorService executorService0 = this.executorService;
            if(executorService0 != null) {
                executorService0.shutdownNow();
            }
            this.closed = true;
        }
    }

    private PipesResult deserializeEmitData() {
        byte[] arr_b = new byte[this.input.readInt()];
        this.input.readFully(arr_b);
        try {
            g g0 = new g();  // 初始化器: La3/d;-><init>()V
            g0.X(arr_b);
            try(ObjectInputStream objectInputStream0 = new ObjectInputStream(g0.W())) {
                EmitData emitData0 = (EmitData)objectInputStream0.readObject();
                String s = emitData0.getContainerStackTrace();
                return StringUtils.isBlank(s) ? new PipesResult(emitData0) : new PipesResult(emitData0, s);
            }
        }
        catch(ClassNotFoundException classNotFoundException0) {
            PipesClient.LOG.p("class not found exception deserializing data", classNotFoundException0);
            throw new RuntimeException(classNotFoundException0);
        }
    }

    private PipesResult deserializeIntermediateResult(EmitKey emitKey0, ParseContext parseContext0) {
        byte[] arr_b = new byte[this.input.readInt()];
        this.input.readFully(arr_b);
        try {
            g g0 = new g();  // 初始化器: La3/d;-><init>()V
            g0.X(arr_b);
            try(ObjectInputStream objectInputStream0 = new ObjectInputStream(g0.W())) {
                EmitData emitData0 = new EmitData(emitKey0, Collections.singletonList(((Metadata)objectInputStream0.readObject())));
                return new PipesResult(org.apache.tika.pipes.PipesResult.STATUS.INTERMEDIATE_RESULT, emitData0, true);
            }
        }
        catch(ClassNotFoundException classNotFoundException0) {
            PipesClient.LOG.p("class not found exception deserializing data", classNotFoundException0);
            throw new RuntimeException(classNotFoundException0);
        }
    }

    private void destroyForcibly() {
        this.process.destroyForcibly();
        a.z(this.process);
        try {
            this.input.close();
        }
        catch(IOException unused_ex) {
        }
        try {
            this.output.close();
        }
        catch(IOException unused_ex) {
        }
        if(this.process.isAlive()) {
            PipesClient.LOG.c("Process still alive after {}ms", 10000L);
        }
    }

    private String[] getCommandline() {
        List list0 = this.pipesConfig.getForkedJvmArgs();
        String s = null;
        String s1 = null;
        boolean z = false;
        boolean z1 = false;
        boolean z2 = false;
        boolean z3 = false;
        for(Object object0: list0) {
            String s2 = (String)object0;
            if(s2.startsWith("-Djava.awt.headless")) {
                z1 = true;
            }
            if(s2.equals("-cp") || s2.equals("--classpath")) {
                z = true;
            }
            if(s2.equals("-XX:+ExitOnOutOfMemoryError") || s2.equals("-XX:+CrashOnOutOfMemoryError")) {
                z2 = true;
            }
            if(s2.startsWith("-Dlog4j.configuration")) {
                z3 = true;
            }
            if(s2.startsWith("-Xloggc:")) {
                s1 = s2.replace("${pipesClientId}", "id-" + this.pipesClientId);
                s = s2;
            }
        }
        if(s != null && s1 != null) {
            list0.remove(s);
            list0.add(s1);
        }
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add("java");
        if(!z) {
            arrayList0.add("-cp");
            arrayList0.add(".");
        }
        if(!z1) {
            arrayList0.add("-Djava.awt.headless=true");
        }
        if(z2) {
            PipesClient.LOG.t("I notice that you have an exit/crash on OOM. If you run heavy external processes like tesseract, this setting may result in orphaned processes which could be disastrous for performance.");
        }
        if(!z3) {
            arrayList0.add("-Dlog4j.configurationFile=classpath:pipes-fork-server-default-log4j2.xml");
        }
        arrayList0.add("-DpipesClientId=" + this.pipesClientId);
        arrayList0.addAll(list0);
        arrayList0.add("org.apache.tika.pipes.PipesServer");
        arrayList0.add(ProcessUtils.escapeCommandLine(this.pipesConfig.getTikaConfig().toAbsolutePath().toString()));
        arrayList0.add(Long.toString(this.pipesConfig.getMaxForEmitBatchBytes()));
        arrayList0.add(Long.toString(this.pipesConfig.getTimeoutMillis()));
        arrayList0.add(Long.toString(this.pipesConfig.getShutdownClientAfterMillis()));
        PipesClient.LOG.m("pipesClientId={}: commandline: {}", this.pipesClientId, arrayList0);
        return (String[])arrayList0.toArray(new String[0]);
    }

    public int getFilesProcessed() {
        return this.filesProcessed;
    }

    private static String getMsg(String s, c c0) {
        Charset charset0 = StandardCharsets.UTF_8;
        c0.getClass();
        String s1 = new String(c0.b(), charset0);
        return StringUtils.isBlank(s1) ? s : s + "So far, I\'ve read: >" + s1 + "<";
    }

    // 检测为 Lambda 实现
    private PipesResult lambda$actuallyProcess$0(FetchEmitTuple fetchEmitTuple0, long v, PipesResult[] arr_pipesResult) [...]

    // 检测为 Lambda 实现
    private Integer lambda$restart$1(c c0) [...]

    private void pauseThenDestroy() {
        try {
            a.B(this.process);
        }
        finally {
            this.destroyForcibly();
        }
    }

    private boolean ping() {
        if(this.process != null && this.process.isAlive()) {
            try {
                this.output.write(STATUS.PING.getByte());
                this.output.flush();
                if(this.input.read() == STATUS.PING.getByte()) {
                    return true;
                }
            }
            catch(IOException unused_ex) {
            }
        }
        return false;
    }

    public PipesResult process(FetchEmitTuple fetchEmitTuple0) {
        boolean z;
        if(!this.ping()) {
            z = false;
        label_6:
            while(!z) {
                try {
                    this.restart();
                    z = true;
                }
                catch(TimeoutException unused_ex) {
                    PipesClient.LOG.z(this.pipesClientId, this.pipesConfig.getStartupTimeoutMillis(), "pipesClientId={}: couldn\'t restart within {} ms (startupTimeoutMillis)");
                    Thread.sleep(this.pipesConfig.getSleepOnStartupTimeoutMillis());
                }
            }
        }
        else if(this.pipesConfig.getMaxFilesProcessedPerProcess() > 0 && this.filesProcessed >= this.pipesConfig.getMaxFilesProcessedPerProcess()) {
            PipesClient.LOG.u("pipesClientId={}: restarting server after hitting max files: {}", this.pipesClientId, this.filesProcessed);
            z = false;
            goto label_6;
        }
        return this.actuallyProcess(fetchEmitTuple0);
    }

    private PipesResult readMessage(org.apache.tika.pipes.PipesResult.STATUS pipesResult$STATUS0) {
        byte[] arr_b = new byte[this.input.readInt()];
        this.input.readFully(arr_b);
        return new PipesResult(pipesResult$STATUS0, new String(arr_b, StandardCharsets.UTF_8));
    }

    private PipesResult readResults(FetchEmitTuple fetchEmitTuple0, long v) {
        STATUS pipesServer$STATUS0;
        int v1 = this.input.read();
        long v2 = System.currentTimeMillis() - v;
        try {
            pipesServer$STATUS0 = STATUS.lookup(v1);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            throw new IOException("problem reading response from server: " + (v1 <= -1 ? "-1" : String.format(Locale.US, "%02x", ((byte)v1))), illegalArgumentException0);
        }
        switch(pipesServer$STATUS0) {
            case 1: {
                PipesClient.LOG.y("pipesClientId={} oom: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return PipesResult.OOM;
            }
            case 2: {
                PipesClient.LOG.y("pipesClientId={} server response timeout: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return PipesResult.TIMEOUT;
            }
            case 3: {
                PipesClient.LOG.y("pipesClientId={} emit exception: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return this.readMessage(org.apache.tika.pipes.PipesResult.STATUS.EMIT_EXCEPTION);
            }
            case 4: {
                PipesClient.LOG.y("pipesClientId={} emitter not found: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return this.readMessage(org.apache.tika.pipes.PipesResult.STATUS.NO_EMITTER_FOUND);
            }
            case 5: {
                PipesClient.LOG.y("pipesClientId={} fetcher not found: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return this.readMessage(org.apache.tika.pipes.PipesResult.STATUS.NO_FETCHER_FOUND);
            }
            case 6: {
                PipesClient.LOG.y("pipesClientId={} fetcher initialization exception: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return this.readMessage(org.apache.tika.pipes.PipesResult.STATUS.FETCHER_INITIALIZATION_EXCEPTION);
            }
            case 7: {
                PipesClient.LOG.y("pipesClientId={} fetch exception: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return this.readMessage(org.apache.tika.pipes.PipesResult.STATUS.FETCH_EXCEPTION);
            }
            case 8: {
                PipesClient.LOG.d("pipesClientId={} intermediate success: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return this.deserializeIntermediateResult(fetchEmitTuple0.getEmitKey(), fetchEmitTuple0.getParseContext());
            }
            case 9: {
                PipesClient.LOG.d("pipesClientId={} parse success: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return this.deserializeEmitData();
            }
            case 10: {
                return this.readMessage(org.apache.tika.pipes.PipesResult.STATUS.PARSE_EXCEPTION_NO_EMIT);
            }
            case 11: {
                PipesClient.LOG.d("pipesClientId={} emit success: {} in {} ms", new Object[]{this.pipesClientId, fetchEmitTuple0.getId(), v2});
                return PipesResult.EMIT_SUCCESS;
            }
            case 12: {
                return this.readMessage(org.apache.tika.pipes.PipesResult.STATUS.EMIT_SUCCESS_PARSE_EXCEPTION);
            }
            case 13: {
                return PipesResult.EMPTY_OUTPUT;
            }
            case 14: 
            case 15: 
            case 16: 
            case 17: {
                throw new IOException("Not expecting this status: " + pipesServer$STATUS0);
            }
            default: {
                throw new IOException("Need to handle procesing for: " + pipesServer$STATUS0);
            }
        }
    }

    private void restart() {
        if(this.process == null) {
            PipesClient.LOG.q(this.pipesClientId, "pipesClientId={}: starting process");
        }
        else {
            b b0 = PipesClient.LOG;
            b0.j("process still alive; trying to destroy it");
            this.destroyForcibly();
            TimeUnit timeUnit0 = TimeUnit.SECONDS;
            if(!a.C(this.process)) {
                b0.h(this.pipesClientId, "pipesClientId={}: process has not yet ended");
            }
            this.executorService.shutdownNow();
            if(!this.executorService.awaitTermination(30L, timeUnit0)) {
                b0.h(this.pipesClientId, "pipesClientId={}: executorService has not yet shutdown");
            }
            Object[] arr_object = this.executorServiceLock;
            synchronized(arr_object) {
                if(!this.closed) {
                    this.executorService = Executors.newFixedThreadPool(1);
                    b0.q(this.pipesClientId, "pipesClientId={}: restarting process");
                    goto label_23;
                }
            }
            throw new IllegalArgumentException("pipesClientId=" + this.pipesClientId + ": PipesClient closed");
        }
    label_23:
        ProcessBuilder processBuilder0 = new ProcessBuilder(this.getCommandline());
        a.q(processBuilder0);
        try {
            this.process = processBuilder0.start();
        }
        catch(Exception exception0) {
            PipesClient.LOG.p("failed to start client", exception0);
            throw new FailedToStartClientException(exception0);
        }
        this.input = new DataInputStream(this.process.getInputStream());
        this.output = new DataOutputStream(this.process.getOutputStream());
        new e();  // 初始化器: La3/d;-><init>()V
        c c0 = new c();
        FutureTask futureTask0 = new FutureTask(() -> {
            int v = this.input.read();
            int v1 = 1;
            while(v1 < 20000 && v != STATUS.READY.getByte()) {
                if(v != -1) {
                    c0.write(v);
                    v = this.input.read();
                    ++v1;
                    continue;
                }
                boolean z = this.process.isAlive();
                throw new RuntimeException(PipesClient.getMsg(("pipesClientId=" + this.pipesClientId + ": Couldn\'t start server -- read EOF before \'ready\' byte.\n process isAlive=" + z), c0));
            }
            if(v1 >= 20000) {
                throw new RuntimeException(PipesClient.getMsg(("pipesClientId=" + this.pipesClientId + ": Couldn\'t start server: read too many bytes before \'ready\' byte.\n Make absolutely certain that your logger is not writing to stdout.\n"), c0));
            }
            if(c0.j > 0) {
                Charset charset0 = StandardCharsets.UTF_8;
                String s = new String(c0.b(), charset0);
                PipesClient.LOG.z(this.pipesClientId, s, "pipesClientId={}: From forked process before start byte: {}");
            }
            return 1;
        });
        long v1 = System.currentTimeMillis();
        this.executorService.submit(futureTask0);
        try {
            futureTask0.get(this.pipesConfig.getStartupTimeoutMillis(), TimeUnit.MILLISECONDS);
        }
        catch(InterruptedException interruptedException0) {
            this.destroyForcibly();
            throw interruptedException0;
        }
        catch(ExecutionException executionException0) {
            PipesClient.LOG.p("pipesClientId=" + this.pipesClientId + ": couldn\'t start server", executionException0);
            this.destroyForcibly();
            throw new RuntimeException(executionException0);
        }
        catch(TimeoutException timeoutException0) {
            Charset charset0 = StandardCharsets.UTF_8;
            String s = new String(c0.b(), charset0);
            PipesClient.LOG.g(new Object[]{this.pipesClientId, this.pipesConfig.getStartupTimeoutMillis(), ((long)(System.currentTimeMillis() - v1)), s});
            this.destroyForcibly();
            throw timeoutException0;
        }
        finally {
            futureTask0.cancel(true);
        }
    }
}

