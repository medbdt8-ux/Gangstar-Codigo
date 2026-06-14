package io.bidmachine.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.PlaybackException;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.TraceUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.a0;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.audio.z;
import io.bidmachine.media3.exoplayer.drm.DrmSession;
import io.bidmachine.media3.exoplayer.i3;
import io.bidmachine.media3.exoplayer.j4;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter;
import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil;
import io.bidmachine.media3.extractor.OpusUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import r7.b2;

/* JADX INFO: loaded from: classes9.dex */
public abstract class MediaCodecRenderer extends io.bidmachine.media3.exoplayer.h {
    private static final byte[] F0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private final MediaCodec.BufferInfo A;
    protected io.bidmachine.media3.exoplayer.i A0;
    private final ArrayDeque B;
    private c B0;
    private final z C;
    private long C0;
    private Format D;
    private boolean D0;
    private Format E;
    private boolean E0;
    private DrmSession F;
    private DrmSession G;
    private j4.a H;
    private MediaCrypto I;
    private long J;
    private float K;
    private float L;
    private MediaCodecAdapter M;
    private Format N;
    private MediaFormat O;
    private boolean P;
    private float Q;
    private ArrayDeque R;
    private DecoderInitializationException S;
    private MediaCodecInfo T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f60008a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f60009b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f60010c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private long f60011d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f60012e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f60013f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ByteBuffer f60014g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f60015h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f60016i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f60017j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f60018k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f60019l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f60020m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f60021n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f60022o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f60023p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f60024q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f60025r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final MediaCodecAdapter.Factory f60026s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f60027s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final o f60028t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private long f60029t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f60030u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private long f60031u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final float f60032v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f60033v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final DecoderInputBuffer f60034w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f60035w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final DecoderInputBuffer f60036x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f60037x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final DecoderInputBuffer f60038y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f60039y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final h f60040z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private ExoPlaybackException f60041z0;

    @RequiresApi(31)
    private static final class Api31 {
        public static void setLogSessionIdToMediaCodecFormat(MediaCodecAdapter.Configuration configuration, b2 b2Var) {
            LogSessionId logSessionId = b2Var.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            configuration.f59989b.setString("log-session-id", logSessionId.getStringId());
        }
    }

    private final class b implements MediaCodecAdapter.a {
        private b() {
        }

        @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter.a
        public void onInputBufferAvailable() {
            if (MediaCodecRenderer.this.H != null) {
                MediaCodecRenderer.this.H.onWakeup();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter.a
        public void onOutputBufferAvailable() {
            if (MediaCodecRenderer.this.H != null) {
                MediaCodecRenderer.this.H.onWakeup();
            }
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f60043e = new c(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f60044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f60045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f60046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a0 f60047d = new a0();

        public c(long j10, long j11, long j12) {
            this.f60044a = j10;
            this.f60045b = j11;
            this.f60046c = j12;
        }
    }

    public MediaCodecRenderer(int i10, MediaCodecAdapter.Factory factory, o oVar, boolean z10, float f10) {
        super(i10);
        this.f60026s = factory;
        this.f60028t = (o) Assertions.checkNotNull(oVar);
        this.f60030u = z10;
        this.f60032v = f10;
        this.f60034w = DecoderInputBuffer.newNoDataInstance();
        this.f60036x = new DecoderInputBuffer(0);
        this.f60038y = new DecoderInputBuffer(2);
        h hVar = new h();
        this.f60040z = hVar;
        this.A = new MediaCodec.BufferInfo();
        this.K = 1.0f;
        this.L = 1.0f;
        this.J = -9223372036854775807L;
        this.B = new ArrayDeque();
        this.B0 = c.f60043e;
        hVar.ensureSpaceForWrite(0);
        hVar.f58454e.order(ByteOrder.nativeOrder());
        this.C = new z();
        this.Q = -1.0f;
        this.U = 0;
        this.f60021n0 = 0;
        this.f60012e0 = -1;
        this.f60013f0 = -1;
        this.f60011d0 = -9223372036854775807L;
        this.f60029t0 = -9223372036854775807L;
        this.f60031u0 = -9223372036854775807L;
        this.C0 = -9223372036854775807L;
        this.f60009b0 = -9223372036854775807L;
        this.f60022o0 = 0;
        this.f60023p0 = 0;
        this.A0 = new io.bidmachine.media3.exoplayer.i();
    }

    private void B() {
        Assertions.checkState(!this.f60033v0);
        i3 i3VarE = e();
        this.f60038y.clear();
        do {
            this.f60038y.clear();
            int iX = x(i3VarE, this.f60038y, 0);
            if (iX == -5) {
                z0(i3VarE);
                return;
            }
            if (iX == -4) {
                if (!this.f60038y.isEndOfStream()) {
                    this.f60029t0 = Math.max(this.f60029t0, this.f60038y.f58456g);
                    if (hasReadStreamToEnd() || this.f60036x.isLastSample()) {
                        this.f60031u0 = this.f60029t0;
                    }
                    if (this.f60037x0) {
                        Format format = (Format) Assertions.checkNotNull(this.D);
                        this.E = format;
                        if (Objects.equals(format.f57309o, "audio/opus") && !this.E.f57312r.isEmpty()) {
                            this.E = this.E.buildUpon().setEncoderDelay(OpusUtil.getPreSkipSamples((byte[]) this.E.f57312r.get(0))).build();
                        }
                        A0(this.E, null);
                        this.f60037x0 = false;
                    }
                    this.f60038y.flip();
                    Format format2 = this.E;
                    if (format2 != null && Objects.equals(format2.f57309o, "audio/opus")) {
                        if (this.f60038y.hasSupplementalData()) {
                            DecoderInputBuffer decoderInputBuffer = this.f60038y;
                            decoderInputBuffer.f58452b = this.E;
                            j0(decoderInputBuffer);
                        }
                        if (OpusUtil.needToDecodeOpusFrame(g(), this.f60038y.f58456g)) {
                            this.C.packetize(this.f60038y, this.E.f57312r);
                        }
                    }
                    if (!l0()) {
                        break;
                    }
                } else {
                    this.f60033v0 = true;
                    this.f60031u0 = this.f60029t0;
                    return;
                }
            } else {
                if (iX != -3) {
                    throw new IllegalStateException();
                }
                if (hasReadStreamToEnd()) {
                    this.f60031u0 = this.f60029t0;
                    return;
                }
                return;
            }
        } while (this.f60040z.append(this.f60038y));
        this.f60018k0 = true;
    }

    private boolean C(long j10, long j11) {
        boolean z10;
        Assertions.checkState(!this.f60035w0);
        if (this.f60040z.hasSamples()) {
            h hVar = this.f60040z;
            if (!H0(j10, j11, null, hVar.f58454e, this.f60013f0, 0, hVar.getSampleCount(), this.f60040z.getFirstSampleTimeUs(), r0(g(), this.f60040z.getLastSampleTimeUs()), this.f60040z.isEndOfStream(), (Format) Assertions.checkNotNull(this.E))) {
                return false;
            }
            C0(this.f60040z.getLastSampleTimeUs());
            this.f60040z.clear();
            z10 = false;
        } else {
            z10 = false;
        }
        if (this.f60033v0) {
            this.f60035w0 = true;
            return z10;
        }
        if (this.f60018k0) {
            Assertions.checkState(this.f60040z.append(this.f60038y));
            this.f60018k0 = z10;
        }
        if (this.f60019l0) {
            if (this.f60040z.hasSamples()) {
                return true;
            }
            K();
            this.f60019l0 = z10;
            t0();
            if (!this.f60017j0) {
                return z10;
            }
        }
        B();
        if (this.f60040z.hasSamples()) {
            this.f60040z.flip();
        }
        if (this.f60040z.hasSamples() || this.f60033v0 || this.f60019l0) {
            return true;
        }
        return z10;
    }

    private int E(String str) {
        int i10 = Util.f58026a;
        if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = Build.MODEL;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i10 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = Build.DEVICE;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private static boolean F(String str) {
        return Util.f58026a <= 23 && "OMX.google.vorbis.decoder".equals(str);
    }

    private static boolean G(String str) {
        return Util.f58026a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private void G0() throws ExoPlaybackException {
        int i10 = this.f60023p0;
        if (i10 == 1) {
            R();
            return;
        }
        if (i10 == 2) {
            R();
            f1();
        } else if (i10 == 3) {
            K0();
        } else {
            this.f60035w0 = true;
            M0();
        }
    }

    private static boolean H(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f59995a;
        int i10 = Util.f58026a;
        return (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i10 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && mediaCodecInfo.f60001g);
    }

    private static boolean I(String str) {
        return Util.f58026a == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void I0() {
        this.f60027s0 = true;
        MediaFormat outputFormat = ((MediaCodecAdapter) Assertions.checkNotNull(this.M)).getOutputFormat();
        if (this.U != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.Z = true;
        } else {
            this.O = outputFormat;
            this.P = true;
        }
    }

    private boolean J0(int i10) throws ExoPlaybackException {
        i3 i3VarE = e();
        this.f60034w.clear();
        int iX = x(i3VarE, this.f60034w, i10 | 4);
        if (iX == -5) {
            z0(i3VarE);
            return true;
        }
        if (iX != -4 || !this.f60034w.isEndOfStream()) {
            return false;
        }
        this.f60033v0 = true;
        G0();
        return false;
    }

    private void K() {
        this.f60019l0 = false;
        this.f60040z.clear();
        this.f60038y.clear();
        this.f60018k0 = false;
        this.f60017j0 = false;
        this.C.reset();
    }

    private void K0() {
        L0();
        t0();
    }

    private boolean L() {
        if (this.f60024q0) {
            this.f60022o0 = 1;
            if (this.W) {
                this.f60023p0 = 3;
                return false;
            }
            this.f60023p0 = 1;
        }
        return true;
    }

    private void M() {
        if (!this.f60024q0) {
            K0();
        } else {
            this.f60022o0 = 1;
            this.f60023p0 = 3;
        }
    }

    private boolean N() throws ExoPlaybackException {
        if (this.f60024q0) {
            this.f60022o0 = 1;
            if (this.W) {
                this.f60023p0 = 3;
                return false;
            }
            this.f60023p0 = 2;
        } else {
            f1();
        }
        return true;
    }

    private boolean O(long j10, long j11) throws ExoPlaybackException {
        boolean z10;
        boolean zH0;
        ByteBuffer byteBuffer;
        int i10;
        MediaCodec.BufferInfo bufferInfo;
        int iDequeueOutputBufferIndex;
        MediaCodecAdapter mediaCodecAdapter = (MediaCodecAdapter) Assertions.checkNotNull(this.M);
        if (!k0()) {
            if (this.X && this.f60025r0) {
                try {
                    iDequeueOutputBufferIndex = mediaCodecAdapter.dequeueOutputBufferIndex(this.A);
                } catch (IllegalStateException unused) {
                    G0();
                    if (this.f60035w0) {
                        L0();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBufferIndex = mediaCodecAdapter.dequeueOutputBufferIndex(this.A);
            }
            if (iDequeueOutputBufferIndex < 0) {
                if (iDequeueOutputBufferIndex == -2) {
                    I0();
                    return true;
                }
                if (this.f60008a0 && (this.f60033v0 || this.f60022o0 == 2)) {
                    G0();
                }
                long j12 = this.f60009b0;
                if (j12 != -9223372036854775807L && j12 + 100 < c().currentTimeMillis()) {
                    G0();
                }
                return false;
            }
            if (this.Z) {
                this.Z = false;
                mediaCodecAdapter.releaseOutputBuffer(iDequeueOutputBufferIndex, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo2 = this.A;
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                G0();
                return false;
            }
            this.f60013f0 = iDequeueOutputBufferIndex;
            ByteBuffer outputBuffer = mediaCodecAdapter.getOutputBuffer(iDequeueOutputBufferIndex);
            this.f60014g0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.A.offset);
                ByteBuffer byteBuffer2 = this.f60014g0;
                MediaCodec.BufferInfo bufferInfo3 = this.A;
                byteBuffer2.limit(bufferInfo3.offset + bufferInfo3.size);
            }
            this.f60015h0 = this.A.presentationTimeUs < g();
            long j13 = this.f60031u0;
            this.f60016i0 = j13 != -9223372036854775807L && j13 <= this.A.presentationTimeUs;
            g1(this.A.presentationTimeUs);
        }
        if (this.X && this.f60025r0) {
            try {
                byteBuffer = this.f60014g0;
                i10 = this.f60013f0;
                bufferInfo = this.A;
                z10 = false;
            } catch (IllegalStateException unused2) {
                z10 = false;
            }
            try {
                zH0 = H0(j10, j11, mediaCodecAdapter, byteBuffer, i10, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.f60015h0, this.f60016i0, (Format) Assertions.checkNotNull(this.E));
            } catch (IllegalStateException unused3) {
                G0();
                if (this.f60035w0) {
                    L0();
                }
                return z10;
            }
        } else {
            z10 = false;
            ByteBuffer byteBuffer3 = this.f60014g0;
            int i11 = this.f60013f0;
            MediaCodec.BufferInfo bufferInfo4 = this.A;
            zH0 = H0(j10, j11, mediaCodecAdapter, byteBuffer3, i11, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f60015h0, this.f60016i0, (Format) Assertions.checkNotNull(this.E));
        }
        if (zH0) {
            C0(this.A.presentationTimeUs);
            boolean z11 = (this.A.flags & 4) != 0 ? true : z10;
            if (!z11 && this.f60025r0 && this.f60016i0) {
                this.f60009b0 = c().currentTimeMillis();
            }
            Q0();
            if (!z11) {
                return true;
            }
            G0();
        }
        return z10;
    }

    private boolean P(MediaCodecInfo mediaCodecInfo, Format format, DrmSession drmSession, DrmSession drmSession2) {
        q7.b cryptoConfig;
        q7.b cryptoConfig2;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 != null && drmSession != null && (cryptoConfig = drmSession2.getCryptoConfig()) != null && (cryptoConfig2 = drmSession.getCryptoConfig()) != null && cryptoConfig.getClass().equals(cryptoConfig2.getClass())) {
            if (!(cryptoConfig instanceof io.bidmachine.media3.exoplayer.drm.v)) {
                return false;
            }
            if (!drmSession2.getSchemeUuid().equals(drmSession.getSchemeUuid()) || Util.f58026a < 23) {
                return true;
            }
            UUID uuid = C.f57226e;
            if (!uuid.equals(drmSession.getSchemeUuid()) && !uuid.equals(drmSession2.getSchemeUuid())) {
                if (mediaCodecInfo.f60001g) {
                    return false;
                }
                return drmSession2.getState() == 2 || ((drmSession2.getState() == 3 || drmSession2.getState() == 4) && drmSession2.requiresSecureDecoder((String) Assertions.checkNotNull(format.f57309o)));
            }
        }
        return true;
    }

    private void P0() {
        this.f60012e0 = -1;
        this.f60036x.f58454e = null;
    }

    private boolean Q() throws ExoPlaybackException {
        int i10;
        if (this.M == null || (i10 = this.f60022o0) == 2 || this.f60033v0) {
            return false;
        }
        if (i10 == 0 && Z0()) {
            M();
        }
        MediaCodecAdapter mediaCodecAdapter = (MediaCodecAdapter) Assertions.checkNotNull(this.M);
        if (this.f60012e0 < 0) {
            int iDequeueInputBufferIndex = mediaCodecAdapter.dequeueInputBufferIndex();
            this.f60012e0 = iDequeueInputBufferIndex;
            if (iDequeueInputBufferIndex < 0) {
                return false;
            }
            this.f60036x.f58454e = mediaCodecAdapter.getInputBuffer(iDequeueInputBufferIndex);
            this.f60036x.clear();
        }
        if (this.f60022o0 == 1) {
            if (!this.f60008a0) {
                this.f60025r0 = true;
                mediaCodecAdapter.queueInputBuffer(this.f60012e0, 0, 0, 0L, 4);
                P0();
            }
            this.f60022o0 = 2;
            return false;
        }
        if (this.Y) {
            this.Y = false;
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(this.f60036x.f58454e);
            byte[] bArr = F0;
            byteBuffer.put(bArr);
            mediaCodecAdapter.queueInputBuffer(this.f60012e0, 0, bArr.length, 0L, 0);
            P0();
            this.f60024q0 = true;
            return true;
        }
        if (this.f60021n0 == 1) {
            for (int i11 = 0; i11 < ((Format) Assertions.checkNotNull(this.N)).f57312r.size(); i11++) {
                ((ByteBuffer) Assertions.checkNotNull(this.f60036x.f58454e)).put((byte[]) this.N.f57312r.get(i11));
            }
            this.f60021n0 = 2;
        }
        int iPosition = ((ByteBuffer) Assertions.checkNotNull(this.f60036x.f58454e)).position();
        i3 i3VarE = e();
        try {
            int iX = x(i3VarE, this.f60036x, 0);
            if (iX == -3) {
                if (hasReadStreamToEnd()) {
                    this.f60031u0 = this.f60029t0;
                }
                return false;
            }
            if (iX == -5) {
                if (this.f60021n0 == 2) {
                    this.f60036x.clear();
                    this.f60021n0 = 1;
                }
                z0(i3VarE);
                return true;
            }
            if (this.f60036x.isEndOfStream()) {
                this.f60031u0 = this.f60029t0;
                if (this.f60021n0 == 2) {
                    this.f60036x.clear();
                    this.f60021n0 = 1;
                }
                this.f60033v0 = true;
                if (!this.f60024q0) {
                    G0();
                    return false;
                }
                if (!this.f60008a0) {
                    this.f60025r0 = true;
                    mediaCodecAdapter.queueInputBuffer(this.f60012e0, 0, 0, 0L, 4);
                    P0();
                }
                return false;
            }
            if (!this.f60024q0 && !this.f60036x.isKeyFrame()) {
                this.f60036x.clear();
                if (this.f60021n0 == 2) {
                    this.f60021n0 = 1;
                }
                return true;
            }
            if (X0(this.f60036x)) {
                return true;
            }
            boolean zIsEncrypted = this.f60036x.isEncrypted();
            if (zIsEncrypted) {
                this.f60036x.f58453c.increaseClearDataFirstSubSampleBy(iPosition);
            }
            long j10 = this.f60036x.f58456g;
            if (this.f60037x0) {
                if (this.B.isEmpty()) {
                    this.B0.f60047d.add(j10, (Format) Assertions.checkNotNull(this.D));
                } else {
                    ((c) this.B.peekLast()).f60047d.add(j10, (Format) Assertions.checkNotNull(this.D));
                }
                this.f60037x0 = false;
            }
            this.f60029t0 = Math.max(this.f60029t0, j10);
            if (hasReadStreamToEnd() || this.f60036x.isLastSample()) {
                this.f60031u0 = this.f60029t0;
            }
            this.f60036x.flip();
            if (this.f60036x.hasSupplementalData()) {
                j0(this.f60036x);
            }
            E0(this.f60036x);
            int iW = W(this.f60036x);
            if (zIsEncrypted) {
                ((MediaCodecAdapter) Assertions.checkNotNull(mediaCodecAdapter)).queueSecureInputBuffer(this.f60012e0, 0, this.f60036x.f58453c, j10, iW);
            } else {
                ((MediaCodecAdapter) Assertions.checkNotNull(mediaCodecAdapter)).queueInputBuffer(this.f60012e0, 0, ((ByteBuffer) Assertions.checkNotNull(this.f60036x.f58454e)).limit(), j10, iW);
            }
            P0();
            this.f60024q0 = true;
            this.f60021n0 = 0;
            this.A0.f59857c++;
            return true;
        } catch (DecoderInputBuffer.InsufficientCapacityException e10) {
            w0(e10);
            J0(0);
            R();
            return true;
        }
    }

    private void Q0() {
        this.f60013f0 = -1;
        this.f60014g0 = null;
    }

    private void R() {
        try {
            ((MediaCodecAdapter) Assertions.checkStateNotNull(this.M)).flush();
        } finally {
            N0();
        }
    }

    private void R0(DrmSession drmSession) {
        DrmSession.replaceSession(this.F, drmSession);
        this.F = drmSession;
    }

    private void S0(c cVar) {
        this.B0 = cVar;
        long j10 = cVar.f60046c;
        if (j10 != -9223372036854775807L) {
            this.D0 = true;
            B0(j10);
        }
    }

    private List U(boolean z10) {
        Format format = (Format) Assertions.checkNotNull(this.D);
        List listB0 = b0(this.f60028t, format, z10);
        if (listB0.isEmpty() && z10) {
            listB0 = b0(this.f60028t, format, false);
            if (!listB0.isEmpty()) {
                Log.w("MediaCodecRenderer", "Drm session requires secure decoder for " + format.f57309o + ", but no secure decoder available. Trying to proceed with " + listB0 + ".");
            }
        }
        return listB0;
    }

    private void V0(DrmSession drmSession) {
        DrmSession.replaceSession(this.G, drmSession);
        this.G = drmSession;
    }

    private boolean W0(long j10) {
        return this.J == -9223372036854775807L || c().elapsedRealtime() - j10 < this.J;
    }

    protected static boolean d1(Format format) {
        int i10 = format.N;
        return i10 == 0 || i10 == 2;
    }

    private boolean e1(Format format) {
        if (Util.f58026a >= 23 && this.M != null && this.f60023p0 != 3 && getState() != 0) {
            float fZ = Z(this.L, (Format) Assertions.checkNotNull(format), i());
            float f10 = this.Q;
            if (f10 == fZ) {
                return true;
            }
            if (fZ == -1.0f) {
                M();
                return false;
            }
            if (f10 == -1.0f && fZ <= this.f60032v) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fZ);
            ((MediaCodecAdapter) Assertions.checkNotNull(this.M)).setParameters(bundle);
            this.Q = fZ;
        }
        return true;
    }

    private void f1() throws ExoPlaybackException {
        q7.b cryptoConfig = ((DrmSession) Assertions.checkNotNull(this.G)).getCryptoConfig();
        if (cryptoConfig instanceof io.bidmachine.media3.exoplayer.drm.v) {
            try {
                ((MediaCrypto) Assertions.checkNotNull(this.I)).setMediaDrmSession(((io.bidmachine.media3.exoplayer.drm.v) cryptoConfig).f59337b);
            } catch (MediaCryptoException e10) {
                throw a(e10, this.D, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
            }
        }
        R0(this.G);
        this.f60022o0 = 0;
        this.f60023p0 = 0;
    }

    private boolean k0() {
        return this.f60013f0 >= 0;
    }

    private boolean l0() {
        if (!this.f60040z.hasSamples()) {
            return true;
        }
        long jG = g();
        return r0(jG, this.f60040z.getLastSampleTimeUs()) == r0(jG, this.f60038y.f58456g);
    }

    private void m0(Format format) {
        K();
        String str = format.f57309o;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f60040z.setMaxSampleCount(32);
        } else {
            this.f60040z.setMaxSampleCount(1);
        }
        this.f60017j0 = true;
    }

    private void n0(MediaCodecInfo mediaCodecInfo, MediaCrypto mediaCrypto) {
        Format format = (Format) Assertions.checkNotNull(this.D);
        String str = mediaCodecInfo.f59995a;
        int i10 = Util.f58026a;
        float fZ = i10 < 23 ? -1.0f : Z(this.L, format, i());
        float f10 = fZ > this.f60032v ? fZ : -1.0f;
        long jElapsedRealtime = c().elapsedRealtime();
        MediaCodecAdapter.Configuration configurationE0 = e0(mediaCodecInfo, format, mediaCrypto, f10);
        if (i10 >= 31) {
            Api31.setLogSessionIdToMediaCodecFormat(configurationE0, h());
        }
        try {
            TraceUtil.beginSection("createCodec:" + str);
            MediaCodecAdapter mediaCodecAdapterCreateAdapter = this.f60026s.createAdapter(configurationE0);
            this.M = mediaCodecAdapterCreateAdapter;
            this.f60010c0 = mediaCodecAdapterCreateAdapter.registerOnBufferAvailableListener(new b());
            TraceUtil.endSection();
            long jElapsedRealtime2 = c().elapsedRealtime();
            if (!mediaCodecInfo.isFormatSupported(format)) {
                Log.w("MediaCodecRenderer", Util.formatInvariant("Format exceeds selected codec's capabilities [%s, %s]", Format.toLogString(format), str));
            }
            this.T = mediaCodecInfo;
            this.Q = f10;
            this.N = format;
            this.U = E(str);
            this.V = I(str);
            this.W = F(str);
            this.X = G(str);
            this.f60008a0 = H(mediaCodecInfo) || Y();
            if (((MediaCodecAdapter) Assertions.checkNotNull(this.M)).needsReconfiguration()) {
                this.f60020m0 = true;
                this.f60021n0 = 1;
                this.Y = this.U != 0;
            }
            if (getState() == 2) {
                this.f60011d0 = c().elapsedRealtime() + 1000;
            }
            this.A0.f59855a++;
            x0(str, configurationE0, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            TraceUtil.endSection();
            throw th;
        }
    }

    private boolean o0() throws ExoPlaybackException {
        Assertions.checkState(this.I == null);
        DrmSession drmSession = this.F;
        q7.b cryptoConfig = drmSession.getCryptoConfig();
        if (io.bidmachine.media3.exoplayer.drm.v.f59335d && (cryptoConfig instanceof io.bidmachine.media3.exoplayer.drm.v)) {
            int state = drmSession.getState();
            if (state == 1) {
                DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) Assertions.checkNotNull(drmSession.getError());
                throw a(drmSessionException, this.D, drmSessionException.errorCode);
            }
            if (state != 4) {
                return false;
            }
        }
        if (cryptoConfig == null) {
            return drmSession.getError() != null;
        }
        if (cryptoConfig instanceof io.bidmachine.media3.exoplayer.drm.v) {
            io.bidmachine.media3.exoplayer.drm.v vVar = (io.bidmachine.media3.exoplayer.drm.v) cryptoConfig;
            try {
                this.I = new MediaCrypto(vVar.f59336a, vVar.f59337b);
            } catch (MediaCryptoException e10) {
                throw a(e10, this.D, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
            }
        }
        return true;
    }

    private boolean r0(long j10, long j11) {
        Format format;
        return j11 < j10 && !((format = this.E) != null && Objects.equals(format.f57309o, "audio/opus") && OpusUtil.needToDecodeOpusFrame(j10, j11));
    }

    private static boolean s0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private void u0(MediaCrypto mediaCrypto, boolean z10) throws DecoderInitializationException {
        Format format = (Format) Assertions.checkNotNull(this.D);
        if (this.R == null) {
            try {
                List listU = U(z10);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.R = arrayDeque;
                if (this.f60030u) {
                    arrayDeque.addAll(listU);
                } else if (!listU.isEmpty()) {
                    this.R.add((MediaCodecInfo) listU.get(0));
                }
                this.S = null;
            } catch (MediaCodecUtil.DecoderQueryException e10) {
                throw new DecoderInitializationException(format, e10, z10, -49998);
            }
        }
        if (this.R.isEmpty()) {
            throw new DecoderInitializationException(format, (Throwable) null, z10, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) Assertions.checkNotNull(this.R);
        while (this.M == null) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) Assertions.checkNotNull((MediaCodecInfo) arrayDeque2.peekFirst());
            if (!v0(format) || !Y0(mediaCodecInfo)) {
                return;
            }
            try {
                n0(mediaCodecInfo, mediaCrypto);
            } catch (Exception e11) {
                Log.w("MediaCodecRenderer", "Failed to initialize decoder: " + mediaCodecInfo, e11);
                arrayDeque2.removeFirst();
                DecoderInitializationException decoderInitializationException = new DecoderInitializationException(format, e11, z10, mediaCodecInfo);
                w0(decoderInitializationException);
                if (this.S == null) {
                    this.S = decoderInitializationException;
                } else {
                    this.S = this.S.c(decoderInitializationException);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.S;
                }
            }
        }
        this.R = null;
    }

    protected void A0(Format format, MediaFormat mediaFormat) {
    }

    protected void B0(long j10) {
    }

    protected void C0(long j10) {
        this.C0 = j10;
        while (!this.B.isEmpty() && j10 >= ((c) this.B.peek()).f60044a) {
            S0((c) Assertions.checkNotNull((c) this.B.poll()));
            D0();
        }
    }

    protected io.bidmachine.media3.exoplayer.j D(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return new io.bidmachine.media3.exoplayer.j(mediaCodecInfo.f59995a, format, format2, 0, 1);
    }

    protected void D0() {
    }

    protected void E0(DecoderInputBuffer decoderInputBuffer) {
    }

    protected void F0(j4.a aVar) {
    }

    protected abstract boolean H0(long j10, long j11, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, Format format);

    protected MediaCodecDecoderException J(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecDecoderException(th, mediaCodecInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void L0() {
        try {
            MediaCodecAdapter mediaCodecAdapter = this.M;
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.release();
                this.A0.f59856b++;
                y0(((MediaCodecInfo) Assertions.checkNotNull(this.T)).f59995a);
            }
            this.M = null;
            try {
                MediaCrypto mediaCrypto = this.I;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.M = null;
            try {
                MediaCrypto mediaCrypto2 = this.I;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    protected void M0() {
    }

    protected void N0() {
        P0();
        Q0();
        this.f60011d0 = -9223372036854775807L;
        this.f60025r0 = false;
        this.f60009b0 = -9223372036854775807L;
        this.f60024q0 = false;
        this.Y = false;
        this.Z = false;
        this.f60015h0 = false;
        this.f60016i0 = false;
        this.f60029t0 = -9223372036854775807L;
        this.f60031u0 = -9223372036854775807L;
        this.C0 = -9223372036854775807L;
        this.f60022o0 = 0;
        this.f60023p0 = 0;
        this.f60021n0 = this.f60020m0 ? 1 : 0;
    }

    protected void O0() {
        N0();
        this.f60041z0 = null;
        this.R = null;
        this.T = null;
        this.N = null;
        this.O = null;
        this.P = false;
        this.f60027s0 = false;
        this.Q = -1.0f;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
        this.f60008a0 = false;
        this.f60010c0 = false;
        this.f60020m0 = false;
        this.f60021n0 = 0;
    }

    protected final boolean S() {
        boolean zT = T();
        if (zT) {
            t0();
        }
        return zT;
    }

    protected boolean T() {
        if (this.M == null) {
            return false;
        }
        int i10 = this.f60023p0;
        if (i10 == 3 || ((this.V && !this.f60027s0) || (this.W && this.f60025r0))) {
            L0();
            return true;
        }
        if (i10 == 2) {
            int i11 = Util.f58026a;
            Assertions.checkState(i11 >= 23);
            if (i11 >= 23) {
                try {
                    f1();
                } catch (ExoPlaybackException e10) {
                    Log.w("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
                    L0();
                    return true;
                }
            }
        }
        R();
        return false;
    }

    protected final void T0() {
        this.f60039y0 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void U0(ExoPlaybackException exoPlaybackException) {
        this.f60041z0 = exoPlaybackException;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final MediaCodecAdapter V() {
        return this.M;
    }

    protected int W(DecoderInputBuffer decoderInputBuffer) {
        return 0;
    }

    protected final MediaCodecInfo X() {
        return this.T;
    }

    protected boolean X0(DecoderInputBuffer decoderInputBuffer) {
        if (!a1(decoderInputBuffer)) {
            return false;
        }
        decoderInputBuffer.clear();
        this.A0.f59858d++;
        return true;
    }

    protected boolean Y() {
        return false;
    }

    protected boolean Y0(MediaCodecInfo mediaCodecInfo) {
        return true;
    }

    protected float Z(float f10, Format format, Format[] formatArr) {
        return -1.0f;
    }

    protected boolean Z0() {
        return false;
    }

    protected final MediaFormat a0() {
        return this.O;
    }

    protected boolean a1(DecoderInputBuffer decoderInputBuffer) {
        return false;
    }

    protected abstract List b0(o oVar, Format format, boolean z10);

    protected boolean b1(Format format) {
        return false;
    }

    protected long c0(long j10, long j11, boolean z10) {
        return super.getDurationToProgressUs(j10, j11);
    }

    protected abstract int c1(o oVar, Format format);

    protected long d0() {
        return this.f60031u0;
    }

    protected abstract MediaCodecAdapter.Configuration e0(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f10);

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public /* bridge */ /* synthetic */ void enableMayRenderStartOfStream() {
        super.enableMayRenderStartOfStream();
    }

    public void experimentalEnableProcessedStreamChangedAtStart() {
        this.E0 = true;
    }

    protected final long f0() {
        return this.B0.f60046c;
    }

    protected final long g0() {
        return this.B0.f60045b;
    }

    protected final void g1(long j10) {
        Format format = (Format) this.B0.f60047d.pollFloor(j10);
        if (format == null && this.D0 && this.O != null) {
            format = (Format) this.B0.f60047d.pollFirst();
        }
        if (format != null) {
            this.E = format;
        } else if (!this.P || this.E == null) {
            return;
        }
        A0((Format) Assertions.checkNotNull(this.E), this.O);
        this.P = false;
        this.D0 = false;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public final long getDurationToProgressUs(long j10, long j11) {
        return c0(j10, j11, this.f60010c0);
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.RendererCapabilities
    public abstract /* synthetic */ String getName();

    protected float h0() {
        return this.K;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4, io.bidmachine.media3.exoplayer.h4.b
    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
        if (i10 != 11) {
            super.handleMessage(i10, obj);
            return;
        }
        j4.a aVar = (j4.a) Assertions.checkNotNull((j4.a) obj);
        this.H = aVar;
        F0(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final j4.a i0() {
        return this.H;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isEnded() {
        return this.f60035w0;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public boolean isReady() {
        return this.D != null && (l() || k0() || (this.f60011d0 != -9223372036854775807L && c().elapsedRealtime() < this.f60011d0));
    }

    protected void j0(DecoderInputBuffer decoderInputBuffer) {
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void m() {
        this.D = null;
        S0(c.f60043e);
        this.B.clear();
        T();
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void n(boolean z10, boolean z11) {
        this.A0 = new io.bidmachine.media3.exoplayer.i();
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void p(long j10, boolean z10) {
        this.f60033v0 = false;
        this.f60035w0 = false;
        this.f60039y0 = false;
        if (this.f60017j0) {
            this.f60040z.clear();
            this.f60038y.clear();
            this.f60018k0 = false;
            this.C.reset();
        } else {
            S();
        }
        if (this.B0.f60047d.size() > 0) {
            this.f60037x0 = true;
        }
        this.B0.f60047d.clear();
        this.B.clear();
    }

    protected final boolean p0() {
        return this.f60017j0;
    }

    protected final boolean q0(Format format) {
        return this.G == null && b1(format);
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public void render(long j10, long j11) throws ExoPlaybackException {
        boolean z10 = false;
        if (this.f60039y0) {
            this.f60039y0 = false;
            G0();
        }
        ExoPlaybackException exoPlaybackException = this.f60041z0;
        if (exoPlaybackException != null) {
            this.f60041z0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f60035w0) {
                M0();
                return;
            }
            if (this.D != null || J0(2)) {
                t0();
                if (this.f60017j0) {
                    TraceUtil.beginSection("bypassRender");
                    while (C(j10, j11)) {
                    }
                    TraceUtil.endSection();
                } else if (this.M != null) {
                    long jElapsedRealtime = c().elapsedRealtime();
                    TraceUtil.beginSection("drainAndFeed");
                    while (O(j10, j11) && W0(jElapsedRealtime)) {
                    }
                    while (Q() && W0(jElapsedRealtime)) {
                    }
                    TraceUtil.endSection();
                } else {
                    this.A0.f59858d += z(j10);
                    J0(1);
                }
                this.A0.ensureUpdated();
            }
        } catch (MediaCodec.CryptoException e10) {
            throw a(e10, this.D, Util.getErrorCodeForMediaDrmErrorCode(e10.getErrorCode()));
        } catch (IllegalStateException e11) {
            if (!s0(e11)) {
                throw e11;
            }
            w0(e11);
            if ((e11 instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e11).isRecoverable()) {
                z10 = true;
            }
            if (z10) {
                L0();
            }
            MediaCodecDecoderException mediaCodecDecoderExceptionJ = J(e11, X());
            throw b(mediaCodecDecoderExceptionJ, this.D, z10, mediaCodecDecoderExceptionJ.errorCode == 1101 ? 4006 : PlaybackException.ERROR_CODE_DECODING_FAILED);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void s() {
        try {
            K();
            L0();
        } finally {
            V0(null);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.j4
    public void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        this.K = f10;
        this.L = f11;
        e1(this.N);
    }

    public void setRenderTimeLimitMs(long j10) {
        this.J = j10;
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.RendererCapabilities
    public final int supportsFormat(Format format) throws ExoPlaybackException {
        try {
            return c1(this.f60028t, format);
        } catch (MediaCodecUtil.DecoderQueryException e10) {
            throw a(e10, format, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.h, io.bidmachine.media3.exoplayer.RendererCapabilities
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void t() {
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void t0() {
        /*
            r3 = this;
            io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter r0 = r3.M
            if (r0 != 0) goto L6b
            boolean r0 = r3.f60017j0
            if (r0 != 0) goto L6b
            io.bidmachine.media3.common.Format r0 = r3.D
            if (r0 != 0) goto Ld
            goto L6b
        Ld:
            boolean r1 = r3.q0(r0)
            if (r1 == 0) goto L17
            r3.m0(r0)
            return
        L17:
            io.bidmachine.media3.exoplayer.drm.DrmSession r1 = r3.G
            r3.R0(r1)
            io.bidmachine.media3.exoplayer.drm.DrmSession r1 = r3.F
            if (r1 == 0) goto L26
            boolean r1 = r3.o0()
            if (r1 == 0) goto L55
        L26:
            io.bidmachine.media3.exoplayer.drm.DrmSession r1 = r3.F     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            if (r1 == 0) goto L4f
            int r1 = r1.getState()     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            r2 = 3
            if (r1 == r2) goto L3d
            io.bidmachine.media3.exoplayer.drm.DrmSession r1 = r3.F     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            int r1 = r1.getState()     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            r2 = 4
            if (r1 != r2) goto L4f
            goto L3d
        L3b:
            r1 = move-exception
            goto L64
        L3d:
            io.bidmachine.media3.exoplayer.drm.DrmSession r1 = r3.F     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            java.lang.String r2 = r0.f57309o     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            java.lang.Object r2 = io.bidmachine.media3.common.util.Assertions.checkStateNotNull(r2)     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            java.lang.String r2 = (java.lang.String) r2     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            boolean r1 = r1.requiresSecureDecoder(r2)     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            if (r1 == 0) goto L4f
            r1 = 1
            goto L50
        L4f:
            r1 = 0
        L50:
            android.media.MediaCrypto r2 = r3.I     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
            r3.u0(r2, r1)     // Catch: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException -> L3b
        L55:
            android.media.MediaCrypto r0 = r3.I
            if (r0 == 0) goto L63
            io.bidmachine.media3.exoplayer.mediacodec.MediaCodecAdapter r1 = r3.M
            if (r1 != 0) goto L63
            r0.release()
            r0 = 0
            r3.I = r0
        L63:
            return
        L64:
            r2 = 4001(0xfa1, float:5.607E-42)
            io.bidmachine.media3.exoplayer.ExoPlaybackException r0 = r3.a(r1, r0, r2)
            throw r0
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.t0():void");
    }

    @Override // io.bidmachine.media3.exoplayer.h
    protected void u() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r5 >= r1) goto L15;
     */
    @Override // io.bidmachine.media3.exoplayer.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void v(io.bidmachine.media3.common.Format[] r13, long r14, long r16, io.bidmachine.media3.exoplayer.source.z.b r18) {
        /*
            r12 = this;
            r0 = r12
            io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$c r1 = r0.B0
            long r1 = r1.f60046c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L27
            io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$c r1 = new io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$c
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.S0(r1)
            boolean r1 = r0.E0
            if (r1 == 0) goto L6c
            r12.D0()
            goto L6c
        L27:
            java.util.ArrayDeque r1 = r0.B
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L5c
            long r1 = r0.f60029t0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L3f
            long r5 = r0.C0
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L5c
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 < 0) goto L5c
        L3f:
            io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$c r1 = new io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$c
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.S0(r1)
            io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$c r1 = r0.B0
            long r1 = r1.f60046c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L6c
            r12.D0()
            goto L6c
        L5c:
            java.util.ArrayDeque r1 = r0.B
            io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$c r9 = new io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer$c
            long r3 = r0.f60029t0
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.v(io.bidmachine.media3.common.Format[], long, long, io.bidmachine.media3.exoplayer.source.z$b):void");
    }

    protected boolean v0(Format format) {
        return true;
    }

    protected void w0(Exception exc) {
    }

    protected void x0(String str, MediaCodecAdapter.Configuration configuration, long j10, long j11) {
    }

    protected void y0(String str) {
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected io.bidmachine.media3.exoplayer.j z0(io.bidmachine.media3.exoplayer.i3 r12) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer.z0(io.bidmachine.media3.exoplayer.i3):io.bidmachine.media3.exoplayer.j");
    }

    public static class DecoderInitializationException extends Exception {

        @Nullable
        public final MediaCodecInfo codecInfo;

        @Nullable
        public final String diagnosticInfo;

        @Nullable
        public final DecoderInitializationException fallbackDecoderInitializationException;

        @Nullable
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, @Nullable Throwable th, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + format, th, format.f57309o, z10, null, b(i10), null);
        }

        private static String b(int i10) {
            return "io.bidmachine.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DecoderInitializationException c(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, decoderInitializationException);
        }

        public DecoderInitializationException(Format format, @Nullable Throwable th, boolean z10, MediaCodecInfo mediaCodecInfo) {
            this("Decoder init failed: " + mediaCodecInfo.f59995a + ", " + format, th, format.f57309o, z10, mediaCodecInfo, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, null);
        }

        private DecoderInitializationException(String str, Throwable th, String str2, boolean z10, MediaCodecInfo mediaCodecInfo, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.mimeType = str2;
            this.secureDecoderRequired = z10;
            this.codecInfo = mediaCodecInfo;
            this.diagnosticInfo = str3;
            this.fallbackDecoderInitializationException = decoderInitializationException;
        }
    }
}
