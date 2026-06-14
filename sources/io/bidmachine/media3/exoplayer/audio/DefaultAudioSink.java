package io.bidmachine.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.PlaybackException;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.z5;
import io.bidmachine.media3.common.AudioAttributes;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.PlaybackParameters;
import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.audio.AudioCapabilitiesReceiver;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.audio.q;
import io.bidmachine.media3.exoplayer.audio.x;
import io.bidmachine.media3.extractor.Ac3Util;
import io.bidmachine.media3.extractor.Ac4Util;
import io.bidmachine.media3.extractor.DtsUtil;
import io.bidmachine.media3.extractor.MpegAudioUtil;
import io.bidmachine.media3.extractor.OpusUtil;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public final class DefaultAudioSink implements AudioSink {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static boolean f58738l0 = false;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final Object f58739m0 = new Object();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static ScheduledExecutorService f58740n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static int f58741o0;
    private j A;
    private AudioAttributes B;
    private i C;
    private i D;
    private PlaybackParameters E;
    private boolean F;
    private ByteBuffer G;
    private int H;
    private long I;
    private long J;
    private long K;
    private long L;
    private int M;
    private boolean N;
    private boolean O;
    private long P;
    private float Q;
    private ByteBuffer R;
    private int S;
    private ByteBuffer T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58742a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private io.bidmachine.media3.common.d f58743a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.audio.e f58744b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private io.bidmachine.media3.exoplayer.audio.a f58745b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f58746c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f58747c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f58748d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private long f58749d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c0 f58750e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private long f58751e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ImmutableList f58752f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f58753f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ImmutableList f58754g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private boolean f58755g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q f58756h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Looper f58757h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ArrayDeque f58758i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private long f58759i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f58760j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private long f58761j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f58762k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private Handler f58763k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private m f58764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final k f58765m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k f58766n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d f58767o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b f58768p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ExoPlayer.a f58769q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e f58770r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private b2 f58771s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private AudioSink.b f58772t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private g f58773u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f58774v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private io.bidmachine.media3.common.audio.d f58775w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AudioTrack f58776x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AudioCapabilities f58777y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AudioCapabilitiesReceiver f58778z;

    @RequiresApi(23)
    private static final class Api23 {
        public static long getAudioTrackBufferSizeUs(AudioTrack audioTrack, g gVar) {
            return gVar.f58793c == 0 ? gVar.framesToDurationUs(audioTrack.getBufferSizeInFrames()) : Util.scaleLargeValue(audioTrack.getBufferSizeInFrames(), 1000000L, x.c(gVar.f58797g), RoundingMode.DOWN);
        }

        public static void setPreferredDeviceOnAudioTrack(AudioTrack audioTrack, @Nullable io.bidmachine.media3.exoplayer.audio.a aVar) {
            audioTrack.setPreferredDevice(aVar == null ? null : aVar.f58823a);
        }
    }

    @RequiresApi(31)
    private static final class Api31 {
        public static void setLogSessionIdOnAudioTrack(AudioTrack audioTrack, b2 b2Var) {
            LogSessionId logSessionId = b2Var.getLogSessionId();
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

    public interface b {
        io.bidmachine.media3.exoplayer.audio.b getAudioOffloadSupport(Format format, AudioAttributes audioAttributes);
    }

    public interface c extends io.bidmachine.media3.common.audio.e {
        @Override // io.bidmachine.media3.common.audio.e
        /* synthetic */ PlaybackParameters applyPlaybackParameters(PlaybackParameters playbackParameters);

        @Override // io.bidmachine.media3.common.audio.e
        /* synthetic */ boolean applySkipSilenceEnabled(boolean z10);

        @Override // io.bidmachine.media3.common.audio.e
        /* synthetic */ AudioProcessor[] getAudioProcessors();

        @Override // io.bidmachine.media3.common.audio.e
        /* synthetic */ long getMediaDuration(long j10);

        @Override // io.bidmachine.media3.common.audio.e
        /* synthetic */ long getSkippedOutputFrameCount();
    }

    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f58779a = new x.a().build();

        int getBufferSizeInBytes(int i10, int i11, int i12, int i13, int i14, int i15, double d10);
    }

    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f58780a = new y();

        AudioTrack getAudioTrack(AudioSink.a aVar, AudioAttributes audioAttributes, int i10);
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Format f58791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f58794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f58795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f58796f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f58797g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f58798h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final io.bidmachine.media3.common.audio.d f58799i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f58800j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f58801k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f58802l;

        public g(Format format, int i10, int i11, int i12, int i13, int i14, int i15, int i16, io.bidmachine.media3.common.audio.d dVar, boolean z10, boolean z11, boolean z12) {
            this.f58791a = format;
            this.f58792b = i10;
            this.f58793c = i11;
            this.f58794d = i12;
            this.f58795e = i13;
            this.f58796f = i14;
            this.f58797g = i15;
            this.f58798h = i16;
            this.f58799i = dVar;
            this.f58800j = z10;
            this.f58801k = z11;
            this.f58802l = z12;
        }

        public AudioSink.a buildAudioTrackConfig() {
            return new AudioSink.a(this.f58797g, this.f58795e, this.f58796f, this.f58802l, this.f58793c == 1, this.f58798h);
        }

        public boolean canReuseAudioTrack(g gVar) {
            return gVar.f58793c == this.f58793c && gVar.f58797g == this.f58797g && gVar.f58795e == this.f58795e && gVar.f58796f == this.f58796f && gVar.f58794d == this.f58794d && gVar.f58800j == this.f58800j && gVar.f58801k == this.f58801k;
        }

        public g copyWithBufferSize(int i10) {
            return new g(this.f58791a, this.f58792b, this.f58793c, this.f58794d, this.f58795e, this.f58796f, this.f58797g, i10, this.f58799i, this.f58800j, this.f58801k, this.f58802l);
        }

        public long framesToDurationUs(long j10) {
            return Util.sampleCountToDurationUs(j10, this.f58795e);
        }

        public long inputFramesToDurationUs(long j10) {
            return Util.sampleCountToDurationUs(j10, this.f58791a.F);
        }

        public boolean outputModeIsOffload() {
            return this.f58793c == 1;
        }
    }

    public static class h implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioProcessor[] f58803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a0 f58804b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.bidmachine.media3.common.audio.g f58805c;

        public h(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new a0(), new io.bidmachine.media3.common.audio.g());
        }

        @Override // io.bidmachine.media3.exoplayer.audio.DefaultAudioSink.c, io.bidmachine.media3.common.audio.e
        public PlaybackParameters applyPlaybackParameters(PlaybackParameters playbackParameters) {
            this.f58805c.setSpeed(playbackParameters.f57594a);
            this.f58805c.setPitch(playbackParameters.f57595b);
            return playbackParameters;
        }

        @Override // io.bidmachine.media3.exoplayer.audio.DefaultAudioSink.c, io.bidmachine.media3.common.audio.e
        public boolean applySkipSilenceEnabled(boolean z10) {
            this.f58804b.setEnabled(z10);
            return z10;
        }

        @Override // io.bidmachine.media3.exoplayer.audio.DefaultAudioSink.c, io.bidmachine.media3.common.audio.e
        public AudioProcessor[] getAudioProcessors() {
            return this.f58803a;
        }

        @Override // io.bidmachine.media3.exoplayer.audio.DefaultAudioSink.c, io.bidmachine.media3.common.audio.e
        public long getMediaDuration(long j10) {
            return this.f58805c.isActive() ? this.f58805c.getMediaDuration(j10) : j10;
        }

        @Override // io.bidmachine.media3.exoplayer.audio.DefaultAudioSink.c, io.bidmachine.media3.common.audio.e
        public long getSkippedOutputFrameCount() {
            return this.f58804b.getSkippedFrames();
        }

        public h(AudioProcessor[] audioProcessorArr, a0 a0Var, io.bidmachine.media3.common.audio.g gVar) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f58803a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f58804b = a0Var;
            this.f58805c = gVar;
            audioProcessorArr2[audioProcessorArr.length] = a0Var;
            audioProcessorArr2[audioProcessorArr.length + 1] = gVar;
        }
    }

    private static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PlaybackParameters f58806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f58807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f58808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f58809d;

        private i(PlaybackParameters playbackParameters, long j10, long j11) {
            this.f58806a = playbackParameters;
            this.f58807b = j10;
            this.f58808c = j11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f58810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioCapabilitiesReceiver f58811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AudioRouting.OnRoutingChangedListener f58812c = new AudioRouting.OnRoutingChangedListener() { // from class: io.bidmachine.media3.exoplayer.audio.w
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.f58933a.b(audioRouting);
            }
        };

        public j(AudioTrack audioTrack, AudioCapabilitiesReceiver audioCapabilitiesReceiver) {
            this.f58810a = audioTrack;
            this.f58811b = audioCapabilitiesReceiver;
            audioTrack.addOnRoutingChangedListener(this.f58812c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(AudioRouting audioRouting) {
            AudioDeviceInfo routedDevice;
            if (this.f58812c == null || (routedDevice = audioRouting.getRoutedDevice()) == null) {
                return;
            }
            this.f58811b.setRoutedDevice(routedDevice);
        }

        public void release() {
            this.f58810a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) Assertions.checkNotNull(this.f58812c));
            this.f58812c = null;
        }
    }

    private static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Exception f58813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f58814b = -9223372036854775807L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f58815c = -9223372036854775807L;

        public void clear() {
            this.f58813a = null;
            this.f58814b = -9223372036854775807L;
            this.f58815c = -9223372036854775807L;
        }

        public boolean shouldWaitBeforeRetry() {
            if (this.f58813a == null) {
                return false;
            }
            return DefaultAudioSink.y() || SystemClock.elapsedRealtime() < this.f58815c;
        }

        public void throwExceptionIfDeadlineIsReached(Exception exc) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f58813a == null) {
                this.f58813a = exc;
            }
            if (this.f58814b == -9223372036854775807L && !DefaultAudioSink.y()) {
                this.f58814b = 200 + jElapsedRealtime;
            }
            long j10 = this.f58814b;
            if (j10 == -9223372036854775807L || jElapsedRealtime < j10) {
                this.f58815c = jElapsedRealtime + 50;
                return;
            }
            Exception exc2 = this.f58813a;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = this.f58813a;
            clear();
            throw exc3;
        }
    }

    private final class l implements q.a {
        private l() {
        }

        @Override // io.bidmachine.media3.exoplayer.audio.q.a
        public void onInvalidLatency(long j10) {
            Log.w("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j10);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.q.a
        public void onPositionAdvancing(long j10) {
            if (DefaultAudioSink.this.f58772t != null) {
                DefaultAudioSink.this.f58772t.onPositionAdvancing(j10);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.audio.q.a
        public void onPositionFramesMismatch(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + DefaultAudioSink.this.v() + ", " + DefaultAudioSink.this.w();
            if (DefaultAudioSink.f58738l0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.w("DefaultAudioSink", str);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.q.a
        public void onSystemTimeUsMismatch(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + DefaultAudioSink.this.v() + ", " + DefaultAudioSink.this.w();
            if (DefaultAudioSink.f58738l0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            Log.w("DefaultAudioSink", str);
        }

        @Override // io.bidmachine.media3.exoplayer.audio.q.a
        public void onUnderrun(int i10, long j10) {
            if (DefaultAudioSink.this.f58772t != null) {
                DefaultAudioSink.this.f58772t.onUnderrun(i10, j10, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f58751e0);
            }
        }
    }

    private final class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f58817a = new Handler(Looper.myLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack$StreamEventCallback f58818b;

        class a extends AudioTrack$StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ DefaultAudioSink f58820a;

            a(DefaultAudioSink defaultAudioSink) {
                this.f58820a = defaultAudioSink;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                if (audioTrack.equals(DefaultAudioSink.this.f58776x) && DefaultAudioSink.this.f58772t != null && DefaultAudioSink.this.X) {
                    DefaultAudioSink.this.f58772t.onOffloadBufferEmptying();
                }
            }

            public void onPresentationEnded(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f58776x)) {
                    DefaultAudioSink.this.W = true;
                }
            }

            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f58776x) && DefaultAudioSink.this.f58772t != null && DefaultAudioSink.this.X) {
                    DefaultAudioSink.this.f58772t.onOffloadBufferEmptying();
                }
            }
        }

        public m() {
            this.f58818b = new a(DefaultAudioSink.this);
        }

        public void register(AudioTrack audioTrack) {
            Handler handler = this.f58817a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new androidx.emoji2.text.a(handler), this.f58818b);
        }

        public void unregister(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f58818b);
            this.f58817a.removeCallbacksAndMessages(null);
        }
    }

    private static boolean A(int i10) {
        return (Util.f58026a >= 24 && i10 == -6) || i10 == -32;
    }

    private boolean B() {
        return this.f58776x != null;
    }

    private static boolean C(AudioTrack audioTrack) {
        return Util.f58026a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E(AudioTrack audioTrack, final AudioSink.b bVar, Handler handler, final AudioSink.a aVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (bVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.onAudioTrackReleased(aVar);
                    }
                });
            }
            synchronized (f58739m0) {
                try {
                    int i10 = f58741o0 - 1;
                    f58741o0 = i10;
                    if (i10 == 0) {
                        f58740n0.shutdown();
                        f58740n0 = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            if (bVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        bVar.onAudioTrackReleased(aVar);
                    }
                });
            }
            synchronized (f58739m0) {
                try {
                    int i11 = f58741o0 - 1;
                    f58741o0 = i11;
                    if (i11 == 0) {
                        f58740n0.shutdown();
                        f58740n0 = null;
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    private void F() {
        if (this.f58774v.outputModeIsOffload()) {
            this.f58753f0 = true;
        }
    }

    private ByteBuffer G(ByteBuffer byteBuffer) {
        if (this.f58774v.f58793c != 0) {
            return byteBuffer;
        }
        int iDurationUsToSampleCount = (int) Util.durationUsToSampleCount(Util.msToUs(20L), this.f58774v.f58795e);
        long jW = w();
        if (jW >= iDurationUsToSampleCount) {
            return byteBuffer;
        }
        g gVar = this.f58774v;
        return PcmAudioUtil.rampUpVolume(byteBuffer, gVar.f58797g, gVar.f58794d, (int) jW, iDurationUsToSampleCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        if (this.f58761j0 >= 300000) {
            this.f58772t.onSilenceSkipped();
            this.f58761j0 = 0L;
        }
    }

    private void I() {
        if (this.f58778z == null && this.f58742a != null) {
            this.f58757h0 = Looper.myLooper();
            AudioCapabilitiesReceiver audioCapabilitiesReceiver = new AudioCapabilitiesReceiver(this.f58742a, new AudioCapabilitiesReceiver.e() { // from class: io.bidmachine.media3.exoplayer.audio.t
                @Override // io.bidmachine.media3.exoplayer.audio.AudioCapabilitiesReceiver.e
                public final void onAudioCapabilitiesChanged(AudioCapabilities audioCapabilities) {
                    this.f58929a.onAudioCapabilitiesChanged(audioCapabilities);
                }
            }, this.B, this.f58745b0);
            this.f58778z = audioCapabilitiesReceiver;
            this.f58777y = audioCapabilitiesReceiver.register();
        }
        Assertions.checkNotNull(this.f58777y);
    }

    private void J() {
        if (this.V) {
            return;
        }
        this.V = true;
        this.f58756h.handleEndOfStream(w());
        if (C(this.f58776x)) {
            this.W = false;
        }
        this.f58776x.stop();
        this.H = 0;
    }

    private void K(long j10) throws Exception {
        r(j10);
        if (this.T != null) {
            return;
        }
        if (!this.f58775w.isOperational()) {
            ByteBuffer byteBuffer = this.R;
            if (byteBuffer != null) {
                Q(byteBuffer);
                r(j10);
                return;
            }
            return;
        }
        while (!this.f58775w.isEnded()) {
            do {
                ByteBuffer output = this.f58775w.getOutput();
                if (output.hasRemaining()) {
                    Q(output);
                    r(j10);
                } else {
                    ByteBuffer byteBuffer2 = this.R;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f58775w.queueInput(this.R);
                    }
                }
            } while (this.T == null);
            return;
        }
    }

    private void L(AudioTrack audioTrack) {
        if (this.f58764l == null) {
            this.f58764l = new m();
        }
        this.f58764l.register(audioTrack);
    }

    private static void M(final AudioTrack audioTrack, final AudioSink.b bVar, final AudioSink.a aVar) {
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f58739m0) {
            try {
                if (f58740n0 == null) {
                    f58740n0 = Util.newSingleThreadScheduledExecutor("ExoPlayer:AudioTrackReleaseThread");
                }
                f58741o0++;
                f58740n0.schedule(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultAudioSink.E(audioTrack, bVar, handler, aVar);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void N() {
        this.I = 0L;
        this.J = 0L;
        this.K = 0L;
        this.L = 0L;
        this.f58755g0 = false;
        this.M = 0;
        this.D = new i(this.E, 0L, 0L);
        this.P = 0L;
        this.C = null;
        this.f58758i.clear();
        this.R = null;
        this.S = 0;
        this.T = null;
        this.V = false;
        this.U = false;
        this.W = false;
        this.G = null;
        this.H = 0;
        this.f58750e.resetTrimmedFrameCount();
        S();
    }

    private void O(PlaybackParameters playbackParameters) {
        i iVar = new i(playbackParameters, -9223372036854775807L, -9223372036854775807L);
        if (B()) {
            this.C = iVar;
        } else {
            this.D = iVar;
        }
    }

    private void P() {
        if (B()) {
            try {
                this.f58776x.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.E.f57594a).setPitch(this.E.f57595b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                Log.w("DefaultAudioSink", "Failed to set playback params", e10);
            }
            PlaybackParameters playbackParameters = new PlaybackParameters(this.f58776x.getPlaybackParams().getSpeed(), this.f58776x.getPlaybackParams().getPitch());
            this.E = playbackParameters;
            this.f58756h.setAudioTrackPlaybackSpeed(playbackParameters.f57594a);
        }
    }

    private void Q(ByteBuffer byteBuffer) {
        Assertions.checkState(this.T == null);
        if (byteBuffer.hasRemaining()) {
            this.T = G(byteBuffer);
        }
    }

    private void R() {
        if (B()) {
            this.f58776x.setVolume(this.Q);
        }
    }

    private void S() {
        io.bidmachine.media3.common.audio.d dVar = this.f58774v.f58799i;
        this.f58775w = dVar;
        dVar.flush();
    }

    private boolean T() {
        if (!this.f58747c0) {
            g gVar = this.f58774v;
            if (gVar.f58793c == 0 && !U(gVar.f58791a.G)) {
                return true;
            }
        }
        return false;
    }

    private boolean U(int i10) {
        return this.f58746c && Util.isEncodingHighResolutionPcm(i10);
    }

    private boolean V() {
        g gVar = this.f58774v;
        return gVar != null && gVar.f58800j && Util.f58026a >= 23;
    }

    private static int W(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    private int X(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (Util.f58026a >= 26) {
            return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
        }
        if (this.G == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.G = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.G.putInt(1431633921);
        }
        if (this.H == 0) {
            this.G.putInt(4, i10);
            this.G.putLong(8, j10 * 1000);
            this.G.position(0);
            this.H = i10;
        }
        int iRemaining = this.G.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.G, iRemaining, 1);
            if (iWrite < 0) {
                this.H = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iW = W(audioTrack, byteBuffer, i10);
        if (iW < 0) {
            this.H = 0;
            return iW;
        }
        this.H -= iW;
        return iW;
    }

    private void l(long j10) {
        PlaybackParameters playbackParametersApplyPlaybackParameters;
        if (V()) {
            playbackParametersApplyPlaybackParameters = PlaybackParameters.f57591d;
        } else {
            playbackParametersApplyPlaybackParameters = T() ? this.f58744b.applyPlaybackParameters(this.E) : PlaybackParameters.f57591d;
            this.E = playbackParametersApplyPlaybackParameters;
        }
        PlaybackParameters playbackParameters = playbackParametersApplyPlaybackParameters;
        this.F = T() ? this.f58744b.applySkipSilenceEnabled(this.F) : false;
        this.f58758i.add(new i(playbackParameters, Math.max(0L, j10), this.f58774v.framesToDurationUs(w())));
        S();
        AudioSink.b bVar = this.f58772t;
        if (bVar != null) {
            bVar.onSkipSilenceEnabledChanged(this.F);
        }
    }

    private long m(long j10) {
        while (!this.f58758i.isEmpty() && j10 >= ((i) this.f58758i.getFirst()).f58808c) {
            this.D = (i) this.f58758i.remove();
        }
        i iVar = this.D;
        long j11 = j10 - iVar.f58808c;
        long mediaDurationForPlayoutDuration = Util.getMediaDurationForPlayoutDuration(j11, iVar.f58806a.f57594a);
        if (!this.f58758i.isEmpty()) {
            i iVar2 = this.D;
            return iVar2.f58807b + mediaDurationForPlayoutDuration + iVar2.f58809d;
        }
        long mediaDuration = this.f58744b.getMediaDuration(j11);
        i iVar3 = this.D;
        long j12 = iVar3.f58807b + mediaDuration;
        iVar3.f58809d = mediaDuration - mediaDurationForPlayoutDuration;
        return j12;
    }

    private long n(long j10) {
        long skippedOutputFrameCount = this.f58744b.getSkippedOutputFrameCount();
        long jFramesToDurationUs = j10 + this.f58774v.framesToDurationUs(skippedOutputFrameCount);
        long j11 = this.f58759i0;
        if (skippedOutputFrameCount > j11) {
            long jFramesToDurationUs2 = this.f58774v.framesToDurationUs(skippedOutputFrameCount - j11);
            this.f58759i0 = skippedOutputFrameCount;
            x(jFramesToDurationUs2);
        }
        return jFramesToDurationUs;
    }

    private AudioTrack o(AudioSink.a aVar, AudioAttributes audioAttributes, int i10, Format format) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrack = this.f58770r.getAudioTrack(aVar, audioAttributes, i10);
            int state = audioTrack.getState();
            if (state == 1) {
                return audioTrack;
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new AudioSink.InitializationException(state, aVar.f58731b, aVar.f58732c, aVar.f58730a, format, aVar.f58734e, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e10) {
            throw new AudioSink.InitializationException(0, aVar.f58731b, aVar.f58732c, aVar.f58730a, format, aVar.f58734e, e10);
        }
    }

    private AudioTrack p(g gVar) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackO = o(gVar.buildAudioTrackConfig(), this.B, this.Z, gVar.f58791a);
            ExoPlayer.a aVar = this.f58769q;
            if (aVar != null) {
                aVar.onOffloadedPlayback(C(audioTrackO));
            }
            return audioTrackO;
        } catch (AudioSink.InitializationException e10) {
            AudioSink.b bVar = this.f58772t;
            if (bVar != null) {
                bVar.onAudioSinkError(e10);
            }
            throw e10;
        }
    }

    private AudioTrack q() throws AudioSink.InitializationException {
        try {
            return p((g) Assertions.checkNotNull(this.f58774v));
        } catch (AudioSink.InitializationException e10) {
            g gVar = this.f58774v;
            if (gVar.f58798h > 1000000) {
                g gVarCopyWithBufferSize = gVar.copyWithBufferSize(PlaybackException.CUSTOM_ERROR_CODE_BASE);
                try {
                    AudioTrack audioTrackP = p(gVarCopyWithBufferSize);
                    this.f58774v = gVarCopyWithBufferSize;
                    return audioTrackP;
                } catch (AudioSink.InitializationException e11) {
                    e10.addSuppressed(e11);
                    F();
                    throw e10;
                }
            }
            F();
            throw e10;
        }
    }

    private void r(long j10) throws Exception {
        int iW;
        AudioSink.b bVar;
        if (this.T == null || this.f58766n.shouldWaitBeforeRetry()) {
            return;
        }
        int iRemaining = this.T.remaining();
        if (this.f58747c0) {
            Assertions.checkState(j10 != -9223372036854775807L);
            if (j10 == Long.MIN_VALUE) {
                j10 = this.f58749d0;
            } else {
                this.f58749d0 = j10;
            }
            iW = X(this.f58776x, this.T, iRemaining, j10);
        } else {
            iW = W(this.f58776x, this.T, iRemaining);
        }
        this.f58751e0 = SystemClock.elapsedRealtime();
        if (iW < 0) {
            if (A(iW)) {
                if (w() > 0) {
                    z = true;
                } else if (C(this.f58776x)) {
                    F();
                    z = true;
                }
            }
            AudioSink.WriteException writeException = new AudioSink.WriteException(iW, this.f58774v.f58791a, z);
            AudioSink.b bVar2 = this.f58772t;
            if (bVar2 != null) {
                bVar2.onAudioSinkError(writeException);
            }
            if (!writeException.isRecoverable || this.f58742a == null) {
                this.f58766n.throwExceptionIfDeadlineIsReached(writeException);
                return;
            } else {
                this.f58777y = AudioCapabilities.f58706c;
                throw writeException;
            }
        }
        this.f58766n.clear();
        if (C(this.f58776x)) {
            if (this.L > 0) {
                this.f58755g0 = false;
            }
            if (this.X && (bVar = this.f58772t) != null && iW < iRemaining && !this.f58755g0) {
                bVar.onOffloadBufferFull();
            }
        }
        int i10 = this.f58774v.f58793c;
        if (i10 == 0) {
            this.K += (long) iW;
        }
        if (iW == iRemaining) {
            if (i10 != 0) {
                Assertions.checkState(this.T == this.R);
                this.L += ((long) this.M) * ((long) this.S);
            }
            this.T = null;
        }
    }

    private boolean s() throws Exception {
        if (!this.f58775w.isOperational()) {
            r(Long.MIN_VALUE);
            return this.T == null;
        }
        this.f58775w.queueEndOfStream();
        K(Long.MIN_VALUE);
        if (!this.f58775w.isEnded()) {
            return false;
        }
        ByteBuffer byteBuffer = this.T;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    private static int t(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        Assertions.checkState(minBufferSize != -2);
        return minBufferSize;
    }

    private static int u(int i10, ByteBuffer byteBuffer) {
        if (i10 == 20) {
            return OpusUtil.parseOggPacketAudioSampleCount(byteBuffer);
        }
        if (i10 != 30) {
            switch (i10) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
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
                default:
                    switch (i10) {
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
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException("Unexpected audio encoding: " + i10);
                    }
                    break;
            }
            return Ac3Util.parseAc3SyncframeAudioSampleCount(byteBuffer);
        }
        return DtsUtil.parseDtsAudioSampleCount(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long v() {
        g gVar = this.f58774v;
        return gVar.f58793c == 0 ? this.I / ((long) gVar.f58792b) : this.J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long w() {
        return this.f58774v.f58793c == 0 ? Util.ceilDivide(this.K, r0.f58794d) : this.L;
    }

    private void x(long j10) {
        this.f58761j0 += j10;
        if (this.f58763k0 == null) {
            this.f58763k0 = new Handler(Looper.myLooper());
        }
        this.f58763k0.removeCallbacksAndMessages(null);
        this.f58763k0.postDelayed(new Runnable() { // from class: io.bidmachine.media3.exoplayer.audio.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f58930a.H();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean y() {
        boolean z10;
        synchronized (f58739m0) {
            z10 = f58741o0 > 0;
        }
        return z10;
    }

    private boolean z() throws AudioSink.InitializationException {
        AudioCapabilitiesReceiver audioCapabilitiesReceiver;
        b2 b2Var;
        if (this.f58765m.shouldWaitBeforeRetry()) {
            return false;
        }
        AudioTrack audioTrackQ = q();
        this.f58776x = audioTrackQ;
        if (C(audioTrackQ)) {
            L(this.f58776x);
            g gVar = this.f58774v;
            if (gVar.f58801k) {
                AudioTrack audioTrack = this.f58776x;
                Format format = gVar.f58791a;
                audioTrack.setOffloadDelayPadding(format.H, format.I);
            }
        }
        int i10 = Util.f58026a;
        if (i10 >= 31 && (b2Var = this.f58771s) != null) {
            Api31.setLogSessionIdOnAudioTrack(this.f58776x, b2Var);
        }
        this.Z = this.f58776x.getAudioSessionId();
        q qVar = this.f58756h;
        AudioTrack audioTrack2 = this.f58776x;
        g gVar2 = this.f58774v;
        qVar.setAudioTrack(audioTrack2, gVar2.f58793c == 2, gVar2.f58797g, gVar2.f58794d, gVar2.f58798h);
        R();
        int i11 = this.f58743a0.f57895a;
        if (i11 != 0) {
            this.f58776x.attachAuxEffect(i11);
            this.f58776x.setAuxEffectSendLevel(this.f58743a0.f57896b);
        }
        io.bidmachine.media3.exoplayer.audio.a aVar = this.f58745b0;
        if (aVar != null && i10 >= 23) {
            Api23.setPreferredDeviceOnAudioTrack(this.f58776x, aVar);
            AudioCapabilitiesReceiver audioCapabilitiesReceiver2 = this.f58778z;
            if (audioCapabilitiesReceiver2 != null) {
                audioCapabilitiesReceiver2.setRoutedDevice(this.f58745b0.f58823a);
            }
        }
        if (i10 >= 24 && (audioCapabilitiesReceiver = this.f58778z) != null) {
            this.A = new j(this.f58776x, audioCapabilitiesReceiver);
        }
        this.O = true;
        AudioSink.b bVar = this.f58772t;
        if (bVar != null) {
            bVar.onAudioTrackInitialized(this.f58774v.buildAudioTrackConfig());
        }
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void configure(Format format, int i10, @Nullable int[] iArr) throws AudioSink.ConfigurationException {
        io.bidmachine.media3.common.audio.d dVar;
        int pcmFrameSize;
        int pcmFrameSize2;
        boolean z10;
        int i11;
        int iIntValue;
        int i12;
        boolean z11;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int bufferSizeInBytes;
        I();
        if ("audio/raw".equals(format.f57309o)) {
            Assertions.checkArgument(Util.isEncodingLinearPcm(format.G));
            pcmFrameSize = Util.getPcmFrameSize(format.G, format.E);
            ImmutableList.a aVar = new ImmutableList.a();
            if (U(format.G)) {
                aVar.addAll((Iterable<Object>) this.f58754g);
            } else {
                aVar.addAll((Iterable<Object>) this.f58752f);
                aVar.add((Object[]) this.f58744b.getAudioProcessors());
            }
            io.bidmachine.media3.common.audio.d dVar2 = new io.bidmachine.media3.common.audio.d(aVar.build());
            if (dVar2.equals(this.f58775w)) {
                dVar2 = this.f58775w;
            }
            this.f58750e.setTrimFrameCount(format.H, format.I);
            this.f58748d.setChannelMap(iArr);
            try {
                AudioProcessor.a aVarConfigure = dVar2.configure(new AudioProcessor.a(format));
                int i18 = aVarConfigure.f57805c;
                int i19 = aVarConfigure.f57803a;
                int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(aVarConfigure.f57804b);
                i13 = 0;
                z10 = false;
                pcmFrameSize2 = Util.getPcmFrameSize(i18, aVarConfigure.f57804b);
                dVar = dVar2;
                i11 = i19;
                iIntValue = audioTrackChannelConfig;
                z11 = this.f58760j;
                i12 = i18;
            } catch (AudioProcessor.UnhandledAudioFormatException e10) {
                throw new AudioSink.ConfigurationException(e10, format);
            }
        } else {
            io.bidmachine.media3.common.audio.d dVar3 = new io.bidmachine.media3.common.audio.d(ImmutableList.of());
            int i20 = format.F;
            io.bidmachine.media3.exoplayer.audio.b formatOffloadSupport = this.f58762k != 0 ? getFormatOffloadSupport(format) : io.bidmachine.media3.exoplayer.audio.b.f58838d;
            if (this.f58762k == 0 || !formatOffloadSupport.f58839a) {
                Pair<Integer, Integer> encodingAndChannelConfigForPassthrough = this.f58777y.getEncodingAndChannelConfigForPassthrough(format, this.B);
                if (encodingAndChannelConfigForPassthrough == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + format, format);
                }
                int iIntValue2 = ((Integer) encodingAndChannelConfigForPassthrough.first).intValue();
                dVar = dVar3;
                pcmFrameSize = -1;
                pcmFrameSize2 = -1;
                z10 = false;
                i11 = i20;
                iIntValue = ((Integer) encodingAndChannelConfigForPassthrough.second).intValue();
                i12 = iIntValue2;
                z11 = this.f58760j;
                i13 = 2;
            } else {
                int encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.f57309o), format.f57305k);
                int audioTrackChannelConfig2 = Util.getAudioTrackChannelConfig(format.E);
                dVar = dVar3;
                i13 = 1;
                z11 = true;
                pcmFrameSize = -1;
                pcmFrameSize2 = -1;
                i11 = i20;
                z10 = formatOffloadSupport.f58840b;
                i12 = encoding;
                iIntValue = audioTrackChannelConfig2;
            }
        }
        if (i12 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i13 + ") for: " + format, format);
        }
        if (iIntValue == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i13 + ") for: " + format, format);
        }
        int i21 = format.f57304j;
        if ("audio/vnd.dts.hd;profile=lbr".equals(format.f57309o) && i21 == -1) {
            i21 = androidx.media3.extractor.Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
        }
        int i22 = i21;
        if (i10 != 0) {
            bufferSizeInBytes = i10;
            i14 = i12;
            i15 = iIntValue;
            i16 = pcmFrameSize2;
            i17 = i11;
        } else {
            i14 = i12;
            i15 = iIntValue;
            i16 = pcmFrameSize2;
            i17 = i11;
            bufferSizeInBytes = this.f58767o.getBufferSizeInBytes(t(i11, iIntValue, i12), i12, i13, pcmFrameSize2 != -1 ? pcmFrameSize2 : 1, i11, i22, z11 ? 8.0d : 1.0d);
        }
        this.f58753f0 = false;
        g gVar = new g(format, pcmFrameSize, i13, i16, i17, i15, i14, bufferSizeInBytes, dVar, z11, z10, this.f58747c0);
        if (B()) {
            this.f58773u = gVar;
        } else {
            this.f58774v = gVar;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void disableTunneling() {
        if (this.f58747c0) {
            this.f58747c0 = false;
            flush();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void enableTunnelingV21() {
        Assertions.checkState(this.Y);
        if (this.f58747c0) {
            return;
        }
        this.f58747c0 = true;
        flush();
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void flush() {
        j jVar;
        if (B()) {
            N();
            if (this.f58756h.isPlaying()) {
                this.f58776x.pause();
            }
            if (C(this.f58776x)) {
                ((m) Assertions.checkNotNull(this.f58764l)).unregister(this.f58776x);
            }
            AudioSink.a aVarBuildAudioTrackConfig = this.f58774v.buildAudioTrackConfig();
            g gVar = this.f58773u;
            if (gVar != null) {
                this.f58774v = gVar;
                this.f58773u = null;
            }
            this.f58756h.reset();
            if (Util.f58026a >= 24 && (jVar = this.A) != null) {
                jVar.release();
                this.A = null;
            }
            M(this.f58776x, this.f58772t, aVarBuildAudioTrackConfig);
            this.f58776x = null;
        }
        this.f58766n.clear();
        this.f58765m.clear();
        this.f58759i0 = 0L;
        this.f58761j0 = 0L;
        Handler handler = this.f58763k0;
        if (handler != null) {
            ((Handler) Assertions.checkNotNull(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public AudioAttributes getAudioAttributes() {
        return this.B;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public long getAudioTrackBufferSizeUs() {
        if (!B()) {
            return -9223372036854775807L;
        }
        if (Util.f58026a >= 23) {
            return Api23.getAudioTrackBufferSizeUs(this.f58776x, this.f58774v);
        }
        g gVar = this.f58774v;
        return Util.scaleLargeValue(this.f58774v.f58798h, 1000000L, gVar.f58793c == 0 ? ((long) gVar.f58795e) * ((long) gVar.f58794d) : x.c(gVar.f58797g), RoundingMode.DOWN);
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public long getCurrentPositionUs(boolean z10) {
        if (!B() || this.O) {
            return Long.MIN_VALUE;
        }
        return n(m(Math.min(this.f58756h.getCurrentPositionUs(), this.f58774v.framesToDurationUs(w()))));
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public io.bidmachine.media3.exoplayer.audio.b getFormatOffloadSupport(Format format) {
        return this.f58753f0 ? io.bidmachine.media3.exoplayer.audio.b.f58838d : this.f58768p.getAudioOffloadSupport(format, this.B);
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public int getFormatSupport(Format format) {
        I();
        if (!"audio/raw".equals(format.f57309o)) {
            return this.f58777y.isPassthroughPlaybackSupported(format, this.B) ? 2 : 0;
        }
        if (Util.isEncodingLinearPcm(format.G)) {
            int i10 = format.G;
            return (i10 == 2 || (this.f58746c && i10 == 4)) ? 2 : 1;
        }
        Log.w("DefaultAudioSink", "Invalid PCM encoding: " + format.G);
        return 0;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public PlaybackParameters getPlaybackParameters() {
        return this.E;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public boolean getSkipSilenceEnabled() {
        return this.F;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public boolean handleBuffer(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        ByteBuffer byteBuffer2 = this.R;
        Assertions.checkArgument(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f58773u != null) {
            if (!s()) {
                return false;
            }
            if (this.f58773u.canReuseAudioTrack(this.f58774v)) {
                this.f58774v = this.f58773u;
                this.f58773u = null;
                AudioTrack audioTrack = this.f58776x;
                if (audioTrack != null && C(audioTrack) && this.f58774v.f58801k) {
                    if (this.f58776x.getPlayState() == 3) {
                        this.f58776x.setOffloadEndOfStream();
                        this.f58756h.expectRawPlaybackHeadReset();
                    }
                    AudioTrack audioTrack2 = this.f58776x;
                    Format format = this.f58774v.f58791a;
                    audioTrack2.setOffloadDelayPadding(format.H, format.I);
                    this.f58755g0 = true;
                }
            } else {
                J();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            l(j10);
        }
        if (!B()) {
            try {
                if (!z()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e10) {
                if (e10.isRecoverable) {
                    throw e10;
                }
                this.f58765m.throwExceptionIfDeadlineIsReached(e10);
                return false;
            }
        }
        this.f58765m.clear();
        if (this.O) {
            this.P = Math.max(0L, j10);
            this.N = false;
            this.O = false;
            if (V()) {
                P();
            }
            l(j10);
            if (this.X) {
                play();
            }
        }
        if (!this.f58756h.mayHandleBuffer(w())) {
            return false;
        }
        if (this.R == null) {
            Assertions.checkArgument(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            g gVar = this.f58774v;
            if (gVar.f58793c != 0 && this.M == 0) {
                int iU = u(gVar.f58797g, byteBuffer);
                this.M = iU;
                if (iU == 0) {
                    return true;
                }
            }
            if (this.C != null) {
                if (!s()) {
                    return false;
                }
                l(j10);
                this.C = null;
            }
            long jInputFramesToDurationUs = this.P + this.f58774v.inputFramesToDurationUs(v() - this.f58750e.getTrimmedFrameCount());
            if (!this.N && Math.abs(jInputFramesToDurationUs - j10) > 200000) {
                AudioSink.b bVar = this.f58772t;
                if (bVar != null) {
                    bVar.onAudioSinkError(new AudioSink.UnexpectedDiscontinuityException(j10, jInputFramesToDurationUs));
                }
                this.N = true;
            }
            if (this.N) {
                if (!s()) {
                    return false;
                }
                long j11 = j10 - jInputFramesToDurationUs;
                this.P += j11;
                this.N = false;
                l(j10);
                AudioSink.b bVar2 = this.f58772t;
                if (bVar2 != null && j11 != 0) {
                    bVar2.onPositionDiscontinuity();
                }
            }
            if (this.f58774v.f58793c == 0) {
                this.I += (long) byteBuffer.remaining();
            } else {
                this.J += ((long) this.M) * ((long) i10);
            }
            this.R = byteBuffer;
            this.S = i10;
        }
        K(j10);
        if (!this.R.hasRemaining()) {
            this.R = null;
            this.S = 0;
            return true;
        }
        if (!this.f58756h.isStalled(w())) {
            return false;
        }
        Log.w("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void handleDiscontinuity() {
        this.N = true;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public boolean hasPendingData() {
        return B() && !(Util.f58026a >= 29 && this.f58776x.isOffloadedPlayback() && this.W) && this.f58756h.hasPendingData(w());
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public boolean isEnded() {
        return !B() || (this.U && !hasPendingData());
    }

    public void onAudioCapabilitiesChanged(AudioCapabilities audioCapabilities) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f58757h0;
        if (looper != looperMyLooper) {
            String name = looper == null ? "null" : looper.getThread().getName();
            throw new IllegalStateException("Current looper (" + (looperMyLooper != null ? looperMyLooper.getThread().getName() : "null") + ") is not the playback looper (" + name + ")");
        }
        AudioCapabilities audioCapabilities2 = this.f58777y;
        if (audioCapabilities2 == null || audioCapabilities.equals(audioCapabilities2)) {
            return;
        }
        this.f58777y = audioCapabilities;
        AudioSink.b bVar = this.f58772t;
        if (bVar != null) {
            bVar.onAudioCapabilitiesChanged();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void pause() {
        this.X = false;
        if (B()) {
            if (this.f58756h.pause() || C(this.f58776x)) {
                this.f58776x.pause();
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void play() {
        this.X = true;
        if (B()) {
            this.f58756h.start();
            this.f58776x.play();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void playToEndOfStream() throws AudioSink.WriteException {
        if (!this.U && B() && s()) {
            J();
            this.U = true;
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void release() {
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f58778z;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.unregister();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void reset() {
        flush();
        z5 it = this.f58752f.iterator();
        while (it.hasNext()) {
            ((AudioProcessor) it.next()).reset();
        }
        z5 it2 = this.f58754g.iterator();
        while (it2.hasNext()) {
            ((AudioProcessor) it2.next()).reset();
        }
        io.bidmachine.media3.common.audio.d dVar = this.f58775w;
        if (dVar != null) {
            dVar.reset();
        }
        this.X = false;
        this.f58753f0 = false;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void setAudioAttributes(AudioAttributes audioAttributes) {
        if (this.B.equals(audioAttributes)) {
            return;
        }
        this.B = audioAttributes;
        if (this.f58747c0) {
            return;
        }
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f58778z;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.setAudioAttributes(audioAttributes);
        }
        flush();
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void setAudioSessionId(int i10) {
        if (this.Z != i10) {
            this.Z = i10;
            this.Y = i10 != 0;
            flush();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void setAuxEffectInfo(io.bidmachine.media3.common.d dVar) {
        if (this.f58743a0.equals(dVar)) {
            return;
        }
        int i10 = dVar.f57895a;
        float f10 = dVar.f57896b;
        AudioTrack audioTrack = this.f58776x;
        if (audioTrack != null) {
            if (this.f58743a0.f57895a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f58776x.setAuxEffectSendLevel(f10);
            }
        }
        this.f58743a0 = dVar;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void setClock(io.bidmachine.media3.common.util.f fVar) {
        this.f58756h.setClock(fVar);
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void setListener(AudioSink.b bVar) {
        this.f58772t = bVar;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    @RequiresApi(29)
    public void setOffloadDelayPadding(int i10, int i11) {
        g gVar;
        AudioTrack audioTrack = this.f58776x;
        if (audioTrack == null || !C(audioTrack) || (gVar = this.f58774v) == null || !gVar.f58801k) {
            return;
        }
        this.f58776x.setOffloadDelayPadding(i10, i11);
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    @RequiresApi(29)
    public void setOffloadMode(int i10) {
        Assertions.checkState(Util.f58026a >= 29);
        this.f58762k = i10;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public /* bridge */ /* synthetic */ void setOutputStreamOffsetUs(long j10) {
        super.setOutputStreamOffsetUs(j10);
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.E = new PlaybackParameters(Util.constrainValue(playbackParameters.f57594a, 0.1f, 8.0f), Util.constrainValue(playbackParameters.f57595b, 0.1f, 8.0f));
        if (V()) {
            P();
        } else {
            O(playbackParameters);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void setPlayerId(@Nullable b2 b2Var) {
        this.f58771s = b2Var;
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    @RequiresApi(23)
    public void setPreferredDevice(@Nullable AudioDeviceInfo audioDeviceInfo) {
        this.f58745b0 = audioDeviceInfo == null ? null : new io.bidmachine.media3.exoplayer.audio.a(audioDeviceInfo);
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f58778z;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.setRoutedDevice(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f58776x;
        if (audioTrack != null) {
            Api23.setPreferredDeviceOnAudioTrack(audioTrack, this.f58745b0);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void setSkipSilenceEnabled(boolean z10) {
        this.F = z10;
        O(V() ? PlaybackParameters.f57591d : this.E);
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public void setVolume(float f10) {
        if (this.Q != f10) {
            this.Q = f10;
            R();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.audio.AudioSink
    public boolean supportsFormat(Format format) {
        return getFormatSupport(format) != 0;
    }

    private DefaultAudioSink(f fVar) {
        Context context = fVar.f58781a;
        this.f58742a = context;
        this.B = AudioAttributes.f57202g;
        this.f58777y = context != null ? null : fVar.f58782b;
        this.f58744b = fVar.f58783c;
        this.f58746c = fVar.f58784d;
        this.f58760j = Util.f58026a >= 23 && fVar.f58785e;
        this.f58762k = 0;
        this.f58767o = fVar.f58787g;
        this.f58768p = (b) Assertions.checkNotNull(fVar.f58789i);
        this.f58756h = new q(new l());
        r rVar = new r();
        this.f58748d = rVar;
        c0 c0Var = new c0();
        this.f58750e = c0Var;
        this.f58752f = ImmutableList.of((c0) new io.bidmachine.media3.common.audio.j(), (c0) rVar, c0Var);
        this.f58754g = ImmutableList.of((c0) new b0(), (c0) rVar, c0Var);
        this.Q = 1.0f;
        this.Z = 0;
        this.f58743a0 = new io.bidmachine.media3.common.d(0, 0.0f);
        PlaybackParameters playbackParameters = PlaybackParameters.f57591d;
        this.D = new i(playbackParameters, 0L, 0L);
        this.E = playbackParameters;
        this.F = false;
        this.f58758i = new ArrayDeque();
        this.f58765m = new k();
        this.f58766n = new k();
        this.f58769q = fVar.f58790j;
        this.f58770r = fVar.f58788h;
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f58781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AudioCapabilities f58782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private io.bidmachine.media3.common.audio.e f58783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f58784d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f58785e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f58786f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f58787g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private e f58788h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private b f58789i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private ExoPlayer.a f58790j;

        @Deprecated
        public f() {
            this.f58781a = null;
            this.f58782b = AudioCapabilities.f58706c;
            this.f58787g = d.f58779a;
            this.f58788h = e.f58780a;
        }

        public DefaultAudioSink build() {
            Assertions.checkState(!this.f58786f);
            this.f58786f = true;
            if (this.f58783c == null) {
                this.f58783c = new h(new AudioProcessor[0]);
            }
            if (this.f58789i == null) {
                this.f58789i = new DefaultAudioOffloadSupportProvider(this.f58781a);
            }
            return new DefaultAudioSink(this);
        }

        @Deprecated
        public f setAudioCapabilities(AudioCapabilities audioCapabilities) {
            Assertions.checkNotNull(audioCapabilities);
            this.f58782b = audioCapabilities;
            return this;
        }

        public f setAudioOffloadSupportProvider(b bVar) {
            this.f58789i = bVar;
            return this;
        }

        public f setAudioProcessorChain(io.bidmachine.media3.common.audio.e eVar) {
            Assertions.checkNotNull(eVar);
            this.f58783c = eVar;
            return this;
        }

        public f setAudioProcessors(AudioProcessor[] audioProcessorArr) {
            Assertions.checkNotNull(audioProcessorArr);
            return setAudioProcessorChain(new h(audioProcessorArr));
        }

        public f setAudioTrackBufferSizeProvider(d dVar) {
            this.f58787g = dVar;
            return this;
        }

        public f setAudioTrackProvider(e eVar) {
            this.f58788h = eVar;
            return this;
        }

        public f setEnableAudioTrackPlaybackParams(boolean z10) {
            this.f58785e = z10;
            return this;
        }

        public f setEnableFloatOutput(boolean z10) {
            this.f58784d = z10;
            return this;
        }

        public f setExperimentalAudioOffloadListener(@Nullable ExoPlayer.a aVar) {
            this.f58790j = aVar;
            return this;
        }

        public f(Context context) {
            this.f58781a = context;
            this.f58782b = AudioCapabilities.f58706c;
            this.f58787g = d.f58779a;
            this.f58788h = e.f58780a;
        }
    }
}
