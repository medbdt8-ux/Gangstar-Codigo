package io.odeeo.internal.c0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.r;
import io.odeeo.internal.c0.t;
import io.odeeo.internal.d.t0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class o implements r, r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t.a f70635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f70636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.r0.b f70637c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public t f70638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f70639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public r.a f70640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public a f70641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f70642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f70643j = -9223372036854775807L;

    public interface a {
        void onPrepareComplete(t.a aVar);

        void onPrepareError(t.a aVar, IOException iOException);
    }

    public o(t.a aVar, io.odeeo.internal.r0.b bVar, long j10) {
        this.f70635a = aVar;
        this.f70637c = bVar;
        this.f70636b = j10;
    }

    public final long a(long j10) {
        long j11 = this.f70643j;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean continueLoading(long j10) {
        r rVar = this.f70639f;
        return rVar != null && rVar.continueLoading(j10);
    }

    public void createPeriod(t.a aVar) {
        long jA = a(this.f70636b);
        r rVarCreatePeriod = ((t) io.odeeo.internal.s0.a.checkNotNull(this.f70638e)).createPeriod(aVar, this.f70637c, jA);
        this.f70639f = rVarCreatePeriod;
        if (this.f70640g != null) {
            rVarCreatePeriod.prepare(this, jA);
        }
    }

    @Override // io.odeeo.internal.c0.r
    public void discardBuffer(long j10, boolean z10) {
        ((r) io.odeeo.internal.s0.g0.castNonNull(this.f70639f)).discardBuffer(j10, z10);
    }

    @Override // io.odeeo.internal.c0.r
    public long getAdjustedSeekPositionUs(long j10, t0 t0Var) {
        return ((r) io.odeeo.internal.s0.g0.castNonNull(this.f70639f)).getAdjustedSeekPositionUs(j10, t0Var);
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getBufferedPositionUs() {
        return ((r) io.odeeo.internal.s0.g0.castNonNull(this.f70639f)).getBufferedPositionUs();
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public long getNextLoadPositionUs() {
        return ((r) io.odeeo.internal.s0.g0.castNonNull(this.f70639f)).getNextLoadPositionUs();
    }

    public long getPreparePositionOverrideUs() {
        return this.f70643j;
    }

    public long getPreparePositionUs() {
        return this.f70636b;
    }

    @Override // io.odeeo.internal.c0.r
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.odeeo.internal.c0.r
    public l0 getTrackGroups() {
        return ((r) io.odeeo.internal.s0.g0.castNonNull(this.f70639f)).getTrackGroups();
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public boolean isLoading() {
        r rVar = this.f70639f;
        return rVar != null && rVar.isLoading();
    }

    @Override // io.odeeo.internal.c0.r
    public void maybeThrowPrepareError() throws IOException {
        try {
            r rVar = this.f70639f;
            if (rVar != null) {
                rVar.maybeThrowPrepareError();
            } else {
                t tVar = this.f70638e;
                if (tVar != null) {
                    tVar.maybeThrowSourceInfoRefreshError();
                }
            }
        } catch (IOException e10) {
            a aVar = this.f70641h;
            if (aVar == null) {
                throw e10;
            }
            if (this.f70642i) {
                return;
            }
            this.f70642i = true;
            aVar.onPrepareError(this.f70635a, e10);
        }
    }

    @Override // io.odeeo.internal.c0.r.a
    public void onPrepared(r rVar) {
        ((r.a) io.odeeo.internal.s0.g0.castNonNull(this.f70640g)).onPrepared(this);
        a aVar = this.f70641h;
        if (aVar != null) {
            aVar.onPrepareComplete(this.f70635a);
        }
    }

    public void overridePreparePositionUs(long j10) {
        this.f70643j = j10;
    }

    @Override // io.odeeo.internal.c0.r
    public void prepare(r.a aVar, long j10) {
        this.f70640g = aVar;
        r rVar = this.f70639f;
        if (rVar != null) {
            rVar.prepare(this, a(this.f70636b));
        }
    }

    @Override // io.odeeo.internal.c0.r
    public long readDiscontinuity() {
        return ((r) io.odeeo.internal.s0.g0.castNonNull(this.f70639f)).readDiscontinuity();
    }

    @Override // io.odeeo.internal.c0.r, io.odeeo.internal.c0.e0
    public void reevaluateBuffer(long j10) {
        ((r) io.odeeo.internal.s0.g0.castNonNull(this.f70639f)).reevaluateBuffer(j10);
    }

    public void releasePeriod() {
        if (this.f70639f != null) {
            ((t) io.odeeo.internal.s0.a.checkNotNull(this.f70638e)).releasePeriod(this.f70639f);
        }
    }

    @Override // io.odeeo.internal.c0.r
    public long seekToUs(long j10) {
        return ((r) io.odeeo.internal.s0.g0.castNonNull(this.f70639f)).seekToUs(j10);
    }

    @Override // io.odeeo.internal.c0.r
    public long selectTracks(io.odeeo.internal.p0.d[] dVarArr, boolean[] zArr, d0[] d0VarArr, boolean[] zArr2, long j10) {
        long j11;
        long j12 = this.f70643j;
        if (j12 == -9223372036854775807L || j10 != this.f70636b) {
            j11 = j10;
        } else {
            this.f70643j = -9223372036854775807L;
            j11 = j12;
        }
        return ((r) io.odeeo.internal.s0.g0.castNonNull(this.f70639f)).selectTracks(dVarArr, zArr, d0VarArr, zArr2, j11);
    }

    public void setMediaSource(t tVar) {
        io.odeeo.internal.s0.a.checkState(this.f70638e == null);
        this.f70638e = tVar;
    }

    public void setPrepareListener(a aVar) {
        this.f70641h = aVar;
    }

    @Override // io.odeeo.internal.c0.r.a, io.odeeo.internal.c0.e0.a
    public void onContinueLoadingRequested(r rVar) {
        ((r.a) io.odeeo.internal.s0.g0.castNonNull(this.f70640g)).onContinueLoadingRequested(this);
    }
}
