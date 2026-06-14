package io.odeeo.internal.f;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.MpegAudioUtil;
import io.odeeo.internal.d.k0;
import io.odeeo.internal.f.f;
import io.odeeo.internal.f.h;
import io.odeeo.internal.f.j;
import io.odeeo.internal.s0.g0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public final class n implements io.odeeo.internal.f.h {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static boolean f71746a0 = false;
    public long A;
    public long B;
    public long C;
    public int D;
    public boolean E;
    public boolean F;
    public long G;
    public float H;
    public io.odeeo.internal.f.f[] I;
    public ByteBuffer[] J;

    @Nullable
    public ByteBuffer K;
    public int L;

    @Nullable
    public ByteBuffer M;
    public byte[] N;
    public int O;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public int U;
    public k V;
    public boolean W;
    public long X;
    public boolean Y;
    public boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.f.e f71747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f71748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f71750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f71751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.odeeo.internal.f.f[] f71752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.odeeo.internal.f.f[] f71753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConditionVariable f71754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f71755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayDeque<f> f71756j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f71757k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f71758l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f71759m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g<h.b> f71760n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g<h.e> f71761o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public h.c f71762p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public c f71763q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c f71764r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public AudioTrack f71765s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public io.odeeo.internal.f.d f71766t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public f f71767u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f f71768v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public k0 f71769w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public ByteBuffer f71770x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f71771y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f71772z;

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AudioTrack f71773a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, AudioTrack audioTrack) {
            super(str);
            this.f71773a = audioTrack;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f71773a.flush();
                this.f71773a.release();
            } finally {
                n.this.f71754h.open();
            }
        }
    }

    public interface b {
        k0 applyPlaybackParameters(k0 k0Var);

        boolean applySkipSilenceEnabled(boolean z10);

        io.odeeo.internal.f.f[] getAudioProcessors();

        long getMediaDuration(long j10);

        long getSkippedOutputFrameCount();
    }

    public static class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.f.f[] f71784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final u f71785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final w f71786c;

        public d(io.odeeo.internal.f.f... fVarArr) {
            this(fVarArr, new u(), new w());
        }

        @Override // io.odeeo.internal.f.n.b
        public k0 applyPlaybackParameters(k0 k0Var) {
            this.f71786c.setSpeed(k0Var.f71061a);
            this.f71786c.setPitch(k0Var.f71062b);
            return k0Var;
        }

        @Override // io.odeeo.internal.f.n.b
        public boolean applySkipSilenceEnabled(boolean z10) {
            this.f71785b.setEnabled(z10);
            return z10;
        }

        @Override // io.odeeo.internal.f.n.b
        public io.odeeo.internal.f.f[] getAudioProcessors() {
            return this.f71784a;
        }

        @Override // io.odeeo.internal.f.n.b
        public long getMediaDuration(long j10) {
            return this.f71786c.getMediaDuration(j10);
        }

        @Override // io.odeeo.internal.f.n.b
        public long getSkippedOutputFrameCount() {
            return this.f71785b.getSkippedFrames();
        }

        public d(io.odeeo.internal.f.f[] fVarArr, u uVar, w wVar) {
            io.odeeo.internal.f.f[] fVarArr2 = new io.odeeo.internal.f.f[fVarArr.length + 2];
            this.f71784a = fVarArr2;
            System.arraycopy(fVarArr, 0, fVarArr2, 0, fVarArr.length);
            this.f71785b = uVar;
            this.f71786c = wVar;
            fVarArr2[fVarArr.length] = uVar;
            fVarArr2[fVarArr.length + 1] = wVar;
        }
    }

    public static final class e extends RuntimeException {
        public /* synthetic */ e(String str, a aVar) {
            this(str);
        }

        public e(String str) {
            super(str);
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k0 f71787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f71788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f71789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f71790d;

        public /* synthetic */ f(k0 k0Var, boolean z10, long j10, long j11, a aVar) {
            this(k0Var, z10, j10, j11);
        }

        public f(k0 k0Var, boolean z10, long j10, long j11) {
            this.f71787a = k0Var;
            this.f71788b = z10;
            this.f71789c = j10;
            this.f71790d = j11;
        }
    }

    public static final class g<T extends Exception> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f71791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public T f71792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f71793c;

        public g(long j10) {
            this.f71791a = j10;
        }

        public void clear() {
            this.f71792b = null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        public void throwExceptionIfDeadlineIsReached(T t10) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f71792b == null) {
                this.f71792b = t10;
                this.f71793c = this.f71791a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f71793c) {
                T t11 = this.f71792b;
                if (t11 != t10) {
                    t11.addSuppressed(t10);
                }
                T t12 = this.f71792b;
                clear();
                throw t12;
            }
        }
    }

    public final class h implements j.a {
        public h() {
        }

        @Override // io.odeeo.internal.f.j.a
        public void onInvalidLatency(long j10) {
            io.odeeo.internal.s0.p.w("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j10);
        }

        @Override // io.odeeo.internal.f.j.a
        public void onPositionAdvancing(long j10) {
            if (n.this.f71762p != null) {
                n.this.f71762p.onPositionAdvancing(j10);
            }
        }

        @Override // io.odeeo.internal.f.j.a
        public void onPositionFramesMismatch(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + n.this.f() + ", " + n.this.g();
            if (n.f71746a0) {
                throw new e(str, null);
            }
            io.odeeo.internal.s0.p.w("DefaultAudioSink", str);
        }

        @Override // io.odeeo.internal.f.j.a
        public void onSystemTimeUsMismatch(long j10, long j11, long j12, long j13) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j10 + ", " + j11 + ", " + j12 + ", " + j13 + ", " + n.this.f() + ", " + n.this.g();
            if (n.f71746a0) {
                throw new e(str, null);
            }
            io.odeeo.internal.s0.p.w("DefaultAudioSink", str);
        }

        @Override // io.odeeo.internal.f.j.a
        public void onUnderrun(int i10, long j10) {
            if (n.this.f71762p != null) {
                n.this.f71762p.onUnderrun(i10, j10, SystemClock.elapsedRealtime() - n.this.X);
            }
        }

        public /* synthetic */ h(n nVar, a aVar) {
            this();
        }
    }

    @RequiresApi(29)
    public final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f71795a = new Handler();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AudioTrack$StreamEventCallback f71796b;

        public class a extends AudioTrack$StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n f71798a;

            public a(n nVar) {
                this.f71798a = nVar;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                io.odeeo.internal.s0.a.checkState(audioTrack == n.this.f71765s);
                if (n.this.f71762p == null || !n.this.S) {
                    return;
                }
                n.this.f71762p.onOffloadBufferEmptying();
            }

            public void onTearDown(AudioTrack audioTrack) {
                io.odeeo.internal.s0.a.checkState(audioTrack == n.this.f71765s);
                if (n.this.f71762p == null || !n.this.S) {
                    return;
                }
                n.this.f71762p.onOffloadBufferEmptying();
            }
        }

        public i() {
            this.f71796b = new a(n.this);
        }

        public void register(AudioTrack audioTrack) {
            Handler handler = this.f71795a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new androidx.emoji2.text.a(handler), this.f71796b);
        }

        public void unregister(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f71796b);
            this.f71795a.removeCallbacksAndMessages(null);
        }
    }

    public n(@Nullable io.odeeo.internal.f.e eVar, io.odeeo.internal.f.f[] fVarArr) {
        this(eVar, fVarArr, false);
    }

    @Override // io.odeeo.internal.f.h
    public void configure(io.odeeo.internal.d.t tVar, int i10, @Nullable int[] iArr) throws h.a {
        int pcmFrameSize;
        io.odeeo.internal.f.f[] fVarArr;
        int iIntValue;
        int i11;
        int i12;
        int iIntValue2;
        int i13;
        int[] iArr2;
        if ("audio/raw".equals(tVar.f71248l)) {
            io.odeeo.internal.s0.a.checkArgument(g0.isEncodingLinearPcm(tVar.A));
            int pcmFrameSize2 = g0.getPcmFrameSize(tVar.A, tVar.f71261y);
            io.odeeo.internal.f.f[] fVarArr2 = e(tVar.A) ? this.f71753g : this.f71752f;
            this.f71751e.setTrimFrameCount(tVar.B, tVar.C);
            if (g0.f74881a < 21 && tVar.f71261y == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i14 = 0; i14 < 6; i14++) {
                    iArr2[i14] = i14;
                }
            } else {
                iArr2 = iArr;
            }
            this.f71750d.setChannelMap(iArr2);
            f.a aVar = new f.a(tVar.f71262z, tVar.f71261y, tVar.A);
            for (io.odeeo.internal.f.f fVar : fVarArr2) {
                try {
                    f.a aVarConfigure = fVar.configure(aVar);
                    if (fVar.isActive()) {
                        aVar = aVarConfigure;
                    }
                } catch (f.b e10) {
                    throw new h.a(e10, tVar);
                }
            }
            int i15 = aVar.f71685c;
            i11 = aVar.f71683a;
            iIntValue2 = g0.getAudioTrackChannelConfig(aVar.f71684b);
            fVarArr = fVarArr2;
            iIntValue = i15;
            i12 = pcmFrameSize2;
            pcmFrameSize = g0.getPcmFrameSize(i15, aVar.f71684b);
            i13 = 0;
        } else {
            io.odeeo.internal.f.f[] fVarArr3 = new io.odeeo.internal.f.f[0];
            int i16 = tVar.f71262z;
            pcmFrameSize = -1;
            if (a(tVar, this.f71766t)) {
                fVarArr = fVarArr3;
                iIntValue = io.odeeo.internal.s0.t.getEncoding((String) io.odeeo.internal.s0.a.checkNotNull(tVar.f71248l), tVar.f71245i);
                i13 = 1;
                iIntValue2 = g0.getAudioTrackChannelConfig(tVar.f71261y);
                i11 = i16;
                i12 = -1;
            } else {
                Pair<Integer, Integer> pairA = a(tVar, this.f71747a);
                if (pairA == null) {
                    throw new h.a("Unable to configure passthrough for: " + tVar, tVar);
                }
                fVarArr = fVarArr3;
                iIntValue = ((Integer) pairA.first).intValue();
                i11 = i16;
                i12 = -1;
                iIntValue2 = ((Integer) pairA.second).intValue();
                i13 = 2;
            }
        }
        if (iIntValue == 0) {
            throw new h.a("Invalid output encoding (mode=" + i13 + ") for: " + tVar, tVar);
        }
        if (iIntValue2 == 0) {
            throw new h.a("Invalid output channel config (mode=" + i13 + ") for: " + tVar, tVar);
        }
        this.Y = false;
        c cVar = new c(tVar, i12, i13, pcmFrameSize, i11, iIntValue2, iIntValue, i10, this.f71757k, fVarArr);
        if (i()) {
            this.f71763q = cVar;
        } else {
            this.f71764r = cVar;
        }
    }

    @Override // io.odeeo.internal.f.h
    public void disableTunneling() {
        if (this.W) {
            this.W = false;
            flush();
        }
    }

    @Override // io.odeeo.internal.f.h
    public void enableTunnelingV21() {
        io.odeeo.internal.s0.a.checkState(g0.f74881a >= 21);
        io.odeeo.internal.s0.a.checkState(this.T);
        if (this.W) {
            return;
        }
        this.W = true;
        flush();
    }

    @Override // io.odeeo.internal.f.h
    public void experimentalFlushWithoutAudioTrackRelease() {
        if (g0.f74881a < 25) {
            flush();
            return;
        }
        this.f71761o.clear();
        this.f71760n.clear();
        if (i()) {
            l();
            if (this.f71755i.isPlaying()) {
                this.f71765s.pause();
            }
            this.f71765s.flush();
            this.f71755i.reset();
            j jVar = this.f71755i;
            AudioTrack audioTrack = this.f71765s;
            c cVar = this.f71764r;
            jVar.setAudioTrack(audioTrack, cVar.f71777c == 2, cVar.f71781g, cVar.f71778d, cVar.f71782h);
            this.F = true;
        }
    }

    @Override // io.odeeo.internal.f.h
    public void flush() {
        if (i()) {
            l();
            if (this.f71755i.isPlaying()) {
                this.f71765s.pause();
            }
            if (a(this.f71765s)) {
                ((i) io.odeeo.internal.s0.a.checkNotNull(this.f71759m)).unregister(this.f71765s);
            }
            AudioTrack audioTrack = this.f71765s;
            this.f71765s = null;
            if (g0.f74881a < 21 && !this.T) {
                this.U = 0;
            }
            c cVar = this.f71763q;
            if (cVar != null) {
                this.f71764r = cVar;
                this.f71763q = null;
            }
            this.f71755i.reset();
            this.f71754h.close();
            new a("ExoPlayer:AudioTrackReleaseThread", audioTrack).start();
        }
        this.f71761o.clear();
        this.f71760n.clear();
    }

    @Override // io.odeeo.internal.f.h
    public long getCurrentPositionUs(boolean z10) {
        if (!i() || this.F) {
            return Long.MIN_VALUE;
        }
        return c(b(Math.min(this.f71755i.getCurrentPositionUs(z10), this.f71764r.framesToDurationUs(g()))));
    }

    @Override // io.odeeo.internal.f.h
    public int getFormatSupport(io.odeeo.internal.d.t tVar) {
        if (!"audio/raw".equals(tVar.f71248l)) {
            return ((this.Y || !a(tVar, this.f71766t)) && !b(tVar, this.f71747a)) ? 0 : 2;
        }
        if (g0.isEncodingLinearPcm(tVar.A)) {
            int i10 = tVar.A;
            return (i10 == 2 || (this.f71749c && i10 == 4)) ? 2 : 1;
        }
        io.odeeo.internal.s0.p.w("DefaultAudioSink", "Invalid PCM encoding: " + tVar.A);
        return 0;
    }

    @Override // io.odeeo.internal.f.h
    public k0 getPlaybackParameters() {
        return this.f71757k ? this.f71769w : d();
    }

    @Override // io.odeeo.internal.f.h
    public boolean getSkipSilenceEnabled() {
        return e().f71788b;
    }

    public final void h() throws h.b {
        this.f71754h.block();
        AudioTrack audioTrackA = a();
        this.f71765s = audioTrackA;
        if (a(audioTrackA)) {
            b(this.f71765s);
            if (this.f71758l != 3) {
                AudioTrack audioTrack = this.f71765s;
                io.odeeo.internal.d.t tVar = this.f71764r.f71775a;
                audioTrack.setOffloadDelayPadding(tVar.B, tVar.C);
            }
        }
        this.U = this.f71765s.getAudioSessionId();
        j jVar = this.f71755i;
        AudioTrack audioTrack2 = this.f71765s;
        c cVar = this.f71764r;
        jVar.setAudioTrack(audioTrack2, cVar.f71777c == 2, cVar.f71781g, cVar.f71778d, cVar.f71782h);
        m();
        int i10 = this.V.f71735a;
        if (i10 != 0) {
            this.f71765s.attachAuxEffect(i10);
            this.f71765s.setAuxEffectSendLevel(this.V.f71736b);
        }
        this.F = true;
    }

    @Override // io.odeeo.internal.f.h
    public boolean handleBuffer(ByteBuffer byteBuffer, long j10, int i10) throws Exception {
        ByteBuffer byteBuffer2 = this.K;
        io.odeeo.internal.s0.a.checkArgument(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f71763q != null) {
            if (!b()) {
                return false;
            }
            if (this.f71763q.canReuseAudioTrack(this.f71764r)) {
                this.f71764r = this.f71763q;
                this.f71763q = null;
                if (a(this.f71765s) && this.f71758l != 3) {
                    this.f71765s.setOffloadEndOfStream();
                    AudioTrack audioTrack = this.f71765s;
                    io.odeeo.internal.d.t tVar = this.f71764r.f71775a;
                    audioTrack.setOffloadDelayPadding(tVar.B, tVar.C);
                    this.Z = true;
                }
            } else {
                k();
                if (hasPendingData()) {
                    return false;
                }
                flush();
            }
            a(j10);
        }
        if (!i()) {
            try {
                h();
            } catch (h.b e10) {
                if (e10.f71691b) {
                    throw e10;
                }
                this.f71760n.throwExceptionIfDeadlineIsReached(e10);
                return false;
            }
        }
        this.f71760n.clear();
        if (this.F) {
            this.G = Math.max(0L, j10);
            this.E = false;
            this.F = false;
            if (this.f71757k && g0.f74881a >= 23) {
                a(this.f71769w);
            }
            a(j10);
            if (this.S) {
                play();
            }
        }
        if (!this.f71755i.mayHandleBuffer(g())) {
            return false;
        }
        if (this.K == null) {
            io.odeeo.internal.s0.a.checkArgument(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            c cVar = this.f71764r;
            if (cVar.f71777c != 0 && this.D == 0) {
                int iA = a(cVar.f71781g, byteBuffer);
                this.D = iA;
                if (iA == 0) {
                    return true;
                }
            }
            if (this.f71767u != null) {
                if (!b()) {
                    return false;
                }
                a(j10);
                this.f71767u = null;
            }
            long jInputFramesToDurationUs = this.G + this.f71764r.inputFramesToDurationUs(f() - this.f71751e.getTrimmedFrameCount());
            if (!this.E && Math.abs(jInputFramesToDurationUs - j10) > 200000) {
                this.f71762p.onAudioSinkError(new h.d(j10, jInputFramesToDurationUs));
                this.E = true;
            }
            if (this.E) {
                if (!b()) {
                    return false;
                }
                long j11 = j10 - jInputFramesToDurationUs;
                this.G += j11;
                this.E = false;
                a(j10);
                h.c cVar2 = this.f71762p;
                if (cVar2 != null && j11 != 0) {
                    cVar2.onPositionDiscontinuity();
                }
            }
            if (this.f71764r.f71777c == 0) {
                this.f71772z += (long) byteBuffer.remaining();
            } else {
                this.A += (long) (this.D * i10);
            }
            this.K = byteBuffer;
            this.L = i10;
        }
        d(j10);
        if (!this.K.hasRemaining()) {
            this.K = null;
            this.L = 0;
            return true;
        }
        if (!this.f71755i.isStalled(g())) {
            return false;
        }
        io.odeeo.internal.s0.p.w("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // io.odeeo.internal.f.h
    public void handleDiscontinuity() {
        this.E = true;
    }

    @Override // io.odeeo.internal.f.h
    public boolean hasPendingData() {
        return i() && this.f71755i.hasPendingData(g());
    }

    public final boolean i() {
        return this.f71765s != null;
    }

    @Override // io.odeeo.internal.f.h
    public boolean isEnded() {
        return !i() || (this.Q && !hasPendingData());
    }

    public final void j() {
        if (this.f71764r.outputModeIsOffload()) {
            this.Y = true;
        }
    }

    public final void k() {
        if (this.R) {
            return;
        }
        this.R = true;
        this.f71755i.handleEndOfStream(g());
        this.f71765s.stop();
        this.f71771y = 0;
    }

    public final void l() {
        this.f71772z = 0L;
        this.A = 0L;
        this.B = 0L;
        this.C = 0L;
        this.Z = false;
        this.D = 0;
        this.f71768v = new f(d(), getSkipSilenceEnabled(), 0L, 0L, null);
        this.G = 0L;
        this.f71767u = null;
        this.f71756j.clear();
        this.K = null;
        this.L = 0;
        this.M = null;
        this.R = false;
        this.Q = false;
        this.P = -1;
        this.f71770x = null;
        this.f71771y = 0;
        this.f71751e.resetTrimmedFrameCount();
        c();
    }

    public final void m() {
        if (i()) {
            if (g0.f74881a >= 21) {
                a(this.f71765s, this.H);
            } else {
                b(this.f71765s, this.H);
            }
        }
    }

    public final void n() {
        io.odeeo.internal.f.f[] fVarArr = this.f71764r.f71783i;
        ArrayList arrayList = new ArrayList();
        for (io.odeeo.internal.f.f fVar : fVarArr) {
            if (fVar.isActive()) {
                arrayList.add(fVar);
            } else {
                fVar.flush();
            }
        }
        int size = arrayList.size();
        this.I = (io.odeeo.internal.f.f[]) arrayList.toArray(new io.odeeo.internal.f.f[size]);
        this.J = new ByteBuffer[size];
        c();
    }

    public final boolean o() {
        return (this.W || !"audio/raw".equals(this.f71764r.f71775a.f71248l) || e(this.f71764r.f71775a.A)) ? false : true;
    }

    @Override // io.odeeo.internal.f.h
    public void pause() {
        this.S = false;
        if (i() && this.f71755i.pause()) {
            this.f71765s.pause();
        }
    }

    @Override // io.odeeo.internal.f.h
    public void play() {
        this.S = true;
        if (i()) {
            this.f71755i.start();
            this.f71765s.play();
        }
    }

    @Override // io.odeeo.internal.f.h
    public void playToEndOfStream() throws h.e {
        if (!this.Q && i() && b()) {
            k();
            this.Q = true;
        }
    }

    @Override // io.odeeo.internal.f.h
    public void reset() {
        flush();
        for (io.odeeo.internal.f.f fVar : this.f71752f) {
            fVar.reset();
        }
        for (io.odeeo.internal.f.f fVar2 : this.f71753g) {
            fVar2.reset();
        }
        this.S = false;
        this.Y = false;
    }

    @Override // io.odeeo.internal.f.h
    public void setAudioAttributes(io.odeeo.internal.f.d dVar) {
        if (this.f71766t.equals(dVar)) {
            return;
        }
        this.f71766t = dVar;
        if (this.W) {
            return;
        }
        flush();
    }

    @Override // io.odeeo.internal.f.h
    public void setAudioSessionId(int i10) {
        if (this.U != i10) {
            this.U = i10;
            this.T = i10 != 0;
            flush();
        }
    }

    @Override // io.odeeo.internal.f.h
    public void setAuxEffectInfo(k kVar) {
        if (this.V.equals(kVar)) {
            return;
        }
        int i10 = kVar.f71735a;
        float f10 = kVar.f71736b;
        AudioTrack audioTrack = this.f71765s;
        if (audioTrack != null) {
            if (this.V.f71735a != i10) {
                audioTrack.attachAuxEffect(i10);
            }
            if (i10 != 0) {
                this.f71765s.setAuxEffectSendLevel(f10);
            }
        }
        this.V = kVar;
    }

    @Override // io.odeeo.internal.f.h
    public void setListener(h.c cVar) {
        this.f71762p = cVar;
    }

    @Override // io.odeeo.internal.f.h
    public void setPlaybackParameters(k0 k0Var) {
        k0 k0Var2 = new k0(g0.constrainValue(k0Var.f71061a, 0.1f, 8.0f), g0.constrainValue(k0Var.f71062b, 0.1f, 8.0f));
        if (!this.f71757k || g0.f74881a < 23) {
            a(k0Var2, getSkipSilenceEnabled());
        } else {
            a(k0Var2);
        }
    }

    @Override // io.odeeo.internal.f.h
    public void setSkipSilenceEnabled(boolean z10) {
        a(d(), z10);
    }

    @Override // io.odeeo.internal.f.h
    public void setVolume(float f10) {
        if (this.H != f10) {
            this.H = f10;
            m();
        }
    }

    @Override // io.odeeo.internal.f.h
    public boolean supportsFormat(io.odeeo.internal.d.t tVar) {
        return getFormatSupport(tVar) != 0;
    }

    public n(@Nullable io.odeeo.internal.f.e eVar, io.odeeo.internal.f.f[] fVarArr, boolean z10) {
        this(eVar, new d(fVarArr), z10, false, 0);
    }

    @RequiresApi(29)
    public final void b(AudioTrack audioTrack) {
        if (this.f71759m == null) {
            this.f71759m = new i();
        }
        this.f71759m.register(audioTrack);
    }

    public final void c() {
        int i10 = 0;
        while (true) {
            io.odeeo.internal.f.f[] fVarArr = this.I;
            if (i10 >= fVarArr.length) {
                return;
            }
            io.odeeo.internal.f.f fVar = fVarArr[i10];
            fVar.flush();
            this.J[i10] = fVar.getOutput();
            i10++;
        }
    }

    public final void d(long j10) throws Exception {
        ByteBuffer byteBuffer;
        int length = this.I.length;
        int i10 = length;
        while (i10 >= 0) {
            if (i10 > 0) {
                byteBuffer = this.J[i10 - 1];
            } else {
                byteBuffer = this.K;
                if (byteBuffer == null) {
                    byteBuffer = io.odeeo.internal.f.f.f71681a;
                }
            }
            if (i10 == length) {
                a(byteBuffer, j10);
            } else {
                io.odeeo.internal.f.f fVar = this.I[i10];
                if (i10 > this.P) {
                    fVar.queueInput(byteBuffer);
                }
                ByteBuffer output = fVar.getOutput();
                this.J[i10] = output;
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

    public final f e() {
        f fVar = this.f71767u;
        return fVar != null ? fVar : !this.f71756j.isEmpty() ? this.f71756j.getLast() : this.f71768v;
    }

    public final long f() {
        c cVar = this.f71764r;
        return cVar.f71777c == 0 ? this.f71772z / ((long) cVar.f71776b) : this.A;
    }

    public final long g() {
        c cVar = this.f71764r;
        return cVar.f71777c == 0 ? this.B / ((long) cVar.f71778d) : this.C;
    }

    public n(@Nullable io.odeeo.internal.f.e eVar, b bVar, boolean z10, boolean z11, int i10) {
        this.f71747a = eVar;
        this.f71748b = (b) io.odeeo.internal.s0.a.checkNotNull(bVar);
        int i11 = g0.f74881a;
        this.f71749c = i11 >= 21 && z10;
        this.f71757k = i11 >= 23 && z11;
        this.f71758l = i11 >= 29 ? i10 : 0;
        this.f71754h = new ConditionVariable(true);
        this.f71755i = new j(new h(this, null));
        m mVar = new m();
        this.f71750d = mVar;
        x xVar = new x();
        this.f71751e = xVar;
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new t(), mVar, xVar);
        Collections.addAll(arrayList, bVar.getAudioProcessors());
        this.f71752f = (io.odeeo.internal.f.f[]) arrayList.toArray(new io.odeeo.internal.f.f[0]);
        this.f71753g = new io.odeeo.internal.f.f[]{new p()};
        this.H = 1.0f;
        this.f71766t = io.odeeo.internal.f.d.f71665f;
        this.U = 0;
        this.V = new k(0, 0.0f);
        k0 k0Var = k0.f71059d;
        this.f71768v = new f(k0Var, false, 0L, 0L, null);
        this.f71769w = k0Var;
        this.P = -1;
        this.I = new io.odeeo.internal.f.f[0];
        this.J = new ByteBuffer[0];
        this.f71756j = new ArrayDeque<>();
        this.f71760n = new g<>(100L);
        this.f71761o = new g<>(100L);
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.d.t f71775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f71776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f71777c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f71778d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f71779e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f71780f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f71781g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f71782h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final io.odeeo.internal.f.f[] f71783i;

        public c(io.odeeo.internal.d.t tVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10, io.odeeo.internal.f.f[] fVarArr) {
            this.f71775a = tVar;
            this.f71776b = i10;
            this.f71777c = i11;
            this.f71778d = i12;
            this.f71779e = i13;
            this.f71780f = i14;
            this.f71781g = i15;
            this.f71783i = fVarArr;
            this.f71782h = a(i16, z10);
        }

        public final AudioTrack a(boolean z10, io.odeeo.internal.f.d dVar, int i10) {
            int i11 = g0.f74881a;
            return i11 >= 29 ? c(z10, dVar, i10) : i11 >= 21 ? b(z10, dVar, i10) : a(dVar, i10);
        }

        @RequiresApi(21)
        public final AudioTrack b(boolean z10, io.odeeo.internal.f.d dVar, int i10) {
            return new AudioTrack(a(dVar, z10), n.b(this.f71779e, this.f71780f, this.f71781g), this.f71782h, 1, i10);
        }

        public AudioTrack buildAudioTrack(boolean z10, io.odeeo.internal.f.d dVar, int i10) throws h.b {
            try {
                AudioTrack audioTrackA = a(z10, dVar, i10);
                int state = audioTrackA.getState();
                if (state == 1) {
                    return audioTrackA;
                }
                try {
                    audioTrackA.release();
                } catch (Exception unused) {
                }
                throw new h.b(state, this.f71779e, this.f71780f, this.f71782h, this.f71775a, outputModeIsOffload(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e10) {
                throw new h.b(0, this.f71779e, this.f71780f, this.f71782h, this.f71775a, outputModeIsOffload(), e10);
            }
        }

        @RequiresApi(29)
        public final AudioTrack c(boolean z10, io.odeeo.internal.f.d dVar, int i10) {
            return new AudioTrack.Builder().setAudioAttributes(a(dVar, z10)).setAudioFormat(n.b(this.f71779e, this.f71780f, this.f71781g)).setTransferMode(1).setBufferSizeInBytes(this.f71782h).setSessionId(i10).setOffloadedPlayback(this.f71777c == 1).build();
        }

        public boolean canReuseAudioTrack(c cVar) {
            return cVar.f71777c == this.f71777c && cVar.f71781g == this.f71781g && cVar.f71779e == this.f71779e && cVar.f71780f == this.f71780f && cVar.f71778d == this.f71778d;
        }

        public long durationUsToFrames(long j10) {
            return (j10 * ((long) this.f71779e)) / 1000000;
        }

        public long framesToDurationUs(long j10) {
            return (j10 * 1000000) / ((long) this.f71779e);
        }

        public long inputFramesToDurationUs(long j10) {
            return (j10 * 1000000) / ((long) this.f71775a.f71262z);
        }

        public boolean outputModeIsOffload() {
            return this.f71777c == 1;
        }

        public final AudioTrack a(io.odeeo.internal.f.d dVar, int i10) {
            int streamTypeForAudioUsage = g0.getStreamTypeForAudioUsage(dVar.f71669c);
            if (i10 == 0) {
                return new AudioTrack(streamTypeForAudioUsage, this.f71779e, this.f71780f, this.f71781g, this.f71782h, 1);
            }
            return new AudioTrack(streamTypeForAudioUsage, this.f71779e, this.f71780f, this.f71781g, this.f71782h, 1, i10);
        }

        public final int a(int i10, boolean z10) {
            if (i10 != 0) {
                return i10;
            }
            int i11 = this.f71777c;
            if (i11 == 0) {
                return a(z10 ? 8.0f : 1.0f);
            }
            if (i11 == 1) {
                return a(50000000L);
            }
            if (i11 == 2) {
                return a(250000L);
            }
            throw new IllegalStateException();
        }

        public final int a(long j10) {
            int iC = n.c(this.f71781g);
            if (this.f71781g == 5) {
                iC *= 2;
            }
            return (int) ((j10 * ((long) iC)) / 1000000);
        }

        public final int a(float f10) {
            int minBufferSize = AudioTrack.getMinBufferSize(this.f71779e, this.f71780f, this.f71781g);
            io.odeeo.internal.s0.a.checkState(minBufferSize != -2);
            int iConstrainValue = g0.constrainValue(minBufferSize * 4, ((int) durationUsToFrames(250000L)) * this.f71778d, Math.max(minBufferSize, ((int) durationUsToFrames(750000L)) * this.f71778d));
            return f10 != 1.0f ? Math.round(iConstrainValue * f10) : iConstrainValue;
        }

        @RequiresApi(21)
        public static AudioAttributes a(io.odeeo.internal.f.d dVar, boolean z10) {
            if (z10) {
                return a();
            }
            return dVar.getAudioAttributesV21();
        }

        @RequiresApi(21)
        public static AudioAttributes a() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }
    }

    public final AudioTrack a() throws h.b {
        try {
            return ((c) io.odeeo.internal.s0.a.checkNotNull(this.f71764r)).buildAudioTrack(this.W, this.f71766t, this.U);
        } catch (h.b e10) {
            j();
            h.c cVar = this.f71762p;
            if (cVar != null) {
                cVar.onAudioSinkError(e10);
            }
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
    public final boolean b() throws java.lang.Exception {
        /*
            r9 = this;
            int r0 = r9.P
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto Lb
            r9.P = r2
        L9:
            r0 = r1
            goto Lc
        Lb:
            r0 = r2
        Lc:
            int r4 = r9.P
            io.odeeo.internal.f.f[] r5 = r9.I
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L2f
            r4 = r5[r4]
            if (r0 == 0) goto L1f
            r4.queueEndOfStream()
        L1f:
            r9.d(r7)
            boolean r0 = r4.isEnded()
            if (r0 != 0) goto L29
            return r2
        L29:
            int r0 = r9.P
            int r0 = r0 + r1
            r9.P = r0
            goto L9
        L2f:
            java.nio.ByteBuffer r0 = r9.M
            if (r0 == 0) goto L3b
            r9.a(r0, r7)
            java.nio.ByteBuffer r0 = r9.M
            if (r0 == 0) goto L3b
            return r2
        L3b:
            r9.P = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.f.n.b():boolean");
    }

    public final long c(long j10) {
        return j10 + this.f71764r.framesToDurationUs(this.f71748b.getSkippedOutputFrameCount());
    }

    public final boolean e(int i10) {
        return this.f71749c && g0.isEncodingHighResolutionPcm(i10);
    }

    public static int c(int i10) {
        switch (i10) {
            case 5:
                return Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND;
            case 6:
            case 18:
                return Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
            case 7:
                return DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
            case 8:
                return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
            case 9:
                return MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
            case 10:
                return 100000;
            case 11:
                return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
            case 12:
                return 7000;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
            case 15:
                return 8000;
            case 16:
                return AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND;
            case 17:
                return Ac4Util.MAX_RATE_BYTES_PER_SECOND;
        }
    }

    public final void a(ByteBuffer byteBuffer, long j10) throws Exception {
        int iA;
        if (byteBuffer.hasRemaining()) {
            ByteBuffer byteBuffer2 = this.M;
            if (byteBuffer2 != null) {
                io.odeeo.internal.s0.a.checkArgument(byteBuffer2 == byteBuffer);
            } else {
                this.M = byteBuffer;
                if (g0.f74881a < 21) {
                    int iRemaining = byteBuffer.remaining();
                    byte[] bArr = this.N;
                    if (bArr == null || bArr.length < iRemaining) {
                        this.N = new byte[iRemaining];
                    }
                    int iPosition = byteBuffer.position();
                    byteBuffer.get(this.N, 0, iRemaining);
                    byteBuffer.position(iPosition);
                    this.O = 0;
                }
            }
            int iRemaining2 = byteBuffer.remaining();
            if (g0.f74881a < 21) {
                int availableBufferSize = this.f71755i.getAvailableBufferSize(this.B);
                if (availableBufferSize > 0) {
                    iA = this.f71765s.write(this.N, this.O, Math.min(iRemaining2, availableBufferSize));
                    if (iA > 0) {
                        this.O += iA;
                        byteBuffer.position(byteBuffer.position() + iA);
                    }
                } else {
                    iA = 0;
                }
            } else if (this.W) {
                io.odeeo.internal.s0.a.checkState(j10 != -9223372036854775807L);
                iA = a(this.f71765s, byteBuffer, iRemaining2, j10);
            } else {
                iA = a(this.f71765s, byteBuffer, iRemaining2);
            }
            this.X = SystemClock.elapsedRealtime();
            if (iA < 0) {
                boolean zD = d(iA);
                if (zD) {
                    j();
                }
                h.e eVar = new h.e(iA, this.f71764r.f71775a, zD);
                h.c cVar = this.f71762p;
                if (cVar != null) {
                    cVar.onAudioSinkError(eVar);
                }
                if (!eVar.f71696b) {
                    this.f71761o.throwExceptionIfDeadlineIsReached(eVar);
                    return;
                }
                throw eVar;
            }
            this.f71761o.clear();
            if (a(this.f71765s)) {
                long j11 = this.C;
                if (j11 > 0) {
                    this.Z = false;
                }
                if (this.S && this.f71762p != null && iA < iRemaining2 && !this.Z) {
                    this.f71762p.onOffloadBufferFull(this.f71755i.getPendingBufferDurationMs(j11));
                }
            }
            int i10 = this.f71764r.f71777c;
            if (i10 == 0) {
                this.B += (long) iA;
            }
            if (iA == iRemaining2) {
                if (i10 != 0) {
                    io.odeeo.internal.s0.a.checkState(byteBuffer == this.K);
                    this.C += (long) (this.D * this.L);
                }
                this.M = null;
            }
        }
    }

    public static boolean d(int i10) {
        return (g0.f74881a >= 24 && i10 == -6) || i10 == -32;
    }

    public final k0 d() {
        return e().f71787a;
    }

    public final long b(long j10) {
        while (!this.f71756j.isEmpty() && j10 >= this.f71756j.getFirst().f71790d) {
            this.f71768v = this.f71756j.remove();
        }
        f fVar = this.f71768v;
        long j11 = j10 - fVar.f71790d;
        if (fVar.f71787a.equals(k0.f71059d)) {
            return this.f71768v.f71789c + j11;
        }
        if (this.f71756j.isEmpty()) {
            return this.f71768v.f71789c + this.f71748b.getMediaDuration(j11);
        }
        f first = this.f71756j.getFirst();
        return first.f71789c - g0.getMediaDurationForPlayoutDuration(first.f71790d - j10, this.f71768v.f71787a.f71061a);
    }

    public static boolean b(io.odeeo.internal.d.t tVar, @Nullable io.odeeo.internal.f.e eVar) {
        return a(tVar, eVar) != null;
    }

    public static int b(int i10) {
        int i11 = g0.f74881a;
        if (i11 <= 28) {
            if (i10 == 7) {
                i10 = 8;
            } else if (i10 == 3 || i10 == 4 || i10 == 5) {
                i10 = 6;
            }
        }
        if (i11 <= 26 && "fugu".equals(g0.f74882b) && i10 == 1) {
            i10 = 2;
        }
        return g0.getAudioTrackChannelConfig(i10);
    }

    public static void b(AudioTrack audioTrack, float f10) {
        audioTrack.setStereoVolume(f10, f10);
    }

    @RequiresApi(21)
    public static AudioFormat b(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(i11).setEncoding(i12).build();
    }

    @RequiresApi(23)
    public final void a(k0 k0Var) {
        if (i()) {
            try {
                this.f71765s.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(k0Var.f71061a).setPitch(k0Var.f71062b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e10) {
                io.odeeo.internal.s0.p.w("DefaultAudioSink", "Failed to set playback params", e10);
            }
            k0Var = new k0(this.f71765s.getPlaybackParams().getSpeed(), this.f71765s.getPlaybackParams().getPitch());
            this.f71755i.setAudioTrackPlaybackSpeed(k0Var.f71061a);
        }
        this.f71769w = k0Var;
    }

    public final void a(k0 k0Var, boolean z10) {
        f fVarE = e();
        if (k0Var.equals(fVarE.f71787a) && z10 == fVarE.f71788b) {
            return;
        }
        f fVar = new f(k0Var, z10, -9223372036854775807L, -9223372036854775807L, null);
        if (i()) {
            this.f71767u = fVar;
        } else {
            this.f71768v = fVar;
        }
    }

    public final void a(long j10) {
        k0 k0VarApplyPlaybackParameters;
        if (o()) {
            k0VarApplyPlaybackParameters = this.f71748b.applyPlaybackParameters(d());
        } else {
            k0VarApplyPlaybackParameters = k0.f71059d;
        }
        k0 k0Var = k0VarApplyPlaybackParameters;
        boolean zApplySkipSilenceEnabled = o() ? this.f71748b.applySkipSilenceEnabled(getSkipSilenceEnabled()) : false;
        this.f71756j.add(new f(k0Var, zApplySkipSilenceEnabled, Math.max(0L, j10), this.f71764r.framesToDurationUs(g()), null));
        n();
        h.c cVar = this.f71762p;
        if (cVar != null) {
            cVar.onSkipSilenceEnabledChanged(zApplySkipSilenceEnabled);
        }
    }

    @Nullable
    public static Pair<Integer, Integer> a(io.odeeo.internal.d.t tVar, @Nullable io.odeeo.internal.f.e eVar) {
        if (eVar == null) {
            return null;
        }
        int encoding = io.odeeo.internal.s0.t.getEncoding((String) io.odeeo.internal.s0.a.checkNotNull(tVar.f71248l), tVar.f71245i);
        int iA = 6;
        if (encoding != 5 && encoding != 6 && encoding != 18 && encoding != 17 && encoding != 7 && encoding != 8 && encoding != 14) {
            return null;
        }
        if (encoding == 18 && !eVar.supportsEncoding(18)) {
            encoding = 6;
        } else if (encoding == 8 && !eVar.supportsEncoding(8)) {
            encoding = 7;
        }
        if (!eVar.supportsEncoding(encoding)) {
            return null;
        }
        if (encoding == 18) {
            if (g0.f74881a >= 29 && (iA = a(18, tVar.f71262z)) == 0) {
                io.odeeo.internal.s0.p.w("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
                return null;
            }
        } else {
            iA = tVar.f71261y;
            if (iA > eVar.getMaxChannelCount()) {
                return null;
            }
        }
        int iB = b(iA);
        if (iB == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(encoding), Integer.valueOf(iB));
    }

    @RequiresApi(29)
    public static int a(int i10, int i11) {
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        for (int i12 = 8; i12 > 0; i12--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(g0.getAudioTrackChannelConfig(i12)).build(), audioAttributesBuild)) {
                return i12;
            }
        }
        return 0;
    }

    public final boolean a(io.odeeo.internal.d.t tVar, io.odeeo.internal.f.d dVar) {
        int encoding;
        int audioTrackChannelConfig;
        int iA;
        if (g0.f74881a < 29 || this.f71758l == 0 || (encoding = io.odeeo.internal.s0.t.getEncoding((String) io.odeeo.internal.s0.a.checkNotNull(tVar.f71248l), tVar.f71245i)) == 0 || (audioTrackChannelConfig = g0.getAudioTrackChannelConfig(tVar.f71261y)) == 0 || (iA = a(b(tVar.f71262z, audioTrackChannelConfig, encoding), dVar.getAudioAttributesV21())) == 0) {
            return false;
        }
        if (iA == 1) {
            return ((tVar.B != 0 || tVar.C != 0) && (this.f71758l == 1)) ? false : true;
        }
        if (iA == 2) {
            return true;
        }
        throw new IllegalStateException();
    }

    @RequiresApi(29)
    @SuppressLint({"WrongConstant"})
    public final int a(AudioFormat audioFormat, AudioAttributes audioAttributes) {
        int i10 = g0.f74881a;
        if (i10 >= 31) {
            return AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        }
        if (AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return (i10 == 30 && g0.f74884d.startsWith("Pixel")) ? 2 : 1;
        }
        return 0;
    }

    public static boolean a(AudioTrack audioTrack) {
        return g0.f74881a >= 29 && audioTrack.isOffloadedPlayback();
    }

    public static int a(int i10, ByteBuffer byteBuffer) {
        switch (i10) {
            case 5:
            case 6:
            case 18:
                return io.odeeo.internal.f.b.parseAc3SyncframeAudioSampleCount(byteBuffer);
            case 7:
            case 8:
                return o.parseDtsAudioSampleCount(byteBuffer);
            case 9:
                int mpegAudioFrameSampleCount = r.parseMpegAudioFrameSampleCount(g0.getBigEndianInt(byteBuffer, byteBuffer.position()));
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
                int iFindTrueHdSyncframeOffset = io.odeeo.internal.f.b.findTrueHdSyncframeOffset(byteBuffer);
                if (iFindTrueHdSyncframeOffset == -1) {
                    return 0;
                }
                return io.odeeo.internal.f.b.parseTrueHdSyncframeAudioSampleCount(byteBuffer, iFindTrueHdSyncframeOffset) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return io.odeeo.internal.f.c.parseAc4SyncframeAudioSampleCount(byteBuffer);
        }
    }

    @RequiresApi(21)
    public static int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10) {
        return audioTrack.write(byteBuffer, i10, 1);
    }

    @RequiresApi(21)
    public final int a(AudioTrack audioTrack, ByteBuffer byteBuffer, int i10, long j10) {
        if (g0.f74881a >= 26) {
            return audioTrack.write(byteBuffer, i10, 1, j10 * 1000);
        }
        if (this.f71770x == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f71770x = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f71770x.putInt(1431633921);
        }
        if (this.f71771y == 0) {
            this.f71770x.putInt(4, i10);
            this.f71770x.putLong(8, j10 * 1000);
            this.f71770x.position(0);
            this.f71771y = i10;
        }
        int iRemaining = this.f71770x.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f71770x, iRemaining, 1);
            if (iWrite < 0) {
                this.f71771y = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iA = a(audioTrack, byteBuffer, i10);
        if (iA < 0) {
            this.f71771y = 0;
            return iA;
        }
        this.f71771y -= iA;
        return iA;
    }

    @RequiresApi(21)
    public static void a(AudioTrack audioTrack, float f10) {
        audioTrack.setVolume(f10);
    }
}
