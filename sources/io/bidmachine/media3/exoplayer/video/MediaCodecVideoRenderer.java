package io.bidmachine.media3.exoplayer.video;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.compose.material.MenuKt;
import com.applovin.shadow.okio.Utf8;
import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import com.gameloft.adsmanager.JavaUtils;
import com.google.android.gms.common.Scopes;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.MoreExecutors;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.MimeTypes;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.MediaFormatUtil;
import io.bidmachine.media3.common.util.TraceUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.RendererCapabilities;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.j4;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecInfo;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil;
import io.bidmachine.media3.exoplayer.source.z;
import io.bidmachine.media3.exoplayer.video.VideoSink;
import io.bidmachine.media3.exoplayer.video.f0;
import io.bidmachine.media3.exoplayer.video.l;
import io.bidmachine.media3.exoplayer.video.t;
import io.bidmachine.protobuf.predictor.Predictor;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes9.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer implements t.b {

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private static final int[] f61100v1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private static boolean f61101w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static boolean f61102x1;
    private final Context G0;
    private final boolean H0;
    private final f0.a I0;
    private final int J0;
    private final boolean K0;
    private final t L0;
    private final t.a M0;
    private final io.bidmachine.media3.exoplayer.video.a N0;
    private final long O0;
    private final PriorityQueue P0;
    private d Q0;
    private boolean R0;
    private boolean S0;
    private VideoSink T0;
    private boolean U0;
    private List V0;
    private Surface W0;
    private PlaceholderSurface X0;
    private io.bidmachine.media3.common.util.x Y0;
    private boolean Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private int f61103a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private int f61104b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private long f61105c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private int f61106d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private int f61107e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private int f61108f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private long f61109g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private int f61110h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f61111i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private VideoSize f61112j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private VideoSize f61113k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private int f61114l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private boolean f61115m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private int f61116n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    e f61117o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private s f61118p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private long f61119q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private long f61120r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private boolean f61121s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private boolean f61122t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private int f61123u1;

    @RequiresApi(26)
    private static final class Api26 {
        public static boolean doesDisplaySupportDolbyVision(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr()) {
                return false;
            }
            for (int i10 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i10 == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    class a implements VideoSink.a {
        a() {
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink.a
        public void onError(VideoSink videoSink, VideoSink.VideoSinkException videoSinkException) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            mediaCodecVideoRenderer.U0(mediaCodecVideoRenderer.a(videoSinkException, videoSinkException.format, 7001));
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink.a
        public void onFirstFrameRendered(VideoSink videoSink) {
            if (MediaCodecVideoRenderer.this.W0 != null) {
                MediaCodecVideoRenderer.this.Q1();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink.a
        public void onFrameDropped(VideoSink videoSink) {
            if (MediaCodecVideoRenderer.this.W0 != null) {
                MediaCodecVideoRenderer.this.k2(0, 1);
            }
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink.a
        public void onVideoSizeChanged(VideoSink videoSink, VideoSize videoSize) {
        }
    }

    class b implements VideoSink.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaCodecAdapter f61125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f61126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f61127c;

        b(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
            this.f61125a = mediaCodecAdapter;
            this.f61126b = i10;
            this.f61127c = j10;
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink.b
        public void render(long j10) {
            MediaCodecVideoRenderer.this.V1(this.f61125a, this.f61126b, this.f61127c, j10);
        }

        @Override // io.bidmachine.media3.exoplayer.video.VideoSink.b
        public void skip() {
            MediaCodecVideoRenderer.this.h2(this.f61125a, this.f61126b, this.f61127c);
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f61129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f61130b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private MediaCodecAdapter.Factory f61132d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f61133e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f61134f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Handler f61135g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private f0 f61136h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f61137i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private VideoSink f61139k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f61140l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private io.bidmachine.media3.exoplayer.mediacodec.o f61131c = io.bidmachine.media3.exoplayer.mediacodec.o.f60112a;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f61138j = 30.0f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f61141m = -9223372036854775807L;

        public c(Context context) {
            this.f61129a = context;
            this.f61132d = MediaCodecAdapter.Factory.getDefault(context);
        }

        public MediaCodecVideoRenderer build() {
            Assertions.checkState(!this.f61130b);
            Handler handler = this.f61135g;
            Assertions.checkState((handler == null && this.f61136h == null) || !(handler == null || this.f61136h == null));
            this.f61130b = true;
            return new MediaCodecVideoRenderer(this);
        }

        public c experimentalSetLateThresholdToDropDecoderInputUs(long j10) {
            this.f61141m = j10;
            return this;
        }

        public c experimentalSetParseAv1SampleDependencies(boolean z10) {
            this.f61140l = z10;
            return this;
        }

        public c setAllowedJoiningTimeMs(long j10) {
            this.f61133e = j10;
            return this;
        }

        public c setAssumedMinimumCodecOperatingRate(float f10) {
            this.f61138j = f10;
            return this;
        }

        public c setCodecAdapterFactory(MediaCodecAdapter.Factory factory) {
            this.f61132d = factory;
            return this;
        }

        public c setEnableDecoderFallback(boolean z10) {
            this.f61134f = z10;
            return this;
        }

        public c setEventHandler(@Nullable Handler handler) {
            this.f61135g = handler;
            return this;
        }

        public c setEventListener(@Nullable f0 f0Var) {
            this.f61136h = f0Var;
            return this;
        }

        public c setMaxDroppedFramesToNotify(int i10) {
            this.f61137i = i10;
            return this;
        }

        public c setMediaCodecSelector(io.bidmachine.media3.exoplayer.mediacodec.o oVar) {
            this.f61131c = oVar;
            return this;
        }

        public c setVideoSink(@Nullable VideoSink videoSink) {
            this.f61139k = videoSink;
            return this;
        }
    }

    protected static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f61142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61144c;

        public d(int i10, int i11, int i12) {
            this.f61142a = i10;
            this.f61143b = i11;
            this.f61144c = i12;
        }
    }

    private final class e implements MediaCodecAdapter.b, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f61145a;

        public e(MediaCodecAdapter mediaCodecAdapter) {
            Handler handlerCreateHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(this);
            this.f61145a = handlerCreateHandlerForCurrentLooper;
            mediaCodecAdapter.setOnFrameRenderedListener(this, handlerCreateHandlerForCurrentLooper);
        }

        private void a(long j10) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this != mediaCodecVideoRenderer.f61117o1 || mediaCodecVideoRenderer.V() == null) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                MediaCodecVideoRenderer.this.S1();
                return;
            }
            try {
                MediaCodecVideoRenderer.this.R1(j10);
            } catch (ExoPlaybackException e10) {
                MediaCodecVideoRenderer.this.U0(e10);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            a(Util.toLong(message.arg1, message.arg2));
            return true;
        }

        @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter.b
        public void onFrameRendered(MediaCodecAdapter mediaCodecAdapter, long j10, long j11) {
            if (Util.f58026a >= 30) {
                a(j10);
            } else {
                this.f61145a.sendMessageAtFrontOfQueue(Message.obtain(this.f61145a, 0, (int) (j10 >> 32), (int) j10));
            }
        }
    }

    @Deprecated
    public MediaCodecVideoRenderer(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar) {
        this(new c(context).setMediaCodecSelector(oVar));
    }

    private static int A1(int i10, int i11) {
        return (i10 * 3) / (i11 * 2);
    }

    private Surface C1(MediaCodecInfo mediaCodecInfo) {
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            return videoSink.getInputSurface();
        }
        Surface surface = this.W0;
        if (surface != null) {
            return surface;
        }
        if (f2(mediaCodecInfo)) {
            return null;
        }
        Assertions.checkState(g2(mediaCodecInfo));
        PlaceholderSurface placeholderSurface = this.X0;
        if (placeholderSurface != null && placeholderSurface.f61149a != mediaCodecInfo.f60001g) {
            U1();
        }
        if (this.X0 == null) {
            this.X0 = PlaceholderSurface.newInstance(this.G0, mediaCodecInfo.f60001g);
        }
        return this.X0;
    }

    private boolean D1(MediaCodecInfo mediaCodecInfo) {
        Surface surface;
        return this.T0 != null || ((surface = this.W0) != null && surface.isValid()) || f2(mediaCodecInfo) || g2(mediaCodecInfo);
    }

    private boolean E1(DecoderInputBuffer decoderInputBuffer) {
        return decoderInputBuffer.f58456g < g();
    }

    private boolean F1(DecoderInputBuffer decoderInputBuffer) {
        if (hasReadStreamToEnd() || decoderInputBuffer.isLastSample() || this.f61120r1 == -9223372036854775807L) {
            return true;
        }
        return this.f61120r1 - (decoderInputBuffer.f58456g - f0()) <= 100000;
    }

    private void H1() {
        if (this.f61106d1 > 0) {
            long jElapsedRealtime = c().elapsedRealtime();
            this.I0.droppedFrames(this.f61106d1, jElapsedRealtime - this.f61105c1);
            this.f61106d1 = 0;
            this.f61105c1 = jElapsedRealtime;
        }
    }

    private void I1() {
        if (!this.L0.onFrameReleasedIsFirstFrame() || this.W0 == null) {
            return;
        }
        Q1();
    }

    private void J1() {
        int i10 = this.f61110h1;
        if (i10 != 0) {
            this.I0.reportVideoFrameProcessingOffset(this.f61109g1, i10);
            this.f61109g1 = 0L;
            this.f61110h1 = 0;
        }
    }

    private void K1(VideoSize videoSize) {
        if (videoSize.equals(VideoSize.f57785e) || videoSize.equals(this.f61113k1)) {
            return;
        }
        this.f61113k1 = videoSize;
        this.I0.videoSizeChanged(videoSize);
    }

    private void L1() {
        Surface surface = this.W0;
        if (surface == null || !this.Z0) {
            return;
        }
        this.I0.renderedFirstFrame(surface);
    }

    private void M1() {
        VideoSize videoSize = this.f61113k1;
        if (videoSize != null) {
            this.I0.videoSizeChanged(videoSize);
        }
    }

    private void N1(MediaFormat mediaFormat) {
        if (this.T0 == null || Util.isFrameDropAllowedOnSurfaceInput(this.G0)) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    private void O1() {
        int i10;
        MediaCodecAdapter mediaCodecAdapterV;
        if (!this.f61115m1 || (i10 = Util.f58026a) < 23 || (mediaCodecAdapterV = V()) == null) {
            return;
        }
        this.f61117o1 = new e(mediaCodecAdapterV);
        if (i10 >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            mediaCodecAdapterV.setParameters(bundle);
        }
    }

    private void P1(long j10, long j11, Format format) {
        s sVar = this.f61118p1;
        if (sVar != null) {
            sVar.onVideoFrameAboutToBeRendered(j10, j11, format, a0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q1() {
        this.I0.renderedFirstFrame(this.W0);
        this.Z0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S1() {
        T0();
    }

    private void T1(MediaCodecAdapter mediaCodecAdapter, int i10, long j10, Format format) {
        long releaseTimeNs = this.M0.getReleaseTimeNs();
        long earlyUs = this.M0.getEarlyUs();
        if (e2() && releaseTimeNs == this.f61111i1) {
            h2(mediaCodecAdapter, i10, j10);
        } else {
            P1(j10, releaseTimeNs, format);
            W1(mediaCodecAdapter, i10, j10, releaseTimeNs);
        }
        n2(earlyUs);
        this.f61111i1 = releaseTimeNs;
    }

    private void U1() {
        PlaceholderSurface placeholderSurface = this.X0;
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.X0 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V1(MediaCodecAdapter mediaCodecAdapter, int i10, long j10, long j11) {
        W1(mediaCodecAdapter, i10, j10, j11);
    }

    private static void X1(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodecAdapter.setParameters(bundle);
    }

    private void Y1(Object obj) {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.W0 == surface) {
            if (surface != null) {
                M1();
                L1();
                return;
            }
            return;
        }
        this.W0 = surface;
        if (this.T0 == null) {
            this.L0.setOutputSurface(surface);
        }
        this.Z0 = false;
        int state = getState();
        MediaCodecAdapter mediaCodecAdapterV = V();
        if (mediaCodecAdapterV != null && this.T0 == null) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) Assertions.checkNotNull(X());
            boolean zD1 = D1(mediaCodecInfo);
            if (Util.f58026a < 23 || !zD1 || this.R0) {
                L0();
                t0();
            } else {
                Z1(mediaCodecAdapterV, C1(mediaCodecInfo));
            }
        }
        if (surface != null) {
            M1();
        } else {
            this.f61113k1 = null;
            VideoSink videoSink = this.T0;
            if (videoSink != null) {
                videoSink.clearOutputSurfaceInfo();
            }
        }
        if (state == 2) {
            VideoSink videoSink2 = this.T0;
            if (videoSink2 != null) {
                videoSink2.join(true);
            } else {
                this.L0.join(true);
            }
        }
        O1();
    }

    private void Z1(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        int i10 = Util.f58026a;
        if (i10 >= 23 && surface != null) {
            a2(mediaCodecAdapter, surface);
        } else {
            if (i10 < 35) {
                throw new IllegalStateException();
            }
            r1(mediaCodecAdapter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getCodecMaxInputSize(io.bidmachine.media3.exoplayer.mediacodec.MediaCodecInfo r11, io.bidmachine.media3.common.Format r12) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.video.MediaCodecVideoRenderer.getCodecMaxInputSize(io.bidmachine.media3.exoplayer.mediacodec.MediaCodecInfo, io.bidmachine.media3.common.Format):int");
    }

    private static int i2(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z10;
        int i10 = 0;
        if (!MimeTypes.isVideo(format.f57309o)) {
            return RendererCapabilities.create(0);
        }
        boolean z11 = format.f57313s != null;
        List listY1 = y1(context, oVar, format, z11, false);
        if (z11 && listY1.isEmpty()) {
            listY1 = y1(context, oVar, format, false, false);
        }
        if (listY1.isEmpty()) {
            return RendererCapabilities.create(1);
        }
        if (!MediaCodecRenderer.d1(format)) {
            return RendererCapabilities.create(2);
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) listY1.get(0);
        boolean zIsFormatSupported = mediaCodecInfo.isFormatSupported(format);
        if (zIsFormatSupported) {
            z10 = true;
        } else {
            for (int i11 = 1; i11 < listY1.size(); i11++) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) listY1.get(i11);
                if (mediaCodecInfo2.isFormatSupported(format)) {
                    z10 = false;
                    zIsFormatSupported = true;
                    mediaCodecInfo = mediaCodecInfo2;
                    break;
                }
            }
            z10 = true;
        }
        int i12 = zIsFormatSupported ? 4 : 3;
        int i13 = mediaCodecInfo.isSeamlessAdaptationSupported(format) ? 16 : 8;
        int i14 = mediaCodecInfo.f60002h ? 64 : 0;
        int i15 = z10 ? 128 : 0;
        if (Util.f58026a >= 26 && androidx.media3.common.MimeTypes.VIDEO_DOLBY_VISION.equals(format.f57309o) && !Api26.doesDisplaySupportDolbyVision(context)) {
            i15 = 256;
        }
        if (zIsFormatSupported) {
            List listY12 = y1(context, oVar, format, z11, true);
            if (!listY12.isEmpty()) {
                MediaCodecInfo mediaCodecInfo3 = MediaCodecUtil.getDecoderInfosSortedByFormatSupport(listY12, format).get(0);
                if (mediaCodecInfo3.isFormatSupported(format) && mediaCodecInfo3.isSeamlessAdaptationSupported(format)) {
                    i10 = 32;
                }
            }
        }
        return RendererCapabilities.create(i12, i13, i10, i14, i15);
    }

    private void j2() {
        MediaCodecAdapter mediaCodecAdapterV = V();
        if (mediaCodecAdapterV != null && Util.f58026a >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f61114l1));
            mediaCodecAdapterV.setParameters(bundle);
        }
    }

    private void l2(long j10) {
        int i10 = 0;
        while (true) {
            Long l10 = (Long) this.P0.peek();
            if (l10 == null || l10.longValue() >= j10) {
                break;
            }
            i10++;
            this.P0.poll();
        }
        k2(i10, 0);
    }

    private void m2(z.b bVar) {
        Timeline timelineK = k();
        if (timelineK.isEmpty()) {
            this.f61120r1 = -9223372036854775807L;
        } else {
            this.f61120r1 = timelineK.getPeriodByUid(((z.b) Assertions.checkNotNull(bVar)).f60800a, new Timeline.Period()).getDurationUs();
        }
    }

    private static boolean s1() {
        return "NVIDIA".equals(Build.MANUFACTURER);
    }

    public static int supportsFormat(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        return i2(context, oVar, format);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean u1() {
        String str;
        byte b10 = 26;
        int i10 = Util.f58026a;
        if (i10 <= 28) {
            String str2 = Build.DEVICE;
            str2.hashCode();
            switch (str2) {
            }
            return true;
        }
        if (i10 <= 27 && "HWEML".equals(Build.DEVICE)) {
            return true;
        }
        str = Build.MODEL;
        str.hashCode();
        switch (str) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                break;
            default:
                if (i10 <= 26) {
                    String str3 = Build.DEVICE;
                    str3.hashCode();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b10 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b10 = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b10 = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b10 = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b10 = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b10 = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b10 = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            b10 = !str3.equals("PGN528") ? (byte) -1 : (byte) 7;
                            break;
                        case -1936688066:
                            b10 = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b10 = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b10 = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b10 = !str3.equals("RAIJIN") ? (byte) -1 : (byte) 11;
                            break;
                        case -1696512866:
                            b10 = !str3.equals("XT1663") ? (byte) -1 : (byte) 12;
                            break;
                        case -1680025915:
                            b10 = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b10 = !str3.equals("Phantom6") ? (byte) -1 : (byte) 14;
                            break;
                        case -1600724499:
                            b10 = !str3.equals("pacificrim") ? (byte) -1 : (byte) 15;
                            break;
                        case -1554255044:
                            b10 = !str3.equals("vernee_M5") ? (byte) -1 : (byte) 16;
                            break;
                        case -1481772737:
                            b10 = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b10 = !str3.equals("panell_ds") ? (byte) -1 : (byte) 18;
                            break;
                        case -1481772729:
                            b10 = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b10 = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 20;
                            break;
                        case -1217592143:
                            b10 = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : (byte) 21;
                            break;
                        case -1180384755:
                            b10 = !str3.equals("iris60") ? (byte) -1 : (byte) 22;
                            break;
                        case -1139198265:
                            b10 = !str3.equals("Slate_Pro") ? (byte) -1 : (byte) 23;
                            break;
                        case -1052835013:
                            b10 = !str3.equals("namath") ? (byte) -1 : (byte) 24;
                            break;
                        case -993250464:
                            b10 = !str3.equals("A10-70F") ? (byte) -1 : (byte) 25;
                            break;
                        case -993250458:
                            if (!str3.equals("A10-70L")) {
                                b10 = -1;
                            }
                            break;
                        case -965403638:
                            b10 = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b10 = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b10 = !str3.equals("tcl_eu") ? (byte) -1 : (byte) 29;
                            break;
                        case -842500323:
                            b10 = !str3.equals("nicklaus_f") ? (byte) -1 : (byte) 30;
                            break;
                        case -821392978:
                            b10 = !str3.equals("A7000-a") ? (byte) -1 : (byte) 31;
                            break;
                        case -797483286:
                            b10 = !str3.equals("SVP-DTV15") ? (byte) -1 : (byte) 32;
                            break;
                        case -794946968:
                            b10 = !str3.equals("watson") ? (byte) -1 : (byte) 33;
                            break;
                        case -788334647:
                            b10 = !str3.equals("whyred") ? (byte) -1 : (byte) 34;
                            break;
                        case -782144577:
                            b10 = !str3.equals("OnePlus5T") ? (byte) -1 : (byte) 35;
                            break;
                        case -575125681:
                            b10 = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 36;
                            break;
                        case -521118391:
                            b10 = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 37;
                            break;
                        case -430914369:
                            b10 = !str3.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 38;
                            break;
                        case -290434366:
                            b10 = !str3.equals("taido_row") ? (byte) -1 : (byte) 39;
                            break;
                        case -282781963:
                            b10 = !str3.equals("BLACK-1X") ? (byte) -1 : (byte) 40;
                            break;
                        case -277133239:
                            b10 = !str3.equals("Z12_PRO") ? (byte) -1 : (byte) 41;
                            break;
                        case -173639913:
                            b10 = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : (byte) 42;
                            break;
                        case -56598463:
                            b10 = !str3.equals("woods_fn") ? (byte) -1 : (byte) 43;
                            break;
                        case 2126:
                            b10 = !str3.equals("C1") ? (byte) -1 : (byte) 44;
                            break;
                        case 2564:
                            b10 = !str3.equals("Q5") ? (byte) -1 : (byte) 45;
                            break;
                        case 2715:
                            b10 = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b10 = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b10 = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b10 = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b10 = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b10 = !str3.equals("M04") ? (byte) -1 : (byte) 51;
                            break;
                        case 75739:
                            b10 = !str3.equals("M5c") ? (byte) -1 : (byte) 52;
                            break;
                        case 76779:
                            b10 = !str3.equals("MX6") ? (byte) -1 : (byte) 53;
                            break;
                        case 78669:
                            b10 = !str3.equals("P85") ? (byte) -1 : (byte) 54;
                            break;
                        case 79305:
                            b10 = !str3.equals("PLE") ? (byte) -1 : (byte) 55;
                            break;
                        case 80618:
                            b10 = !str3.equals("QX1") ? (byte) -1 : (byte) 56;
                            break;
                        case 88274:
                            b10 = !str3.equals("Z80") ? (byte) -1 : (byte) 57;
                            break;
                        case 98846:
                            b10 = !str3.equals("cv1") ? (byte) -1 : (byte) 58;
                            break;
                        case 98848:
                            b10 = !str3.equals("cv3") ? (byte) -1 : (byte) 59;
                            break;
                        case 99329:
                            b10 = !str3.equals("deb") ? (byte) -1 : (byte) 60;
                            break;
                        case 101481:
                            b10 = !str3.equals("flo") ? (byte) -1 : (byte) 61;
                            break;
                        case 1513190:
                            b10 = !str3.equals("1601") ? (byte) -1 : (byte) 62;
                            break;
                        case 1514184:
                            b10 = !str3.equals("1713") ? (byte) -1 : Utf8.REPLACEMENT_BYTE;
                            break;
                        case 1514185:
                            b10 = !str3.equals("1714") ? (byte) -1 : (byte) 64;
                            break;
                        case 2133089:
                            b10 = !str3.equals("F01H") ? (byte) -1 : (byte) 65;
                            break;
                        case 2133091:
                            b10 = !str3.equals("F01J") ? (byte) -1 : (byte) 66;
                            break;
                        case 2133120:
                            b10 = !str3.equals("F02H") ? (byte) -1 : (byte) 67;
                            break;
                        case 2133151:
                            b10 = !str3.equals("F03H") ? (byte) -1 : (byte) 68;
                            break;
                        case 2133182:
                            b10 = !str3.equals("F04H") ? (byte) -1 : (byte) 69;
                            break;
                        case 2133184:
                            b10 = !str3.equals("F04J") ? (byte) -1 : (byte) 70;
                            break;
                        case 2436959:
                            b10 = !str3.equals("P681") ? (byte) -1 : (byte) 71;
                            break;
                        case 2463773:
                            b10 = !str3.equals("Q350") ? (byte) -1 : (byte) 72;
                            break;
                        case 2464648:
                            b10 = !str3.equals("Q427") ? (byte) -1 : (byte) 73;
                            break;
                        case 2689555:
                            b10 = !str3.equals("XE2X") ? (byte) -1 : (byte) 74;
                            break;
                        case 3154429:
                            b10 = !str3.equals("fugu") ? (byte) -1 : (byte) 75;
                            break;
                        case 3284551:
                            b10 = !str3.equals("kate") ? (byte) -1 : (byte) 76;
                            break;
                        case 3351335:
                            b10 = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b10 = !str3.equals("p212") ? (byte) -1 : (byte) 78;
                            break;
                        case 41325051:
                            b10 = !str3.equals("MEIZU_M5") ? (byte) -1 : (byte) 79;
                            break;
                        case 51349633:
                            b10 = !str3.equals("601LV") ? (byte) -1 : (byte) 80;
                            break;
                        case 51350594:
                            b10 = !str3.equals("602LV") ? (byte) -1 : (byte) 81;
                            break;
                        case 55178625:
                            b10 = !str3.equals("Aura_Note_2") ? (byte) -1 : (byte) 82;
                            break;
                        case 61542055:
                            b10 = !str3.equals("A1601") ? (byte) -1 : (byte) 83;
                            break;
                        case 65355429:
                            b10 = !str3.equals("E5643") ? (byte) -1 : (byte) 84;
                            break;
                        case 66214468:
                            b10 = !str3.equals("F3111") ? (byte) -1 : (byte) 85;
                            break;
                        case 66214470:
                            b10 = !str3.equals("F3113") ? (byte) -1 : (byte) 86;
                            break;
                        case 66214473:
                            b10 = !str3.equals("F3116") ? (byte) -1 : (byte) 87;
                            break;
                        case 66215429:
                            b10 = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b10 = !str3.equals("F3213") ? (byte) -1 : (byte) 89;
                            break;
                        case 66215433:
                            b10 = !str3.equals("F3215") ? (byte) -1 : (byte) 90;
                            break;
                        case 66216390:
                            b10 = !str3.equals("F3311") ? (byte) -1 : (byte) 91;
                            break;
                        case 76402249:
                            b10 = !str3.equals("PRO7S") ? (byte) -1 : (byte) 92;
                            break;
                        case 76404105:
                            b10 = !str3.equals("Q4260") ? (byte) -1 : (byte) 93;
                            break;
                        case 76404911:
                            b10 = !str3.equals("Q4310") ? (byte) -1 : (byte) 94;
                            break;
                        case 80963634:
                            b10 = !str3.equals("V23GB") ? (byte) -1 : (byte) 95;
                            break;
                        case 82882791:
                            b10 = !str3.equals("X3_HK") ? (byte) -1 : (byte) 96;
                            break;
                        case 98715550:
                            b10 = !str3.equals("i9031") ? (byte) -1 : (byte) 97;
                            break;
                        case 101370885:
                            b10 = !str3.equals("l5460") ? (byte) -1 : (byte) 98;
                            break;
                        case 102844228:
                            b10 = !str3.equals("le_x6") ? (byte) -1 : (byte) 99;
                            break;
                        case 165221241:
                            b10 = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b10 = !str3.equals("CPY83_I00") ? (byte) -1 : (byte) 101;
                            break;
                        case 245388979:
                            b10 = !str3.equals("marino_f") ? (byte) -1 : (byte) 102;
                            break;
                        case 287431619:
                            b10 = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b10 = !str3.equals("A7010a48") ? (byte) -1 : (byte) 104;
                            break;
                        case 308517133:
                            b10 = !str3.equals("A7020a48") ? (byte) -1 : (byte) 105;
                            break;
                        case 316215098:
                            b10 = !str3.equals("TB3-730F") ? (byte) -1 : (byte) 106;
                            break;
                        case 316215116:
                            b10 = !str3.equals("TB3-730X") ? (byte) -1 : (byte) 107;
                            break;
                        case 316246811:
                            b10 = !str3.equals("TB3-850F") ? (byte) -1 : (byte) 108;
                            break;
                        case 316246818:
                            b10 = !str3.equals("TB3-850M") ? (byte) -1 : (byte) 109;
                            break;
                        case 407160593:
                            b10 = !str3.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 110;
                            break;
                        case 507412548:
                            b10 = !str3.equals("QM16XE_U") ? (byte) -1 : (byte) 111;
                            break;
                        case 793982701:
                            b10 = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : (byte) 112;
                            break;
                        case 794038622:
                            b10 = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 113;
                            break;
                        case 794040393:
                            b10 = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : (byte) 114;
                            break;
                        case 835649806:
                            b10 = !str3.equals("manning") ? (byte) -1 : (byte) 115;
                            break;
                        case 917340916:
                            b10 = !str3.equals("A7000plus") ? (byte) -1 : (byte) 116;
                            break;
                        case 958008161:
                            b10 = !str3.equals("j2xlteins") ? (byte) -1 : (byte) 117;
                            break;
                        case 1060579533:
                            b10 = !str3.equals("panell_d") ? (byte) -1 : (byte) 118;
                            break;
                        case 1150207623:
                            b10 = !str3.equals("LS-5017") ? (byte) -1 : (byte) 119;
                            break;
                        case 1176899427:
                            b10 = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b10 = !str3.equals("hwALE-H") ? (byte) -1 : (byte) 121;
                            break;
                        case 1306947716:
                            b10 = !str3.equals("EverStar_S") ? (byte) -1 : (byte) 122;
                            break;
                        case 1349174697:
                            b10 = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : (byte) 123;
                            break;
                        case 1522194893:
                            b10 = !str3.equals("woods_f") ? (byte) -1 : (byte) 124;
                            break;
                        case 1691543273:
                            b10 = !str3.equals("CPH1609") ? (byte) -1 : (byte) 125;
                            break;
                        case 1691544261:
                            b10 = !str3.equals("CPH1715") ? (byte) -1 : (byte) 126;
                            break;
                        case 1709443163:
                            b10 = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b10 = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b10 = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b10 = !str3.equals("Infinix-X572") ? (byte) -1 : (byte) 130;
                            break;
                        case 2006372676:
                            b10 = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 131;
                            break;
                        case 2019281702:
                            b10 = !str3.equals("DM-01K") ? (byte) -1 : (byte) 132;
                            break;
                        case 2029784656:
                            b10 = !str3.equals("HWBLN-H") ? (byte) -1 : (byte) 133;
                            break;
                        case 2030379515:
                            b10 = !str3.equals("HWCAM-H") ? (byte) -1 : (byte) 134;
                            break;
                        case 2033393791:
                            b10 = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : (byte) 135;
                            break;
                        case 2047190025:
                            b10 = !str3.equals("ELUGA_Note") ? (byte) -1 : (byte) 136;
                            break;
                        case 2047252157:
                            b10 = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b10 = !str3.equals("HWVNS-H") ? (byte) -1 : (byte) 138;
                            break;
                        case 2048855701:
                            b10 = !str3.equals("HWWAS-H") ? (byte) -1 : (byte) 139;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        default:
                            str.hashCode();
                            if (!str.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                        case TokenParametersOuterClass$TokenParameters.CHILDMODE_FIELD_NUMBER /* 69 */:
                        case TokenParametersOuterClass$TokenParameters.COPPAAPPLIES_FIELD_NUMBER /* 70 */:
                        case 71:
                        case TokenParametersOuterClass$TokenParameters.MEDIAMUTED_FIELD_NUMBER /* 72 */:
                        case TokenParametersOuterClass$TokenParameters.APPSETID_FIELD_NUMBER /* 73 */:
                        case TokenParametersOuterClass$TokenParameters.ENCRYPTEDTOPICS_FIELD_NUMBER /* 74 */:
                        case 75:
                        case TokenParametersOuterClass$TokenParameters.ADSERVICESVERSION_FIELD_NUMBER /* 76 */:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case JavaUtils.Constants.TABLET_HEIGHT_DP /* 90 */:
                        case 91:
                        case 92:
                        case 93:
                        case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
                        case 95:
                        case 96:
                        case 97:
                        case Predictor.GetBidMachineWinRateRequest.BID_PRICE_FIELD_NUMBER /* 98 */:
                        case Predictor.GetBidMachineWinRateRequest.WINRATE_MODEL_NAME_FIELD_NUMBER /* 99 */:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case ERROR_REASON_WAS_EXPIRED_VALUE:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case ASSET_RESPONSE_DATA_ERROR_VALUE:
                        case ASSET_WRITE_ERROR_VALUE:
                        case INVALID_INDEX_URL_VALUE:
                        case 116:
                        case ASSET_FAILED_STATUS_CODE_VALUE:
                        case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                        case JSON_ENCODE_ERROR_VALUE:
                        case MenuKt.InTransitionDuration /* 120 */:
                        case TPAT_ERROR_VALUE:
                        case INVALID_ADS_ENDPOINT_VALUE:
                        case INVALID_RI_ENDPOINT_VALUE:
                        case 124:
                        case INVALID_METRICS_ENDPOINT_VALUE:
                        case 126:
                        case 127:
                        case 128:
                        case 129:
                        case 130:
                        case MRAID_JS_WRITE_FAILED_VALUE:
                        case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                        case OMSDK_JS_WRITE_FAILED_VALUE:
                        case 134:
                        case 135:
                        case PRIVACY_URL_ERROR_VALUE:
                        case TPAT_RETRY_FAILED_VALUE:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                break;
        }
        return true;
    }

    private static Point w1(MediaCodecInfo mediaCodecInfo, Format format) {
        int i10 = format.f57317w;
        int i11 = format.f57316v;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : f61100v1) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            int i15 = z10 ? i14 : i13;
            if (!z10) {
                i13 = i14;
            }
            Point pointAlignVideoSizeV21 = mediaCodecInfo.alignVideoSizeV21(i15, i13);
            float f11 = format.f57318x;
            if (pointAlignVideoSizeV21 != null && mediaCodecInfo.isVideoSizeAndRateSupportedV21(pointAlignVideoSizeV21.x, pointAlignVideoSizeV21.y, f11)) {
                return pointAlignVideoSizeV21;
            }
        }
        return null;
    }

    private static List y1(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, Format format, boolean z10, boolean z11) throws MediaCodecUtil.DecoderQueryException {
        String str = format.f57309o;
        if (str == null) {
            return ImmutableList.of();
        }
        if (Util.f58026a >= 26 && androidx.media3.common.MimeTypes.VIDEO_DOLBY_VISION.equals(str) && !Api26.doesDisplaySupportDolbyVision(context)) {
            List<MediaCodecInfo> alternativeDecoderInfos = MediaCodecUtil.getAlternativeDecoderInfos(oVar, format, z10, z11);
            if (!alternativeDecoderInfos.isEmpty()) {
                return alternativeDecoderInfos;
            }
        }
        return MediaCodecUtil.getDecoderInfosSoftMatch(oVar, format, z10, z11);
    }

    protected static int z1(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.f57310p == -1) {
            return getCodecMaxInputSize(mediaCodecInfo, format);
        }
        int size = format.f57312r.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += ((byte[]) format.f57312r.get(i10)).length;
        }
        return format.f57310p + length;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void A0(Format format, MediaFormat mediaFormat) {
        int integer;
        int i10;
        MediaCodecAdapter mediaCodecAdapterV = V();
        if (mediaCodecAdapterV != null) {
            mediaCodecAdapterV.setVideoScalingMode(this.f61103a1);
        }
        if (this.f61115m1) {
            i10 = format.f57316v;
            integer = format.f57317w;
        } else {
            Assertions.checkNotNull(mediaFormat);
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i10 = integer2;
        }
        float f10 = format.f57320z;
        int i11 = format.f57319y;
        if (i11 == 90 || i11 == 270) {
            f10 = 1.0f / f10;
            int i12 = integer;
            integer = i10;
            i10 = i12;
        }
        this.f61112j1 = new VideoSize(i10, integer, f10);
        VideoSink videoSink = this.T0;
        if (videoSink == null || !this.f61121s1) {
            this.L0.setFrameRate(format.f57318x);
        } else {
            p1(videoSink, 1, format.buildUpon().setWidth(i10).setHeight(integer).setPixelWidthHeightRatio(f10).build());
        }
        this.f61121s1 = false;
    }

    protected MediaFormat B1(Format format, String str, d dVar, float f10, boolean z10, int i10) {
        Pair<Integer, Integer> codecProfileAndLevel;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.f57316v);
        mediaFormat.setInteger("height", format.f57317w);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.f57312r);
        MediaFormatUtil.maybeSetFloat(mediaFormat, "frame-rate", format.f57318x);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "rotation-degrees", format.f57319y);
        MediaFormatUtil.maybeSetColorInfo(mediaFormat, format.C);
        if (androidx.media3.common.MimeTypes.VIDEO_DOLBY_VISION.equals(format.f57309o) && (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) != null) {
            MediaFormatUtil.maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger("max-width", dVar.f61142a);
        mediaFormat.setInteger("max-height", dVar.f61143b);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", dVar.f61144c);
        int i11 = Util.f58026a;
        if (i11 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i10);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f61114l1));
        }
        return mediaFormat;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void C0(long j10) {
        super.C0(j10);
        if (this.f61115m1) {
            return;
        }
        this.f61108f1--;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected io.bidmachine.media3.exoplayer.j D(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        io.bidmachine.media3.exoplayer.j jVarCanReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        int i10 = jVarCanReuseCodec.f59887e;
        d dVar = (d) Assertions.checkNotNull(this.Q0);
        if (format2.f57316v > dVar.f61142a || format2.f57317w > dVar.f61143b) {
            i10 |= 256;
        }
        if (z1(mediaCodecInfo, format2) > dVar.f61144c) {
            i10 |= 64;
        }
        int i11 = i10;
        return new io.bidmachine.media3.exoplayer.j(mediaCodecInfo.f59995a, format, format2, i11 != 0 ? 0 : jVarCanReuseCodec.f59886d, i11);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void D0() {
        super.D0();
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.signalEndOfCurrentInputStream();
            this.T0.setStreamTimestampInfo(g0(), v1());
        } else {
            this.L0.onProcessedStreamChange();
        }
        this.f61121s1 = true;
        O1();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void E0(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (this.N0 != null && ((MediaCodecInfo) Assertions.checkNotNull(X())).f59996b.equals("video/av01") && (byteBuffer = decoderInputBuffer.f58454e) != null) {
            this.N0.queueInputBuffer(byteBuffer);
        }
        this.f61123u1 = 0;
        boolean z10 = this.f61115m1;
        if (!z10) {
            this.f61108f1++;
        }
        if (Util.f58026a >= 23 || !z10) {
            return;
        }
        R1(decoderInputBuffer.f58456g);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void F0(j4.a aVar) {
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.setWakeupListener(aVar);
        }
    }

    protected boolean G1(long j10, boolean z10) {
        int iZ = z(j10);
        if (iZ == 0) {
            return false;
        }
        if (z10) {
            io.bidmachine.media3.exoplayer.i iVar = this.A0;
            int i10 = iVar.f59858d + iZ;
            iVar.f59858d = i10;
            iVar.f59860f += this.f61108f1;
            iVar.f59858d = i10 + this.P0.size();
        } else {
            this.A0.f59864j++;
            k2(iZ + this.P0.size(), this.f61108f1);
        }
        S();
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.flush(false);
        }
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean H0(long j10, long j11, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, Format format) throws ExoPlaybackException {
        Assertions.checkNotNull(mediaCodecAdapter);
        long jF0 = j12 - f0();
        l2(j12);
        if (this.T0 != null) {
            if (!z10 || z11) {
                return this.T0.handleInputFrame(v1() + j12, z11, new b(mediaCodecAdapter, i10, jF0));
            }
            h2(mediaCodecAdapter, i10, jF0);
            return true;
        }
        int frameReleaseAction = this.L0.getFrameReleaseAction(j12, j10, j11, g0(), z10, z11, this.M0);
        if (frameReleaseAction == 0) {
            long jNanoTime = c().nanoTime();
            P1(jF0, jNanoTime, format);
            V1(mediaCodecAdapter, i10, jF0, jNanoTime);
            n2(this.M0.getEarlyUs());
            return true;
        }
        if (frameReleaseAction == 1) {
            T1((MediaCodecAdapter) Assertions.checkStateNotNull(mediaCodecAdapter), i10, jF0, format);
            return true;
        }
        if (frameReleaseAction == 2) {
            t1(mediaCodecAdapter, i10, jF0);
            n2(this.M0.getEarlyUs());
            return true;
        }
        if (frameReleaseAction == 3) {
            h2(mediaCodecAdapter, i10, jF0);
            n2(this.M0.getEarlyUs());
            return true;
        }
        if (frameReleaseAction == 4 || frameReleaseAction == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(frameReleaseAction));
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected MediaCodecDecoderException J(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th, mediaCodecInfo, this.W0);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void M0() {
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.signalEndOfCurrentInputStream();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void N0() {
        super.N0();
        this.P0.clear();
        this.f61122t1 = false;
        this.f61108f1 = 0;
        this.f61123u1 = 0;
        io.bidmachine.media3.exoplayer.video.a aVar = this.N0;
        if (aVar != null) {
            aVar.reset();
        }
    }

    protected void R1(long j10) {
        g1(j10);
        K1(this.f61112j1);
        this.A0.f59859e++;
        I1();
        C0(j10);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int W(DecoderInputBuffer decoderInputBuffer) {
        return (Util.f58026a >= 34 && this.f61115m1 && E1(decoderInputBuffer)) ? 32 : 0;
    }

    protected void W1(MediaCodecAdapter mediaCodecAdapter, int i10, long j10, long j11) {
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, j11);
        TraceUtil.endSection();
        this.A0.f59859e++;
        this.f61107e1 = 0;
        if (this.T0 == null) {
            K1(this.f61112j1);
            I1();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean X0(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (F1(decoderInputBuffer) || decoderInputBuffer.isEncrypted()) {
            return false;
        }
        boolean zE1 = E1(decoderInputBuffer);
        if ((!zE1 && !this.f61122t1) || decoderInputBuffer.hasSupplementalData()) {
            return false;
        }
        if (decoderInputBuffer.notDependedOn()) {
            decoderInputBuffer.clear();
            if (zE1) {
                this.A0.f59858d++;
            } else if (this.f61122t1) {
                this.P0.add(Long.valueOf(decoderInputBuffer.f58456g));
                this.f61123u1++;
            }
            return true;
        }
        if (this.N0 != null && ((MediaCodecInfo) Assertions.checkNotNull(X())).f59996b.equals("video/av01") && (byteBuffer = decoderInputBuffer.f58454e) != null) {
            boolean z10 = zE1 || this.f61123u1 <= 0;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            byteBufferAsReadOnlyBuffer.flip();
            int iSampleLimitAfterSkippingNonReferenceFrame = this.N0.sampleLimitAfterSkippingNonReferenceFrame(byteBufferAsReadOnlyBuffer, z10);
            boolean z11 = ((d) Assertions.checkNotNull(this.Q0)).f61144c + iSampleLimitAfterSkippingNonReferenceFrame < byteBufferAsReadOnlyBuffer.capacity();
            if (iSampleLimitAfterSkippingNonReferenceFrame != byteBufferAsReadOnlyBuffer.limit() && z11) {
                ((ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.f58454e)).position(iSampleLimitAfterSkippingNonReferenceFrame);
                if (zE1) {
                    this.A0.f59858d++;
                } else if (this.f61122t1) {
                    this.P0.add(Long.valueOf(decoderInputBuffer.f58456g));
                    this.f61123u1++;
                }
                return true;
            }
        }
        return false;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean Y() {
        return this.f61115m1 && Util.f58026a < 23;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean Y0(MediaCodecInfo mediaCodecInfo) {
        return D1(mediaCodecInfo);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected float Z(float f10, Format format, Format[] formatArr) {
        float fMax = -1.0f;
        for (Format format2 : formatArr) {
            float f11 = format2.f57318x;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    protected void a2(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.setOutputSurface(surface);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected List b0(io.bidmachine.media3.exoplayer.mediacodec.o oVar, Format format, boolean z10) {
        return MediaCodecUtil.getDecoderInfosSortedByFormatSupport(y1(this.G0, oVar, format, z10, this.f61115m1), format);
    }

    protected boolean b2(long j10, long j11, boolean z10) {
        return j10 < -500000 && !z10;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int c1(io.bidmachine.media3.exoplayer.mediacodec.o oVar, Format format) {
        return i2(this.G0, oVar, format);
    }

    protected boolean c2(long j10, long j11, boolean z10) {
        return j10 < -30000 && !z10;
    }

    protected boolean d2(long j10, long j11) {
        return j10 < -30000 && j11 > 100000;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected MediaCodecAdapter.Configuration e0(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f10) {
        String str = mediaCodecInfo.f59997c;
        d dVarX1 = x1(mediaCodecInfo, format, i());
        this.Q0 = dVarX1;
        MediaFormat mediaFormatB1 = B1(format, str, dVarX1, f10, this.K0, this.f61115m1 ? this.f61116n1 : 0);
        Surface surfaceC1 = C1(mediaCodecInfo);
        N1(mediaFormatB1);
        return MediaCodecAdapter.Configuration.createForVideoDecoding(mediaCodecInfo, mediaFormatB1, format, surfaceC1, mediaCrypto);
    }

    protected boolean e2() {
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public void enableMayRenderStartOfStream() {
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.enableMayRenderStartOfStream();
        } else {
            this.L0.allowReleaseFirstFrameBeforeStarted();
        }
    }

    protected boolean f2(MediaCodecInfo mediaCodecInfo) {
        return Util.f58026a >= 35 && mediaCodecInfo.f60005k;
    }

    protected boolean g2(MediaCodecInfo mediaCodecInfo) {
        return Util.f58026a >= 23 && !this.f61115m1 && !q1(mediaCodecInfo.f59995a) && (!mediaCodecInfo.f60001g || PlaceholderSurface.isSecureSupported(this.G0));
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    protected void h2(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        TraceUtil.beginSection("skipVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, false);
        TraceUtil.endSection();
        this.A0.f59860f++;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.h4.b
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
        if (i10 == 1) {
            Y1(obj);
            return;
        }
        if (i10 == 7) {
            s sVar = (s) Assertions.checkNotNull(obj);
            this.f61118p1 = sVar;
            VideoSink videoSink = this.T0;
            if (videoSink != null) {
                videoSink.setVideoFrameMetadataListener(sVar);
                return;
            }
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) Assertions.checkNotNull(obj)).intValue();
            if (this.f61116n1 != iIntValue) {
                this.f61116n1 = iIntValue;
                if (this.f61115m1) {
                    L0();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 4) {
            this.f61103a1 = ((Integer) Assertions.checkNotNull(obj)).intValue();
            MediaCodecAdapter mediaCodecAdapterV = V();
            if (mediaCodecAdapterV != null) {
                mediaCodecAdapterV.setVideoScalingMode(this.f61103a1);
                return;
            }
            return;
        }
        if (i10 == 5) {
            int iIntValue2 = ((Integer) Assertions.checkNotNull(obj)).intValue();
            this.f61104b1 = iIntValue2;
            VideoSink videoSink2 = this.T0;
            if (videoSink2 != null) {
                videoSink2.setChangeFrameRateStrategy(iIntValue2);
                return;
            } else {
                this.L0.setChangeFrameRateStrategy(iIntValue2);
                return;
            }
        }
        if (i10 == 13) {
            setVideoEffects((List) Assertions.checkNotNull(obj));
            return;
        }
        if (i10 == 14) {
            io.bidmachine.media3.common.util.x xVar = (io.bidmachine.media3.common.util.x) Assertions.checkNotNull(obj);
            if (xVar.getWidth() == 0 || xVar.getHeight() == 0) {
                return;
            }
            this.Y0 = xVar;
            VideoSink videoSink3 = this.T0;
            if (videoSink3 != null) {
                videoSink3.setOutputSurfaceInfo((Surface) Assertions.checkStateNotNull(this.W0), xVar);
                return;
            }
            return;
        }
        if (i10 == 16) {
            this.f61114l1 = ((Integer) Assertions.checkNotNull(obj)).intValue();
            j2();
        } else {
            if (i10 != 17) {
                super.handleMessage(i10, obj);
                return;
            }
            Surface surface = this.W0;
            Y1(null);
            ((MediaCodecVideoRenderer) Assertions.checkNotNull(obj)).handleMessage(1, surface);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isEnded() {
        VideoSink videoSink;
        return super.isEnded() && ((videoSink = this.T0) == null || videoSink.isEnded());
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isReady() {
        boolean zIsReady = super.isReady();
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            return videoSink.isReady(zIsReady);
        }
        if (zIsReady && (V() == null || this.f61115m1)) {
            return true;
        }
        return this.L0.isReady(zIsReady);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void j0(DecoderInputBuffer decoderInputBuffer) {
        if (this.S0) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.f58457h);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4) {
                    if (b12 == 0 || b12 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        X1((MediaCodecAdapter) Assertions.checkNotNull(V()), bArr);
                    }
                }
            }
        }
    }

    protected void k2(int i10, int i11) {
        io.bidmachine.media3.exoplayer.i iVar = this.A0;
        iVar.f59862h += i10;
        int i12 = i10 + i11;
        iVar.f59861g += i12;
        this.f61106d1 += i12;
        int i13 = this.f61107e1 + i12;
        this.f61107e1 = i13;
        iVar.f59863i = Math.max(i13, iVar.f59863i);
        int i14 = this.J0;
        if (i14 <= 0 || this.f61106d1 < i14) {
            return;
        }
        H1();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void m() {
        this.f61113k1 = null;
        this.f61120r1 = -9223372036854775807L;
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.onRendererDisabled();
        } else {
            this.L0.onDisabled();
        }
        O1();
        this.Z0 = false;
        this.f61117o1 = null;
        try {
            super.m();
        } finally {
            this.I0.disabled(this.A0);
            this.I0.videoSizeChanged(VideoSize.f57785e);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void n(boolean z10, boolean z11) {
        super.n(z10, z11);
        boolean z12 = d().f59964b;
        Assertions.checkState((z12 && this.f61116n1 == 0) ? false : true);
        if (this.f61115m1 != z12) {
            this.f61115m1 = z12;
            L0();
        }
        this.I0.enabled(this.A0);
        if (!this.U0) {
            if (this.V0 != null && this.T0 == null) {
                l lVarBuild = new l.b(this.G0, this.L0).setClock(c()).build();
                lVarBuild.setTotalVideoInputCount(1);
                this.T0 = lVarBuild.getSink(0);
            }
            this.U0 = true;
        }
        VideoSink videoSink = this.T0;
        if (videoSink == null) {
            this.L0.setClock(c());
            this.L0.onEnabled(z11);
            return;
        }
        videoSink.setListener(new a(), MoreExecutors.directExecutor());
        s sVar = this.f61118p1;
        if (sVar != null) {
            this.T0.setVideoFrameMetadataListener(sVar);
        }
        if (this.W0 != null && !this.Y0.equals(io.bidmachine.media3.common.util.x.f58137c)) {
            this.T0.setOutputSurfaceInfo(this.W0, this.Y0);
        }
        this.T0.setChangeFrameRateStrategy(this.f61104b1);
        this.T0.setPlaybackSpeed(h0());
        List<Object> list = this.V0;
        if (list != null) {
            this.T0.setVideoEffects(list);
        }
        this.T0.onRendererEnabled(z11);
        j4.a aVarI0 = i0();
        if (aVarI0 != null) {
            this.T0.setWakeupListener(aVarI0);
        }
    }

    protected void n2(long j10) {
        this.A0.addVideoFrameProcessingOffset(j10);
        this.f61109g1 += j10;
        this.f61110h1++;
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void o() {
        super.o();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void p(long j10, boolean z10) {
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            if (!z10) {
                videoSink.flush(true);
            }
            this.T0.setStreamTimestampInfo(g0(), v1());
            this.f61121s1 = true;
        }
        super.p(j10, z10);
        if (this.T0 == null) {
            this.L0.reset();
        }
        if (z10) {
            VideoSink videoSink2 = this.T0;
            if (videoSink2 != null) {
                videoSink2.join(false);
            } else {
                this.L0.join(false);
            }
        }
        O1();
        this.f61107e1 = 0;
    }

    protected void p1(VideoSink videoSink, int i10, Format format) {
        List<Object> listOf = this.V0;
        if (listOf == null) {
            listOf = ImmutableList.of();
        }
        videoSink.onInputStreamChanged(i10, format, listOf);
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void q() {
        super.q();
        VideoSink videoSink = this.T0;
        if (videoSink == null || !this.H0) {
            return;
        }
        videoSink.release();
    }

    protected boolean q1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            try {
                if (!f61101w1) {
                    f61102x1 = u1();
                    f61101w1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f61102x1;
    }

    protected void r1(MediaCodecAdapter mediaCodecAdapter) {
        mediaCodecAdapter.detachOutputSurface();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    @CallSuper
    public void render(long j10, long j11) throws ExoPlaybackException {
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            try {
                videoSink.render(j10, j11);
            } catch (VideoSink.VideoSinkException e10) {
                throw a(e10, e10.format, 7001);
            }
        }
        super.render(j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void s() {
        try {
            super.s();
        } finally {
            this.U0 = false;
            this.f61119q1 = -9223372036854775807L;
            U1();
        }
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.setPlaybackSpeed(f10);
        } else {
            this.L0.setPlaybackSpeed(f10);
        }
    }

    public void setVideoEffects(List<Object> list) {
        this.V0 = list;
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.setVideoEffects(list);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.video.t.b
    public boolean shouldDropFrame(long j10, long j11, boolean z10) {
        return c2(j10, j11, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.video.t.b
    public boolean shouldForceReleaseFrame(long j10, long j11) {
        return d2(j10, j11);
    }

    @Override // io.bidmachine.media3.exoplayer.video.t.b
    public boolean shouldIgnoreFrame(long j10, long j11, long j12, boolean z10, boolean z11) throws ExoPlaybackException {
        if (this.O0 != -9223372036854775807L) {
            this.f61122t1 = j11 > g() + 200000 && j10 < this.O0;
        }
        return b2(j10, j12, z10) && G1(j11, z11);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void t() {
        super.t();
        this.f61106d1 = 0;
        this.f61105c1 = c().elapsedRealtime();
        this.f61109g1 = 0L;
        this.f61110h1 = 0;
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.onRendererStarted();
        } else {
            this.L0.onStarted();
        }
    }

    protected void t1(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        TraceUtil.beginSection("dropVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, false);
        TraceUtil.endSection();
        k2(0, 1);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void u() {
        H1();
        J1();
        VideoSink videoSink = this.T0;
        if (videoSink != null) {
            videoSink.onRendererStopped();
        } else {
            this.L0.onStopped();
        }
        super.u();
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer, io.bidmachine.media3.exoplayer.h
    protected void v(Format[] formatArr, long j10, long j11, z.b bVar) {
        super.v(formatArr, j10, j11, bVar);
        if (this.f61119q1 == -9223372036854775807L) {
            this.f61119q1 = j10;
        }
        m2(bVar);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean v0(Format format) throws ExoPlaybackException {
        VideoSink videoSink = this.T0;
        if (videoSink == null || videoSink.isInitialized()) {
            return true;
        }
        try {
            return this.T0.initialize(format);
        } catch (VideoSink.VideoSinkException e10) {
            throw a(e10, format, 7000);
        }
    }

    protected long v1() {
        return -this.f61119q1;
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void w0(Exception exc) {
        Log.e("MediaCodecVideoRenderer", "Video codec error", exc);
        this.I0.videoCodecError(exc);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void x0(String str, MediaCodecAdapter.Configuration configuration, long j10, long j11) {
        this.I0.decoderInitialized(str, j10, j11);
        this.R0 = q1(str);
        this.S0 = ((MediaCodecInfo) Assertions.checkNotNull(X())).isHdr10PlusOutOfBandMetadataSupported();
        O1();
    }

    protected d x1(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int codecMaxInputSize;
        int iMax = format.f57316v;
        int iMax2 = format.f57317w;
        int iZ1 = z1(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (iZ1 != -1 && (codecMaxInputSize = getCodecMaxInputSize(mediaCodecInfo, format)) != -1) {
                iZ1 = Math.min((int) (iZ1 * 1.5f), codecMaxInputSize);
            }
            return new d(iMax, iMax2, iZ1);
        }
        int length = formatArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            Format formatBuild = formatArr[i10];
            if (format.C != null && formatBuild.C == null) {
                formatBuild = formatBuild.buildUpon().setColorInfo(format.C).build();
            }
            if (mediaCodecInfo.canReuseCodec(format, formatBuild).f59886d != 0) {
                int i11 = formatBuild.f57316v;
                z10 |= i11 == -1 || formatBuild.f57317w == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, formatBuild.f57317w);
                iZ1 = Math.max(iZ1, z1(mediaCodecInfo, formatBuild));
            }
        }
        if (z10) {
            Log.w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointW1 = w1(mediaCodecInfo, format);
            if (pointW1 != null) {
                iMax = Math.max(iMax, pointW1.x);
                iMax2 = Math.max(iMax2, pointW1.y);
                iZ1 = Math.max(iZ1, getCodecMaxInputSize(mediaCodecInfo, format.buildUpon().setWidth(iMax).setHeight(iMax2).build()));
                Log.w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new d(iMax, iMax2, iZ1);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void y0(String str) {
        this.I0.decoderReleased(str);
    }

    @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected io.bidmachine.media3.exoplayer.j z0(i3 i3Var) {
        io.bidmachine.media3.exoplayer.j jVarZ0 = super.z0(i3Var);
        this.I0.inputFormatChanged((Format) Assertions.checkNotNull(i3Var.f59870b), jVarZ0);
        return jVarZ0;
    }

    @Deprecated
    public MediaCodecVideoRenderer(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, long j10) {
        this(new c(context).setMediaCodecSelector(oVar).setAllowedJoiningTimeMs(j10));
    }

    @Deprecated
    public MediaCodecVideoRenderer(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, long j10, @Nullable Handler handler, @Nullable f0 f0Var, int i10) {
        this(new c(context).setMediaCodecSelector(oVar).setAllowedJoiningTimeMs(j10).setEventHandler(handler).setEventListener(f0Var).setMaxDroppedFramesToNotify(i10));
    }

    @Deprecated
    public MediaCodecVideoRenderer(Context context, io.bidmachine.media3.exoplayer.mediacodec.o oVar, long j10, boolean z10, @Nullable Handler handler, @Nullable f0 f0Var, int i10) {
        this(new c(context).setMediaCodecSelector(oVar).setAllowedJoiningTimeMs(j10).setEnableDecoderFallback(z10).setEventHandler(handler).setEventListener(f0Var).setMaxDroppedFramesToNotify(i10));
    }

    @Deprecated
    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, io.bidmachine.media3.exoplayer.mediacodec.o oVar, long j10, boolean z10, @Nullable Handler handler, @Nullable f0 f0Var, int i10) {
        this(new c(context).setMediaCodecSelector(oVar).setCodecAdapterFactory(factory).setAllowedJoiningTimeMs(j10).setEnableDecoderFallback(z10).setEventHandler(handler).setEventListener(f0Var).setMaxDroppedFramesToNotify(i10));
    }

    @Deprecated
    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, io.bidmachine.media3.exoplayer.mediacodec.o oVar, long j10, boolean z10, @Nullable Handler handler, @Nullable f0 f0Var, int i10, float f10) {
        this(new c(context).setMediaCodecSelector(oVar).setCodecAdapterFactory(factory).setAllowedJoiningTimeMs(j10).setEnableDecoderFallback(z10).setEventHandler(handler).setEventListener(f0Var).setMaxDroppedFramesToNotify(i10).setAssumedMinimumCodecOperatingRate(f10));
    }

    @Deprecated
    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, io.bidmachine.media3.exoplayer.mediacodec.o oVar, long j10, boolean z10, @Nullable Handler handler, @Nullable f0 f0Var, int i10, float f10, @Nullable g0 g0Var) {
        this(new c(context).setMediaCodecSelector(oVar).setCodecAdapterFactory(factory).setAllowedJoiningTimeMs(j10).setEnableDecoderFallback(z10).setEventHandler(handler).setEventListener(f0Var).setMaxDroppedFramesToNotify(i10).setAssumedMinimumCodecOperatingRate(f10).setVideoSink(g0Var == null ? null : g0Var.getSink(0)));
    }

    @Deprecated
    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, io.bidmachine.media3.exoplayer.mediacodec.o oVar, long j10, boolean z10, @Nullable Handler handler, @Nullable f0 f0Var, int i10, float f10, @Nullable VideoSink videoSink) {
        this(new c(context).setMediaCodecSelector(oVar).setCodecAdapterFactory(factory).setAllowedJoiningTimeMs(j10).setEnableDecoderFallback(z10).setEventHandler(handler).setEventListener(f0Var).setMaxDroppedFramesToNotify(i10).setAssumedMinimumCodecOperatingRate(f10).setVideoSink(videoSink));
    }

    protected MediaCodecVideoRenderer(c cVar) {
        super(2, cVar.f61132d, cVar.f61131c, cVar.f61134f, cVar.f61138j);
        Context applicationContext = cVar.f61129a.getApplicationContext();
        this.G0 = applicationContext;
        this.J0 = cVar.f61137i;
        this.T0 = cVar.f61139k;
        this.I0 = new f0.a(cVar.f61135g, cVar.f61136h);
        this.H0 = this.T0 == null;
        this.L0 = new t(applicationContext, this, cVar.f61133e);
        this.M0 = new t.a();
        this.K0 = s1();
        this.Y0 = io.bidmachine.media3.common.util.x.f58137c;
        this.f61103a1 = 1;
        this.f61104b1 = 0;
        this.f61112j1 = VideoSize.f57785e;
        this.f61116n1 = 0;
        this.f61113k1 = null;
        this.f61114l1 = -1000;
        this.f61119q1 = -9223372036854775807L;
        this.f61120r1 = -9223372036854775807L;
        this.N0 = cVar.f61140l ? new io.bidmachine.media3.exoplayer.video.a() : null;
        this.P0 = new PriorityQueue();
        this.O0 = cVar.f61141m != -9223372036854775807L ? -cVar.f61141m : -9223372036854775807L;
    }
}
