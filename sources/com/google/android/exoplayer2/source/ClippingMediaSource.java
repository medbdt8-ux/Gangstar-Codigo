package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.s3;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class ClippingMediaSource extends c1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f23580m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f23581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f23582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f23583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f23584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f23585r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final s3.d f23586s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f23587t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private IllegalClippingException f23588u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f23589v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f23590w;

    public static final class IllegalClippingException extends IOException {
        public final int reason;

        public IllegalClippingException(int i10) {
            super("Illegal clipping: " + a(i10));
            this.reason = i10;
        }

        private static String a(int i10) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    private static final class a extends q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f23591e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f23592f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f23593g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f23594h;

        public a(s3 s3Var, long j10, long j11) throws IllegalClippingException {
            super(s3Var);
            boolean z10 = false;
            if (s3Var.getPeriodCount() != 1) {
                throw new IllegalClippingException(0);
            }
            s3.d window = s3Var.getWindow(0, new s3.d());
            long jMax = Math.max(0L, j10);
            if (!window.f23573m && jMax != 0 && !window.f23569i) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? window.f23575o : Math.max(0L, j11);
            long j12 = window.f23575o;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.f23591e = jMax;
            this.f23592f = jMax2;
            this.f23593g = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (window.f23570j && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z10 = true;
            }
            this.f23594h = z10;
        }

        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        public s3.b getPeriod(int i10, s3.b bVar, boolean z10) {
            this.f23863c.getPeriod(0, bVar, z10);
            long positionInWindowUs = bVar.getPositionInWindowUs() - this.f23591e;
            long j10 = this.f23593g;
            return bVar.set(bVar.f23547a, bVar.f23548b, 0, j10 == -9223372036854775807L ? -9223372036854775807L : j10 - positionInWindowUs, positionInWindowUs);
        }

        @Override // com.google.android.exoplayer2.source.q, com.google.android.exoplayer2.s3
        public s3.d getWindow(int i10, s3.d dVar, long j10) {
            this.f23863c.getWindow(0, dVar, 0L);
            long j11 = dVar.f23578r;
            long j12 = this.f23591e;
            dVar.f23578r = j11 + j12;
            dVar.f23575o = this.f23593g;
            dVar.f23570j = this.f23594h;
            long j13 = dVar.f23574n;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                dVar.f23574n = jMax;
                long j14 = this.f23592f;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                dVar.f23574n = jMax - this.f23591e;
            }
            long jUsToMs = Util.usToMs(this.f23591e);
            long j15 = dVar.f23566f;
            if (j15 != -9223372036854775807L) {
                dVar.f23566f = j15 + jUsToMs;
            }
            long j16 = dVar.f23567g;
            if (j16 != -9223372036854775807L) {
                dVar.f23567g = j16 + jUsToMs;
            }
            return dVar;
        }
    }

    public ClippingMediaSource(w wVar, long j10, long j11) {
        this(wVar, j10, j11, true, false, false);
    }

    private void A(s3 s3Var) {
        long j10;
        long j11;
        s3Var.getWindow(0, this.f23586s);
        long positionInFirstPeriodUs = this.f23586s.getPositionInFirstPeriodUs();
        if (this.f23587t == null || this.f23585r.isEmpty() || this.f23583p) {
            long j12 = this.f23580m;
            long j13 = this.f23581n;
            if (this.f23584q) {
                long defaultPositionUs = this.f23586s.getDefaultPositionUs();
                j12 += defaultPositionUs;
                j13 += defaultPositionUs;
            }
            this.f23589v = positionInFirstPeriodUs + j12;
            this.f23590w = this.f23581n != Long.MIN_VALUE ? positionInFirstPeriodUs + j13 : Long.MIN_VALUE;
            int size = this.f23585r.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((c) this.f23585r.get(i10)).updateClipping(this.f23589v, this.f23590w);
            }
            j10 = j12;
            j11 = j13;
        } else {
            long j14 = this.f23589v - positionInFirstPeriodUs;
            j11 = this.f23581n != Long.MIN_VALUE ? this.f23590w - positionInFirstPeriodUs : Long.MIN_VALUE;
            j10 = j14;
        }
        try {
            a aVar = new a(s3Var, j10, j11);
            this.f23587t = aVar;
            j(aVar);
        } catch (IllegalClippingException e10) {
            this.f23588u = e10;
            for (int i11 = 0; i11 < this.f23585r.size(); i11++) {
                ((c) this.f23585r.get(i11)).setClippingError(this.f23588u);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.c1, com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public u createPeriod(w.b bVar, f3.b bVar2, long j10) {
        c cVar = new c(this.f23715k.createPeriod(bVar, bVar2, j10), this.f23582o, this.f23589v, this.f23590w);
        this.f23585r.add(cVar);
        return cVar;
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        IllegalClippingException illegalClippingException = this.f23588u;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // com.google.android.exoplayer2.source.c1, com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a, com.google.android.exoplayer2.source.w
    public void releasePeriod(u uVar) {
        Assertions.checkState(this.f23585r.remove(uVar));
        this.f23715k.releasePeriod(((c) uVar).f23701a);
        if (!this.f23585r.isEmpty() || this.f23583p) {
            return;
        }
        A(((a) Assertions.checkNotNull(this.f23587t)).f23863c);
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.a
    protected void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.f23588u = null;
        this.f23587t = null;
    }

    @Override // com.google.android.exoplayer2.source.c1
    protected void x(s3 s3Var) {
        if (this.f23588u != null) {
            return;
        }
        A(s3Var);
    }

    public ClippingMediaSource(w wVar, long j10) {
        this(wVar, 0L, j10, true, false, true);
    }

    public ClippingMediaSource(w wVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
        super((w) Assertions.checkNotNull(wVar));
        Assertions.checkArgument(j10 >= 0);
        this.f23580m = j10;
        this.f23581n = j11;
        this.f23582o = z10;
        this.f23583p = z11;
        this.f23584q = z12;
        this.f23585r = new ArrayList();
        this.f23586s = new s3.d();
    }
}
