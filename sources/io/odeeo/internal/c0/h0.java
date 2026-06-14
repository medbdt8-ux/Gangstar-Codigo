package io.odeeo.internal.c0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.r;
import io.odeeo.internal.c0.u;
import io.odeeo.internal.d.t0;
import io.odeeo.internal.r0.i;
import io.odeeo.internal.r0.v;
import io.odeeo.internal.r0.w;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class h0 implements r, w.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.r0.m f70550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.a f70551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.r0.b0 f70552c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.r0.v f70553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u.a f70554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l0 f70555g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f70557i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.odeeo.internal.d.t f70559k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f70560l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f70561m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f70562n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f70563o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<b> f70556h = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.odeeo.internal.r0.w f70558j = new io.odeeo.internal.r0.w("SingleSampleMediaPeriod");

    public final class b implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f70564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f70565b;

        public b() {
        }

        public final void a() {
            if (this.f70565b) {
                return;
            }
            h0.this.f70554f.downstreamFormatChanged(io.odeeo.internal.s0.t.getTrackType(h0.this.f70559k.f71248l), h0.this.f70559k, 0, null, 0L);
            this.f70565b = true;
        }

        @Override // io.odeeo.internal.c0.d0
        public boolean isReady() {
            return h0.this.f70561m;
        }

        @Override // io.odeeo.internal.c0.d0
        public void maybeThrowError() throws IOException {
            h0 h0Var = h0.this;
            if (h0Var.f70560l) {
                return;
            }
            h0Var.f70558j.maybeThrowError();
        }

        @Override // io.odeeo.internal.c0.d0
        public int readData(io.odeeo.internal.d.u uVar, io.odeeo.internal.g.g gVar, int i10) {
            a();
            h0 h0Var = h0.this;
            boolean z10 = h0Var.f70561m;
            if (z10 && h0Var.f70562n == null) {
                this.f70564a = 2;
            }
            int i11 = this.f70564a;
            if (i11 == 2) {
                gVar.addFlag(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                uVar.f71297b = h0Var.f70559k;
                this.f70564a = 1;
                return -5;
            }
            if (!z10) {
                return -3;
            }
            io.odeeo.internal.s0.a.checkNotNull(h0Var.f70562n);
            gVar.addFlag(1);
            gVar.f72048e = 0L;
            if ((i10 & 4) == 0) {
                gVar.ensureSpaceForWrite(h0.this.f70563o);
                ByteBuffer byteBuffer = gVar.f72046c;
                h0 h0Var2 = h0.this;
                byteBuffer.put(h0Var2.f70562n, 0, h0Var2.f70563o);
            }
            if ((i10 & 1) == 0) {
                this.f70564a = 2;
            }
            return -4;
        }

        public void reset() {
            if (this.f70564a == 2) {
                this.f70564a = 1;
            }
        }

        @Override // io.odeeo.internal.c0.d0
        public int skipData(long j10) {
            a();
            if (j10 <= 0 || this.f70564a == 2) {
                return 0;
            }
            this.f70564a = 2;
            return 1;
        }
    }

    public static final class c implements w.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f70567a = n.getNewId();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.r0.m f70568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.r0.a0 f70569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public byte[] f70570d;

        public c(io.odeeo.internal.r0.m mVar, io.odeeo.internal.r0.i iVar) {
            this.f70568b = mVar;
            this.f70569c = new io.odeeo.internal.r0.a0(iVar);
        }

        @Override // io.odeeo.internal.r0.w.e
        public void cancelLoad() {
        }

        @Override // io.odeeo.internal.r0.w.e
        public void load() throws IOException {
            this.f70569c.resetBytesRead();
            try {
                this.f70569c.open(this.f70568b);
                int i10 = 0;
                while (i10 != -1) {
                    int bytesRead = (int) this.f70569c.getBytesRead();
                    byte[] bArr = this.f70570d;
                    if (bArr == null) {
                        this.f70570d = new byte[1024];
                    } else if (bytesRead == bArr.length) {
                        this.f70570d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    io.odeeo.internal.r0.a0 a0Var = this.f70569c;
                    byte[] bArr2 = this.f70570d;
                    i10 = a0Var.read(bArr2, bytesRead, bArr2.length - bytesRead);
                }
                io.odeeo.internal.r0.l.closeQuietly(this.f70569c);
            } catch (Throwable th) {
                io.odeeo.internal.r0.l.closeQuietly(this.f70569c);
                throw th;
            }
        }
    }

    public h0(io.odeeo.internal.r0.m mVar, i.a aVar, @Nullable io.odeeo.internal.r0.b0 b0Var, io.odeeo.internal.d.t tVar, long j10, io.odeeo.internal.r0.v vVar, u.a aVar2, boolean z10) {
        this.f70550a = mVar;
        this.f70551b = aVar;
        this.f70552c = b0Var;
        this.f70559k = tVar;
        this.f70557i = j10;
        this.f70553e = vVar;
        this.f70554f = aVar2;
        this.f70560l = z10;
        this.f70555g = new l0(new k0(tVar));
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean continueLoading(long j10) {
        if (this.f70561m || this.f70558j.isLoading() || this.f70558j.hasFatalError()) {
            return false;
        }
        io.odeeo.internal.r0.i iVarCreateDataSource = this.f70551b.createDataSource();
        io.odeeo.internal.r0.b0 b0Var = this.f70552c;
        if (b0Var != null) {
            iVarCreateDataSource.addTransferListener(b0Var);
        }
        c cVar = new c(this.f70550a, iVarCreateDataSource);
        this.f70554f.loadStarted(new n(cVar.f70567a, this.f70550a, this.f70558j.startLoading(cVar, this, this.f70553e.getMinimumLoadableRetryCount(1))), 1, -1, this.f70559k, 0, null, 0L, this.f70557i);
        return true;
    }

    @Override // io.odeeo.internal.c0.r
    public void discardBuffer(long j10, boolean z10) {
    }

    @Override // io.odeeo.internal.c0.r
    public long getAdjustedSeekPositionUs(long j10, t0 t0Var) {
        return j10;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getBufferedPositionUs() {
        return this.f70561m ? Long.MIN_VALUE : 0L;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getNextLoadPositionUs() {
        return (this.f70561m || this.f70558j.isLoading()) ? Long.MIN_VALUE : 0L;
    }

    @Override // io.odeeo.internal.c0.r
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.odeeo.internal.c0.r
    public l0 getTrackGroups() {
        return this.f70555g;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean isLoading() {
        return this.f70558j.isLoading();
    }

    @Override // io.odeeo.internal.c0.r
    public void maybeThrowPrepareError() {
    }

    @Override // io.odeeo.internal.c0.r
    public void prepare(r.a aVar, long j10) {
        aVar.onPrepared(this);
    }

    @Override // io.odeeo.internal.c0.r
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public void reevaluateBuffer(long j10) {
    }

    public void release() {
        this.f70558j.release();
    }

    @Override // io.odeeo.internal.c0.r
    public long seekToUs(long j10) {
        for (int i10 = 0; i10 < this.f70556h.size(); i10++) {
            this.f70556h.get(i10).reset();
        }
        return j10;
    }

    @Override // io.odeeo.internal.c0.r
    public long selectTracks(io.odeeo.internal.p0.d[] dVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < dVarArr.length; i10++) {
            d0 d0Var = d0VarArr[i10];
            if (d0Var != null && (dVarArr[i10] == null || !zArr[i10])) {
                this.f70556h.remove(d0Var);
                d0VarArr[i10] = null;
            }
            if (d0VarArr[i10] == null && dVarArr[i10] != null) {
                b bVar = new b();
                this.f70556h.add(bVar);
                d0VarArr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // io.odeeo.internal.r0.w.b
    public void onLoadCanceled(c cVar, long j10, long j11, boolean z10) {
        io.odeeo.internal.r0.a0 a0Var = cVar.f70569c;
        n nVar = new n(cVar.f70567a, cVar.f70568b, a0Var.getLastOpenedUri(), a0Var.getLastResponseHeaders(), j10, j11, a0Var.getBytesRead());
        this.f70553e.onLoadTaskConcluded(cVar.f70567a);
        this.f70554f.loadCanceled(nVar, 1, -1, null, 0, null, 0L, this.f70557i);
    }

    @Override // io.odeeo.internal.r0.w.b
    public void onLoadCompleted(c cVar, long j10, long j11) {
        this.f70563o = (int) cVar.f70569c.getBytesRead();
        this.f70562n = (byte[]) io.odeeo.internal.s0.a.checkNotNull(cVar.f70570d);
        this.f70561m = true;
        io.odeeo.internal.r0.a0 a0Var = cVar.f70569c;
        n nVar = new n(cVar.f70567a, cVar.f70568b, a0Var.getLastOpenedUri(), a0Var.getLastResponseHeaders(), j10, j11, this.f70563o);
        this.f70553e.onLoadTaskConcluded(cVar.f70567a);
        this.f70554f.loadCompleted(nVar, 1, -1, this.f70559k, 0, null, 0L, this.f70557i);
    }

    @Override // io.odeeo.internal.r0.w.b
    public w.c onLoadError(c cVar, long j10, long j11, IOException iOException, int i10) {
        w.c cVarCreateRetryAction;
        io.odeeo.internal.r0.a0 a0Var = cVar.f70569c;
        n nVar = new n(cVar.f70567a, cVar.f70568b, a0Var.getLastOpenedUri(), a0Var.getLastResponseHeaders(), j10, j11, a0Var.getBytesRead());
        long retryDelayMsFor = this.f70553e.getRetryDelayMsFor(new v.c(nVar, new q(1, -1, this.f70559k, 0, null, 0L, io.odeeo.internal.s0.g0.usToMs(this.f70557i)), iOException, i10));
        boolean z10 = retryDelayMsFor == -9223372036854775807L || i10 >= this.f70553e.getMinimumLoadableRetryCount(1);
        if (this.f70560l && z10) {
            io.odeeo.internal.s0.p.w("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f70561m = true;
            cVarCreateRetryAction = io.odeeo.internal.r0.w.f74762f;
        } else {
            cVarCreateRetryAction = retryDelayMsFor != -9223372036854775807L ? io.odeeo.internal.r0.w.createRetryAction(false, retryDelayMsFor) : io.odeeo.internal.r0.w.f74763g;
        }
        w.c cVar2 = cVarCreateRetryAction;
        boolean zIsRetry = cVar2.isRetry();
        this.f70554f.loadError(nVar, 1, -1, this.f70559k, 0, null, 0L, this.f70557i, iOException, !zIsRetry);
        if (!zIsRetry) {
            this.f70553e.onLoadTaskConcluded(cVar.f70567a);
        }
        return cVar2;
    }
}
