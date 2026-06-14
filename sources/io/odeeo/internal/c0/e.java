package io.odeeo.internal.c0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.y0;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends f<Void> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f70504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f70505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f70506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f70507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f70508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f70509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList<d> f70510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y0.d f70511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public a f70512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public b f70513s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f70514t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f70515u;

    public static final class a extends l {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f70516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f70517e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f70518f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f70519g;

        public a(y0 y0Var, long j10, long j11) throws b {
            super(y0Var);
            boolean z10 = false;
            if (y0Var.getPeriodCount() != 1) {
                throw new b(0);
            }
            y0.d window = y0Var.getWindow(0, new y0.d());
            long jMax = Math.max(0L, j10);
            if (!window.f71378l && jMax != 0 && !window.f71374h) {
                throw new b(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? window.f71380n : Math.max(0L, j11);
            long j12 = window.f71380n;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    throw new b(2);
                }
            }
            this.f70516d = jMax;
            this.f70517e = jMax2;
            this.f70518f = jMax2 != -9223372036854775807L ? jMax2 - jMax : -9223372036854775807L;
            if (window.f71375i && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z10 = true;
            }
            this.f70519g = z10;
        }

        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        public y0.b getPeriod(int i10, y0.b bVar, boolean z10) {
            this.f70615c.getPeriod(0, bVar, z10);
            long positionInWindowUs = bVar.getPositionInWindowUs() - this.f70516d;
            long j10 = this.f70518f;
            return bVar.set(bVar.f71352a, bVar.f71353b, 0, j10 == -9223372036854775807L ? -9223372036854775807L : j10 - positionInWindowUs, positionInWindowUs);
        }

        @Override // io.odeeo.internal.c0.l, io.odeeo.internal.d.y0
        public y0.d getWindow(int i10, y0.d dVar, long j10) {
            this.f70615c.getWindow(0, dVar, 0L);
            long j11 = dVar.f71383q;
            long j12 = this.f70516d;
            dVar.f71383q = j11 + j12;
            dVar.f71380n = this.f70518f;
            dVar.f71375i = this.f70519g;
            long j13 = dVar.f71379m;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                dVar.f71379m = jMax;
                long j14 = this.f70517e;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                dVar.f71379m = jMax - this.f70516d;
            }
            long jUsToMs = io.odeeo.internal.s0.g0.usToMs(this.f70516d);
            long j15 = dVar.f71371e;
            if (j15 != -9223372036854775807L) {
                dVar.f71371e = j15 + jUsToMs;
            }
            long j16 = dVar.f71372f;
            if (j16 != -9223372036854775807L) {
                dVar.f71372f = j16 + jUsToMs;
            }
            return dVar;
        }
    }

    public static final class b extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f70520a;

        public b(int i10) {
            super("Illegal clipping: " + a(i10));
            this.f70520a = i10;
        }

        public static String a(int i10) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    public e(t tVar, long j10, long j11) {
        this(tVar, j10, j11, true, false, false);
    }

    @Override // io.odeeo.internal.c0.f
    public void a(Void r12, t tVar, y0 y0Var) {
        if (this.f70513s != null) {
            return;
        }
        b(y0Var);
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public r createPeriod(t.a aVar, io.odeeo.internal.r0.b bVar, long j10) {
        d dVar = new d(this.f70504j.createPeriod(aVar, bVar, j10), this.f70507m, this.f70514t, this.f70515u);
        this.f70510p.add(dVar);
        return dVar;
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public io.odeeo.internal.d.z getMediaItem() {
        return this.f70504j.getMediaItem();
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        b bVar = this.f70513s;
        if (bVar != null) {
            throw bVar;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a
    public void prepareSourceInternal(@Nullable io.odeeo.internal.r0.b0 b0Var) {
        super.prepareSourceInternal(b0Var);
        a((Object) null, this.f70504j);
    }

    @Override // io.odeeo.internal.c0.a, io.odeeo.internal.c0.t
    public void releasePeriod(r rVar) {
        io.odeeo.internal.s0.a.checkState(this.f70510p.remove(rVar));
        this.f70504j.releasePeriod(((d) rVar).f70494a);
        if (!this.f70510p.isEmpty() || this.f70508n) {
            return;
        }
        b(((a) io.odeeo.internal.s0.a.checkNotNull(this.f70512r)).f70615c);
    }

    @Override // io.odeeo.internal.c0.f, io.odeeo.internal.c0.a
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.f70513s = null;
        this.f70512r = null;
    }

    public e(t tVar, long j10) {
        this(tVar, 0L, j10, true, false, true);
    }

    public final void b(y0 y0Var) {
        long j10;
        long j11;
        y0Var.getWindow(0, this.f70511q);
        long positionInFirstPeriodUs = this.f70511q.getPositionInFirstPeriodUs();
        if (this.f70512r == null || this.f70510p.isEmpty() || this.f70508n) {
            long j12 = this.f70505k;
            long j13 = this.f70506l;
            if (this.f70509o) {
                long defaultPositionUs = this.f70511q.getDefaultPositionUs();
                j12 += defaultPositionUs;
                j13 += defaultPositionUs;
            }
            this.f70514t = positionInFirstPeriodUs + j12;
            this.f70515u = this.f70506l != Long.MIN_VALUE ? positionInFirstPeriodUs + j13 : Long.MIN_VALUE;
            int size = this.f70510p.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f70510p.get(i10).updateClipping(this.f70514t, this.f70515u);
            }
            j10 = j12;
            j11 = j13;
        } else {
            long j14 = this.f70514t - positionInFirstPeriodUs;
            j11 = this.f70506l != Long.MIN_VALUE ? this.f70515u - positionInFirstPeriodUs : Long.MIN_VALUE;
            j10 = j14;
        }
        try {
            a aVar = new a(y0Var, j10, j11);
            this.f70512r = aVar;
            a((y0) aVar);
        } catch (b e10) {
            this.f70513s = e10;
            for (int i11 = 0; i11 < this.f70510p.size(); i11++) {
                this.f70510p.get(i11).setClippingError(this.f70513s);
            }
        }
    }

    public e(t tVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
        io.odeeo.internal.s0.a.checkArgument(j10 >= 0);
        this.f70504j = (t) io.odeeo.internal.s0.a.checkNotNull(tVar);
        this.f70505k = j10;
        this.f70506l = j11;
        this.f70507m = z10;
        this.f70508n = z11;
        this.f70509o = z12;
        this.f70510p = new ArrayList<>();
        this.f70511q = new y0.d();
    }
}
