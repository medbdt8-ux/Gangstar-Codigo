package io.odeeo.internal.t;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.common.PlaybackException;
import io.odeeo.internal.d.t;
import io.odeeo.internal.d.u;
import io.odeeo.internal.g.g;
import io.odeeo.internal.h.f;
import io.odeeo.internal.s0.d0;
import io.odeeo.internal.s0.f0;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.t.h;
import io.odeeo.internal.t.m;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes10.dex */
public abstract class k extends io.odeeo.internal.d.e {
    public static final byte[] F0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public final long[] A;

    @Nullable
    public io.odeeo.internal.d.n A0;

    @Nullable
    public t B;
    public io.odeeo.internal.g.e B0;

    @Nullable
    public t C;
    public long C0;

    @Nullable
    public io.odeeo.internal.h.f D;
    public long D0;

    @Nullable
    public io.odeeo.internal.h.f E;
    public int E0;

    @Nullable
    public MediaCrypto F;
    public boolean G;
    public long H;
    public float I;
    public float J;

    @Nullable
    public h K;

    @Nullable
    public t L;

    @Nullable
    public MediaFormat M;
    public boolean N;
    public float O;

    @Nullable
    public ArrayDeque<j> P;

    @Nullable
    public a Q;

    @Nullable
    public j R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f75077a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f75078b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f75079c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @Nullable
    public e f75080d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f75081e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f75082f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f75083g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    @Nullable
    public ByteBuffer f75084h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f75085i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f75086j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f75087k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f75088l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f75089m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final h.b f75090n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f75091n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l f75092o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f75093o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f75094p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f75095p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f75096q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f75097q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final io.odeeo.internal.g.g f75098r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f75099r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final io.odeeo.internal.g.g f75100s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f75101s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final io.odeeo.internal.g.g f75102t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f75103t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d f75104u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public long f75105u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final d0<t> f75106v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f75107v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList<Long> f75108w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f75109w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final MediaCodec.BufferInfo f75110x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f75111x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final long[] f75112y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f75113y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final long[] f75114z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f75115z0;

    public static class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f75116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f75117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final j f75118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final String f75119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final a f75120e;

        public a(t tVar, @Nullable Throwable th, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + tVar, th, tVar.f71248l, z10, null, a(i10), null);
        }

        @CheckResult
        public final a a(a aVar) {
            return new a(getMessage(), getCause(), this.f75116a, this.f75117b, this.f75118c, this.f75119d, aVar);
        }

        public a(t tVar, @Nullable Throwable th, boolean z10, j jVar) {
            this("Decoder init failed: " + jVar.f75066a + ", " + tVar, th, tVar.f71248l, z10, jVar, g0.f74881a >= 21 ? a(th) : null, null);
        }

        @Nullable
        @RequiresApi(21)
        public static String a(@Nullable Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public a(String str, @Nullable Throwable th, String str2, boolean z10, @Nullable j jVar, @Nullable String str3, @Nullable a aVar) {
            super(str, th);
            this.f75116a = str2;
            this.f75117b = z10;
            this.f75118c = jVar;
            this.f75119d = str3;
            this.f75120e = aVar;
        }

        public static String a(int i10) {
            return "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10);
        }
    }

    public k(int i10, h.b bVar, l lVar, boolean z10, float f10) {
        super(i10);
        this.f75090n = bVar;
        this.f75092o = (l) io.odeeo.internal.s0.a.checkNotNull(lVar);
        this.f75094p = z10;
        this.f75096q = f10;
        this.f75098r = io.odeeo.internal.g.g.newNoDataInstance();
        this.f75100s = new io.odeeo.internal.g.g(0);
        this.f75102t = new io.odeeo.internal.g.g(2);
        d dVar = new d();
        this.f75104u = dVar;
        this.f75106v = new d0<>();
        this.f75108w = new ArrayList<>();
        this.f75110x = new MediaCodec.BufferInfo();
        this.I = 1.0f;
        this.J = 1.0f;
        this.H = -9223372036854775807L;
        this.f75112y = new long[10];
        this.f75114z = new long[10];
        this.A = new long[10];
        this.C0 = -9223372036854775807L;
        this.D0 = -9223372036854775807L;
        dVar.ensureSpaceForWrite(0);
        dVar.f72046c.order(ByteOrder.nativeOrder());
        this.O = -1.0f;
        this.S = 0;
        this.f75093o0 = 0;
        this.f75082f0 = -1;
        this.f75083g0 = -1;
        this.f75081e0 = -9223372036854775807L;
        this.f75105u0 = -9223372036854775807L;
        this.f75107v0 = -9223372036854775807L;
        this.f75095p0 = 0;
        this.f75097q0 = 0;
    }

    @TargetApi(23)
    private void B() throws io.odeeo.internal.d.n {
        int i10 = this.f75097q0;
        if (i10 == 1) {
            p();
            return;
        }
        if (i10 == 2) {
            p();
            L();
        } else if (i10 == 3) {
            D();
        } else {
            this.f75111x0 = true;
            F();
        }
    }

    private void c(@Nullable io.odeeo.internal.h.f fVar) {
        io.odeeo.internal.h.f.replaceSession(this.E, fVar);
        this.E = fVar;
    }

    private boolean o() throws io.odeeo.internal.d.n {
        h hVar = this.K;
        if (hVar == null || this.f75095p0 == 2 || this.f75109w0) {
            return false;
        }
        if (this.f75082f0 < 0) {
            int iDequeueInputBufferIndex = hVar.dequeueInputBufferIndex();
            this.f75082f0 = iDequeueInputBufferIndex;
            if (iDequeueInputBufferIndex < 0) {
                return false;
            }
            this.f75100s.f72046c = this.K.getInputBuffer(iDequeueInputBufferIndex);
            this.f75100s.clear();
        }
        if (this.f75095p0 == 1) {
            if (!this.f75079c0) {
                this.f75101s0 = true;
                this.K.queueInputBuffer(this.f75082f0, 0, 0, 0L, 4);
                I();
            }
            this.f75095p0 = 2;
            return false;
        }
        if (this.f75077a0) {
            this.f75077a0 = false;
            ByteBuffer byteBuffer = this.f75100s.f72046c;
            byte[] bArr = F0;
            byteBuffer.put(bArr);
            this.K.queueInputBuffer(this.f75082f0, 0, bArr.length, 0L, 0);
            I();
            this.f75099r0 = true;
            return true;
        }
        if (this.f75093o0 == 1) {
            for (int i10 = 0; i10 < this.L.f71250n.size(); i10++) {
                this.f75100s.f72046c.put(this.L.f71250n.get(i10));
            }
            this.f75093o0 = 2;
        }
        int iPosition = this.f75100s.f72046c.position();
        u uVarB = b();
        try {
            int iA = a(uVarB, this.f75100s, 0);
            if (hasReadStreamToEnd()) {
                this.f75107v0 = this.f75105u0;
            }
            if (iA == -3) {
                return false;
            }
            if (iA == -5) {
                if (this.f75093o0 == 2) {
                    this.f75100s.clear();
                    this.f75093o0 = 1;
                }
                a(uVarB);
                return true;
            }
            if (this.f75100s.isEndOfStream()) {
                if (this.f75093o0 == 2) {
                    this.f75100s.clear();
                    this.f75093o0 = 1;
                }
                this.f75109w0 = true;
                if (!this.f75099r0) {
                    B();
                    return false;
                }
                try {
                    if (!this.f75079c0) {
                        this.f75101s0 = true;
                        this.K.queueInputBuffer(this.f75082f0, 0, 0, 0L, 4);
                        I();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e10) {
                    throw a(e10, this.B, g0.getErrorCodeForMediaDrmErrorCode(e10.getErrorCode()));
                }
            }
            if (!this.f75099r0 && !this.f75100s.isKeyFrame()) {
                this.f75100s.clear();
                if (this.f75093o0 == 2) {
                    this.f75093o0 = 1;
                }
                return true;
            }
            boolean zIsEncrypted = this.f75100s.isEncrypted();
            if (zIsEncrypted) {
                this.f75100s.f72045b.increaseClearDataFirstSubSampleBy(iPosition);
            }
            if (this.T && !zIsEncrypted) {
                io.odeeo.internal.s0.u.discardToSps(this.f75100s.f72046c);
                if (this.f75100s.f72046c.position() == 0) {
                    return true;
                }
                this.T = false;
            }
            io.odeeo.internal.g.g gVar = this.f75100s;
            long jUpdateAndGetPresentationTimeUs = gVar.f72048e;
            e eVar = this.f75080d0;
            if (eVar != null) {
                jUpdateAndGetPresentationTimeUs = eVar.updateAndGetPresentationTimeUs(this.B, gVar);
                this.f75105u0 = Math.max(this.f75105u0, this.f75080d0.getLastOutputBufferPresentationTimeUs(this.B));
            }
            long j10 = jUpdateAndGetPresentationTimeUs;
            if (this.f75100s.isDecodeOnly()) {
                this.f75108w.add(Long.valueOf(j10));
            }
            if (this.f75113y0) {
                this.f75106v.add(j10, this.B);
                this.f75113y0 = false;
            }
            this.f75105u0 = Math.max(this.f75105u0, j10);
            this.f75100s.flip();
            if (this.f75100s.hasSupplementalData()) {
                a(this.f75100s);
            }
            b(this.f75100s);
            try {
                if (zIsEncrypted) {
                    this.K.queueSecureInputBuffer(this.f75082f0, 0, this.f75100s.f72045b, j10, 0);
                } else {
                    this.K.queueInputBuffer(this.f75082f0, 0, this.f75100s.f72046c.limit(), j10, 0);
                }
                I();
                this.f75099r0 = true;
                this.f75093o0 = 0;
                this.B0.f72036c++;
                return true;
            } catch (MediaCodec.CryptoException e11) {
                throw a(e11, this.B, g0.getErrorCodeForMediaDrmErrorCode(e11.getErrorCode()));
            }
        } catch (g.a e12) {
            a(e12);
            a(0);
            p();
            return true;
        }
    }

    public void A() {
    }

    public final void C() {
        this.f75103t0 = true;
        MediaFormat outputFormat = this.K.getOutputFormat();
        if (this.S != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.f75078b0 = true;
            return;
        }
        if (this.Z) {
            outputFormat.setInteger("channel-count", 1);
        }
        this.M = outputFormat;
        this.N = true;
    }

    public final void D() throws io.odeeo.internal.d.n {
        E();
        z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void E() {
        try {
            h hVar = this.K;
            if (hVar != null) {
                hVar.release();
                this.B0.f72035b++;
                g(this.R.f75066a);
            }
            this.K = null;
            try {
                MediaCrypto mediaCrypto = this.F;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.K = null;
            try {
                MediaCrypto mediaCrypto2 = this.F;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public void F() throws io.odeeo.internal.d.n {
    }

    @CallSuper
    public void G() {
        I();
        J();
        this.f75081e0 = -9223372036854775807L;
        this.f75101s0 = false;
        this.f75099r0 = false;
        this.f75077a0 = false;
        this.f75078b0 = false;
        this.f75085i0 = false;
        this.f75086j0 = false;
        this.f75108w.clear();
        this.f75105u0 = -9223372036854775807L;
        this.f75107v0 = -9223372036854775807L;
        e eVar = this.f75080d0;
        if (eVar != null) {
            eVar.reset();
        }
        this.f75095p0 = 0;
        this.f75097q0 = 0;
        this.f75093o0 = this.f75091n0 ? 1 : 0;
    }

    @CallSuper
    public void H() {
        G();
        this.A0 = null;
        this.f75080d0 = null;
        this.P = null;
        this.R = null;
        this.L = null;
        this.M = null;
        this.N = false;
        this.f75103t0 = false;
        this.O = -1.0f;
        this.S = 0;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.f75079c0 = false;
        this.f75091n0 = false;
        this.f75093o0 = 0;
        this.G = false;
    }

    public final void I() {
        this.f75082f0 = -1;
        this.f75100s.f72046c = null;
    }

    public final void J() {
        this.f75083g0 = -1;
        this.f75084h0 = null;
    }

    public final void K() {
        this.f75115z0 = true;
    }

    @RequiresApi(23)
    public final void L() throws io.odeeo.internal.d.n {
        try {
            this.F.setMediaDrmSession(a(this.E).f72300b);
            b(this.E);
            this.f75095p0 = 0;
            this.f75097q0 = 0;
        } catch (MediaCryptoException e10) {
            throw a(e10, this.B, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
        }
    }

    public float a(float f10, t tVar, t[] tVarArr) {
        return -1.0f;
    }

    public abstract int a(l lVar, t tVar) throws m.c;

    public abstract h.a a(j jVar, t tVar, @Nullable MediaCrypto mediaCrypto, float f10);

    public abstract List<j> a(l lVar, t tVar, boolean z10) throws m.c;

    public abstract boolean a(long j10, long j11, @Nullable h hVar, @Nullable ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, t tVar) throws io.odeeo.internal.d.n;

    public void b(io.odeeo.internal.g.g gVar) throws io.odeeo.internal.d.n {
    }

    public final boolean d(long j10) {
        return this.H == -9223372036854775807L || SystemClock.elapsedRealtime() - j10 < this.H;
    }

    public final void e(long j10) throws io.odeeo.internal.d.n {
        t tVarPollFloor = this.f75106v.pollFloor(j10);
        if (tVarPollFloor == null && this.N) {
            tVarPollFloor = this.f75106v.pollFirst();
        }
        if (tVarPollFloor != null) {
            this.C = tVarPollFloor;
        } else if (!this.N || this.C == null) {
            return;
        }
        a(this.C, this.M);
        this.N = false;
    }

    @Override // io.odeeo.internal.d.e
    public void f() {
        this.B = null;
        this.C0 = -9223372036854775807L;
        this.D0 = -9223372036854775807L;
        this.E0 = 0;
        r();
    }

    public void g(String str) {
    }

    @Override // io.odeeo.internal.d.e
    public void h() {
    }

    @Override // io.odeeo.internal.d.e
    public void i() {
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isEnded() {
        return this.f75111x0;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public boolean isReady() {
        return this.B != null && (e() || y() || (this.f75081e0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f75081e0));
    }

    public final void j() throws io.odeeo.internal.d.n {
        io.odeeo.internal.s0.a.checkState(!this.f75109w0);
        u uVarB = b();
        this.f75102t.clear();
        do {
            this.f75102t.clear();
            int iA = a(uVarB, this.f75102t, 0);
            if (iA == -5) {
                a(uVarB);
                return;
            }
            if (iA != -4) {
                if (iA != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else {
                if (this.f75102t.isEndOfStream()) {
                    this.f75109w0 = true;
                    return;
                }
                if (this.f75113y0) {
                    t tVar = (t) io.odeeo.internal.s0.a.checkNotNull(this.B);
                    this.C = tVar;
                    a(tVar, (MediaFormat) null);
                    this.f75113y0 = false;
                }
                this.f75102t.flip();
            }
        } while (this.f75104u.append(this.f75102t));
        this.f75088l0 = true;
    }

    public final void k() {
        this.f75089m0 = false;
        this.f75104u.clear();
        this.f75102t.clear();
        this.f75088l0 = false;
        this.f75087k0 = false;
    }

    public final boolean l() {
        if (this.f75099r0) {
            this.f75095p0 = 1;
            if (this.U || this.W) {
                this.f75097q0 = 3;
                return false;
            }
            this.f75097q0 = 1;
        }
        return true;
    }

    public final void m() throws io.odeeo.internal.d.n {
        if (!this.f75099r0) {
            D();
        } else {
            this.f75095p0 = 1;
            this.f75097q0 = 3;
        }
    }

    @TargetApi(23)
    public final boolean n() throws io.odeeo.internal.d.n {
        if (this.f75099r0) {
            this.f75095p0 = 1;
            if (this.U || this.W) {
                this.f75097q0 = 3;
                return false;
            }
            this.f75097q0 = 2;
        } else {
            L();
        }
        return true;
    }

    public final void p() {
        try {
            this.K.flush();
        } finally {
            G();
        }
    }

    public final boolean q() throws io.odeeo.internal.d.n {
        boolean zR = r();
        if (zR) {
            z();
        }
        return zR;
    }

    public boolean r() {
        if (this.K == null) {
            return false;
        }
        if (this.f75097q0 == 3 || this.U || ((this.V && !this.f75103t0) || (this.W && this.f75101s0))) {
            E();
            return true;
        }
        p();
        return false;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public void render(long j10, long j11) throws io.odeeo.internal.d.n {
        boolean z10 = false;
        if (this.f75115z0) {
            this.f75115z0 = false;
            B();
        }
        io.odeeo.internal.d.n nVar = this.A0;
        if (nVar != null) {
            this.A0 = null;
            throw nVar;
        }
        try {
            if (this.f75111x0) {
                F();
                return;
            }
            if (this.B != null || a(2)) {
                z();
                if (this.f75087k0) {
                    f0.beginSection("bypassRender");
                    while (a(j10, j11)) {
                    }
                    f0.endSection();
                } else if (this.K != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    f0.beginSection("drainAndFeed");
                    while (b(j10, j11) && d(jElapsedRealtime)) {
                    }
                    while (o() && d(jElapsedRealtime)) {
                    }
                    f0.endSection();
                } else {
                    this.B0.f72037d += a(j10);
                    a(1);
                }
                this.B0.ensureUpdated();
            }
        } catch (IllegalStateException e10) {
            if (!a(e10)) {
                throw e10;
            }
            a((Exception) e10);
            if (g0.f74881a >= 21 && c(e10)) {
                z10 = true;
            }
            if (z10) {
                E();
            }
            throw a(a(e10, t()), this.B, z10, PlaybackException.ERROR_CODE_DECODING_FAILED);
        }
    }

    @Nullable
    public final h s() {
        return this.K;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.p0
    public void setPlaybackSpeed(float f10, float f11) throws io.odeeo.internal.d.n {
        this.I = f10;
        this.J = f11;
        d(this.L);
    }

    public void setRenderTimeLimitMs(long j10) {
        this.H = j10;
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.q0
    public final int supportsFormat(t tVar) throws io.odeeo.internal.d.n {
        try {
            return a(this.f75092o, tVar);
        } catch (m.c e10) {
            throw a(e10, tVar, PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED);
        }
    }

    @Override // io.odeeo.internal.d.e, io.odeeo.internal.d.q0
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    @Nullable
    public final j t() {
        return this.R;
    }

    public boolean u() {
        return false;
    }

    @Nullable
    public final MediaFormat v() {
        return this.M;
    }

    public final long w() {
        return this.D0;
    }

    public float x() {
        return this.I;
    }

    public final boolean y() {
        return this.f75083g0 >= 0;
    }

    public final void z() throws io.odeeo.internal.d.n {
        t tVar;
        if (this.K != null || this.f75087k0 || (tVar = this.B) == null) {
            return;
        }
        if (this.E == null && b(tVar)) {
            a(this.B);
            return;
        }
        b(this.E);
        String str = this.B.f71248l;
        io.odeeo.internal.h.f fVar = this.D;
        if (fVar != null) {
            if (this.F == null) {
                io.odeeo.internal.h.n nVarA = a(fVar);
                if (nVarA != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(nVarA.f72299a, nVarA.f72300b);
                        this.F = mediaCrypto;
                        this.G = !nVarA.f72301c && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e10) {
                        throw a(e10, this.B, PlaybackException.ERROR_CODE_DRM_SYSTEM_ERROR);
                    }
                } else if (this.D.getError() == null) {
                    return;
                }
            }
            if (io.odeeo.internal.h.n.f72298d) {
                int state = this.D.getState();
                if (state == 1) {
                    f.a aVar = (f.a) io.odeeo.internal.s0.a.checkNotNull(this.D.getError());
                    throw a(aVar, this.B, aVar.f72280a);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            a(this.F, this.G);
        } catch (a e11) {
            throw a(e11, this.B, PlaybackException.ERROR_CODE_DECODER_INIT_FAILED);
        }
    }

    public void a(t tVar, @Nullable MediaFormat mediaFormat) throws io.odeeo.internal.d.n {
    }

    public boolean b(t tVar) {
        return false;
    }

    @Override // io.odeeo.internal.d.e
    public void g() {
        try {
            k();
            E();
        } finally {
            c((io.odeeo.internal.h.f) null);
        }
    }

    public void a(io.odeeo.internal.g.g gVar) throws io.odeeo.internal.d.n {
    }

    public boolean b(j jVar) {
        return true;
    }

    @CallSuper
    public void c(long j10) {
        while (true) {
            int i10 = this.E0;
            if (i10 == 0 || j10 < this.A[0]) {
                return;
            }
            long[] jArr = this.f75112y;
            this.C0 = jArr[0];
            this.D0 = this.f75114z[0];
            int i11 = i10 - 1;
            this.E0 = i11;
            System.arraycopy(jArr, 1, jArr, 0, i11);
            long[] jArr2 = this.f75114z;
            System.arraycopy(jArr2, 1, jArr2, 0, this.E0);
            long[] jArr3 = this.A;
            System.arraycopy(jArr3, 1, jArr3, 0, this.E0);
            A();
        }
    }

    public final boolean d(t tVar) throws io.odeeo.internal.d.n {
        if (g0.f74881a >= 23 && this.K != null && this.f75097q0 != 3 && getState() != 0) {
            float fA = a(this.J, tVar, d());
            float f10 = this.O;
            if (f10 == fA) {
                return true;
            }
            if (fA == -1.0f) {
                m();
                return false;
            }
            if (f10 == -1.0f && fA <= this.f75096q) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fA);
            this.K.setParameters(bundle);
            this.O = fA;
        }
        return true;
    }

    public void a(Exception exc) {
    }

    public final void b(@Nullable io.odeeo.internal.h.f fVar) {
        io.odeeo.internal.h.f.replaceSession(this.D, fVar);
        this.D = fVar;
    }

    public void a(String str, long j10, long j11) {
    }

    public static boolean f(String str) {
        return g0.f74881a == 29 && "c2.android.aac.decoder".equals(str);
    }

    public final void a(io.odeeo.internal.d.n nVar) {
        this.A0 = nVar;
    }

    public final boolean b(long j10, long j11) throws io.odeeo.internal.d.n {
        boolean z10;
        boolean zA;
        h hVar;
        ByteBuffer byteBuffer;
        int i10;
        MediaCodec.BufferInfo bufferInfo;
        int iDequeueOutputBufferIndex;
        if (!y()) {
            if (this.X && this.f75101s0) {
                try {
                    iDequeueOutputBufferIndex = this.K.dequeueOutputBufferIndex(this.f75110x);
                } catch (IllegalStateException unused) {
                    B();
                    if (this.f75111x0) {
                        E();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBufferIndex = this.K.dequeueOutputBufferIndex(this.f75110x);
            }
            if (iDequeueOutputBufferIndex < 0) {
                if (iDequeueOutputBufferIndex == -2) {
                    C();
                    return true;
                }
                if (this.f75079c0 && (this.f75109w0 || this.f75095p0 == 2)) {
                    B();
                }
                return false;
            }
            if (this.f75078b0) {
                this.f75078b0 = false;
                this.K.releaseOutputBuffer(iDequeueOutputBufferIndex, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo2 = this.f75110x;
            if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                B();
                return false;
            }
            this.f75083g0 = iDequeueOutputBufferIndex;
            ByteBuffer outputBuffer = this.K.getOutputBuffer(iDequeueOutputBufferIndex);
            this.f75084h0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.f75110x.offset);
                ByteBuffer byteBuffer2 = this.f75084h0;
                MediaCodec.BufferInfo bufferInfo3 = this.f75110x;
                byteBuffer2.limit(bufferInfo3.offset + bufferInfo3.size);
            }
            if (this.Y) {
                MediaCodec.BufferInfo bufferInfo4 = this.f75110x;
                if (bufferInfo4.presentationTimeUs == 0 && (bufferInfo4.flags & 4) != 0) {
                    long j12 = this.f75105u0;
                    if (j12 != -9223372036854775807L) {
                        bufferInfo4.presentationTimeUs = j12;
                    }
                }
            }
            this.f75085i0 = b(this.f75110x.presentationTimeUs);
            long j13 = this.f75107v0;
            long j14 = this.f75110x.presentationTimeUs;
            this.f75086j0 = j13 == j14;
            e(j14);
        }
        if (this.X && this.f75101s0) {
            try {
                hVar = this.K;
                byteBuffer = this.f75084h0;
                i10 = this.f75083g0;
                bufferInfo = this.f75110x;
                z10 = false;
            } catch (IllegalStateException unused2) {
                z10 = false;
            }
            try {
                zA = a(j10, j11, hVar, byteBuffer, i10, bufferInfo.flags, 1, bufferInfo.presentationTimeUs, this.f75085i0, this.f75086j0, this.C);
            } catch (IllegalStateException unused3) {
                B();
                if (this.f75111x0) {
                    E();
                }
                return z10;
            }
        } else {
            z10 = false;
            h hVar2 = this.K;
            ByteBuffer byteBuffer3 = this.f75084h0;
            int i11 = this.f75083g0;
            MediaCodec.BufferInfo bufferInfo5 = this.f75110x;
            zA = a(j10, j11, hVar2, byteBuffer3, i11, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f75085i0, this.f75086j0, this.C);
        }
        if (zA) {
            c(this.f75110x.presentationTimeUs);
            boolean z11 = (this.f75110x.flags & 4) != 0 ? true : z10;
            J();
            if (!z11) {
                return true;
            }
            B();
        }
        return z10;
    }

    @Override // io.odeeo.internal.d.e
    public void a(boolean z10, boolean z11) throws io.odeeo.internal.d.n {
        this.B0 = new io.odeeo.internal.g.e();
    }

    public static boolean e(String str) {
        int i10 = g0.f74881a;
        return i10 < 18 || (i10 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i10 == 19 && g0.f74884d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    @Override // io.odeeo.internal.d.e
    public void a(t[] tVarArr, long j10, long j11) throws io.odeeo.internal.d.n {
        if (this.D0 == -9223372036854775807L) {
            io.odeeo.internal.s0.a.checkState(this.C0 == -9223372036854775807L);
            this.C0 = j10;
            this.D0 = j11;
            return;
        }
        int i10 = this.E0;
        if (i10 == this.f75114z.length) {
            p.w("MediaCodecRenderer", "Too many stream changes, so dropping offset: " + this.f75114z[this.E0 - 1]);
        } else {
            this.E0 = i10 + 1;
        }
        long[] jArr = this.f75112y;
        int i11 = this.E0 - 1;
        jArr[i11] = j10;
        this.f75114z[i11] = j11;
        this.A[i11] = this.f75105u0;
    }

    public static boolean c(t tVar) {
        int i10 = tVar.E;
        return i10 == 0 || i10 == 2;
    }

    @RequiresApi(21)
    public static boolean c(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    public static boolean c(String str) {
        int i10 = g0.f74881a;
        if (i10 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i10 <= 19) {
                String str2 = g0.f74882b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean d(String str) {
        return g0.f74881a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    @Override // io.odeeo.internal.d.e
    public void a(long j10, boolean z10) throws io.odeeo.internal.d.n {
        this.f75109w0 = false;
        this.f75111x0 = false;
        this.f75115z0 = false;
        if (this.f75087k0) {
            this.f75104u.clear();
            this.f75102t.clear();
            this.f75088l0 = false;
        } else {
            q();
        }
        if (this.f75106v.size() > 0) {
            this.f75113y0 = true;
        }
        this.f75106v.clear();
        int i10 = this.E0;
        if (i10 != 0) {
            int i11 = i10 - 1;
            this.D0 = this.f75114z[i11];
            this.C0 = this.f75112y[i11];
            this.E0 = 0;
        }
    }

    public i a(Throwable th, @Nullable j jVar) {
        return new i(th, jVar);
    }

    public final boolean a(int i10) throws io.odeeo.internal.d.n {
        u uVarB = b();
        this.f75098r.clear();
        int iA = a(uVarB, this.f75098r, i10 | 4);
        if (iA == -5) {
            a(uVarB);
            return true;
        }
        if (iA != -4 || !this.f75098r.isEndOfStream()) {
            return false;
        }
        this.f75109w0 = true;
        B();
        return false;
    }

    public final void a(MediaCrypto mediaCrypto, boolean z10) throws a {
        if (this.P == null) {
            try {
                List<j> listA = a(z10);
                ArrayDeque<j> arrayDeque = new ArrayDeque<>();
                this.P = arrayDeque;
                if (this.f75094p) {
                    arrayDeque.addAll(listA);
                } else if (!listA.isEmpty()) {
                    this.P.add(listA.get(0));
                }
                this.Q = null;
            } catch (m.c e10) {
                throw new a(this.B, e10, z10, -49998);
            }
        }
        if (!this.P.isEmpty()) {
            while (this.K == null) {
                j jVarPeekFirst = this.P.peekFirst();
                if (!b(jVarPeekFirst)) {
                    return;
                }
                try {
                    a(jVarPeekFirst, mediaCrypto);
                } catch (Exception e11) {
                    p.w("MediaCodecRenderer", "Failed to initialize decoder: " + jVarPeekFirst, e11);
                    this.P.removeFirst();
                    a aVar = new a(this.B, e11, z10, jVarPeekFirst);
                    a(aVar);
                    if (this.Q != null) {
                        this.Q = this.Q.a(aVar);
                    } else {
                        this.Q = aVar;
                    }
                    if (this.P.isEmpty()) {
                        throw this.Q;
                    }
                }
            }
            this.P = null;
            return;
        }
        throw new a(this.B, (Throwable) null, z10, -49999);
    }

    public final boolean b(long j10) {
        int size = this.f75108w.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f75108w.get(i10).longValue() == j10) {
                this.f75108w.remove(i10);
                return true;
            }
        }
        return false;
    }

    @RequiresApi(21)
    public static boolean b(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    public static boolean b(String str) {
        if (g0.f74881a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(g0.f74883c)) {
            String str2 = g0.f74882b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(String str, t tVar) {
        return g0.f74881a <= 18 && tVar.f71261y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    public final List<j> a(boolean z10) throws m.c {
        List<j> listA = a(this.f75092o, this.B, z10);
        if (listA.isEmpty() && z10) {
            listA = a(this.f75092o, this.B, false);
            if (!listA.isEmpty()) {
                p.w("MediaCodecRenderer", "Drm session requires secure decoder for " + this.B.f71248l + ", but no secure decoder available. Trying to proceed with " + listA + ".");
            }
        }
        return listA;
    }

    public final void a(t tVar) {
        k();
        String str = tVar.f71248l;
        if (!"audio/mp4a-latm".equals(str) && !"audio/mpeg".equals(str) && !"audio/opus".equals(str)) {
            this.f75104u.setMaxSampleCount(1);
        } else {
            this.f75104u.setMaxSampleCount(32);
        }
        this.f75087k0 = true;
    }

    public final void a(j jVar, MediaCrypto mediaCrypto) throws Exception {
        String str = jVar.f75066a;
        float fA = g0.f74881a < 23 ? -1.0f : a(this.J, this.B, d());
        float f10 = fA > this.f75096q ? fA : -1.0f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        f0.beginSection("createCodec:" + str);
        this.K = this.f75090n.createAdapter(a(jVar, this.B, mediaCrypto, f10));
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        this.R = jVar;
        this.O = f10;
        this.L = this.B;
        this.S = a(str);
        this.T = a(str, this.L);
        this.U = e(str);
        this.V = f(str);
        this.W = c(str);
        this.X = d(str);
        this.Y = b(str);
        this.Z = b(str, this.L);
        this.f75079c0 = a(jVar) || u();
        if (this.K.needsReconfiguration()) {
            this.f75091n0 = true;
            this.f75093o0 = 1;
            this.f75077a0 = this.S != 0;
        }
        if ("c2.android.mp3.decoder".equals(jVar.f75066a)) {
            this.f75080d0 = new e();
        }
        if (getState() == 2) {
            this.f75081e0 = SystemClock.elapsedRealtime() + 1000;
        }
        this.B0.f72034a++;
        a(str, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00ce  */
    @androidx.annotation.Nullable
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.odeeo.internal.g.i a(io.odeeo.internal.d.u r12) throws io.odeeo.internal.d.n {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.t.k.a(io.odeeo.internal.d.u):io.odeeo.internal.g.i");
    }

    public io.odeeo.internal.g.i a(j jVar, t tVar, t tVar2) {
        return new io.odeeo.internal.g.i(jVar.f75066a, tVar, tVar2, 0, 1);
    }

    public final boolean a(j jVar, t tVar, @Nullable io.odeeo.internal.h.f fVar, @Nullable io.odeeo.internal.h.f fVar2) throws io.odeeo.internal.d.n {
        io.odeeo.internal.h.n nVarA;
        if (fVar == fVar2) {
            return false;
        }
        if (fVar2 == null || fVar == null || g0.f74881a < 23) {
            return true;
        }
        UUID uuid = io.odeeo.internal.d.h.f70990e;
        if (uuid.equals(fVar.getSchemeUuid()) || uuid.equals(fVar2.getSchemeUuid()) || (nVarA = a(fVar2)) == null) {
            return true;
        }
        return !jVar.f75072g && (nVarA.f72301c ? false : fVar2.requiresSecureDecoder(tVar.f71248l));
    }

    @Nullable
    public final io.odeeo.internal.h.n a(io.odeeo.internal.h.f fVar) throws io.odeeo.internal.d.n {
        io.odeeo.internal.g.b cryptoConfig = fVar.getCryptoConfig();
        if (cryptoConfig != null && !(cryptoConfig instanceof io.odeeo.internal.h.n)) {
            throw a(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + cryptoConfig), this.B, 6001);
        }
        return (io.odeeo.internal.h.n) cryptoConfig;
    }

    public final boolean a(long j10, long j11) throws io.odeeo.internal.d.n {
        boolean z10;
        io.odeeo.internal.s0.a.checkState(!this.f75111x0);
        if (this.f75104u.hasSamples()) {
            d dVar = this.f75104u;
            if (!a(j10, j11, null, dVar.f72046c, this.f75083g0, 0, dVar.getSampleCount(), this.f75104u.getFirstSampleTimeUs(), this.f75104u.isDecodeOnly(), this.f75104u.isEndOfStream(), this.C)) {
                return false;
            }
            c(this.f75104u.getLastSampleTimeUs());
            this.f75104u.clear();
            z10 = false;
        } else {
            z10 = false;
        }
        if (this.f75109w0) {
            this.f75111x0 = true;
            return z10;
        }
        if (this.f75088l0) {
            io.odeeo.internal.s0.a.checkState(this.f75104u.append(this.f75102t));
            this.f75088l0 = z10;
        }
        if (this.f75089m0) {
            if (this.f75104u.hasSamples()) {
                return true;
            }
            k();
            this.f75089m0 = z10;
            z();
            if (!this.f75087k0) {
                return z10;
            }
        }
        j();
        if (this.f75104u.hasSamples()) {
            this.f75104u.flip();
        }
        if (this.f75104u.hasSamples() || this.f75109w0 || this.f75089m0) {
            return true;
        }
        return z10;
    }

    public static boolean a(IllegalStateException illegalStateException) {
        if (g0.f74881a >= 21 && b(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    public final int a(String str) {
        int i10 = g0.f74881a;
        if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = g0.f74884d;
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
        String str3 = g0.f74882b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    public static boolean a(String str, t tVar) {
        return g0.f74881a < 21 && tVar.f71250n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    public static boolean a(j jVar) {
        String str = jVar.f75066a;
        int i10 = g0.f74881a;
        return (i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i10 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i10 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(g0.f74883c) && "AFTS".equals(g0.f74884d) && jVar.f75072g));
    }
}
