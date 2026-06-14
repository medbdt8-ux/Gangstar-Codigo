package io.odeeo.internal.c0;

import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.c0;
import io.odeeo.internal.h.f;
import io.odeeo.internal.h.g;
import io.odeeo.internal.h.h;
import io.odeeo.internal.i.x;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class c0 implements io.odeeo.internal.i.x {
    public boolean A;

    @Nullable
    public io.odeeo.internal.d.t B;

    @Nullable
    public io.odeeo.internal.d.t C;
    public int D;
    public boolean E;
    public boolean F;
    public long G;
    public boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f70463a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.h.h f70466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final g.a f70467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Looper f70468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public d f70469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.d.t f70470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.h.f f70471i;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f70479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f70480r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f70481s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f70482t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f70486x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f70464b = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f70472j = 1000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f70473k = new int[1000];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long[] f70474l = new long[1000];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long[] f70477o = new long[1000];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f70476n = new int[1000];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f70475m = new int[1000];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public x.a[] f70478p = new x.a[1000];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0<c> f70465c = new j0<>(new io.odeeo.internal.s0.h() { // from class: ya.d
        @Override // io.odeeo.internal.s0.h
        public final void accept(Object obj) {
            ((c0.c) obj).f70493b.release();
        }
    });

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f70483u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f70484v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f70485w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f70488z = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f70487y = true;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f70489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f70490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public x.a f70491c;
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.d.t f70492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h.b f70493b;

        public c(io.odeeo.internal.d.t tVar, h.b bVar) {
            this.f70492a = tVar;
            this.f70493b = bVar;
        }
    }

    public interface d {
        void onUpstreamFormatChanged(io.odeeo.internal.d.t tVar);
    }

    public c0(io.odeeo.internal.r0.b bVar, @Nullable Looper looper, @Nullable io.odeeo.internal.h.h hVar, @Nullable g.a aVar) {
        this.f70468f = looper;
        this.f70466d = hVar;
        this.f70467e = aVar;
        this.f70463a = new b0(bVar);
    }

    public static c0 createWithDrm(io.odeeo.internal.r0.b bVar, Looper looper, io.odeeo.internal.h.h hVar, g.a aVar) {
        return new c0(bVar, (Looper) io.odeeo.internal.s0.a.checkNotNull(looper), (io.odeeo.internal.h.h) io.odeeo.internal.s0.a.checkNotNull(hVar), (g.a) io.odeeo.internal.s0.a.checkNotNull(aVar));
    }

    public static c0 createWithoutDrm(io.odeeo.internal.r0.b bVar) {
        return new c0(bVar, null, null, null);
    }

    public final synchronized boolean b(io.odeeo.internal.d.t tVar) {
        try {
            this.f70488z = false;
            if (io.odeeo.internal.s0.g0.areEqual(tVar, this.C)) {
                return false;
            }
            if (this.f70465c.isEmpty() || !this.f70465c.getEndValue().f70492a.equals(tVar)) {
                this.C = tVar;
            } else {
                this.C = this.f70465c.getEndValue().f70492a;
            }
            io.odeeo.internal.d.t tVar2 = this.C;
            this.E = io.odeeo.internal.s0.t.allSamplesAreSyncSamples(tVar2.f71248l, tVar2.f71245i);
            this.F = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        this.A = true;
    }

    public final void d() {
        io.odeeo.internal.h.f fVar = this.f70471i;
        if (fVar != null) {
            fVar.release(this.f70467e);
            this.f70471i = null;
            this.f70470h = null;
        }
    }

    public synchronized long discardSampleMetadataToRead() {
        int i10 = this.f70482t;
        if (i10 == 0) {
            return -1L;
        }
        return a(i10);
    }

    public final void discardTo(long j10, boolean z10, boolean z11) {
        this.f70463a.discardDownstreamTo(a(j10, z10, z11));
    }

    public final void discardToEnd() {
        this.f70463a.discardDownstreamTo(a());
    }

    public final void discardToRead() {
        this.f70463a.discardDownstreamTo(discardSampleMetadataToRead());
    }

    public final void discardUpstreamFrom(long j10) {
        if (this.f70479q == 0) {
            return;
        }
        io.odeeo.internal.s0.a.checkArgument(j10 > getLargestReadTimestampUs());
        discardUpstreamSamples(this.f70480r + b(j10));
    }

    public final void discardUpstreamSamples(int i10) {
        this.f70463a.discardUpstreamSampleBytes(b(i10));
    }

    public final synchronized void e() {
        this.f70482t = 0;
        this.f70463a.rewind();
    }

    @Override // io.odeeo.internal.i.x
    public final void format(io.odeeo.internal.d.t tVar) {
        io.odeeo.internal.d.t tVarA = a(tVar);
        this.A = false;
        this.B = tVar;
        boolean zB = b(tVarA);
        d dVar = this.f70469g;
        if (dVar == null || !zB) {
            return;
        }
        dVar.onUpstreamFormatChanged(tVarA);
    }

    public final int getFirstIndex() {
        return this.f70480r;
    }

    public final synchronized long getFirstTimestampUs() {
        return this.f70479q == 0 ? Long.MIN_VALUE : this.f70477o[this.f70481s];
    }

    public final synchronized long getLargestQueuedTimestampUs() {
        return this.f70485w;
    }

    public final synchronized long getLargestReadTimestampUs() {
        return Math.max(this.f70484v, c(this.f70482t));
    }

    public final int getReadIndex() {
        return this.f70480r + this.f70482t;
    }

    public final synchronized int getSkipCount(long j10, boolean z10) {
        int iD = d(this.f70482t);
        if (b() && j10 >= this.f70477o[iD]) {
            if (j10 > this.f70485w && z10) {
                return this.f70479q - this.f70482t;
            }
            int iA = a(iD, this.f70479q - this.f70482t, j10, true);
            if (iA == -1) {
                return 0;
            }
            return iA;
        }
        return 0;
    }

    @Nullable
    public final synchronized io.odeeo.internal.d.t getUpstreamFormat() {
        return this.f70488z ? null : this.C;
    }

    public final int getWriteIndex() {
        return this.f70480r + this.f70479q;
    }

    public final synchronized boolean isLastSampleQueued() {
        return this.f70486x;
    }

    @CallSuper
    public synchronized boolean isReady(boolean z10) {
        io.odeeo.internal.d.t tVar;
        boolean z11 = true;
        if (b()) {
            if (this.f70465c.get(getReadIndex()).f70492a != this.f70470h) {
                return true;
            }
            return e(d(this.f70482t));
        }
        if (!z10 && !this.f70486x && ((tVar = this.C) == null || tVar == this.f70470h)) {
            z11 = false;
        }
        return z11;
    }

    @CallSuper
    public void maybeThrowError() throws IOException {
        io.odeeo.internal.h.f fVar = this.f70471i;
        if (fVar != null && fVar.getState() == 1) {
            throw ((f.a) io.odeeo.internal.s0.a.checkNotNull(this.f70471i.getError()));
        }
    }

    public final synchronized int peekSourceId() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return b() ? this.f70473k[d(this.f70482t)] : this.D;
    }

    @CallSuper
    public void preRelease() {
        discardToEnd();
        d();
    }

    @CallSuper
    public int read(io.odeeo.internal.d.u uVar, io.odeeo.internal.g.g gVar, int i10, boolean z10) {
        int iA = a(uVar, gVar, (i10 & 2) != 0, z10, this.f70464b);
        if (iA == -4 && !gVar.isEndOfStream()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z11) {
                    this.f70463a.peekToBuffer(gVar, this.f70464b);
                } else {
                    this.f70463a.readToBuffer(gVar, this.f70464b);
                }
            }
            if (!z11) {
                this.f70482t++;
            }
        }
        return iA;
    }

    @CallSuper
    public void release() {
        reset(true);
        d();
    }

    public final void reset() {
        reset(false);
    }

    @Override // io.odeeo.internal.i.x
    public /* bridge */ /* synthetic */ int sampleData(io.odeeo.internal.r0.g gVar, int i10, boolean z10) throws IOException {
        return super.sampleData(gVar, i10, z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    @Override // io.odeeo.internal.i.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sampleMetadata(long r12, int r14, int r15, int r16, @androidx.annotation.Nullable io.odeeo.internal.i.x.a r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.A
            if (r0 == 0) goto L10
            io.odeeo.internal.d.t r0 = r8.B
            java.lang.Object r0 = io.odeeo.internal.s0.a.checkStateNotNull(r0)
            io.odeeo.internal.d.t r0 = (io.odeeo.internal.d.t) r0
            r11.format(r0)
        L10:
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            r3 = r2
            goto L19
        L18:
            r3 = r1
        L19:
            boolean r4 = r8.f70487y
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.f70487y = r1
        L22:
            long r4 = r8.G
            long r4 = r4 + r12
            boolean r6 = r8.E
            if (r6 == 0) goto L54
            long r6 = r8.f70483u
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 >= 0) goto L30
            return
        L30:
            if (r0 != 0) goto L54
            boolean r0 = r8.F
            if (r0 != 0) goto L50
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r0.append(r6)
            io.odeeo.internal.d.t r6 = r8.C
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "SampleQueue"
            io.odeeo.internal.s0.p.w(r6, r0)
            r8.F = r2
        L50:
            r0 = r14 | 1
            r6 = r0
            goto L55
        L54:
            r6 = r14
        L55:
            boolean r0 = r8.H
            if (r0 == 0) goto L66
            if (r3 == 0) goto L65
            boolean r0 = r11.a(r4)
            if (r0 != 0) goto L62
            goto L65
        L62:
            r8.H = r1
            goto L66
        L65:
            return
        L66:
            io.odeeo.internal.c0.b0 r0 = r8.f70463a
            long r0 = r0.getTotalBytesWritten()
            r7 = r15
            long r2 = (long) r7
            long r0 = r0 - r2
            r2 = r16
            long r2 = (long) r2
            long r9 = r0 - r2
            r0 = r11
            r1 = r4
            r3 = r6
            r4 = r9
            r6 = r15
            r7 = r17
            r0.a(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c0.c0.sampleMetadata(long, int, int, int, io.odeeo.internal.i.x$a):void");
    }

    public final synchronized boolean seekTo(int i10) {
        e();
        int i11 = this.f70480r;
        if (i10 >= i11 && i10 <= this.f70479q + i11) {
            this.f70483u = Long.MIN_VALUE;
            this.f70482t = i10 - i11;
            return true;
        }
        return false;
    }

    public final void setSampleOffsetUs(long j10) {
        if (this.G != j10) {
            this.G = j10;
            c();
        }
    }

    public final void setStartTimeUs(long j10) {
        this.f70483u = j10;
    }

    public final void setUpstreamFormatChangeListener(@Nullable d dVar) {
        this.f70469g = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void skip(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            if (r3 < 0) goto Le
            int r0 = r2.f70482t     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            int r1 = r2.f70479q     // Catch: java.lang.Throwable -> Lc
            if (r0 > r1) goto Le
            r0 = 1
            goto Lf
        Lc:
            r3 = move-exception
            goto L19
        Le:
            r0 = 0
        Lf:
            io.odeeo.internal.s0.a.checkArgument(r0)     // Catch: java.lang.Throwable -> Lc
            int r0 = r2.f70482t     // Catch: java.lang.Throwable -> Lc
            int r0 = r0 + r3
            r2.f70482t = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c0.c0.skip(int):void");
    }

    public final void sourceId(int i10) {
        this.D = i10;
    }

    public final void splice() {
        this.H = true;
    }

    @CallSuper
    public io.odeeo.internal.d.t a(io.odeeo.internal.d.t tVar) {
        return (this.G == 0 || tVar.f71252p == Long.MAX_VALUE) ? tVar : tVar.buildUpon().setSubsampleOffsetUs(tVar.f71252p + this.G).build();
    }

    public final long c(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iD = d(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f70477o[iD]);
            if ((this.f70476n[iD] & 1) != 0) {
                break;
            }
            iD--;
            if (iD == -1) {
                iD = this.f70472j - 1;
            }
        }
        return jMax;
    }

    @CallSuper
    public void reset(boolean z10) {
        this.f70463a.reset();
        this.f70479q = 0;
        this.f70480r = 0;
        this.f70481s = 0;
        this.f70482t = 0;
        this.f70487y = true;
        this.f70483u = Long.MIN_VALUE;
        this.f70484v = Long.MIN_VALUE;
        this.f70485w = Long.MIN_VALUE;
        this.f70486x = false;
        this.f70465c.clear();
        if (z10) {
            this.B = null;
            this.C = null;
            this.f70488z = true;
        }
    }

    @Override // io.odeeo.internal.i.x
    public /* bridge */ /* synthetic */ void sampleData(io.odeeo.internal.s0.x xVar, int i10) {
        super.sampleData(xVar, i10);
    }

    public final boolean e(int i10) {
        io.odeeo.internal.h.f fVar = this.f70471i;
        return fVar == null || fVar.getState() == 4 || ((this.f70476n[i10] & 1073741824) == 0 && this.f70471i.playClearSamplesWithoutKeys());
    }

    @Override // io.odeeo.internal.i.x
    public final int sampleData(io.odeeo.internal.r0.g gVar, int i10, boolean z10, int i11) throws IOException {
        return this.f70463a.sampleData(gVar, i10, z10);
    }

    @Override // io.odeeo.internal.i.x
    public final void sampleData(io.odeeo.internal.s0.x xVar, int i10, int i11) {
        this.f70463a.sampleData(xVar, i10);
    }

    public final int d(int i10) {
        int i11 = this.f70481s + i10;
        int i12 = this.f70472j;
        return i11 < i12 ? i11 : i11 - i12;
    }

    public final synchronized boolean seekTo(long j10, boolean z10) {
        e();
        int iD = d(this.f70482t);
        if (b() && j10 >= this.f70477o[iD] && (j10 <= this.f70485w || z10)) {
            int iA = a(iD, this.f70479q - this.f70482t, j10, true);
            if (iA == -1) {
                return false;
            }
            this.f70483u = j10;
            this.f70482t += iA;
            return true;
        }
        return false;
    }

    public final synchronized int a(io.odeeo.internal.d.u uVar, io.odeeo.internal.g.g gVar, boolean z10, boolean z11, b bVar) {
        try {
            gVar.f72047d = false;
            if (!b()) {
                if (!z11 && !this.f70486x) {
                    io.odeeo.internal.d.t tVar = this.C;
                    if (tVar == null || (!z10 && tVar == this.f70470h)) {
                        return -3;
                    }
                    a((io.odeeo.internal.d.t) io.odeeo.internal.s0.a.checkNotNull(tVar), uVar);
                    return -5;
                }
                gVar.setFlags(4);
                return -4;
            }
            io.odeeo.internal.d.t tVar2 = this.f70465c.get(getReadIndex()).f70492a;
            if (!z10 && tVar2 == this.f70470h) {
                int iD = d(this.f70482t);
                if (!e(iD)) {
                    gVar.f72047d = true;
                    return -3;
                }
                gVar.setFlags(this.f70476n[iD]);
                long j10 = this.f70477o[iD];
                gVar.f72048e = j10;
                if (j10 < this.f70483u) {
                    gVar.addFlag(Integer.MIN_VALUE);
                }
                bVar.f70489a = this.f70475m[iD];
                bVar.f70490b = this.f70474l[iD];
                bVar.f70491c = this.f70478p[iD];
                return -4;
            }
            a(tVar2, uVar);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final long b(int i10) {
        int writeIndex = getWriteIndex() - i10;
        boolean z10 = false;
        io.odeeo.internal.s0.a.checkArgument(writeIndex >= 0 && writeIndex <= this.f70479q - this.f70482t);
        int i11 = this.f70479q - writeIndex;
        this.f70479q = i11;
        this.f70485w = Math.max(this.f70484v, c(i11));
        if (writeIndex == 0 && this.f70486x) {
            z10 = true;
        }
        this.f70486x = z10;
        this.f70465c.discardFrom(i10);
        int i12 = this.f70479q;
        if (i12 == 0) {
            return 0L;
        }
        int iD = d(i12 - 1);
        return this.f70474l[iD] + ((long) this.f70475m[iD]);
    }

    public final boolean b() {
        return this.f70482t != this.f70479q;
    }

    public final int b(long j10) {
        int i10 = this.f70479q;
        int iD = d(i10 - 1);
        while (i10 > this.f70482t && this.f70477o[iD] >= j10) {
            i10--;
            iD--;
            if (iD == -1) {
                iD = this.f70472j - 1;
            }
        }
        return i10;
    }

    public final synchronized long a(long j10, boolean z10, boolean z11) {
        int i10;
        try {
            int i11 = this.f70479q;
            if (i11 != 0) {
                long[] jArr = this.f70477o;
                int i12 = this.f70481s;
                if (j10 >= jArr[i12]) {
                    if (z11 && (i10 = this.f70482t) != i11) {
                        i11 = i10 + 1;
                    }
                    int iA = a(i12, i11, j10, z10);
                    if (iA == -1) {
                        return -1L;
                    }
                    return a(iA);
                }
            }
            return -1L;
        } finally {
        }
    }

    public final synchronized long a() {
        int i10 = this.f70479q;
        if (i10 == 0) {
            return -1L;
        }
        return a(i10);
    }

    public final synchronized void a(long j10, int i10, long j11, int i11, @Nullable x.a aVar) {
        h.b bVarPreacquireSession;
        try {
            int i12 = this.f70479q;
            if (i12 > 0) {
                int iD = d(i12 - 1);
                io.odeeo.internal.s0.a.checkArgument(this.f70474l[iD] + ((long) this.f70475m[iD]) <= j11);
            }
            this.f70486x = (536870912 & i10) != 0;
            this.f70485w = Math.max(this.f70485w, j10);
            int iD2 = d(this.f70479q);
            this.f70477o[iD2] = j10;
            this.f70474l[iD2] = j11;
            this.f70475m[iD2] = i11;
            this.f70476n[iD2] = i10;
            this.f70478p[iD2] = aVar;
            this.f70473k[iD2] = this.D;
            if (this.f70465c.isEmpty() || !this.f70465c.getEndValue().f70492a.equals(this.C)) {
                io.odeeo.internal.h.h hVar = this.f70466d;
                if (hVar != null) {
                    bVarPreacquireSession = hVar.preacquireSession((Looper) io.odeeo.internal.s0.a.checkNotNull(this.f70468f), this.f70467e, this.C);
                } else {
                    bVarPreacquireSession = h.b.f72288a;
                }
                this.f70465c.appendSpan(getWriteIndex(), new c((io.odeeo.internal.d.t) io.odeeo.internal.s0.a.checkNotNull(this.C), bVarPreacquireSession));
            }
            int i13 = this.f70479q + 1;
            this.f70479q = i13;
            int i14 = this.f70472j;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                int[] iArr = new int[i15];
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                int[] iArr2 = new int[i15];
                int[] iArr3 = new int[i15];
                x.a[] aVarArr = new x.a[i15];
                int i16 = this.f70481s;
                int i17 = i14 - i16;
                System.arraycopy(this.f70474l, i16, jArr, 0, i17);
                System.arraycopy(this.f70477o, this.f70481s, jArr2, 0, i17);
                System.arraycopy(this.f70476n, this.f70481s, iArr2, 0, i17);
                System.arraycopy(this.f70475m, this.f70481s, iArr3, 0, i17);
                System.arraycopy(this.f70478p, this.f70481s, aVarArr, 0, i17);
                System.arraycopy(this.f70473k, this.f70481s, iArr, 0, i17);
                int i18 = this.f70481s;
                System.arraycopy(this.f70474l, 0, jArr, i17, i18);
                System.arraycopy(this.f70477o, 0, jArr2, i17, i18);
                System.arraycopy(this.f70476n, 0, iArr2, i17, i18);
                System.arraycopy(this.f70475m, 0, iArr3, i17, i18);
                System.arraycopy(this.f70478p, 0, aVarArr, i17, i18);
                System.arraycopy(this.f70473k, 0, iArr, i17, i18);
                this.f70474l = jArr;
                this.f70477o = jArr2;
                this.f70476n = iArr2;
                this.f70475m = iArr3;
                this.f70478p = aVarArr;
                this.f70473k = iArr;
                this.f70481s = 0;
                this.f70472j = i15;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean a(long j10) {
        if (this.f70479q == 0) {
            return j10 > this.f70484v;
        }
        if (getLargestReadTimestampUs() >= j10) {
            return false;
        }
        b(this.f70480r + b(j10));
        return true;
    }

    public final void a(io.odeeo.internal.d.t tVar, io.odeeo.internal.d.u uVar) {
        io.odeeo.internal.d.t tVar2 = this.f70470h;
        boolean z10 = tVar2 == null;
        io.odeeo.internal.h.e eVar = z10 ? null : tVar2.f71251o;
        this.f70470h = tVar;
        io.odeeo.internal.h.e eVar2 = tVar.f71251o;
        io.odeeo.internal.h.h hVar = this.f70466d;
        uVar.f71297b = hVar != null ? tVar.copyWithCryptoType(hVar.getCryptoType(tVar)) : tVar;
        uVar.f71296a = this.f70471i;
        if (this.f70466d == null) {
            return;
        }
        if (z10 || !io.odeeo.internal.s0.g0.areEqual(eVar, eVar2)) {
            io.odeeo.internal.h.f fVar = this.f70471i;
            io.odeeo.internal.h.f fVarAcquireSession = this.f70466d.acquireSession((Looper) io.odeeo.internal.s0.a.checkNotNull(this.f70468f), this.f70467e, tVar);
            this.f70471i = fVarAcquireSession;
            uVar.f71296a = fVarAcquireSession;
            if (fVar != null) {
                fVar.release(this.f70467e);
            }
        }
    }

    public final int a(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f70477o[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f70476n[i10] & 1) != 0) {
                i12 = i13;
                if (j11 == j10) {
                    break;
                }
            }
            i10++;
            if (i10 == this.f70472j) {
                i10 = 0;
            }
        }
        return i12;
    }

    @GuardedBy("this")
    public final long a(int i10) {
        this.f70484v = Math.max(this.f70484v, c(i10));
        this.f70479q -= i10;
        int i11 = this.f70480r + i10;
        this.f70480r = i11;
        int i12 = this.f70481s + i10;
        this.f70481s = i12;
        int i13 = this.f70472j;
        if (i12 >= i13) {
            this.f70481s = i12 - i13;
        }
        int i14 = this.f70482t - i10;
        this.f70482t = i14;
        if (i14 < 0) {
            this.f70482t = 0;
        }
        this.f70465c.discardTo(i11);
        if (this.f70479q == 0) {
            int i15 = this.f70481s;
            if (i15 == 0) {
                i15 = this.f70472j;
            }
            int i16 = i15 - 1;
            return this.f70474l[i16] + ((long) this.f70475m[i16]);
        }
        return this.f70474l[this.f70481s];
    }
}
