package io.odeeo.internal.c0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.r;
import io.odeeo.internal.d.t0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class w implements r, r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r[] f70676a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f70678c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public r.a f70680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public l0 f70681g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e0 f70683i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<r> f70679e = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IdentityHashMap<d0, Integer> f70677b = new IdentityHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r[] f70682h = new r[0];

    public static final class a implements r, r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f70684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f70685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public r.a f70686c;

        public a(r rVar, long j10) {
            this.f70684a = rVar;
            this.f70685b = j10;
        }

        @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
        public boolean continueLoading(long j10) {
            return this.f70684a.continueLoading(j10 - this.f70685b);
        }

        @Override // io.odeeo.internal.c0.r
        public void discardBuffer(long j10, boolean z10) {
            this.f70684a.discardBuffer(j10 - this.f70685b, z10);
        }

        @Override // io.odeeo.internal.c0.r
        public long getAdjustedSeekPositionUs(long j10, t0 t0Var) {
            return this.f70684a.getAdjustedSeekPositionUs(j10 - this.f70685b, t0Var) + this.f70685b;
        }

        @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
        public long getBufferedPositionUs() {
            long bufferedPositionUs = this.f70684a.getBufferedPositionUs();
            if (bufferedPositionUs == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f70685b + bufferedPositionUs;
        }

        @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
        public long getNextLoadPositionUs() {
            long nextLoadPositionUs = this.f70684a.getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f70685b + nextLoadPositionUs;
        }

        @Override // io.odeeo.internal.c0.r
        public List<Object> getStreamKeys(List<io.odeeo.internal.p0.d> list) {
            return this.f70684a.getStreamKeys(list);
        }

        @Override // io.odeeo.internal.c0.r
        public l0 getTrackGroups() {
            return this.f70684a.getTrackGroups();
        }

        @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
        public boolean isLoading() {
            return this.f70684a.isLoading();
        }

        @Override // io.odeeo.internal.c0.r
        public void maybeThrowPrepareError() throws IOException {
            this.f70684a.maybeThrowPrepareError();
        }

        @Override // io.odeeo.internal.c0.r.a
        public void onPrepared(r rVar) {
            ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70686c)).onPrepared(this);
        }

        @Override // io.odeeo.internal.c0.r
        public void prepare(r.a aVar, long j10) {
            this.f70686c = aVar;
            this.f70684a.prepare(this, j10 - this.f70685b);
        }

        @Override // io.odeeo.internal.c0.r
        public long readDiscontinuity() {
            long discontinuity = this.f70684a.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f70685b + discontinuity;
        }

        @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
        public void reevaluateBuffer(long j10) {
            this.f70684a.reevaluateBuffer(j10 - this.f70685b);
        }

        @Override // io.odeeo.internal.c0.r
        public long seekToUs(long j10) {
            return this.f70684a.seekToUs(j10 - this.f70685b) + this.f70685b;
        }

        @Override // io.odeeo.internal.c0.r
        public long selectTracks(io.odeeo.internal.p0.d[] dVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j10) {
            d0[] d0VarArr2 = new d0[d0VarArr.length];
            int i10 = 0;
            while (true) {
                d0 childStream = null;
                if (i10 >= d0VarArr.length) {
                    break;
                }
                b bVar = (b) d0VarArr[i10];
                if (bVar != null) {
                    childStream = bVar.getChildStream();
                }
                d0VarArr2[i10] = childStream;
                i10++;
            }
            long jSelectTracks = this.f70684a.selectTracks(dVarArr, zArr, d0VarArr2, zArr2, j10 - this.f70685b);
            for (int i11 = 0; i11 < d0VarArr.length; i11++) {
                d0 d0Var = d0VarArr2[i11];
                if (d0Var == null) {
                    d0VarArr[i11] = null;
                } else {
                    d0 d0Var2 = d0VarArr[i11];
                    if (d0Var2 == null || ((b) d0Var2).getChildStream() != d0Var) {
                        d0VarArr[i11] = new b(d0Var, this.f70685b);
                    }
                }
            }
            return jSelectTracks + this.f70685b;
        }

        @Override // io.odeeo.internal.c0.r.a, io.odeeo.internal.c0.e0.a
        public void onContinueLoadingRequested(r rVar) {
            ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70686c)).onContinueLoadingRequested(this);
        }
    }

    public static final class b implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d0 f70687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f70688b;

        public b(d0 d0Var, long j10) {
            this.f70687a = d0Var;
            this.f70688b = j10;
        }

        public d0 getChildStream() {
            return this.f70687a;
        }

        @Override // io.odeeo.internal.c0.d0
        public boolean isReady() {
            return this.f70687a.isReady();
        }

        @Override // io.odeeo.internal.c0.d0
        public void maybeThrowError() throws IOException {
            this.f70687a.maybeThrowError();
        }

        @Override // io.odeeo.internal.c0.d0
        public int readData(io.odeeo.internal.d.u uVar, io.odeeo.internal.g.g gVar, int i10) {
            int data = this.f70687a.readData(uVar, gVar, i10);
            if (data == -4) {
                gVar.f72048e = Math.max(0L, gVar.f72048e + this.f70688b);
            }
            return data;
        }

        @Override // io.odeeo.internal.c0.d0
        public int skipData(long j10) {
            return this.f70687a.skipData(j10 - this.f70688b);
        }
    }

    public w(h hVar, long[] jArr, r... rVarArr) {
        this.f70678c = hVar;
        this.f70676a = rVarArr;
        this.f70683i = hVar.createCompositeSequenceableLoader(new e0[0]);
        for (int i10 = 0; i10 < rVarArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f70676a[i10] = new a(rVarArr[i10], j10);
            }
        }
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean continueLoading(long j10) {
        if (this.f70679e.isEmpty()) {
            return this.f70683i.continueLoading(j10);
        }
        int size = this.f70679e.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f70679e.get(i10).continueLoading(j10);
        }
        return false;
    }

    @Override // io.odeeo.internal.c0.r
    public void discardBuffer(long j10, boolean z10) {
        for (r rVar : this.f70682h) {
            rVar.discardBuffer(j10, z10);
        }
    }

    @Override // io.odeeo.internal.c0.r
    public long getAdjustedSeekPositionUs(long j10, t0 t0Var) {
        r[] rVarArr = this.f70682h;
        return (rVarArr.length > 0 ? rVarArr[0] : this.f70676a[0]).getAdjustedSeekPositionUs(j10, t0Var);
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getBufferedPositionUs() {
        return this.f70683i.getBufferedPositionUs();
    }

    public r getChildPeriod(int i10) {
        r rVar = this.f70676a[i10];
        return rVar instanceof a ? ((a) rVar).f70684a : rVar;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getNextLoadPositionUs() {
        return this.f70683i.getNextLoadPositionUs();
    }

    @Override // io.odeeo.internal.c0.r
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.odeeo.internal.c0.r
    public l0 getTrackGroups() {
        return (l0) io.odeeo.internal.s0.a.checkNotNull(this.f70681g);
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean isLoading() {
        return this.f70683i.isLoading();
    }

    @Override // io.odeeo.internal.c0.r
    public void maybeThrowPrepareError() throws IOException {
        for (r rVar : this.f70676a) {
            rVar.maybeThrowPrepareError();
        }
    }

    @Override // io.odeeo.internal.c0.r.a
    public void onPrepared(r rVar) {
        this.f70679e.remove(rVar);
        if (this.f70679e.isEmpty()) {
            int i10 = 0;
            for (r rVar2 : this.f70676a) {
                i10 += rVar2.getTrackGroups().f70618a;
            }
            k0[] k0VarArr = new k0[i10];
            int i11 = 0;
            for (r rVar3 : this.f70676a) {
                l0 trackGroups = rVar3.getTrackGroups();
                int i12 = trackGroups.f70618a;
                int i13 = 0;
                while (i13 < i12) {
                    k0VarArr[i11] = trackGroups.get(i13);
                    i13++;
                    i11++;
                }
            }
            this.f70681g = new l0(k0VarArr);
            ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70680f)).onPrepared(this);
        }
    }

    @Override // io.odeeo.internal.c0.r
    public void prepare(r.a aVar, long j10) {
        this.f70680f = aVar;
        Collections.addAll(this.f70679e, this.f70676a);
        for (r rVar : this.f70676a) {
            rVar.prepare(this, j10);
        }
    }

    @Override // io.odeeo.internal.c0.r
    public long readDiscontinuity() {
        long j10 = -9223372036854775807L;
        for (r rVar : this.f70682h) {
            long discontinuity = rVar.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && rVar.seekToUs(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (r rVar2 : this.f70682h) {
                    if (rVar2 == rVar) {
                        break;
                    }
                    if (rVar2.seekToUs(discontinuity) != discontinuity) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = discontinuity;
            } else if (discontinuity != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public void reevaluateBuffer(long j10) {
        this.f70683i.reevaluateBuffer(j10);
    }

    @Override // io.odeeo.internal.c0.r
    public long seekToUs(long j10) {
        long jSeekToUs = this.f70682h[0].seekToUs(j10);
        int i10 = 1;
        while (true) {
            r[] rVarArr = this.f70682h;
            if (i10 >= rVarArr.length) {
                return jSeekToUs;
            }
            if (rVarArr[i10].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    @Override // io.odeeo.internal.c0.r
    public long selectTracks(io.odeeo.internal.p0.d[] dVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j10) {
        int[] iArr = new int[dVarArr.length];
        int[] iArr2 = new int[dVarArr.length];
        for (int i10 = 0; i10 < dVarArr.length; i10++) {
            d0 d0Var = d0VarArr[i10];
            Integer num = d0Var == null ? null : this.f70677b.get(d0Var);
            iArr[i10] = num == null ? -1 : num.intValue();
            iArr2[i10] = -1;
            io.odeeo.internal.p0.d dVar = dVarArr[i10];
            if (dVar != null) {
                k0 trackGroup = dVar.getTrackGroup();
                int i11 = 0;
                while (true) {
                    r[] rVarArr = this.f70676a;
                    if (i11 >= rVarArr.length) {
                        break;
                    }
                    if (rVarArr[i11].getTrackGroups().indexOf(trackGroup) != -1) {
                        iArr2[i10] = i11;
                        break;
                    }
                    i11++;
                }
            }
        }
        this.f70677b.clear();
        int length = dVarArr.length;
        d0[] d0VarArr2 = new d0[length];
        d0[] d0VarArr3 = new d0[dVarArr.length];
        io.odeeo.internal.p0.d[] dVarArr2 = new io.odeeo.internal.p0.d[dVarArr.length];
        ArrayList arrayList = new ArrayList(this.f70676a.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.f70676a.length) {
            for (int i13 = 0; i13 < dVarArr.length; i13++) {
                d0VarArr3[i13] = iArr[i13] == i12 ? d0VarArr[i13] : null;
                dVarArr2[i13] = iArr2[i13] == i12 ? dVarArr[i13] : null;
            }
            int i14 = i12;
            ArrayList arrayList2 = arrayList;
            io.odeeo.internal.p0.d[] dVarArr3 = dVarArr2;
            long jSelectTracks = this.f70676a[i12].selectTracks(dVarArr2, zArr, d0VarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jSelectTracks;
            } else if (jSelectTracks != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < dVarArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    d0 d0Var2 = (d0) io.odeeo.internal.s0.a.checkNotNull(d0VarArr3[i15]);
                    d0VarArr2[i15] = d0VarArr3[i15];
                    this.f70677b.put(d0Var2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    io.odeeo.internal.s0.a.checkState(d0VarArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList2.add(this.f70676a[i14]);
            }
            i12 = i14 + 1;
            arrayList = arrayList2;
            dVarArr2 = dVarArr3;
        }
        System.arraycopy(d0VarArr2, 0, d0VarArr, 0, length);
        r[] rVarArr2 = (r[]) arrayList.toArray(new r[0]);
        this.f70682h = rVarArr2;
        this.f70683i = this.f70678c.createCompositeSequenceableLoader(rVarArr2);
        return j11;
    }

    @Override // io.odeeo.internal.c0.r.a, io.odeeo.internal.c0.e0.a
    public void onContinueLoadingRequested(r rVar) {
        ((r.a) io.odeeo.internal.s0.a.checkNotNull(this.f70680f)).onContinueLoadingRequested(this);
    }
}
