package app.cash.zipline;

import android.support.v4.media.session.PlaybackStateCompat;
import app.cash.zipline.internal.LogAndroidKt;
import app.cash.zipline.internal.bridge.CallChannel;
import java.io.Closeable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickJs implements AutoCloseable, Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f4651g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f4652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterruptHandler f4653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f4654c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f4655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f4656f;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final QuickJs create() {
            long jCreateContext = createContext();
            if (jCreateContext == 0) {
                throw new OutOfMemoryError("Cannot create QuickJs instance");
            }
            QuickJs quickJs = new QuickJs(jCreateContext, null);
            quickJs.setMemoryLimit(-1L);
            quickJs.setGcThreshold(PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
            quickJs.setMaxStackSize(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
            return quickJs;
        }

        public final long createContext() {
            return QuickJs.createContext();
        }

        @NotNull
        public final String getVersion() {
            return "2021-03-27";
        }

        private a() {
        }
    }

    static {
        QuickJsNativeLoaderKt.loadNativeLibrary();
    }

    public /* synthetic */ QuickJs(long j10, l lVar) {
        this(j10);
    }

    private final native byte[] compile(long j10, String str, String str2);

    @NotNull
    public static final QuickJs create() {
        return f4651g.create();
    }

    public static final native long createContext();

    private final native void destroyContext(long j10);

    public static /* synthetic */ Object evaluate$default(QuickJs quickJs, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "?";
        }
        return quickJs.evaluate(str, str2);
    }

    private final native Object execute(long j10, byte[] bArr);

    private final native void gc(long j10);

    private final native long getInboundCallChannel(long j10, String str);

    private final native MemoryUsage memoryUsage(long j10);

    private final native void setGcThreshold(long j10, long j11);

    private final native void setInterruptHandler(long j10, InterruptHandler interruptHandler);

    private final native void setMaxStackSize(long j10, long j11);

    private final native void setMemoryLimit(long j10, long j11);

    private final native void setOutboundCallChannel(long j10, String str, CallChannel callChannel);

    @Override // java.lang.AutoCloseable, java.io.Closeable
    public void close() {
        long j10 = this.f4652a;
        if (j10 != 0) {
            this.f4652a = 0L;
            destroyContext(j10);
        }
    }

    @NotNull
    public final byte[] compile(@NotNull String sourceCode, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(sourceCode, "sourceCode");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return compile(this.f4652a, sourceCode, fileName);
    }

    @Nullable
    public final Object evaluate(@NotNull String script, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return execute(compile(script, fileName));
    }

    @Nullable
    public final Object execute(@NotNull byte[] bytecode) {
        Intrinsics.checkNotNullParameter(bytecode, "bytecode");
        return execute(this.f4652a, bytecode);
    }

    protected final void finalize() {
        if (this.f4652a != 0) {
            LogAndroidKt.log("warn", "QuickJs instance leaked!", null);
        }
    }

    public final void gc() {
        gc(this.f4652a);
    }

    public final long getContext$zipline_release() {
        return this.f4652a;
    }

    public final long getGcThreshold() {
        return this.f4655e;
    }

    @NotNull
    public final CallChannel getInboundChannel$zipline_release() {
        long inboundCallChannel = getInboundCallChannel(this.f4652a, "app_cash_zipline_inboundChannel");
        if (inboundCallChannel != 0) {
            return new JniCallChannel(this, inboundCallChannel);
        }
        throw new OutOfMemoryError("Cannot create QuickJs proxy to inbound channel");
    }

    @Nullable
    public final InterruptHandler getInterruptHandler() {
        return this.f4653b;
    }

    public final long getMaxStackSize() {
        return this.f4656f;
    }

    public final long getMemoryLimit() {
        return this.f4654c;
    }

    @NotNull
    public final MemoryUsage getMemoryUsage() {
        MemoryUsage memoryUsage = memoryUsage(this.f4652a);
        if (memoryUsage != null) {
            return memoryUsage;
        }
        throw new AssertionError();
    }

    public final void initOutboundChannel$zipline_release(@NotNull CallChannel outboundChannel) {
        Intrinsics.checkNotNullParameter(outboundChannel, "outboundChannel");
        setOutboundCallChannel(this.f4652a, "app_cash_zipline_outboundChannel", outboundChannel);
    }

    public final void setContext$zipline_release(long j10) {
        this.f4652a = j10;
    }

    public final void setGcThreshold(long j10) {
        this.f4655e = j10;
        setGcThreshold(this.f4652a, j10);
    }

    public final void setInterruptHandler(@Nullable InterruptHandler interruptHandler) {
        this.f4653b = interruptHandler;
        setInterruptHandler(this.f4652a, interruptHandler);
    }

    public final void setMaxStackSize(long j10) {
        this.f4656f = j10;
        setMaxStackSize(this.f4652a, j10);
    }

    public final void setMemoryLimit(long j10) {
        this.f4654c = j10;
        setMemoryLimit(this.f4652a, j10);
    }

    private QuickJs(long j10) {
        this.f4652a = j10;
        this.f4654c = -1L;
        this.f4655e = -1L;
        this.f4656f = -1L;
    }
}
