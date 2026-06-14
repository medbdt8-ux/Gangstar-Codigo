package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.PlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.o;
import com.google.android.exoplayer2.audio.t;
import com.google.android.exoplayer2.o;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.z2;
import com.google.common.base.MoreObjects;
import i2.u1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultAudioSink implements AudioSink {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static boolean f21451e0 = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final Object f21452f0 = new Object();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static ExecutorService f21453g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static int f21454h0;
    private ByteBuffer A;
    private int B;
    private long C;
    private long D;
    private long E;
    private long F;
    private int G;
    private boolean H;
    private boolean I;
    private long J;
    private float K;
    private AudioProcessor[] L;
    private ByteBuffer[] M;
    private ByteBuffer N;
    private int O;
    private ByteBuffer P;
    private byte[] Q;
    private int R;
    private int S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private int X;
    private p Y;
    private b Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioCapabilities f21455a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f21456a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.audio.b f21457b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f21458b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f21459c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f21460c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f21461d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f21462d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f21463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AudioProcessor[] f21464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AudioProcessor[] f21465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f21466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o f21467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayDeque f21468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f21469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f21470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k f21471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final i f21472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final i f21473o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d f21474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o.b f21475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private u1 f21476r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AudioSink.a f21477s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private f f21478t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private f f21479u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AudioTrack f21480v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AudioAttributes f21481w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private h f21482x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private h f21483y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private z2 f21484z;

    @RequiresApi(23)
    private static final class Api23 {
        @DoNotInline
        public static void setPreferredDeviceOnAudioTrack(AudioTrack audioTrack, @Nullable b bVar) {
            audioTrack.setPreferredDevice(bVar == null ? null : bVar.f21485a);
        }
    }

    @RequiresApi(31)
    private static final class Api31 {
        @DoNotInline
        public static void setLogSessionIdOnAudioTrack(AudioTrack audioTrack, u1 u1Var) {
            LogSessionId logSessionId = u1Var.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionId);
        }
    }

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioDeviceInfo f21485a;

        public b(AudioDeviceInfo audioDeviceInfo) {
            this.f21485a = audioDeviceInfo;
        }
    }

    public interface c extends com.google.android.exoplayer2.audio.b {
        @Override // com.google.android.exoplayer2.audio.b
        /* synthetic */ z2 applyPlaybackParameters(z2 z2Var);

        @Override // com.google.android.exoplayer2.audio.b
        /* synthetic */ boolean applySkipSilenceEnabled(boolean z10);

        @Override // com.google.android.exoplayer2.audio.b
        /* synthetic */ AudioProcessor[] getAudioProcessors();

        @Override // com.google.android.exoplayer2.audio.b
        /* synthetic */ long getMediaDuration(long j10);

        @Override // com.google.android.exoplayer2.audio.b
        /* synthetic */ long getSkippedOutputFrameCount();
    }

    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f21486a = new t.a().build();

        int getBufferSizeInBytes(int i10, int i11, int i12, int i13, int i14, double d10);
    }

    public static final class e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.exoplayer2.audio.b f21488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f21489c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f21490d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        o.b f21493g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AudioCapabilities f21487a = AudioCapabilities.f21439c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f21491e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f21492f = d.f21486a;

        public DefaultAudioSink build() {
            if (this.f21488b == null) {
                this.f21488b = new g(new AudioProcessor[0]);
            }
            return new DefaultAudioSink(this);
        }

        public e setAudioCapabilities(AudioCapabilities audioCapabilities) {
            Assertions.checkNotNull(audioCapabilities);
            this.f21487a = audioCapabilities;
            return this;
        }

        public e setAudioProcessorChain(com.google.android.exoplayer2.audio.b bVar) {
            Assertions.checkNotNull(bVar);
            this.f21488b = bVar;
            return this;
        }

        public e setAudioProcessors(AudioProcessor[] audioProcessorArr) {
            Assertions.checkNotNull(audioProcessorArr);
            return setAudioProcessorChain(new g(audioProcessorArr));
        }

        public e setAudioTrackBufferSizeProvider(d dVar) {
            this.f21492f = dVar;
            return this;
        }

        public e setEnableAudioTrackPlaybackParams(boolean z10) {
            this.f21490d = z10;
            return this;
        }

        public e setEnableFloatOutput(boolean z10) {
            this.f21489c = z10;
            return this;
        }

        public e setExperimentalAudioOffloadListener(@Nullable o.b bVar) {
            this.f21493g = bVar;
            return this;
        }

        public e setOffloadMode(int i10) {
            this.f21491e = i10;
            return this;
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Format f21494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21497d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21498e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f21499f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f21500g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f21501h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AudioProcessor[] f21502i;

        public f(Format format, int i10, int i11, int i12, int i13, int i14, int i15, int i16, AudioProcessor[] audioProcessorArr) {
            this.f21494a = format;
            this.f21495b = i10;
            this.f21496c = i11;
            this.f21497d = i12;
            this.f21498e = i13;
            this.f21499f = i14;
            this.f21500g = i15;
            this.f21501h = i16;
            this.f21502i = audioProcessorArr;
        }

        private AudioTrack a(boolean z10, AudioAttributes audioAttributes, int i10) {
            int i11 = Util.f25287a;
            return i11 >= 29 ? c(z10, audioAttributes, i10) : i11 >= 21 ? b(z10, audioAttributes, i10) : d(audioAttributes, i10);
        }

        private AudioTrack b(boolean z10, AudioAttributes audioAttributes, int i10) {
            return new AudioTrack(e(audioAttributes, z10), DefaultAudioSink.p(this.f21498e, this.f21499f, this.f21500g), this.f21501h, 1, i10);
        }

        private AudioTrack c(boolean z10, AudioAttributes audioAttributes, int i10) {
            return new AudioTrack.Builder().setAudioAttributes(e(audioAttributes, z10)).setAudioFormat(DefaultAudioSink.p(this.f21498e, this.f21499f, this.f21500g)).setTransferMode(1).setBufferSizeInBytes(this.f21501h).setSessionId(i10).setOffloadedPlayback(this.f21496c == 1).build();
        }

        private AudioTrack d(AudioAttributes audioAttributes, int i10) {
            int streamTypeForAudioUsage = Util.getStreamTypeForAudioUsage(audioAttributes.f21429c);
            return i10 == 0 ? new AudioTrack(streamTypeForAudioUsage, this.f21498e, this.f21499f, this.f21500g, this.f21501h, 1) : new AudioTrack(streamTypeForAudioUsage, this.f21498e, this.f21499f, this.f21500g, this.f21501h, 1, i10);
        }

        private static android.media.AudioAttributes e(AudioAttributes audioAttributes, boolean z10) {
            return z10 ? f() : audioAttributes.getAudioAttributesV21().f21433a;
        }

        private static android.media.AudioAttributes f() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        public AudioTrack buildAudioTrack(boolean z10, AudioAttributes audioAttributes, int i10) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackA = a(z10, audioAttributes, i10);
                int state = audioTrackA.getState();
                if (state == 1) {
                    return audioTrackA;
                }
                try {
                    audioTrackA.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f21498e, this.f21499f, this.f21501h, this.f21494a, outputModeIsOffload(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e10) {
                throw new AudioSink.InitializationException(0, this.f21498e, this.f21499f, this.f21501h, this.f21494a, outputModeIsOffload(), e10);
            }
        }

        public boolean canReuseAudioTrack(f fVar) {
            return fVar.f21496c == this.f21496c && fVar.f21500g == this.f21500g && fVar.f21498e == this.f21498e && fVar.f21499f == this.f21499f && fVar.f21497d == this.f21497d;
        }

        public f copyWithBufferSize(int i10) {
            return new f(this.f21494a, this.f21495b, this.f21496c, this.f21497d, this.f21498e, this.f21499f, this.f21500g, i10, this.f21502i);
        }

        public long framesToDurationUs(long j10) {
            return (j10 * 1000000) / ((long) this.f21498e);
        }

        public long inputFramesToDurationUs(long j10) {
            return (j10 * 1000000) / ((long) this.f21494a.A);
        }

        public boolean outputModeIsOffload() {
            return this.f21496c == 1;
        }
    }

    public static class g implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioProcessor[] f21503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w f21504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y f21505c;

        public g(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new w(), new y());
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c, com.google.android.exoplayer2.audio.b
        public z2 applyPlaybackParameters(z2 z2Var) {
            this.f21505c.setSpeed(z2Var.f25656a);
            this.f21505c.setPitch(z2Var.f25657b);
            return z2Var;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c, com.google.android.exoplayer2.audio.b
        public boolean applySkipSilenceEnabled(boolean z10) {
            this.f21504b.setEnabled(z10);
            return z10;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c, com.google.android.exoplayer2.audio.b
        public AudioProcessor[] getAudioProcessors() {
            return this.f21503a;
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c, com.google.android.exoplayer2.audio.b
        public long getMediaDuration(long j10) {
            return this.f21505c.getMediaDuration(j10);
        }

        @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.c, com.google.android.exoplayer2.audio.b
        public long getSkippedOutputFrameCount() {
            return this.f21504b.getSkippedFrames();
        }

        public g(AudioProcessor[] audioProcessorArr, w wVar, y yVar) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f21503a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f21504b = wVar;
            this.f21505c = yVar;
            audioProcessorArr2[audioProcessorArr.length] = wVar;
            audioProcessorArr2[audioProcessorArr.length + 1] = yVar;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z2 f21506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f21507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f21508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f21509d;

        private h(z2 z2Var, boolean z10, long j10, long j11) {
            this.f21506a = z2Var;
            this.f21507b = z10;
            this.f21508c = j10;
            this.f21509d = j11;
        }
    }

    private static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f21510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Exception f21511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f21512c;

        public i(long j10) {
            this.f21510a = j10;
        }

        public void clear() {
            this.f21511b = null;
        }

        public void throwExceptionIfDeadlineIsReached(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f21511b == null) {
                this.f21511b = exc;
                this.f21512c = this.f21510a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f21512c) {
                Exception exc2 = this.f21511b;
                if (exc2 != exc) {
                    exc2.addSuppressed(exc);
                }
                Exception exc3 = this.f21511b;
                clear();
                throw exc3;
            }
        }
    }

    private final class j implements o.a {
        private j() {
        }

        @Override // com.google.android.exoplayer2.audio.o.a
        public void onInvalidLatency(long j10) {
            Log.w("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j10);
        }

        @Override // com.google.android.exoplayer2.audio.o.a
        public void onPositionAdvancing(long j10) {
            if (DefaultAudioSink.this.f21477s != null) {
                DefaultAudioSink.this.f21477s.onPositionAdvancing(j10);
            }
        }

        @Override // com.google.android.exoplayer2.audio.o.a
        public void onPositionFramesMismatch(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + DefaultAudioSink.this.v() + ", " + DefaultAudioSink.this.w();
            if (DefaultAudioSink.f21451e0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.w("DefaultAudioSink", str);
        }

        @Override // com.google.android.exoplayer2.audio.o.a
        public void onSystemTimeUsMismatch(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + DefaultAudioSink.this.v() + ", " + DefaultAudioSink.this.w();
            if (DefaultAudioSink.f21451e0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.w("DefaultAudioSink", str);
        }

        @Override // com.google.android.exoplayer2.audio.o.a
        public void onUnderrun(int i10, long j10) {
            if (DefaultAudioSink.this.f21477s != null) {
                DefaultAudioSink.this.f21477s.onUnderrun(i10, j10, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f21458b0);
            }
        }
    }

    private final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f21514a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack$StreamEventCallback f21515b;

        class a extends AudioTrack$StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DefaultAudioSink f21517a;

            a(DefaultAudioSink defaultAudioSink) {
                this.f21517a = defaultAudioSink;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                if (audioTrack.equals(DefaultAudioSink.this.f21480v) && DefaultAudioSink.this.f21477s != null && DefaultAudioSink.this.V) {
                    DefaultAudioSink.this.f21477s.onOffloadBufferEmptying();
                }
            }

            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f21480v) && DefaultAudioSink.this.f21477s != null && DefaultAudioSink.this.V) {
                    DefaultAudioSink.this.f21477s.onOffloadBufferEmptying();
                }
            }
        }

        public k() {
            this.f21515b = new a(DefaultAudioSink.this);
        }

        public void register(AudioTrack audioTrack) {
            Handler handler = this.f21514a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new androidx.emoji2.text.a(handler), this.f21515b);
        }

        public void unregister(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f21515b);
            this.f21514a.removeCallbacksAndMessages(null);
        }
    }

    private static boolean A(AudioTrack audioTrack) {
        return Util.f25287a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B(AudioTrack audioTrack, com.google.android.exoplayer2.util.c cVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            cVar.open();
            synchronized (f21452f0) {
                try {
                    int i10 = f21454h0 - 1;
                    f21454h0 = i10;
                    if (i10 == 0) {
                        f21453g0.shutdown();
                        f21453g0 = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            cVar.open();
            synchronized (f21452f0) {
                try {
                    int i11 = f21454h0 - 1;
                    f21454h0 = i11;
                    if (i11 == 0) {
                        f21453g0.shutdown();
                        f21453g0 = null;
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    private void C() {
        if (this.f21479u.outputModeIsOffload()) {
            this.f21460c0 = true;
        }
    }

    private void D() {
        if (this.U) {
            return;
        }
        this.U = true;
        this.f21467i.handleEndOfStream(w());
        this.f21480v.stop();
        this.B = 0;
    }

    private void E(long j10) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.L.length;
        int i10 = length;
        while (i10 >= 0) {
            if (i10 > 0) {
                byteBuffer = this.M[i10 - 1];
            } else {
                byteBuffer = this.N;
                if (byteBuffer == null) {
                    byteBuffer = AudioProcessor.f21445a;
                }
            }
            if (i10 == length) {
                R(byteBuffer, j10);
            } else {
                AudioProcessor audioProcessor = this.L[i10];
                if (i10 > this.S) {
                    audioProcessor.queueInput(byteBuffer);
                }
                ByteBuffer output = audioProcessor.getOutput();
                this.M[i10] = output;
                if (output.hasRemaining()) {
                    i10++;
                }
            }
            if (byteBuffer.hasRemaining()) {
                return;
            } else {
                i10--;
            }
        }
    }

    private void F(AudioTrack audioTrack) {
        if (this.f21471m == null) {
            this.f21471m = new k();
        }
        this.f21471m.register(audioTrack);
    }

    private static void G(final AudioTrack audioTrack, final com.google.android.exoplayer2.util.c cVar) {
        cVar.close();
        synchronized (f21452f0) {
            try {
                if (f21453g0 == null) {
                    f21453g0 = Util.newSingleThreadExecutor("ExoPlayer:AudioTrackReleaseThread");
                }
                f21454h0++;
                f21453g0.execute(new Runnable() { // from class: com.google.android.exoplayer2.audio.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultAudioSink.B(audioTrack, cVar);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void H() {
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.f21462d0 = false;
        this.G = 0;
        this.f21483y = new h(q(), getSkipSilenceEnabled(), 0L, 0L);
        this.J = 0L;
        this.f21482x = null;
        this.f21468j.clear();
        this.N = null;
        this.O = 0;
        this.P = null;
        this.U = false;
        this.T = false;
        this.S = -1;
        this.A = null;
        this.B = 0;
        this.f21463e.resetTrimmedFrameCount();
        o();
    }

    private void I(z2 z2Var, boolean z10) {
        h hVarT = t();
        if (z2Var.equals(hVarT.f21506a) && z10 == hVarT.f21507b) {
            return;
        }
        h hVar = new h(z2Var, z10, -9223372036854775807L, -9223372036854775807L);
        if (z()) {
            this.f21482x = hVar;
        } else {
            this.f21483y = hVar;
        }
    }

    private void J(z2 z2Var) {
        if (z()) {
            try {
                this.f21480v.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(z2Var.f25656a).setPitch(z2Var.f25657b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                Log.w("DefaultAudioSink", "Failed to set playback params", e10);
            }
            z2Var = new z2(this.f21480v.getPlaybackParams().getSpeed(), this.f21480v.getPlaybackParams().getPitch());
            this.f21467i.setAudioTrackPlaybackSpeed(z2Var.f25656a);
        }
        this.f21484z = z2Var;
    }

    private void K() {
        if (z()) {
            if (Util.f25287a >= 21) {
                L(this.f21480v, this.K);
            } else {
                M(this.f21480v, this.K);
            }
        }
    }

    private static void L(AudioTrack audioTrack, float f10) {
        audioTrack.setVolume(f10);
    }

    private static void M(AudioTrack audioTrack, float f10) {
        audioTrack.setStereoVolume(f10, f10);
    }

    private void N() {
        AudioProcessor[] audioProcessorArr = this.f21479u.f21502i;
        ArrayList arrayList = new ArrayList();
        for (AudioProcessor audioProcessor : audioProcessorArr) {
            if (audioProcessor.isActive()) {
                arrayList.add(audioProcessor);
            } else {
                audioProcessor.flush();
            }
        }
        int size = arrayList.size();
        this.L = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[size]);
        this.M = new ByteBuffer[size];
        o();
    }

    private boolean O() {
        return (this.f21456a0 || !"audio/raw".equals(this.f21479u.f21494a.f21098m) || P(this.f21479u.f21494a.B)) ? false : true;
    }

    private boolean P(int i10) {
        return this.f21459c && Util.isEncodingHighResolutionPcm(i10);
    }

    private boolean Q(Format format, AudioAttributes audioAttributes) {
        int encoding;
        int audioTrackChannelConfig;
        int iU;
        if (Util.f25287a < 29 || this.f21470l == 0 || (encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.f21098m), format.f21095j)) == 0 || (audioTrackChannelConfig = Util.getAudioTrackChannelConfig(format.f21111z)) == 0 || (iU = u(p(format.A, audioTrackChannelConfig, encoding), audioAttributes.getAudioAttributesV21().f21433a)) == 0) {
            return false;
        }
        if (iU == 1) {
            return ((format.C != 0 || format.D != 0) && (this.f21470l == 1)) ? false : true;
        }
        if (iU == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    private void R(ByteBuffer byteBuffer, long j10) throws Exception {
        int iS;
        AudioSink.a aVar;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.P;
            if (byteBuffer2 != null) {
                Assertions.checkArgument(byteBuffer2 == byteBuffer);
            } else {
                this.P = byteBuffer;
                if (Util.f25287a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.Q;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.Q = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.Q, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.R = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (Util.f25287a < 21) {
                int availableBufferSize = this.f21467i.getAvailableBufferSize(this.E);
                if (availableBufferSize > 0) {
                    iS = this.f21480v.write(this.Q, this.R, Math.min(iRemaining2, availableBufferSize));
                    if (iS > 0) {
                        this.R += iS;
                        byteBuffer.position(byteBuffer.position() + iS);
                    }
                } else {
                    iS = 0;
                }
            } else if (this.f21456a0) {
                Assertions.checkState(j10 != -9223372036854775807L);
                iS = T(this.f21480v, byteBuffer, iRemaining2, j10);
            } else {
                iS = S(this.f21480v, byteBuffer, iRemaining2);
            }
            this.f21458b0 = SystemClock.elapsedRealtime();
            if (iS < 0) {
                AudioSink.WriteException writeException = new AudioSink.WriteException(iS, this.f21479u.f21494a, y(iS) && this.F > 0);
                AudioSink.a aVar2 = this.f21477s;
                if (aVar2 != null) {
                    aVar2.onAudioSinkError(writeException);
                }
                if (writeException.isRecoverable) {
                    throw writeException;
                }
                this.f21473o.throwExceptionIfDeadlineIsReached(writeException);
                return;
            }
            this.f21473o.clear();
            if (A(this.f21480v)) {
                if (this.F > 0) {
                    this.f21462d0 = false;
                }
                if (this.V && (aVar = this.f21477s) != null && iS < iRemaining2 && !this.f21462d0) {
                    aVar.onOffloadBufferFull();
                }
            }
            int i10 = this.f21479u.f21496c;
            if (i10 == 0) {
                this.E += (long) iS;
            }
            if (iS == iRemaining2) {
                if (i10 != 0) {
                    Assertions.checkState(byteBuffer == this.N);
                    this.F += ((long) this.G) * ((long) this.O);
                }
                this.P = null;
            }
        }
    }

    private static int S(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    private int T(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (Util.f25287a >= 26) {
            return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
        }
        if (this.A == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.A = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.A.putInt(1431633921);
        }
        if (this.B == 0) {
            this.A.putInt(4, i10);
            this.A.putLong(8, j10 * 1000);
            this.A.position(0);
            this.B = i10;
        }
        int iRemaining = this.A.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.A, iRemaining, 1);
            if (iWrite < 0) {
                this.B = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iS = S(audioTrack, byteBuffer, i10);
        if (iS < 0) {
            this.B = 0;
            return iS;
        }
        this.B -= iS;
        return iS;
    }

    private void i(long j10) {
        z2 z2VarApplyPlaybackParameters = O() ? this.f21457b.applyPlaybackParameters(q()) : z2.f25654e;
        boolean zApplySkipSilenceEnabled = O() ? this.f21457b.applySkipSilenceEnabled(getSkipSilenceEnabled()) : false;
        this.f21468j.add(new h(z2VarApplyPlaybackParameters, zApplySkipSilenceEnabled, Math.max(0L, j10), this.f21479u.framesToDurationUs(w())));
        N();
        AudioSink.a aVar = this.f21477s;
        if (aVar != null) {
            aVar.onSkipSilenceEnabledChanged(zApplySkipSilenceEnabled);
        }
    }

    private long j(long j10) {
        while (!this.f21468j.isEmpty() && j10 >= ((h) this.f21468j.getFirst()).f21509d) {
            this.f21483y = (h) this.f21468j.remove();
        }
        h hVar = this.f21483y;
        long j11 = j10 - hVar.f21509d;
        if (hVar.f21506a.equals(z2.f25654e)) {
            return this.f21483y.f21508c + j11;
        }
        if (this.f21468j.isEmpty()) {
            return this.f21483y.f21508c + this.f21457b.getMediaDuration(j11);
        }
        h hVar2 = (h) this.f21468j.getFirst();
        return hVar2.f21508c - Util.getMediaDurationForPlayoutDuration(hVar2.f21509d - j10, this.f21483y.f21506a.f25656a);
    }

    private long k(long j10) {
        return j10 + this.f21479u.framesToDurationUs(this.f21457b.getSkippedOutputFrameCount());
    }

    private AudioTrack l(f fVar) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackBuildAudioTrack = fVar.buildAudioTrack(this.f21456a0, this.f21481w, this.X);
            o.b bVar = this.f21475q;
            if (bVar != null) {
                bVar.onExperimentalOffloadedPlayback(A(audioTrackBuildAudioTrack));
            }
            return audioTrackBuildAudioTrack;
        } catch (AudioSink.InitializationException e10) {
            AudioSink.a aVar = this.f21477s;
            if (aVar != null) {
                aVar.onAudioSinkError(e10);
            }
            throw e10;
        }
    }

    private AudioTrack m() throws AudioSink.InitializationException {
        try {
            return l((f) Assertions.checkNotNull(this.f21479u));
        } catch (AudioSink.InitializationException e10) {
            f fVar = this.f21479u;
            if (fVar.f21501h > 1000000) {
                f fVarCopyWithBufferSize = fVar.copyWithBufferSize(PlaybackException.CUSTOM_ERROR_CODE_BASE);
                try {
                    AudioTrack audioTrackL = l(fVarCopyWithBufferSize);
                    this.f21479u = fVarCopyWithBufferSize;
                    return audioTrackL;
                } catch (AudioSink.InitializationException e11) {
                    e10.addSuppressed(e11);
                    C();
                    throw e10;
                }
            }
            C();
            throw e10;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0029 -> B:5:0x0009). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean n() throws java.lang.Exception {
        /*
            r9 = this;
            int r0 = r9.S
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.S = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.S
            com.google.android.exoplayer2.audio.AudioProcessor[] r5 = r9.L
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.queueEndOfStream()
        L1f:
            r9.E(r7)
            boolean r0 = r4.isEnded()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.S
            int r0 = r0 + r1
            r9.S = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.P
            if (r0 == 0) goto L3b
            r9.R(r0, r7)
            java.nio.ByteBuffer r0 = r9.P
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.S = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.DefaultAudioSink.n():boolean");
    }

    private void o() {
        int i10 = 0;
        while (true) {
            AudioProcessor[] audioProcessorArr = this.L;
            if (i10 >= audioProcessorArr.length) {
                return;
            }
            AudioProcessor audioProcessor = audioProcessorArr[i10];
            audioProcessor.flush();
            this.M[i10] = audioProcessor.getOutput();
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AudioFormat p(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(i11).setEncoding(i12).build();
    }

    private z2 q() {
        return t().f21506a;
    }

    private static int r(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        Assertions.checkState(minBufferSize != -2);
        return minBufferSize;
    }

    private static int s(int i10, ByteBuffer byteBuffer) {
        switch (i10) {
            case 5:
            case 6:
            case 18:
                return Ac3Util.parseAc3SyncframeAudioSampleCount(byteBuffer);
            case 7:
            case 8:
                return DtsUtil.parseDtsAudioSampleCount(byteBuffer);
            case 9:
                int mpegAudioFrameSampleCount = MpegAudioUtil.parseMpegAudioFrameSampleCount(Util.getBigEndianInt(byteBuffer, byteBuffer.position()));
                if (mpegAudioFrameSampleCount != -1) {
                    return mpegAudioFrameSampleCount;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 13:
            default:
                throw new IllegalStateException("Unexpected audio encoding: " + i10);
            case 14:
                int iFindTrueHdSyncframeOffset = Ac3Util.findTrueHdSyncframeOffset(byteBuffer);
                if (iFindTrueHdSyncframeOffset == -1) {
                    return 0;
                }
                return Ac3Util.parseTrueHdSyncframeAudioSampleCount(byteBuffer, iFindTrueHdSyncframeOffset) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return Ac4Util.parseAc4SyncframeAudioSampleCount(byteBuffer);
        }
    }

    private h t() {
        h hVar = this.f21482x;
        return hVar != null ? hVar : !this.f21468j.isEmpty() ? (h) this.f21468j.getLast() : this.f21483y;
    }

    private int u(AudioFormat audioFormat, android.media.AudioAttributes audioAttributes) {
        int i10 = Util.f25287a;
        if (i10 >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (i10 == 30 && Util.f25290d.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long v() {
        f fVar = this.f21479u;
        return fVar.f21496c == 0 ? this.C / ((long) fVar.f21495b) : this.D;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long w() {
        f fVar = this.f21479u;
        return fVar.f21496c == 0 ? this.E / ((long) fVar.f21497d) : this.F;
    }

    private boolean x() throws AudioSink.InitializationException {
        u1 u1Var;
        if (!this.f21466h.isOpen()) {
            return false;
        }
        AudioTrack audioTrackM = m();
        this.f21480v = audioTrackM;
        if (A(audioTrackM)) {
            F(this.f21480v);
            if (this.f21470l != 3) {
                AudioTrack audioTrack = this.f21480v;
                Format format = this.f21479u.f21494a;
                audioTrack.setOffloadDelayPadding(format.C, format.D);
            }
        }
        int i10 = Util.f25287a;
        if (i10 >= 31 && (u1Var = this.f21476r) != null) {
            Api31.setLogSessionIdOnAudioTrack(this.f21480v, u1Var);
        }
        this.X = this.f21480v.getAudioSessionId();
        o oVar = this.f21467i;
        AudioTrack audioTrack2 = this.f21480v;
        f fVar = this.f21479u;
        oVar.setAudioTrack(audioTrack2, fVar.f21496c == 2, fVar.f21500g, fVar.f21497d, fVar.f21501h);
        K();
        int i11 = this.Y.f21601a;
        if (i11 != 0) {
            this.f21480v.attachAuxEffect(i11);
            this.f21480v.setAuxEffectSendLevel(this.Y.f21602b);
        }
        b bVar = this.Z;
        if (bVar != null && i10 >= 23) {
            Api23.setPreferredDeviceOnAudioTrack(this.f21480v, bVar);
        }
        this.I = true;
        return true;
    }

    private static boolean y(int i10) {
        return (Util.f25287a >= 24 && i10 == -6) || i10 == -32;
    }

    private boolean z() {
        return this.f21480v != null;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void configure(Format format, int i10, @Nullable int[] iArr) throws AudioSink.ConfigurationException {
        int i11;
        AudioProcessor[] audioProcessorArr;
        int i12;
        int iIntValue;
        int i13;
        int pcmFrameSize;
        int encoding;
        int i14;
        int i15;
        int bufferSizeInBytes;
        int[] iArr2;
        if ("audio/raw".equals(format.f21098m)) {
            Assertions.checkArgument(Util.isEncodingLinearPcm(format.B));
            int pcmFrameSize2 = Util.getPcmFrameSize(format.B, format.f21111z);
            AudioProcessor[] audioProcessorArr2 = P(format.B) ? this.f21465g : this.f21464f;
            this.f21463e.setTrimFrameCount(format.C, format.D);
            if (Util.f25287a < 21 && format.f21111z == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i16 = 0; i16 < 6; i16++) {
                    iArr2[i16] = i16;
                }
            } else {
                iArr2 = iArr;
            }
            this.f21461d.setChannelMap(iArr2);
            AudioProcessor.a aVar = new AudioProcessor.a(format.A, format.f21111z, format.B);
            for (AudioProcessor audioProcessor : audioProcessorArr2) {
                try {
                    AudioProcessor.a aVarConfigure = audioProcessor.configure(aVar);
                    if (audioProcessor.isActive()) {
                        aVar = aVarConfigure;
                    }
                } catch (AudioProcessor.UnhandledAudioFormatException e10) {
                    throw new AudioSink.ConfigurationException(e10, format);
                }
            }
            int i17 = aVar.f21449c;
            int i18 = aVar.f21447a;
            int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(aVar.f21448b);
            audioProcessorArr = audioProcessorArr2;
            pcmFrameSize = Util.getPcmFrameSize(i17, aVar.f21448b);
            encoding = i17;
            i12 = i18;
            iIntValue = audioTrackChannelConfig;
            i13 = pcmFrameSize2;
            i14 = 0;
        } else {
            AudioProcessor[] audioProcessorArr3 = new AudioProcessor[0];
            int i19 = format.A;
            if (Q(format, this.f21481w)) {
                i11 = 1;
                audioProcessorArr = audioProcessorArr3;
                i12 = i19;
                encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.f21098m), format.f21095j);
                i13 = -1;
                pcmFrameSize = -1;
                iIntValue = Util.getAudioTrackChannelConfig(format.f21111z);
            } else {
                Pair<Integer, Integer> encodingAndChannelConfigForPassthrough = this.f21455a.getEncodingAndChannelConfigForPassthrough(format);
                if (encodingAndChannelConfigForPassthrough == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + format, format);
                }
                int iIntValue2 = ((Integer) encodingAndChannelConfigForPassthrough.first).intValue();
                i11 = 2;
                audioProcessorArr = audioProcessorArr3;
                i12 = i19;
                iIntValue = ((Integer) encodingAndChannelConfigForPassthrough.second).intValue();
                i13 = -1;
                pcmFrameSize = -1;
                encoding = iIntValue2;
            }
            i14 = i11;
        }
        if (encoding == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i14 + ") for: " + format, format);
        }
        if (iIntValue == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i14 + ") for: " + format, format);
        }
        if (i10 != 0) {
            bufferSizeInBytes = i10;
            i15 = encoding;
        } else {
            i15 = encoding;
            bufferSizeInBytes = this.f21474p.getBufferSizeInBytes(r(i12, iIntValue, encoding), encoding, i14, pcmFrameSize, i12, this.f21469k ? 8.0d : 1.0d);
        }
        this.f21460c0 = false;
        f fVar = new f(format, i13, i14, pcmFrameSize, i12, iIntValue, i15, bufferSizeInBytes, audioProcessorArr);
        if (z()) {
            this.f21478t = fVar;
        } else {
            this.f21479u = fVar;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void disableTunneling() {
        if (this.f21456a0) {
            this.f21456a0 = false;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void enableTunnelingV21() {
        Assertions.checkState(Util.f25287a >= 21);
        Assertions.checkState(this.W);
        if (this.f21456a0) {
            return;
        }
        this.f21456a0 = true;
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void experimentalFlushWithoutAudioTrackRelease() {
        if (Util.f25287a < 25) {
            flush();
            return;
        }
        this.f21473o.clear();
        this.f21472n.clear();
        if (z()) {
            H();
            if (this.f21467i.isPlaying()) {
                this.f21480v.pause();
            }
            this.f21480v.flush();
            this.f21467i.reset();
            o oVar = this.f21467i;
            AudioTrack audioTrack = this.f21480v;
            f fVar = this.f21479u;
            oVar.setAudioTrack(audioTrack, fVar.f21496c == 2, fVar.f21500g, fVar.f21497d, fVar.f21501h);
            this.I = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void flush() {
        if (z()) {
            H();
            if (this.f21467i.isPlaying()) {
                this.f21480v.pause();
            }
            if (A(this.f21480v)) {
                ((k) Assertions.checkNotNull(this.f21471m)).unregister(this.f21480v);
            }
            if (Util.f25287a < 21 && !this.W) {
                this.X = 0;
            }
            f fVar = this.f21478t;
            if (fVar != null) {
                this.f21479u = fVar;
                this.f21478t = null;
            }
            this.f21467i.reset();
            G(this.f21480v, this.f21466h);
            this.f21480v = null;
        }
        this.f21473o.clear();
        this.f21472n.clear();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public AudioAttributes getAudioAttributes() {
        return this.f21481w;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public long getCurrentPositionUs(boolean z10) {
        if (!z() || this.I) {
            return Long.MIN_VALUE;
        }
        return k(j(Math.min(this.f21467i.getCurrentPositionUs(z10), this.f21479u.framesToDurationUs(w()))));
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public int getFormatSupport(Format format) {
        if (!"audio/raw".equals(format.f21098m)) {
            return ((this.f21460c0 || !Q(format, this.f21481w)) && !this.f21455a.isPassthroughPlaybackSupported(format)) ? 0 : 2;
        }
        if (Util.isEncodingLinearPcm(format.B)) {
            int i10 = format.B;
            return (i10 == 2 || (this.f21459c && i10 == 4)) ? 2 : 1;
        }
        Log.w("DefaultAudioSink", "Invalid PCM encoding: " + format.B);
        return 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public z2 getPlaybackParameters() {
        return this.f21469k ? this.f21484z : q();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean getSkipSilenceEnabled() {
        return t().f21507b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean handleBuffer(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        ByteBuffer byteBuffer2 = this.N;
        Assertions.checkArgument(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f21478t != null) {
            if (!n()) {
                return false;
            }
            if (this.f21478t.canReuseAudioTrack(this.f21479u)) {
                this.f21479u = this.f21478t;
                this.f21478t = null;
                if (A(this.f21480v) && this.f21470l != 3) {
                    if (this.f21480v.getPlayState() == 3) {
                        this.f21480v.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack = this.f21480v;
                    Format format = this.f21479u.f21494a;
                    audioTrack.setOffloadDelayPadding(format.C, format.D);
                    this.f21462d0 = true;
                }
            } else {
                D();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            i(j10);
        }
        if (!z()) {
            try {
                if (!x()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e10) {
                if (e10.isRecoverable) {
                    throw e10;
                }
                this.f21472n.throwExceptionIfDeadlineIsReached(e10);
                return false;
            }
        }
        this.f21472n.clear();
        if (this.I) {
            this.J = Math.max(0L, j10);
            this.H = false;
            this.I = false;
            if (this.f21469k && Util.f25287a >= 23) {
                J(this.f21484z);
            }
            i(j10);
            if (this.V) {
                play();
            }
        }
        if (!this.f21467i.mayHandleBuffer(w())) {
            return false;
        }
        if (this.N == null) {
            Assertions.checkArgument(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            f fVar = this.f21479u;
            if (fVar.f21496c != 0 && this.G == 0) {
                int iS = s(fVar.f21500g, byteBuffer);
                this.G = iS;
                if (iS == 0) {
                    return true;
                }
            }
            if (this.f21482x != null) {
                if (!n()) {
                    return false;
                }
                i(j10);
                this.f21482x = null;
            }
            long jInputFramesToDurationUs = this.J + this.f21479u.inputFramesToDurationUs(v() - this.f21463e.getTrimmedFrameCount());
            if (!this.H && Math.abs(jInputFramesToDurationUs - j10) > 200000) {
                this.f21477s.onAudioSinkError(new AudioSink.UnexpectedDiscontinuityException(j10, jInputFramesToDurationUs));
                this.H = true;
            }
            if (this.H) {
                if (!n()) {
                    return false;
                }
                long j11 = j10 - jInputFramesToDurationUs;
                this.J += j11;
                this.H = false;
                i(j10);
                AudioSink.a aVar = this.f21477s;
                if (aVar != null && j11 != 0) {
                    aVar.onPositionDiscontinuity();
                }
            }
            if (this.f21479u.f21496c == 0) {
                this.C += (long) byteBuffer.remaining();
            } else {
                this.D += ((long) this.G) * ((long) i10);
            }
            this.N = byteBuffer;
            this.O = i10;
        }
        E(j10);
        if (!this.N.hasRemaining()) {
            this.N = null;
            this.O = 0;
            return true;
        }
        if (!this.f21467i.isStalled(w())) {
            return false;
        }
        Log.w("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void handleDiscontinuity() {
        this.H = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean hasPendingData() {
        return z() && this.f21467i.hasPendingData(w());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean isEnded() {
        return !z() || (this.T && !hasPendingData());
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void pause() {
        this.V = false;
        if (z() && this.f21467i.pause()) {
            this.f21480v.pause();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void play() {
        this.V = true;
        if (z()) {
            this.f21467i.start();
            this.f21480v.play();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void playToEndOfStream() throws AudioSink.WriteException {
        if (!this.T && z() && n()) {
            D();
            this.T = true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void reset() {
        flush();
        for (AudioProcessor audioProcessor : this.f21464f) {
            audioProcessor.reset();
        }
        for (AudioProcessor audioProcessor2 : this.f21465g) {
            audioProcessor2.reset();
        }
        this.V = false;
        this.f21460c0 = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAudioAttributes(AudioAttributes audioAttributes) {
        if (this.f21481w.equals(audioAttributes)) {
            return;
        }
        this.f21481w = audioAttributes;
        if (this.f21456a0) {
            return;
        }
        flush();
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAudioSessionId(int i10) {
        if (this.X != i10) {
            this.X = i10;
            this.W = i10 != 0;
            flush();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setAuxEffectInfo(p pVar) {
        if (this.Y.equals(pVar)) {
            return;
        }
        int i10 = pVar.f21601a;
        float f10 = pVar.f21602b;
        AudioTrack audioTrack = this.f21480v;
        if (audioTrack != null) {
            if (this.Y.f21601a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f21480v.setAuxEffectSendLevel(f10);
            }
        }
        this.Y = pVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setListener(AudioSink.a aVar) {
        this.f21477s = aVar;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public /* bridge */ /* synthetic */ void setOutputStreamOffsetUs(long j10) {
        super.setOutputStreamOffsetUs(j10);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setPlaybackParameters(z2 z2Var) {
        z2 z2Var2 = new z2(Util.constrainValue(z2Var.f25656a, 0.1f, 8.0f), Util.constrainValue(z2Var.f25657b, 0.1f, 8.0f));
        if (!this.f21469k || Util.f25287a < 23) {
            I(z2Var2, getSkipSilenceEnabled());
        } else {
            J(z2Var2);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setPlayerId(@Nullable u1 u1Var) {
        this.f21476r = u1Var;
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    @RequiresApi(23)
    public void setPreferredDevice(@Nullable AudioDeviceInfo audioDeviceInfo) {
        b bVar = audioDeviceInfo == null ? null : new b(audioDeviceInfo);
        this.Z = bVar;
        AudioTrack audioTrack = this.f21480v;
        if (audioTrack != null) {
            Api23.setPreferredDeviceOnAudioTrack(audioTrack, bVar);
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setSkipSilenceEnabled(boolean z10) {
        I(q(), z10);
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public void setVolume(float f10) {
        if (this.K != f10) {
            this.K = f10;
            K();
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioSink
    public boolean supportsFormat(Format format) {
        return getFormatSupport(format) != 0;
    }

    @Deprecated
    public DefaultAudioSink(@Nullable AudioCapabilities audioCapabilities, AudioProcessor[] audioProcessorArr) {
        this(new e().setAudioCapabilities((AudioCapabilities) MoreObjects.firstNonNull(audioCapabilities, AudioCapabilities.f21439c)).setAudioProcessors(audioProcessorArr));
    }

    @Deprecated
    public DefaultAudioSink(@Nullable AudioCapabilities audioCapabilities, AudioProcessor[] audioProcessorArr, boolean z10) {
        this(new e().setAudioCapabilities((AudioCapabilities) MoreObjects.firstNonNull(audioCapabilities, AudioCapabilities.f21439c)).setAudioProcessors(audioProcessorArr).setEnableFloatOutput(z10));
    }

    @Deprecated
    public DefaultAudioSink(@Nullable AudioCapabilities audioCapabilities, c cVar, boolean z10, boolean z11, int i10) {
        this(new e().setAudioCapabilities((AudioCapabilities) MoreObjects.firstNonNull(audioCapabilities, AudioCapabilities.f21439c)).setAudioProcessorChain(cVar).setEnableFloatOutput(z10).setEnableAudioTrackPlaybackParams(z11).setOffloadMode(i10));
    }

    private DefaultAudioSink(e eVar) {
        this.f21455a = eVar.f21487a;
        com.google.android.exoplayer2.audio.b bVar = eVar.f21488b;
        this.f21457b = bVar;
        int i10 = Util.f25287a;
        this.f21459c = i10 >= 21 && eVar.f21489c;
        this.f21469k = i10 >= 23 && eVar.f21490d;
        this.f21470l = i10 >= 29 ? eVar.f21491e : 0;
        this.f21474p = eVar.f21492f;
        com.google.android.exoplayer2.util.c cVar = new com.google.android.exoplayer2.util.c(com.google.android.exoplayer2.util.b.f25307a);
        this.f21466h = cVar;
        cVar.open();
        this.f21467i = new o(new j());
        r rVar = new r();
        this.f21461d = rVar;
        z zVar = new z();
        this.f21463e = zVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new v(), rVar, zVar);
        Collections.addAll(arrayList, bVar.getAudioProcessors());
        this.f21464f = (AudioProcessor[]) arrayList.toArray(new AudioProcessor[0]);
        this.f21465g = new AudioProcessor[]{new u()};
        this.K = 1.0f;
        this.f21481w = AudioAttributes.f21425h;
        this.X = 0;
        this.Y = new p(0, 0.0f);
        z2 z2Var = z2.f25654e;
        this.f21483y = new h(z2Var, false, 0L, 0L);
        this.f21484z = z2Var;
        this.S = -1;
        this.L = new AudioProcessor[0];
        this.M = new ByteBuffer[0];
        this.f21468j = new ArrayDeque();
        this.f21472n = new i(100L);
        this.f21473o = new i(100L);
        this.f21475q = eVar.f21493g;
    }
}
