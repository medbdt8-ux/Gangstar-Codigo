package io.odeeo.internal.c0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.e;
import io.odeeo.internal.c0.r;
import io.odeeo.internal.d.t0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements r, r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f70494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public r.a f70495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a[] f70496c = new a[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f70497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f70498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f70499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public e.b f70500h;

    public final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d0 f70501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f70502b;

        public a(d0 d0Var) {
            this.f70501a = d0Var;
        }

        public void clearSentEos() {
            this.f70502b = false;
        }

        @Override // io.odeeo.internal.c0.d0
        public boolean isReady() {
            return !d.this.a() && this.f70501a.isReady();
        }

        @Override // io.odeeo.internal.c0.d0
        public void maybeThrowError() throws IOException {
            this.f70501a.maybeThrowError();
        }

        @Override // io.odeeo.internal.c0.d0
        public int readData(io.odeeo.internal.d.u uVar, io.odeeo.internal.g.g gVar, int i10) {
            if (d.this.a()) {
                return -3;
            }
            if (this.f70502b) {
                gVar.setFlags(4);
                return -4;
            }
            int data = this.f70501a.readData(uVar, gVar, i10);
            if (data == -5) {
                io.odeeo.internal.d.t tVar = (io.odeeo.internal.d.t) io.odeeo.internal.s0.a.checkNotNull(uVar.f71297b);
                int i11 = tVar.B;
                if (i11 != 0 || tVar.C != 0) {
                    d dVar = d.this;
                    if (dVar.f70498f != 0) {
                        i11 = 0;
                    }
                    uVar.f71297b = tVar.buildUpon().setEncoderDelay(i11).setEncoderPadding(dVar.f70499g == Long.MIN_VALUE ? tVar.C : 0).build();
                }
                return -5;
            }
            d dVar2 = d.this;
            long j10 = dVar2.f70499g;
            if (j10 == Long.MIN_VALUE || ((data != -4 || gVar.f72048e < j10) && !(data == -3 && dVar2.getBufferedPositionUs() == Long.MIN_VALUE && !gVar.f72047d))) {
                return data;
            }
            gVar.clear();
            gVar.setFlags(4);
            this.f70502b = true;
            return -4;
        }

        @Override // io.odeeo.internal.c0.d0
        public int skipData(long j10) {
            if (d.this.a()) {
                return -3;
            }
            return this.f70501a.skipData(j10);
        }
    }

    public d(r rVar, boolean z10, long j10, long j11) {
        this.f70494a = rVar;
        this.f70497e = z10 ? j10 : -9223372036854775807L;
        this.f70498f = j10;
        this.f70499g = j11;
    }

    public boolean a() {
        return this.f70497e != -9223372036854775807L;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean continueLoading(long j10) {
        return this.f70494a.continueLoading(j10);
    }

    @Override // io.odeeo.internal.c0.r
    public void discardBuffer(long j10, boolean z10) {
        this.f70494a.discardBuffer(j10, z10);
    }

    @Override // io.odeeo.internal.c0.r
    public long getAdjustedSeekPositionUs(long j10, t0 t0Var) {
        long j11 = this.f70498f;
        if (j10 == j11) {
            return j11;
        }
        return this.f70494a.getAdjustedSeekPositionUs(j10, a(j10, t0Var));
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getBufferedPositionUs() {
        long bufferedPositionUs = this.f70494a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j10 = this.f70499g;
            if (j10 == Long.MIN_VALUE || bufferedPositionUs < j10) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f70494a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j10 = this.f70499g;
            if (j10 == Long.MIN_VALUE || nextLoadPositionUs < j10) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // io.odeeo.internal.c0.r
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.odeeo.internal.c0.r
    public l0 getTrackGroups() {
        return this.f70494a.getTrackGroups();
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean isLoading() {
        return this.f70494a.isLoading();
    }

    @Override // io.odeeo.internal.c0.r
    public void maybeThrowPrepareError() throws IOException {
        e.b bVar = this.f70500h;
        if (bVar != null) {
            throw bVar;
        }
        this.f70494a.maybeThrowPrepareError();
    }

    @Override // io.odeeo.internal.c0.r.a
    public void onPrepared(r rVar) {
        if (this.f70500h != null) {
            return;
        }
        ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70495b)).onPrepared(this);
    }

    @Override // io.odeeo.internal.c0.r
    public void prepare(r.a aVar, long j10) {
        this.f70495b = aVar;
        this.f70494a.prepare(this, j10);
    }

    @Override // io.odeeo.internal.c0.r
    public long readDiscontinuity() {
        if (a()) {
            long j10 = this.f70497e;
            this.f70497e = -9223372036854775807L;
            long discontinuity = readDiscontinuity();
            return discontinuity != -9223372036854775807L ? discontinuity : j10;
        }
        long discontinuity2 = this.f70494a.readDiscontinuity();
        if (discontinuity2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        io.odeeo.internal.s0.a.checkState(discontinuity2 >= this.f70498f);
        long j11 = this.f70499g;
        io.odeeo.internal.s0.a.checkState(j11 == Long.MIN_VALUE || discontinuity2 <= j11);
        return discontinuity2;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public void reevaluateBuffer(long j10) {
        this.f70494a.reevaluateBuffer(j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // io.odeeo.internal.c0.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long seekToUs(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f70497e = r0
            io.odeeo.internal.c0.d$a[] r0 = r5.f70496c
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.clearSentEos()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            io.odeeo.internal.c0.r r0 = r5.f70494a
            long r0 = r0.seekToUs(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L34
            long r6 = r5.f70498f
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L35
            long r6 = r5.f70499g
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L34
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L35
        L34:
            r2 = 1
        L35:
            io.odeeo.internal.s0.a.checkState(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c0.d.seekToUs(long):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    @Override // io.odeeo.internal.c0.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long selectTracks(io.odeeo.internal.p0.d[] r13, boolean[] r14, io.odeeo.internal.c0.d0[] r15, boolean[] r16, long r17) {
        /*
            r12 = this;
            r0 = r12
            r1 = r15
            int r2 = r1.length
            io.odeeo.internal.c0.d$a[] r2 = new io.odeeo.internal.c0.d.a[r2]
            r0.f70496c = r2
            int r2 = r1.length
            io.odeeo.internal.c0.d0[] r9 = new io.odeeo.internal.c0.d0[r2]
            r10 = 0
            r2 = r10
        Lc:
            int r3 = r1.length
            r11 = 0
            if (r2 >= r3) goto L21
            io.odeeo.internal.c0.d$a[] r3 = r0.f70496c
            r4 = r1[r2]
            io.odeeo.internal.c0.d$a r4 = (io.odeeo.internal.c0.d.a) r4
            r3[r2] = r4
            if (r4 == 0) goto L1c
            io.odeeo.internal.c0.d0 r11 = r4.f70501a
        L1c:
            r9[r2] = r11
            int r2 = r2 + 1
            goto Lc
        L21:
            io.odeeo.internal.c0.r r2 = r0.f70494a
            r3 = r13
            r4 = r14
            r5 = r9
            r6 = r16
            r7 = r17
            long r2 = r2.selectTracks(r3, r4, r5, r6, r7)
            boolean r4 = r12.a()
            if (r4 == 0) goto L43
            long r4 = r0.f70498f
            int r6 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r6 != 0) goto L43
            r6 = r13
            boolean r4 = a(r4, r13)
            if (r4 == 0) goto L43
            r4 = r2
            goto L48
        L43:
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L48:
            r0.f70497e = r4
            int r4 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r4 == 0) goto L63
            long r4 = r0.f70498f
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L61
            long r4 = r0.f70499g
            r6 = -9223372036854775808
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 == 0) goto L63
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 > 0) goto L61
            goto L63
        L61:
            r4 = r10
            goto L64
        L63:
            r4 = 1
        L64:
            io.odeeo.internal.s0.a.checkState(r4)
        L67:
            int r4 = r1.length
            if (r10 >= r4) goto L8d
            r4 = r9[r10]
            if (r4 != 0) goto L73
            io.odeeo.internal.c0.d$a[] r4 = r0.f70496c
            r4[r10] = r11
            goto L84
        L73:
            io.odeeo.internal.c0.d$a[] r5 = r0.f70496c
            r6 = r5[r10]
            if (r6 == 0) goto L7d
            io.odeeo.internal.c0.d0 r6 = r6.f70501a
            if (r6 == r4) goto L84
        L7d:
            io.odeeo.internal.c0.d$a r6 = new io.odeeo.internal.c0.d$a
            r6.<init>(r4)
            r5[r10] = r6
        L84:
            io.odeeo.internal.c0.d$a[] r4 = r0.f70496c
            r4 = r4[r10]
            r1[r10] = r4
            int r10 = r10 + 1
            goto L67
        L8d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c0.d.selectTracks(io.odeeo.internal.p0.d[], boolean[], io.odeeo.internal.c0.d0[], boolean[], long):long");
    }

    public void setClippingError(e.b bVar) {
        this.f70500h = bVar;
    }

    public void updateClipping(long j10, long j11) {
        this.f70498f = j10;
        this.f70499g = j11;
    }

    public final t0 a(long j10, t0 t0Var) {
        long jConstrainValue = io.odeeo.internal.s0.g0.constrainValue(t0Var.f71294a, 0L, j10 - this.f70498f);
        long j11 = t0Var.f71295b;
        long j12 = this.f70499g;
        long jConstrainValue2 = io.odeeo.internal.s0.g0.constrainValue(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        return (jConstrainValue == t0Var.f71294a && jConstrainValue2 == t0Var.f71295b) ? t0Var : new t0(jConstrainValue, jConstrainValue2);
    }

    @Override // io.odeeo.internal.c0.r.a, io.odeeo.internal.c0.e0.a
    public void onContinueLoadingRequested(r rVar) {
        ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70495b)).onContinueLoadingRequested(this);
    }

    public static boolean a(long j10, io.odeeo.internal.p0.d[] dVarArr) {
        if (j10 != 0) {
            for (io.odeeo.internal.p0.d dVar : dVarArr) {
                if (dVar != null) {
                    io.odeeo.internal.d.t selectedFormat = dVar.getSelectedFormat();
                    if (!io.odeeo.internal.s0.t.allSamplesAreSyncSamples(selectedFormat.f71248l, selectedFormat.f71245i)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
