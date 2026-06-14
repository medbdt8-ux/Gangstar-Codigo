package io.odeeo.internal.c0;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import androidx.work.WorkRequest;
import io.odeeo.internal.c0.c0;
import io.odeeo.internal.c0.m;
import io.odeeo.internal.c0.r;
import io.odeeo.internal.c0.u;
import io.odeeo.internal.d.t;
import io.odeeo.internal.d.t0;
import io.odeeo.internal.h.g;
import io.odeeo.internal.i.v;
import io.odeeo.internal.r0.m;
import io.odeeo.internal.r0.v;
import io.odeeo.internal.r0.w;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class z implements r, io.odeeo.internal.i.j, w.b<a>, w.f, c0.d {
    public static final Map<String, String> N = d();
    public static final io.odeeo.internal.d.t O = new t.b().setId("icy").setSampleMimeType(MimeTypes.APPLICATION_ICY).build();
    public boolean B;
    public boolean D;
    public boolean E;
    public int F;
    public long H;
    public boolean J;
    public int K;
    public boolean L;
    public boolean M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f70704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.r0.i f70705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.h.h f70706c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.r0.v f70707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u.a f70708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g.a f70709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f70710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.odeeo.internal.r0.b f70711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final String f70712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f70713k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y f70715m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public r.a f70720r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.y.b f70721s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f70724v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f70725w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f70726x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public e f70727y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public io.odeeo.internal.i.v f70728z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final io.odeeo.internal.r0.w f70714l = new io.odeeo.internal.r0.w("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final io.odeeo.internal.s0.g f70716n = new io.odeeo.internal.s0.g();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Runnable f70717o = new Runnable() { // from class: ya.u
        @Override // java.lang.Runnable
        public final void run() {
            this.f83445a.j();
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Runnable f70718p = new Runnable() { // from class: ya.v
        @Override // java.lang.Runnable
        public final void run() {
            this.f83446a.i();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Handler f70719q = io.odeeo.internal.s0.g0.createHandlerForCurrentLooper();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public d[] f70723u = new d[0];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c0[] f70722t = new c0[0];
    public long I = -9223372036854775807L;
    public long G = -1;
    public long A = -9223372036854775807L;
    public int C = 1;

    public final class a implements w.e, m.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f70730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.r0.a0 f70731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final y f70732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final io.odeeo.internal.i.j f70733e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final io.odeeo.internal.s0.g f70734f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f70736h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f70738j;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        public io.odeeo.internal.i.x f70741m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f70742n;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final io.odeeo.internal.i.u f70735g = new io.odeeo.internal.i.u();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f70737i = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f70740l = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f70729a = n.getNewId();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public io.odeeo.internal.r0.m f70739k = a(0);

        public a(Uri uri, io.odeeo.internal.r0.i iVar, y yVar, io.odeeo.internal.i.j jVar, io.odeeo.internal.s0.g gVar) {
            this.f70730b = uri;
            this.f70731c = new io.odeeo.internal.r0.a0(iVar);
            this.f70732d = yVar;
            this.f70733e = jVar;
            this.f70734f = gVar;
        }

        @Override // io.odeeo.internal.r0.w.e
        public void cancelLoad() {
            this.f70736h = true;
        }

        @Override // io.odeeo.internal.r0.w.e
        public void load() throws IOException {
            int i10 = 0;
            while (i10 == 0 && !this.f70736h) {
                try {
                    long j10 = this.f70735g.f72565a;
                    io.odeeo.internal.r0.m mVarA = a(j10);
                    this.f70739k = mVarA;
                    long jOpen = this.f70731c.open(mVarA);
                    this.f70740l = jOpen;
                    if (jOpen != -1) {
                        this.f70740l = jOpen + j10;
                    }
                    z.this.f70721s = io.odeeo.internal.y.b.parse(this.f70731c.getResponseHeaders());
                    io.odeeo.internal.r0.g mVar = this.f70731c;
                    if (z.this.f70721s != null && z.this.f70721s.f76336f != -1) {
                        mVar = new m(this.f70731c, z.this.f70721s.f76336f, this);
                        io.odeeo.internal.i.x xVarG = z.this.g();
                        this.f70741m = xVarG;
                        xVarG.format(z.O);
                    }
                    long currentInputPosition = j10;
                    this.f70732d.init(mVar, this.f70730b, this.f70731c.getResponseHeaders(), j10, this.f70740l, this.f70733e);
                    if (z.this.f70721s != null) {
                        this.f70732d.disableSeekingOnMp3Streams();
                    }
                    if (this.f70737i) {
                        this.f70732d.seek(currentInputPosition, this.f70738j);
                        this.f70737i = false;
                    }
                    while (true) {
                        long j11 = currentInputPosition;
                        while (i10 == 0 && !this.f70736h) {
                            try {
                                this.f70734f.block();
                                i10 = this.f70732d.read(this.f70735g);
                                currentInputPosition = this.f70732d.getCurrentInputPosition();
                                if (currentInputPosition > z.this.f70713k + j11) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f70734f.close();
                        z.this.f70719q.post(z.this.f70718p);
                    }
                    if (i10 == 1) {
                        i10 = 0;
                    } else if (this.f70732d.getCurrentInputPosition() != -1) {
                        this.f70735g.f72565a = this.f70732d.getCurrentInputPosition();
                    }
                    io.odeeo.internal.r0.l.closeQuietly(this.f70731c);
                } catch (Throwable th) {
                    if (i10 != 1 && this.f70732d.getCurrentInputPosition() != -1) {
                        this.f70735g.f72565a = this.f70732d.getCurrentInputPosition();
                    }
                    io.odeeo.internal.r0.l.closeQuietly(this.f70731c);
                    throw th;
                }
            }
        }

        @Override // io.odeeo.internal.c0.m.a
        public void onIcyMetadata(io.odeeo.internal.s0.x xVar) {
            long jMax = !this.f70742n ? this.f70738j : Math.max(z.this.f(), this.f70738j);
            int iBytesLeft = xVar.bytesLeft();
            io.odeeo.internal.i.x xVar2 = (io.odeeo.internal.i.x) io.odeeo.internal.s0.a.checkNotNull(this.f70741m);
            xVar2.sampleData(xVar, iBytesLeft);
            xVar2.sampleMetadata(jMax, 1, iBytesLeft, 0, null);
            this.f70742n = true;
        }

        public final io.odeeo.internal.r0.m a(long j10) {
            return new m.b().setUri(this.f70730b).setPosition(j10).setKey(z.this.f70712j).setFlags(6).setHttpRequestHeaders(z.N).build();
        }

        public final void a(long j10, long j11) {
            this.f70735g.f72565a = j10;
            this.f70738j = j11;
            this.f70737i = true;
            this.f70742n = false;
        }
    }

    public interface b {
        void onSourceInfoRefreshed(long j10, boolean z10, boolean z11);
    }

    public final class c implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f70744a;

        public c(int i10) {
            this.f70744a = i10;
        }

        @Override // io.odeeo.internal.c0.d0
        public boolean isReady() {
            return z.this.a(this.f70744a);
        }

        @Override // io.odeeo.internal.c0.d0
        public void maybeThrowError() throws IOException {
            z.this.d(this.f70744a);
        }

        @Override // io.odeeo.internal.c0.d0
        public int readData(io.odeeo.internal.d.u uVar, io.odeeo.internal.g.g gVar, int i10) {
            return z.this.a(this.f70744a, uVar, gVar, i10);
        }

        @Override // io.odeeo.internal.c0.d0
        public int skipData(long j10) {
            return z.this.a(this.f70744a, j10);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f70746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f70747b;

        public d(int i10, boolean z10) {
            this.f70746a = i10;
            this.f70747b = z10;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f70746a == dVar.f70746a && this.f70747b == dVar.f70747b;
        }

        public int hashCode() {
            return (this.f70746a * 31) + (this.f70747b ? 1 : 0);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l0 f70748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f70749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f70750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f70751d;

        public e(l0 l0Var, boolean[] zArr) {
            this.f70748a = l0Var;
            this.f70749b = zArr;
            int i10 = l0Var.f70618a;
            this.f70750c = new boolean[i10];
            this.f70751d = new boolean[i10];
        }
    }

    public z(Uri uri, io.odeeo.internal.r0.i iVar, y yVar, io.odeeo.internal.h.h hVar, g.a aVar, io.odeeo.internal.r0.v vVar, u.a aVar2, b bVar, io.odeeo.internal.r0.b bVar2, @Nullable String str, int i10) {
        this.f70704a = uri;
        this.f70705b = iVar;
        this.f70706c = hVar;
        this.f70709g = aVar;
        this.f70707e = vVar;
        this.f70708f = aVar2;
        this.f70710h = bVar;
        this.f70711i = bVar2;
        this.f70712j = str;
        this.f70713k = i10;
        this.f70715m = yVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        if (this.M) {
            return;
        }
        ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70720r)).onContinueLoadingRequested(this);
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean continueLoading(long j10) {
        if (this.L || this.f70714l.hasFatalError() || this.J) {
            return false;
        }
        if (this.f70725w && this.F == 0) {
            return false;
        }
        boolean zOpen = this.f70716n.open();
        if (this.f70714l.isLoading()) {
            return zOpen;
        }
        l();
        return true;
    }

    @Override // io.odeeo.internal.c0.r
    public void discardBuffer(long j10, boolean z10) {
        c();
        if (h()) {
            return;
        }
        boolean[] zArr = this.f70727y.f70750c;
        int length = this.f70722t.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f70722t[i10].discardTo(j10, z10, zArr[i10]);
        }
    }

    @Override // io.odeeo.internal.i.j
    public void endTracks() {
        this.f70724v = true;
        this.f70719q.post(this.f70717o);
    }

    @Override // io.odeeo.internal.c0.r
    public long getAdjustedSeekPositionUs(long j10, t0 t0Var) {
        c();
        if (!this.f70728z.isSeekable()) {
            return 0L;
        }
        v.a seekPoints = this.f70728z.getSeekPoints(j10);
        return t0Var.resolveSeekPositionUs(j10, seekPoints.f72566a.f72571a, seekPoints.f72567b.f72571a);
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getBufferedPositionUs() {
        long jF;
        c();
        boolean[] zArr = this.f70727y.f70749b;
        if (this.L) {
            return Long.MIN_VALUE;
        }
        if (h()) {
            return this.I;
        }
        if (this.f70726x) {
            int length = this.f70722t.length;
            jF = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                if (zArr[i10] && !this.f70722t[i10].isLastSampleQueued()) {
                    jF = Math.min(jF, this.f70722t[i10].getLargestQueuedTimestampUs());
                }
            }
        } else {
            jF = Long.MAX_VALUE;
        }
        if (jF == Long.MAX_VALUE) {
            jF = f();
        }
        return jF == Long.MIN_VALUE ? this.H : jF;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getNextLoadPositionUs() {
        if (this.F == 0) {
            return Long.MIN_VALUE;
        }
        return getBufferedPositionUs();
    }

    @Override // io.odeeo.internal.c0.r
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.odeeo.internal.c0.r
    public l0 getTrackGroups() {
        c();
        return this.f70727y.f70748a;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean isLoading() {
        return this.f70714l.isLoading() && this.f70716n.isOpen();
    }

    public final void j() {
        if (this.M || this.f70725w || !this.f70724v || this.f70728z == null) {
            return;
        }
        for (c0 c0Var : this.f70722t) {
            if (c0Var.getUpstreamFormat() == null) {
                return;
            }
        }
        this.f70716n.close();
        int length = this.f70722t.length;
        k0[] k0VarArr = new k0[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            io.odeeo.internal.d.t tVarBuild = (io.odeeo.internal.d.t) io.odeeo.internal.s0.a.checkNotNull(this.f70722t[i10].getUpstreamFormat());
            String str = tVarBuild.f71248l;
            boolean zIsAudio = io.odeeo.internal.s0.t.isAudio(str);
            boolean z10 = zIsAudio || io.odeeo.internal.s0.t.isVideo(str);
            zArr[i10] = z10;
            this.f70726x = z10 | this.f70726x;
            io.odeeo.internal.y.b bVar = this.f70721s;
            if (bVar != null) {
                if (zIsAudio || this.f70723u[i10].f70747b) {
                    io.odeeo.internal.u.a aVar = tVarBuild.f71246j;
                    tVarBuild = tVarBuild.buildUpon().setMetadata(aVar == null ? new io.odeeo.internal.u.a(bVar) : aVar.copyWithAppendedEntries(bVar)).build();
                }
                if (zIsAudio && tVarBuild.f71242f == -1 && tVarBuild.f71243g == -1 && bVar.f76331a != -1) {
                    tVarBuild = tVarBuild.buildUpon().setAverageBitrate(bVar.f76331a).build();
                }
            }
            k0VarArr[i10] = new k0(tVarBuild.copyWithCryptoType(this.f70706c.getCryptoType(tVarBuild)));
        }
        this.f70727y = new e(new l0(k0VarArr), zArr);
        this.f70725w = true;
        ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70720r)).onPrepared(this);
    }

    public void k() throws IOException {
        this.f70714l.maybeThrowError(this.f70707e.getMinimumLoadableRetryCount(this.C));
    }

    public final void l() {
        a aVar = new a(this.f70704a, this.f70705b, this.f70715m, this, this.f70716n);
        if (this.f70725w) {
            io.odeeo.internal.s0.a.checkState(h());
            long j10 = this.A;
            if (j10 != -9223372036854775807L && this.I > j10) {
                this.L = true;
                this.I = -9223372036854775807L;
                return;
            }
            aVar.a(((io.odeeo.internal.i.v) io.odeeo.internal.s0.a.checkNotNull(this.f70728z)).getSeekPoints(this.I).f72566a.f72572b, this.I);
            for (c0 c0Var : this.f70722t) {
                c0Var.setStartTimeUs(this.I);
            }
            this.I = -9223372036854775807L;
        }
        this.K = e();
        this.f70708f.loadStarted(new n(aVar.f70729a, aVar.f70739k, this.f70714l.startLoading(aVar, this, this.f70707e.getMinimumLoadableRetryCount(this.C))), 1, -1, null, 0, null, aVar.f70738j, this.A);
    }

    public final boolean m() {
        return this.E || h();
    }

    @Override // io.odeeo.internal.c0.r
    public void maybeThrowPrepareError() throws IOException {
        k();
        if (this.L && !this.f70725w) {
            throw io.odeeo.internal.d.g0.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    @Override // io.odeeo.internal.r0.w.f
    public void onLoaderReleased() {
        for (c0 c0Var : this.f70722t) {
            c0Var.release();
        }
        this.f70715m.release();
    }

    @Override // io.odeeo.internal.c0.c0.d
    public void onUpstreamFormatChanged(io.odeeo.internal.d.t tVar) {
        this.f70719q.post(this.f70717o);
    }

    @Override // io.odeeo.internal.c0.r
    public void prepare(r.a aVar, long j10) {
        this.f70720r = aVar;
        this.f70716n.open();
        l();
    }

    @Override // io.odeeo.internal.c0.r
    public long readDiscontinuity() {
        if (!this.E) {
            return -9223372036854775807L;
        }
        if (!this.L && e() <= this.K) {
            return -9223372036854775807L;
        }
        this.E = false;
        return this.H;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public void reevaluateBuffer(long j10) {
    }

    public void release() {
        if (this.f70725w) {
            for (c0 c0Var : this.f70722t) {
                c0Var.preRelease();
            }
        }
        this.f70714l.release(this);
        this.f70719q.removeCallbacksAndMessages(null);
        this.f70720r = null;
        this.M = true;
    }

    @Override // io.odeeo.internal.i.j
    public void seekMap(final io.odeeo.internal.i.v vVar) {
        this.f70719q.post(new Runnable() { // from class: ya.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f83447a.a(vVar);
            }
        });
    }

    @Override // io.odeeo.internal.c0.r
    public long seekToUs(long j10) {
        c();
        boolean[] zArr = this.f70727y.f70749b;
        if (!this.f70728z.isSeekable()) {
            j10 = 0;
        }
        int i10 = 0;
        this.E = false;
        this.H = j10;
        if (h()) {
            this.I = j10;
            return j10;
        }
        if (this.C != 7 && a(zArr, j10)) {
            return j10;
        }
        this.J = false;
        this.I = j10;
        this.L = false;
        if (this.f70714l.isLoading()) {
            c0[] c0VarArr = this.f70722t;
            int length = c0VarArr.length;
            while (i10 < length) {
                c0VarArr[i10].discardToEnd();
                i10++;
            }
            this.f70714l.cancelLoading();
        } else {
            this.f70714l.clearFatalError();
            c0[] c0VarArr2 = this.f70722t;
            int length2 = c0VarArr2.length;
            while (i10 < length2) {
                c0VarArr2[i10].reset();
                i10++;
            }
        }
        return j10;
    }

    @Override // io.odeeo.internal.c0.r
    public long selectTracks(io.odeeo.internal.p0.d[] dVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j10) {
        io.odeeo.internal.p0.d dVar;
        c();
        e eVar = this.f70727y;
        l0 l0Var = eVar.f70748a;
        boolean[] zArr3 = eVar.f70750c;
        int i10 = this.F;
        int i11 = 0;
        for (int i12 = 0; i12 < dVarArr.length; i12++) {
            d0 d0Var = d0VarArr[i12];
            if (d0Var != null && (dVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((c) d0Var).f70744a;
                io.odeeo.internal.s0.a.checkState(zArr3[i13]);
                this.F--;
                zArr3[i13] = false;
                d0VarArr[i12] = null;
            }
        }
        boolean z10 = !this.D ? j10 == 0 : i10 != 0;
        for (int i14 = 0; i14 < dVarArr.length; i14++) {
            if (d0VarArr[i14] == null && (dVar = dVarArr[i14]) != null) {
                io.odeeo.internal.s0.a.checkState(dVar.length() == 1);
                io.odeeo.internal.s0.a.checkState(dVar.getIndexInTrackGroup(0) == 0);
                int iIndexOf = l0Var.indexOf(dVar.getTrackGroup());
                io.odeeo.internal.s0.a.checkState(!zArr3[iIndexOf]);
                this.F++;
                zArr3[iIndexOf] = true;
                d0VarArr[i14] = new c(iIndexOf);
                zArr2[i14] = true;
                if (!z10) {
                    c0 c0Var = this.f70722t[iIndexOf];
                    z10 = (c0Var.seekTo(j10, true) || c0Var.getReadIndex() == 0) ? false : true;
                }
            }
        }
        if (this.F == 0) {
            this.J = false;
            this.E = false;
            if (this.f70714l.isLoading()) {
                c0[] c0VarArr = this.f70722t;
                int length = c0VarArr.length;
                while (i11 < length) {
                    c0VarArr[i11].discardToEnd();
                    i11++;
                }
                this.f70714l.cancelLoading();
            } else {
                c0[] c0VarArr2 = this.f70722t;
                int length2 = c0VarArr2.length;
                while (i11 < length2) {
                    c0VarArr2[i11].reset();
                    i11++;
                }
            }
        } else if (z10) {
            j10 = seekToUs(j10);
            while (i11 < d0VarArr.length) {
                if (d0VarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.D = true;
        return j10;
    }

    @Override // io.odeeo.internal.i.j
    public io.odeeo.internal.i.x track(int i10, int i11) {
        return a(new d(i10, false));
    }

    public final void c(int i10) {
        c();
        boolean[] zArr = this.f70727y.f70749b;
        if (this.J && zArr[i10]) {
            if (this.f70722t[i10].isReady(false)) {
                return;
            }
            this.I = 0L;
            this.J = false;
            this.E = true;
            this.H = 0L;
            this.K = 0;
            for (c0 c0Var : this.f70722t) {
                c0Var.reset();
            }
            ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70720r)).onContinueLoadingRequested(this);
        }
    }

    public void d(int i10) throws IOException {
        this.f70722t[i10].maybeThrowError();
        k();
    }

    public final int e() {
        int writeIndex = 0;
        for (c0 c0Var : this.f70722t) {
            writeIndex += c0Var.getWriteIndex();
        }
        return writeIndex;
    }

    public final long f() {
        long jMax = Long.MIN_VALUE;
        for (c0 c0Var : this.f70722t) {
            jMax = Math.max(jMax, c0Var.getLargestQueuedTimestampUs());
        }
        return jMax;
    }

    public io.odeeo.internal.i.x g() {
        return a(new d(0, true));
    }

    public final boolean h() {
        return this.I != -9223372036854775807L;
    }

    @Override // io.odeeo.internal.r0.w.b
    public void onLoadCanceled(a aVar, long j10, long j11, boolean z10) {
        io.odeeo.internal.r0.a0 a0Var = aVar.f70731c;
        n nVar = new n(aVar.f70729a, aVar.f70739k, a0Var.getLastOpenedUri(), a0Var.getLastResponseHeaders(), j10, j11, a0Var.getBytesRead());
        this.f70707e.onLoadTaskConcluded(aVar.f70729a);
        this.f70708f.loadCanceled(nVar, 1, -1, null, 0, null, aVar.f70738j, this.A);
        if (z10) {
            return;
        }
        a(aVar);
        for (c0 c0Var : this.f70722t) {
            c0Var.reset();
        }
        if (this.F > 0) {
            ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70720r)).onContinueLoadingRequested(this);
        }
    }

    @Override // io.odeeo.internal.r0.w.b
    public void onLoadCompleted(a aVar, long j10, long j11) {
        io.odeeo.internal.i.v vVar;
        if (this.A == -9223372036854775807L && (vVar = this.f70728z) != null) {
            boolean zIsSeekable = vVar.isSeekable();
            long jF = f();
            long j12 = jF == Long.MIN_VALUE ? 0L : jF + WorkRequest.MIN_BACKOFF_MILLIS;
            this.A = j12;
            this.f70710h.onSourceInfoRefreshed(j12, zIsSeekable, this.B);
        }
        io.odeeo.internal.r0.a0 a0Var = aVar.f70731c;
        n nVar = new n(aVar.f70729a, aVar.f70739k, a0Var.getLastOpenedUri(), a0Var.getLastResponseHeaders(), j10, j11, a0Var.getBytesRead());
        this.f70707e.onLoadTaskConcluded(aVar.f70729a);
        this.f70708f.loadCompleted(nVar, 1, -1, null, 0, null, aVar.f70738j, this.A);
        a(aVar);
        this.L = true;
        ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70720r)).onContinueLoadingRequested(this);
    }

    @Override // io.odeeo.internal.r0.w.b
    public w.c onLoadError(a aVar, long j10, long j11, IOException iOException, int i10) {
        w.c cVarCreateRetryAction;
        a(aVar);
        io.odeeo.internal.r0.a0 a0Var = aVar.f70731c;
        n nVar = new n(aVar.f70729a, aVar.f70739k, a0Var.getLastOpenedUri(), a0Var.getLastResponseHeaders(), j10, j11, a0Var.getBytesRead());
        long retryDelayMsFor = this.f70707e.getRetryDelayMsFor(new v.c(nVar, new q(1, -1, null, 0, null, io.odeeo.internal.s0.g0.usToMs(aVar.f70738j), io.odeeo.internal.s0.g0.usToMs(this.A)), iOException, i10));
        if (retryDelayMsFor == -9223372036854775807L) {
            cVarCreateRetryAction = io.odeeo.internal.r0.w.f74763g;
        } else {
            int iE = e();
            cVarCreateRetryAction = a(aVar, iE) ? io.odeeo.internal.r0.w.createRetryAction(iE > this.K, retryDelayMsFor) : io.odeeo.internal.r0.w.f74762f;
        }
        boolean zIsRetry = cVarCreateRetryAction.isRetry();
        this.f70708f.loadError(nVar, 1, -1, null, 0, null, aVar.f70738j, this.A, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f70707e.onLoadTaskConcluded(aVar.f70729a);
        }
        return cVarCreateRetryAction;
    }

    public final void b(int i10) {
        c();
        e eVar = this.f70727y;
        boolean[] zArr = eVar.f70751d;
        if (zArr[i10]) {
            return;
        }
        io.odeeo.internal.d.t format = eVar.f70748a.get(i10).getFormat(0);
        this.f70708f.downstreamFormatChanged(io.odeeo.internal.s0.t.getTrackType(format.f71248l), format, 0, null, this.H);
        zArr[i10] = true;
    }

    public static Map<String, String> d() {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        return Collections.unmodifiableMap(map);
    }

    public boolean a(int i10) {
        return !m() && this.f70722t[i10].isReady(this.L);
    }

    public int a(int i10, io.odeeo.internal.d.u uVar, io.odeeo.internal.g.g gVar, int i11) {
        if (m()) {
            return -3;
        }
        b(i10);
        int i12 = this.f70722t[i10].read(uVar, gVar, i11, this.L);
        if (i12 == -3) {
            c(i10);
        }
        return i12;
    }

    public int a(int i10, long j10) {
        if (m()) {
            return 0;
        }
        b(i10);
        c0 c0Var = this.f70722t[i10];
        int skipCount = c0Var.getSkipCount(j10, this.L);
        c0Var.skip(skipCount);
        if (skipCount == 0) {
            c(i10);
        }
        return skipCount;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void a(io.odeeo.internal.i.v vVar) {
        this.f70728z = this.f70721s == null ? vVar : new v.b(-9223372036854775807L);
        this.A = vVar.getDurationUs();
        boolean z10 = this.G == -1 && vVar.getDurationUs() == -9223372036854775807L;
        this.B = z10;
        this.C = z10 ? 7 : 1;
        this.f70710h.onSourceInfoRefreshed(this.A, vVar.isSeekable(), this.B);
        if (this.f70725w) {
            return;
        }
        j();
    }

    public final void c() {
        io.odeeo.internal.s0.a.checkState(this.f70725w);
        io.odeeo.internal.s0.a.checkNotNull(this.f70727y);
        io.odeeo.internal.s0.a.checkNotNull(this.f70728z);
    }

    public final io.odeeo.internal.i.x a(d dVar) {
        int length = this.f70722t.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (dVar.equals(this.f70723u[i10])) {
                return this.f70722t[i10];
            }
        }
        c0 c0VarCreateWithDrm = c0.createWithDrm(this.f70711i, this.f70719q.getLooper(), this.f70706c, this.f70709g);
        c0VarCreateWithDrm.setUpstreamFormatChangeListener(this);
        int i11 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.f70723u, i11);
        dVarArr[length] = dVar;
        this.f70723u = (d[]) io.odeeo.internal.s0.g0.castNonNullTypeArray(dVarArr);
        c0[] c0VarArr = (c0[]) Arrays.copyOf(this.f70722t, i11);
        c0VarArr[length] = c0VarCreateWithDrm;
        this.f70722t = (c0[]) io.odeeo.internal.s0.g0.castNonNullTypeArray(c0VarArr);
        return c0VarCreateWithDrm;
    }

    public final void a(a aVar) {
        if (this.G == -1) {
            this.G = aVar.f70740l;
        }
    }

    public final boolean a(a aVar, int i10) {
        io.odeeo.internal.i.v vVar;
        if (this.G == -1 && ((vVar = this.f70728z) == null || vVar.getDurationUs() == -9223372036854775807L)) {
            if (this.f70725w && !m()) {
                this.J = true;
                return false;
            }
            this.E = this.f70725w;
            this.H = 0L;
            this.K = 0;
            for (c0 c0Var : this.f70722t) {
                c0Var.reset();
            }
            aVar.a(0L, 0L);
            return true;
        }
        this.K = i10;
        return true;
    }

    public final boolean a(boolean[] zArr, long j10) {
        int length = this.f70722t.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!this.f70722t[i10].seekTo(j10, false) && (zArr[i10] || !this.f70726x)) {
                return false;
            }
        }
        return true;
    }
}
