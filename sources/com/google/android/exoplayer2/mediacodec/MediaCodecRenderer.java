package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.PlaybackException;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.d2;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.u;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.x;
import i2.u1;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MediaCodecRenderer extends com.google.android.exoplayer2.f {
    private static final byte[] G0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private final long[] A;
    private boolean A0;
    private final long[] B;
    private ExoPlaybackException B0;
    private Format C;
    protected k2.e C0;
    private Format D;
    private long D0;
    private DrmSession E;
    private long E0;
    private DrmSession F;
    private int F0;
    private MediaCrypto G;
    private boolean H;
    private long I;
    private float J;
    private float K;
    private MediaCodecAdapter L;
    private Format M;
    private MediaFormat N;
    private boolean O;
    private float P;
    private ArrayDeque Q;
    private DecoderInitializationException R;
    private MediaCodecInfo S;
    private int T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f23018a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f23019b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f23020c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f23021d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private i f23022e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f23023f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f23024g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f23025h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ByteBuffer f23026i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private boolean f23027j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f23028k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f23029l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private boolean f23030m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f23031n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MediaCodecAdapter.a f23032o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f23033o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m f23034p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f23035p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f23036q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f23037q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f23038r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f23039r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final DecoderInputBuffer f23040s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f23041s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final DecoderInputBuffer f23042t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f23043t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final DecoderInputBuffer f23044u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f23045u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final h f23046v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private long f23047v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final x f23048w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f23049w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ArrayList f23050x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f23051x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final MediaCodec.BufferInfo f23052y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private boolean f23053y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final long[] f23054z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private boolean f23055z0;

    @RequiresApi(31)
    private static final class Api31 {
        @DoNotInline
        public static void setLogSessionIdToMediaCodecFormat(MediaCodecAdapter.Configuration configuration, u1 u1Var) {
            LogSessionId logSessionId = u1Var.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            configuration.f23001b.setString("log-session-id", logSessionId.getStringId());
        }
    }

    public MediaCodecRenderer(int i10, MediaCodecAdapter.a aVar, m mVar, boolean z10, float f10) {
        super(i10);
        this.f23032o = aVar;
        this.f23034p = (m) Assertions.checkNotNull(mVar);
        this.f23036q = z10;
        this.f23038r = f10;
        this.f23040s = DecoderInputBuffer.newNoDataInstance();
        this.f23042t = new DecoderInputBuffer(0);
        this.f23044u = new DecoderInputBuffer(2);
        h hVar = new h();
        this.f23046v = hVar;
        this.f23048w = new x();
        this.f23050x = new ArrayList();
        this.f23052y = new MediaCodec.BufferInfo();
        this.J = 1.0f;
        this.K = 1.0f;
        this.I = -9223372036854775807L;
        this.f23054z = new long[10];
        this.A = new long[10];
        this.B = new long[10];
        this.D0 = -9223372036854775807L;
        F0(-9223372036854775807L);
        hVar.ensureSpaceForWrite(0);
        hVar.f21778c.order(ByteOrder.nativeOrder());
        this.P = -1.0f;
        this.T = 0;
        this.f23035p0 = 0;
        this.f23024g0 = -1;
        this.f23025h0 = -1;
        this.f23023f0 = -9223372036854775807L;
        this.f23047v0 = -9223372036854775807L;
        this.f23049w0 = -9223372036854775807L;
        this.f23037q0 = 0;
        this.f23039r0 = 0;
    }

    private static boolean A(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f23007a;
        int i10 = Util.f25287a;
        return (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i10 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i10 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(Util.f25289c) && "AFTS".equals(Util.f25290d) && mediaCodecInfo.f23013g));
    }

    private static boolean B(String str) {
        int i10 = Util.f25287a;
        return i10 < 18 || (i10 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i10 == 19 && Util.f25290d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    private static boolean C(String str, Format format) {
        return Util.f25287a <= 18 && format.f21111z == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    private void C0() {
        this.f23024g0 = -1;
        this.f23042t.f21778c = null;
    }

    private static boolean D(String str) {
        return Util.f25287a == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void D0() {
        this.f23025h0 = -1;
        this.f23026i0 = null;
    }

    private void E0(DrmSession drmSession) {
        DrmSession.replaceSession(this.E, drmSession);
        this.E = drmSession;
    }

    private void F() {
        this.f23031n0 = false;
        this.f23046v.clear();
        this.f23044u.clear();
        this.f23030m0 = false;
        this.f23029l0 = false;
    }

    private void F0(long j10) {
        this.E0 = j10;
        if (j10 != -9223372036854775807L) {
            p0(j10);
        }
    }

    private boolean G() {
        if (this.f23041s0) {
            this.f23037q0 = 1;
            if (this.V || this.X) {
                this.f23039r0 = 3;
                return false;
            }
            this.f23039r0 = 1;
        }
        return true;
    }

    private void H() throws ExoPlaybackException {
        if (!this.f23041s0) {
            x0();
        } else {
            this.f23037q0 = 1;
            this.f23039r0 = 3;
        }
    }

    private boolean I() throws ExoPlaybackException {
        if (this.f23041s0) {
            this.f23037q0 = 1;
            if (this.V || this.X) {
                this.f23039r0 = 3;
                return false;
            }
            this.f23039r0 = 2;
        } else {
            Q0();
        }
        return true;
    }

    private void I0(DrmSession drmSession) {
        DrmSession.replaceSession(this.F, drmSession);
        this.F = drmSession;
    }

    private boolean J(long j10, long j11) throws ExoPlaybackException {
        boolean z10;
        boolean zU0;
        MediaCodecAdapter mediaCodecAdapter;
        ByteBuffer byteBuffer;
        int i10;
        MediaCodec.BufferInfo bufferInfo;
        int iDequeueOutputBufferIndex;
        if (!b0()) {
            if (this.Y && this.f23043t0) {
                try {
                    iDequeueOutputBufferIndex = this.L.dequeueOutputBufferIndex(this.f23052y);
                } catch (IllegalStateException unused) {
                    t0();
                    if (this.f23053y0) {
                        y0();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBufferIndex = this.L.dequeueOutputBufferIndex(this.f23052y);
            }
            if (iDequeueOutputBufferIndex < 0) {
                if (iDequeueOutputBufferIndex == -2) {
                    v0();
                    return true;
                }
                if (this.f23021d0 && (this.f23051x0 || this.f23037q0 == 2)) {
                    t0();
                }
                return false;
            }
            if (this.f23020c0) {
                this.f23020c0 = false;
                this.L.releaseOutputBuffer(iDequeueOutputBufferIndex, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo2 = this.f23052y;
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                t0();
                return false;
            }
            this.f23025h0 = iDequeueOutputBufferIndex;
            ByteBuffer outputBuffer = this.L.getOutputBuffer(iDequeueOutputBufferIndex);
            this.f23026i0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.f23052y.offset);
                ByteBuffer byteBuffer2 = this.f23026i0;
                MediaCodec.BufferInfo bufferInfo3 = this.f23052y;
                byteBuffer2.limit(bufferInfo3.offset + bufferInfo3.size);
            }
            if (this.Z) {
                MediaCodec.BufferInfo bufferInfo4 = this.f23052y;
                if (bufferInfo4.presentationTimeUs == 0 && (bufferInfo4.flags & 4) != 0) {
                    long j12 = this.f23047v0;
                    if (j12 != -9223372036854775807L) {
                        bufferInfo4.presentationTimeUs = j12;
                    }
                }
            }
            this.f23027j0 = e0(this.f23052y.presentationTimeUs);
            long j13 = this.f23049w0;
            long j14 = this.f23052y.presentationTimeUs;
            this.f23028k0 = j13 == j14;
            R0(j14);
        }
        if (this.Y && this.f23043t0) {
            try {
                mediaCodecAdapter = this.L;
                byteBuffer = this.f23026i0;
                i10 = this.f23025h0;
                bufferInfo = this.f23052y;
                z10 = false;
            } catch (IllegalStateException unused2) {
                z10 = false;
            }
            try {
                zU0 = u0(j10, j11, mediaCodecAdapter, byteBuffer, i10, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.f23027j0, this.f23028k0, this.D);
            } catch (IllegalStateException unused3) {
                t0();
                if (this.f23053y0) {
                    y0();
                }
                return z10;
            }
        } else {
            z10 = false;
            MediaCodecAdapter mediaCodecAdapter2 = this.L;
            ByteBuffer byteBuffer3 = this.f23026i0;
            int i11 = this.f23025h0;
            MediaCodec.BufferInfo bufferInfo5 = this.f23052y;
            zU0 = u0(j10, j11, mediaCodecAdapter2, byteBuffer3, i11, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f23027j0, this.f23028k0, this.D);
        }
        if (zU0) {
            q0(this.f23052y.presentationTimeUs);
            boolean z11 = (this.f23052y.flags & 4) != 0 ? true : z10;
            D0();
            if (!z11) {
                return true;
            }
            t0();
        }
        return z10;
    }

    private boolean J0(long j10) {
        return this.I == -9223372036854775807L || SystemClock.elapsedRealtime() - j10 < this.I;
    }

    private boolean K(MediaCodecInfo mediaCodecInfo, Format format, DrmSession drmSession, DrmSession drmSession2) {
        u uVarW;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 == null || drmSession == null || !drmSession2.getSchemeUuid().equals(drmSession.getSchemeUuid()) || Util.f25287a < 23) {
            return true;
        }
        UUID uuid = C.f21026e;
        if (uuid.equals(drmSession.getSchemeUuid()) || uuid.equals(drmSession2.getSchemeUuid()) || (uVarW = W(drmSession2)) == null) {
            return true;
        }
        return !mediaCodecInfo.f23013g && (uVarW.f21921c ? false : drmSession2.requiresSecureDecoder(format.f21098m));
    }

    private boolean L() throws ExoPlaybackException {
        int i10;
        if (this.L == null || (i10 = this.f23037q0) == 2 || this.f23051x0) {
            return false;
        }
        if (i10 == 0 && L0()) {
            H();
        }
        if (this.f23024g0 < 0) {
            int iDequeueInputBufferIndex = this.L.dequeueInputBufferIndex();
            this.f23024g0 = iDequeueInputBufferIndex;
            if (iDequeueInputBufferIndex < 0) {
                return false;
            }
            this.f23042t.f21778c = this.L.getInputBuffer(iDequeueInputBufferIndex);
            this.f23042t.clear();
        }
        if (this.f23037q0 == 1) {
            if (!this.f23021d0) {
                this.f23043t0 = true;
                this.L.queueInputBuffer(this.f23024g0, 0, 0, 0L, 4);
                C0();
            }
            this.f23037q0 = 2;
            return false;
        }
        if (this.f23019b0) {
            this.f23019b0 = false;
            ByteBuffer byteBuffer = this.f23042t.f21778c;
            byte[] bArr = G0;
            byteBuffer.put(bArr);
            this.L.queueInputBuffer(this.f23024g0, 0, bArr.length, 0L, 0);
            C0();
            this.f23041s0 = true;
            return true;
        }
        if (this.f23035p0 == 1) {
            for (int i11 = 0; i11 < this.M.f21100o.size(); i11++) {
                this.f23042t.f21778c.put((byte[]) this.M.f21100o.get(i11));
            }
            this.f23035p0 = 2;
        }
        int iPosition = this.f23042t.f21778c.position();
        d2 d2VarD = d();
        try {
            int iP = p(d2VarD, this.f23042t, 0);
            if (hasReadStreamToEnd()) {
                this.f23049w0 = this.f23047v0;
            }
            if (iP == -3) {
                return false;
            }
            if (iP == -5) {
                if (this.f23035p0 == 2) {
                    this.f23042t.clear();
                    this.f23035p0 = 1;
                }
                n0(d2VarD);
                return true;
            }
            if (this.f23042t.isEndOfStream()) {
                if (this.f23035p0 == 2) {
                    this.f23042t.clear();
                    this.f23035p0 = 1;
                }
                this.f23051x0 = true;
                if (!this.f23041s0) {
                    t0();
                    return false;
                }
                try {
                    if (!this.f23021d0) {
                        this.f23043t0 = true;
                        this.L.queueInputBuffer(this.f23024g0, 0, 0, 0L, 4);
                        C0();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e10) {
                    throw a(e10, this.C, Util.getErrorCodeForMediaDrmErrorCode(e10.getErrorCode()));
                }
            }
            if (!this.f23041s0 && !this.f23042t.isKeyFrame()) {
                this.f23042t.clear();
                if (this.f23035p0 == 2) {
                    this.f23035p0 = 1;
                }
                return true;
            }
            boolean zIsEncrypted = this.f23042t.isEncrypted();
            if (zIsEncrypted) {
                this.f23042t.f21777b.increaseClearDataFirstSubSampleBy(iPosition);
            }
            if (this.U && !zIsEncrypted) {
                NalUnitUtil.discardToSps(this.f23042t.f21778c);
                if (this.f23042t.f21778c.position() == 0) {
                    return true;
                }
                this.U = false;
            }
            DecoderInputBuffer decoderInputBuffer = this.f23042t;
            long jUpdateAndGetPresentationTimeUs = decoderInputBuffer.f21780f;
            i iVar = this.f23022e0;
            if (iVar != null) {
                jUpdateAndGetPresentationTimeUs = iVar.updateAndGetPresentationTimeUs(this.C, decoderInputBuffer);
                this.f23047v0 = Math.max(this.f23047v0, this.f23022e0.getLastOutputBufferPresentationTimeUs(this.C));
            }
            long j10 = jUpdateAndGetPresentationTimeUs;
            if (this.f23042t.isDecodeOnly()) {
                this.f23050x.add(Long.valueOf(j10));
            }
            if (this.f23055z0) {
                this.f23048w.add(j10, this.C);
                this.f23055z0 = false;
            }
            this.f23047v0 = Math.max(this.f23047v0, j10);
            this.f23042t.flip();
            if (this.f23042t.hasSupplementalData()) {
                a0(this.f23042t);
            }
            s0(this.f23042t);
            try {
                if (zIsEncrypted) {
                    this.L.queueSecureInputBuffer(this.f23024g0, 0, this.f23042t.f21777b, j10, 0);
                } else {
                    this.L.queueInputBuffer(this.f23024g0, 0, this.f23042t.f21778c.limit(), j10, 0);
                }
                C0();
                this.f23041s0 = true;
                this.f23035p0 = 0;
                this.C0.f77378c++;
                return true;
            } catch (MediaCodec.CryptoException e11) {
                throw a(e11, this.C, Util.getErrorCodeForMediaDrmErrorCode(e11.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e12) {
            k0(e12);
            w0(0);
            M();
            return true;
        }
    }

    private void M() {
        try {
            this.L.flush();
        } finally {
            A0();
        }
    }

    protected static boolean O0(Format format) {
        int i10 = format.F;
        return i10 == 0 || i10 == 2;
    }

    private List P(boolean z10) {
        List listV = V(this.f23034p, this.C, z10);
        if (listV.isEmpty() && z10) {
            listV = V(this.f23034p, this.C, false);
            if (!listV.isEmpty()) {
                Log.w("MediaCodecRenderer", "Drm session requires secure decoder for " + this.C.f21098m + ", but no secure decoder available. Trying to proceed with " + listV + ".");
            }
        }
        return listV;
    }

    private boolean P0(Format format) throws ExoPlaybackException {
        if (Util.f25287a >= 23 && this.L != null && this.f23039r0 != 3 && getState() != 0) {
            float fT = T(this.K, format, g());
            float f10 = this.P;
            if (f10 == fT) {
                return true;
            }
            if (fT == -1.0f) {
                H();
                return false;
            }
            if (f10 == -1.0f && fT <= this.f23038r) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fT);
            this.L.setParameters(bundle);
            this.P = fT;
        }
        return true;
    }

    private void Q0() throws ExoPlaybackException {
        try {
            this.G.setMediaDrmSession(W(this.F).f21920b);
            E0(this.F);
            this.f23037q0 = 0;
            this.f23039r0 = 0;
        } catch (MediaCryptoException e10) {
            throw a(e10, this.C, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
        }
    }

    private u W(DrmSession drmSession) throws ExoPlaybackException {
        k2.b cryptoConfig = drmSession.getCryptoConfig();
        if (cryptoConfig == null || (cryptoConfig instanceof u)) {
            return (u) cryptoConfig;
        }
        throw a(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + cryptoConfig), this.C, 6001);
    }

    private boolean b0() {
        return this.f23025h0 >= 0;
    }

    private void c0(Format format) {
        F();
        String str = format.f21098m;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f23046v.setMaxSampleCount(32);
        } else {
            this.f23046v.setMaxSampleCount(1);
        }
        this.f23029l0 = true;
    }

    private void d0(MediaCodecInfo mediaCodecInfo, MediaCrypto mediaCrypto) {
        String str = mediaCodecInfo.f23007a;
        int i10 = Util.f25287a;
        float fT = i10 < 23 ? -1.0f : T(this.K, this.C, g());
        float f10 = fT > this.f23038r ? fT : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MediaCodecAdapter.Configuration configurationX = X(mediaCodecInfo, this.C, mediaCrypto, f10);
        if (i10 >= 31) {
            Api31.setLogSessionIdToMediaCodecFormat(configurationX, f());
        }
        try {
            TraceUtil.beginSection("createCodec:" + str);
            this.L = this.f23032o.createAdapter(configurationX);
            TraceUtil.endSection();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.S = mediaCodecInfo;
            this.P = f10;
            this.M = this.C;
            this.T = v(str);
            this.U = w(str, this.M);
            this.V = B(str);
            this.W = D(str);
            this.X = y(str);
            this.Y = z(str);
            this.Z = x(str);
            this.f23018a0 = C(str, this.M);
            this.f23021d0 = A(mediaCodecInfo) || S();
            if (this.L.needsReconfiguration()) {
                this.f23033o0 = true;
                this.f23035p0 = 1;
                this.f23019b0 = this.T != 0;
            }
            if ("c2.android.mp3.decoder".equals(mediaCodecInfo.f23007a)) {
                this.f23022e0 = new i();
            }
            if (getState() == 2) {
                this.f23023f0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.C0.f77376a++;
            l0(str, configurationX, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            TraceUtil.endSection();
            throw th;
        }
    }

    private boolean e0(long j10) {
        int size = this.f23050x.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((Long) this.f23050x.get(i10)).longValue() == j10) {
                this.f23050x.remove(i10);
                return true;
            }
        }
        return false;
    }

    private static boolean f0(IllegalStateException illegalStateException) {
        if (Util.f25287a >= 21 && g0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private static boolean g0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    private static boolean h0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x004a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j0(android.media.MediaCrypto r8, boolean r9) throws com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException {
        /*
            r7 = this;
            java.util.ArrayDeque r0 = r7.Q
            r1 = 0
            if (r0 != 0) goto L3a
            java.util.List r0 = r7.P(r9)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            java.util.ArrayDeque r2 = new java.util.ArrayDeque     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            r2.<init>()     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            r7.Q = r2     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            boolean r3 = r7.f23036q     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            if (r3 == 0) goto L1a
            r2.addAll(r0)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            goto L2c
        L18:
            r8 = move-exception
            goto L2f
        L1a:
            boolean r2 = r0.isEmpty()     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            if (r2 != 0) goto L2c
            java.util.ArrayDeque r2 = r7.Q     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            r3 = 0
            java.lang.Object r0 = r0.get(r3)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r0     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            r2.add(r0)     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
        L2c:
            r7.R = r1     // Catch: com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException -> L18
            goto L3a
        L2f:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r0 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.Format r1 = r7.C
            r2 = -49998(0xffffffffffff3cb2, float:NaN)
            r0.<init>(r1, r8, r9, r2)
            throw r0
        L3a:
            java.util.ArrayDeque r0 = r7.Q
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb6
            java.util.ArrayDeque r0 = r7.Q
            java.lang.Object r0 = r0.peekFirst()
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r0
        L4a:
            com.google.android.exoplayer2.mediacodec.MediaCodecAdapter r2 = r7.L
            if (r2 != 0) goto Lb3
            java.util.ArrayDeque r2 = r7.Q
            java.lang.Object r2 = r2.peekFirst()
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r2 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r2
            boolean r3 = r7.K0(r2)
            if (r3 != 0) goto L5d
            return
        L5d:
            r7.d0(r2, r8)     // Catch: java.lang.Exception -> L61
            goto L4a
        L61:
            r3 = move-exception
            java.lang.String r4 = "MediaCodecRenderer"
            if (r2 != r0) goto L76
            java.lang.String r3 = "Preferred decoder instantiation failed. Sleeping for 50ms then retrying."
            com.google.android.exoplayer2.util.Log.w(r4, r3)     // Catch: java.lang.Exception -> L74
            r5 = 50
            java.lang.Thread.sleep(r5)     // Catch: java.lang.Exception -> L74
            r7.d0(r2, r8)     // Catch: java.lang.Exception -> L74
            goto L4a
        L74:
            r3 = move-exception
            goto L77
        L76:
            throw r3     // Catch: java.lang.Exception -> L74
        L77:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Failed to initialize decoder: "
            r5.append(r6)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            com.google.android.exoplayer2.util.Log.w(r4, r5, r3)
            java.util.ArrayDeque r4 = r7.Q
            r4.removeFirst()
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r4 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.Format r5 = r7.C
            r4.<init>(r5, r3, r9, r2)
            r7.k0(r4)
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r2 = r7.R
            if (r2 != 0) goto La1
            r7.R = r4
            goto La7
        La1:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r2 = com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException.a(r2, r4)
            r7.R = r2
        La7:
            java.util.ArrayDeque r2 = r7.Q
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Lb0
            goto L4a
        Lb0:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r8 = r7.R
            throw r8
        Lb3:
            r7.Q = r1
            return
        Lb6:
            com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException r8 = new com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException
            com.google.android.exoplayer2.Format r0 = r7.C
            r2 = -49999(0xffffffffffff3cb1, float:NaN)
            r8.<init>(r0, r1, r9, r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.j0(android.media.MediaCrypto, boolean):void");
    }

    private void s() throws ExoPlaybackException {
        Assertions.checkState(!this.f23051x0);
        d2 d2VarD = d();
        this.f23044u.clear();
        do {
            this.f23044u.clear();
            int iP = p(d2VarD, this.f23044u, 0);
            if (iP == -5) {
                n0(d2VarD);
                return;
            }
            if (iP != -4) {
                if (iP != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.f23044u.isEndOfStream()) {
                    this.f23051x0 = true;
                    return;
                }
                if (this.f23055z0) {
                    Format format = (Format) Assertions.checkNotNull(this.C);
                    this.D = format;
                    o0(format, null);
                    this.f23055z0 = false;
                }
                this.f23044u.flip();
            }
        } while (this.f23046v.append(this.f23044u));
        this.f23030m0 = true;
    }

    private boolean t(long j10, long j11) throws ExoPlaybackException {
        boolean z10;
        Assertions.checkState(!this.f23053y0);
        if (this.f23046v.hasSamples()) {
            h hVar = this.f23046v;
            if (!u0(j10, j11, null, hVar.f21778c, this.f23025h0, 0, hVar.getSampleCount(), this.f23046v.getFirstSampleTimeUs(), this.f23046v.isDecodeOnly(), this.f23046v.isEndOfStream(), this.D)) {
                return false;
            }
            q0(this.f23046v.getLastSampleTimeUs());
            this.f23046v.clear();
            z10 = false;
        } else {
            z10 = false;
        }
        if (this.f23051x0) {
            this.f23053y0 = true;
            return z10;
        }
        if (this.f23030m0) {
            Assertions.checkState(this.f23046v.append(this.f23044u));
            this.f23030m0 = z10;
        }
        if (this.f23031n0) {
            if (this.f23046v.hasSamples()) {
                return true;
            }
            F();
            this.f23031n0 = z10;
            i0();
            if (!this.f23029l0) {
                return z10;
            }
        }
        s();
        if (this.f23046v.hasSamples()) {
            this.f23046v.flip();
        }
        if (this.f23046v.hasSamples() || this.f23051x0 || this.f23031n0) {
            return true;
        }
        return z10;
    }

    private void t0() throws ExoPlaybackException {
        int i10 = this.f23039r0;
        if (i10 == 1) {
            M();
            return;
        }
        if (i10 == 2) {
            M();
            Q0();
        } else if (i10 == 3) {
            x0();
        } else {
            this.f23053y0 = true;
            z0();
        }
    }

    private int v(String str) {
        int i10 = Util.f25287a;
        if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = Util.f25290d;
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
        String str3 = Util.f25288b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    private void v0() {
        this.f23045u0 = true;
        MediaFormat outputFormat = this.L.getOutputFormat();
        if (this.T != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.f23020c0 = true;
            return;
        }
        if (this.f23018a0) {
            outputFormat.setInteger("channel-count", 1);
        }
        this.N = outputFormat;
        this.O = true;
    }

    private static boolean w(String str, Format format) {
        return Util.f25287a < 21 && format.f21100o.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private boolean w0(int i10) throws ExoPlaybackException {
        d2 d2VarD = d();
        this.f23040s.clear();
        int iP = p(d2VarD, this.f23040s, i10 | 4);
        if (iP == -5) {
            n0(d2VarD);
            return true;
        }
        if (iP != -4 || !this.f23040s.isEndOfStream()) {
            return false;
        }
        this.f23051x0 = true;
        t0();
        return false;
    }

    private static boolean x(String str) {
        if (Util.f25287a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(Util.f25289c)) {
            String str2 = Util.f25288b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    private void x0() throws ExoPlaybackException {
        y0();
        i0();
    }

    private static boolean y(String str) {
        int i10 = Util.f25287a;
        if (i10 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i10 <= 19) {
                String str2 = Util.f25288b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    private static boolean z(String str) {
        return Util.f25287a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    protected void A0() {
        C0();
        D0();
        this.f23023f0 = -9223372036854775807L;
        this.f23043t0 = false;
        this.f23041s0 = false;
        this.f23019b0 = false;
        this.f23020c0 = false;
        this.f23027j0 = false;
        this.f23028k0 = false;
        this.f23050x.clear();
        this.f23047v0 = -9223372036854775807L;
        this.f23049w0 = -9223372036854775807L;
        i iVar = this.f23022e0;
        if (iVar != null) {
            iVar.reset();
        }
        this.f23037q0 = 0;
        this.f23039r0 = 0;
        this.f23035p0 = this.f23033o0 ? 1 : 0;
    }

    protected void B0() {
        A0();
        this.B0 = null;
        this.f23022e0 = null;
        this.Q = null;
        this.S = null;
        this.M = null;
        this.N = null;
        this.O = false;
        this.f23045u0 = false;
        this.P = -1.0f;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.f23018a0 = false;
        this.f23021d0 = false;
        this.f23033o0 = false;
        this.f23035p0 = 0;
        this.H = false;
    }

    protected MediaCodecDecoderException E(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecDecoderException(th, mediaCodecInfo);
    }

    protected final void G0() {
        this.A0 = true;
    }

    protected final void H0(ExoPlaybackException exoPlaybackException) {
        this.B0 = exoPlaybackException;
    }

    protected boolean K0(MediaCodecInfo mediaCodecInfo) {
        return true;
    }

    protected boolean L0() {
        return false;
    }

    protected boolean M0(Format format) {
        return false;
    }

    protected final boolean N() throws ExoPlaybackException {
        boolean zO = O();
        if (zO) {
            i0();
        }
        return zO;
    }

    protected abstract int N0(m mVar, Format format);

    protected boolean O() {
        if (this.L == null) {
            return false;
        }
        int i10 = this.f23039r0;
        if (i10 == 3 || this.V || ((this.W && !this.f23045u0) || (this.X && this.f23043t0))) {
            y0();
            return true;
        }
        if (i10 == 2) {
            int i11 = Util.f25287a;
            Assertions.checkState(i11 >= 23);
            if (i11 >= 23) {
                try {
                    Q0();
                } catch (ExoPlaybackException e10) {
                    Log.w("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
                    y0();
                    return true;
                }
            }
        }
        M();
        return false;
    }

    protected final MediaCodecAdapter Q() {
        return this.L;
    }

    protected final MediaCodecInfo R() {
        return this.S;
    }

    protected final void R0(long j10) {
        Format format = (Format) this.f23048w.pollFloor(j10);
        if (format == null && this.O) {
            format = (Format) this.f23048w.pollFirst();
        }
        if (format != null) {
            this.D = format;
        } else if (!this.O || this.D == null) {
            return;
        }
        o0(this.D, this.N);
        this.O = false;
    }

    protected boolean S() {
        return false;
    }

    protected float T(float f10, Format format, Format[] formatArr) {
        return -1.0f;
    }

    protected final MediaFormat U() {
        return this.N;
    }

    protected abstract List V(m mVar, Format format, boolean z10);

    protected abstract MediaCodecAdapter.Configuration X(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f10);

    protected final long Y() {
        return this.E0;
    }

    protected float Z() {
        return this.J;
    }

    protected void a0(DecoderInputBuffer decoderInputBuffer) {
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3, com.google.android.exoplayer2.RendererCapabilities
    public abstract /* synthetic */ String getName();

    @Override // com.google.android.exoplayer2.f
    protected void i() {
        this.C = null;
        this.D0 = -9223372036854775807L;
        F0(-9223372036854775807L);
        this.F0 = 0;
        O();
    }

    protected final void i0() throws ExoPlaybackException {
        Format format;
        if (this.L != null || this.f23029l0 || (format = this.C) == null) {
            return;
        }
        if (this.F == null && M0(format)) {
            c0(this.C);
            return;
        }
        E0(this.F);
        String str = this.C.f21098m;
        DrmSession drmSession = this.E;
        if (drmSession != null) {
            if (this.G == null) {
                u uVarW = W(drmSession);
                if (uVarW != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(uVarW.f21919a, uVarW.f21920b);
                        this.G = mediaCrypto;
                        this.H = !uVarW.f21921c && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e10) {
                        throw a(e10, this.C, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
                    }
                } else if (this.E.getError() == null) {
                    return;
                }
            }
            if (u.f21918d) {
                int state = this.E.getState();
                if (state == 1) {
                    DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) Assertions.checkNotNull(this.E.getError());
                    throw a(drmSessionException, this.C, drmSessionException.errorCode);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            j0(this.G, this.H);
        } catch (DecoderInitializationException e11) {
            throw a(e11, this.C, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public boolean isEnded() {
        return this.f23053y0;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public boolean isReady() {
        return this.C != null && (h() || b0() || (this.f23023f0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f23023f0));
    }

    @Override // com.google.android.exoplayer2.f
    protected void j(boolean z10, boolean z11) {
        this.C0 = new k2.e();
    }

    @Override // com.google.android.exoplayer2.f
    protected void k(long j10, boolean z10) throws ExoPlaybackException {
        this.f23051x0 = false;
        this.f23053y0 = false;
        this.A0 = false;
        if (this.f23029l0) {
            this.f23046v.clear();
            this.f23044u.clear();
            this.f23030m0 = false;
        } else {
            N();
        }
        if (this.f23048w.size() > 0) {
            this.f23055z0 = true;
        }
        this.f23048w.clear();
        int i10 = this.F0;
        if (i10 != 0) {
            F0(this.A[i10 - 1]);
            this.D0 = this.f23054z[this.F0 - 1];
            this.F0 = 0;
        }
    }

    protected void k0(Exception exc) {
    }

    @Override // com.google.android.exoplayer2.f
    protected void l() {
        try {
            F();
            y0();
        } finally {
            I0(null);
        }
    }

    protected void l0(String str, MediaCodecAdapter.Configuration configuration, long j10, long j11) {
    }

    @Override // com.google.android.exoplayer2.f
    protected void m() {
    }

    protected void m0(String str) {
    }

    @Override // com.google.android.exoplayer2.f
    protected void n() {
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected k2.g n0(com.google.android.exoplayer2.d2 r12) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.n0(com.google.android.exoplayer2.d2):k2.g");
    }

    @Override // com.google.android.exoplayer2.f
    protected void o(Format[] formatArr, long j10, long j11) {
        if (this.E0 == -9223372036854775807L) {
            Assertions.checkState(this.D0 == -9223372036854775807L);
            this.D0 = j10;
            F0(j11);
            return;
        }
        int i10 = this.F0;
        if (i10 == this.A.length) {
            Log.w("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + this.A[this.F0 - 1]);
        } else {
            this.F0 = i10 + 1;
        }
        long[] jArr = this.f23054z;
        int i11 = this.F0;
        jArr[i11 - 1] = j10;
        this.A[i11 - 1] = j11;
        this.B[i11 - 1] = this.f23047v0;
    }

    protected void o0(Format format, MediaFormat mediaFormat) {
    }

    protected void p0(long j10) {
    }

    protected void q0(long j10) {
        while (this.F0 != 0 && j10 >= this.B[0]) {
            this.D0 = this.f23054z[0];
            F0(this.A[0]);
            int i10 = this.F0 - 1;
            this.F0 = i10;
            long[] jArr = this.f23054z;
            System.arraycopy(jArr, 1, jArr, 0, i10);
            long[] jArr2 = this.A;
            System.arraycopy(jArr2, 1, jArr2, 0, this.F0);
            long[] jArr3 = this.B;
            System.arraycopy(jArr3, 1, jArr3, 0, this.F0);
            r0();
        }
    }

    protected void r0() {
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public void render(long j10, long j11) throws ExoPlaybackException {
        boolean z10 = false;
        if (this.A0) {
            this.A0 = false;
            t0();
        }
        ExoPlaybackException exoPlaybackException = this.B0;
        if (exoPlaybackException != null) {
            this.B0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f23053y0) {
                z0();
                return;
            }
            if (this.C != null || w0(2)) {
                i0();
                if (this.f23029l0) {
                    TraceUtil.beginSection("bypassRender");
                    while (t(j10, j11)) {
                    }
                    TraceUtil.endSection();
                } else if (this.L != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    TraceUtil.beginSection("drainAndFeed");
                    while (J(j10, j11) && J0(jElapsedRealtime)) {
                    }
                    while (L() && J0(jElapsedRealtime)) {
                    }
                    TraceUtil.endSection();
                } else {
                    this.C0.f77379d += r(j10);
                    w0(1);
                }
                this.C0.ensureUpdated();
            }
        } catch (IllegalStateException e10) {
            if (!f0(e10)) {
                throw e10;
            }
            k0(e10);
            if (Util.f25287a >= 21 && h0(e10)) {
                z10 = true;
            }
            if (z10) {
                y0();
            }
            throw b(E(e10, R()), this.C, z10, PlaybackException.ERROR_CODE_DECODING_FAILED);
        }
    }

    protected void s0(DecoderInputBuffer decoderInputBuffer) {
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.h3
    public void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        this.J = f10;
        this.K = f11;
        P0(this.M);
    }

    public void setRenderTimeLimitMs(long j10) {
        this.I = j10;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.RendererCapabilities
    public final int supportsFormat(Format format) throws ExoPlaybackException {
        try {
            return N0(this.f23034p, format);
        } catch (MediaCodecUtil.DecoderQueryException e10) {
            throw a(e10, format, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);
        }
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.RendererCapabilities
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    protected k2.g u(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return new k2.g(mediaCodecInfo.f23007a, format, format2, 0, 1);
    }

    protected abstract boolean u0(long j10, long j11, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, Format format);

    /* JADX WARN: Multi-variable type inference failed */
    protected void y0() {
        try {
            MediaCodecAdapter mediaCodecAdapter = this.L;
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.release();
                this.C0.f77377b++;
                m0(this.S.f23007a);
            }
            this.L = null;
            try {
                MediaCrypto mediaCrypto = this.G;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.L = null;
            try {
                MediaCrypto mediaCrypto2 = this.G;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    protected void z0() {
    }

    public static class DecoderInitializationException extends Exception {

        @Nullable
        public final MediaCodecInfo codecInfo;

        @Nullable
        public final String diagnosticInfo;

        @Nullable
        public final DecoderInitializationException fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, @Nullable Throwable th, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + format, th, format.f21098m, z10, null, b(i10), null);
        }

        private static String b(int i10) {
            return "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DecoderInitializationException c(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.codecInfo, this.diagnosticInfo, decoderInitializationException);
        }

        private static String d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public DecoderInitializationException(Format format, @Nullable Throwable th, boolean z10, MediaCodecInfo mediaCodecInfo) {
            this("Decoder init failed: " + mediaCodecInfo.f23007a + ", " + format, th, format.f21098m, z10, mediaCodecInfo, Util.f25287a >= 21 ? d(th) : null, null);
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
