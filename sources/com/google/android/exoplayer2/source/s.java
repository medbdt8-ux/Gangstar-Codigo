package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.k3;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements u, u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w.b f23869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f23870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f3.b f23871c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w f23872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u f23873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u.a f23874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f23875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f23876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f23877j = -9223372036854775807L;

    public interface a {
        void a(w.b bVar, IOException iOException);

        void b(w.b bVar);
    }

    public s(w.b bVar, f3.b bVar2, long j10) {
        this.f23869a = bVar;
        this.f23871c = bVar2;
        this.f23870b = j10;
    }

    private long a(long j10) {
        long j11 = this.f23877j;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean continueLoading(long j10) {
        u uVar = this.f23873f;
        return uVar != null && uVar.continueLoading(j10);
    }

    public void createPeriod(w.b bVar) {
        long jA = a(this.f23870b);
        u uVarCreatePeriod = ((w) Assertions.checkNotNull(this.f23872e)).createPeriod(bVar, this.f23871c, jA);
        this.f23873f = uVarCreatePeriod;
        if (this.f23874g != null) {
            uVarCreatePeriod.prepare(this, jA);
        }
    }

    @Override // com.google.android.exoplayer2.source.u
    public void discardBuffer(long j10, boolean z10) {
        ((u) Util.castNonNull(this.f23873f)).discardBuffer(j10, z10);
    }

    @Override // com.google.android.exoplayer2.source.u
    public long getAdjustedSeekPositionUs(long j10, k3 k3Var) {
        return ((u) Util.castNonNull(this.f23873f)).getAdjustedSeekPositionUs(j10, k3Var);
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getBufferedPositionUs() {
        return ((u) Util.castNonNull(this.f23873f)).getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public long getNextLoadPositionUs() {
        return ((u) Util.castNonNull(this.f23873f)).getNextLoadPositionUs();
    }

    public long getPreparePositionOverrideUs() {
        return this.f23877j;
    }

    public long getPreparePositionUs() {
        return this.f23870b;
    }

    @Override // com.google.android.exoplayer2.source.u
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // com.google.android.exoplayer2.source.u
    public b1 getTrackGroups() {
        return ((u) Util.castNonNull(this.f23873f)).getTrackGroups();
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public boolean isLoading() {
        u uVar = this.f23873f;
        return uVar != null && uVar.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.u
    public void maybeThrowPrepareError() throws IOException {
        try {
            u uVar = this.f23873f;
            if (uVar != null) {
                uVar.maybeThrowPrepareError();
            } else {
                w wVar = this.f23872e;
                if (wVar != null) {
                    wVar.maybeThrowSourceInfoRefreshError();
                }
            }
        } catch (IOException e10) {
            a aVar = this.f23875h;
            if (aVar == null) {
                throw e10;
            }
            if (this.f23876i) {
                return;
            }
            this.f23876i = true;
            aVar.a(this.f23869a, e10);
        }
    }

    @Override // com.google.android.exoplayer2.source.u.a
    public void onPrepared(u uVar) {
        ((u.a) Util.castNonNull(this.f23874g)).onPrepared(this);
        a aVar = this.f23875h;
        if (aVar != null) {
            aVar.b(this.f23869a);
        }
    }

    public void overridePreparePositionUs(long j10) {
        this.f23877j = j10;
    }

    @Override // com.google.android.exoplayer2.source.u
    public void prepare(u.a aVar, long j10) {
        this.f23874g = aVar;
        u uVar = this.f23873f;
        if (uVar != null) {
            uVar.prepare(this, a(this.f23870b));
        }
    }

    @Override // com.google.android.exoplayer2.source.u
    public long readDiscontinuity() {
        return ((u) Util.castNonNull(this.f23873f)).readDiscontinuity();
    }

    @Override // com.google.android.exoplayer2.source.u, com.google.android.exoplayer2.source.r0
    public void reevaluateBuffer(long j10) {
        ((u) Util.castNonNull(this.f23873f)).reevaluateBuffer(j10);
    }

    public void releasePeriod() {
        if (this.f23873f != null) {
            ((w) Assertions.checkNotNull(this.f23872e)).releasePeriod(this.f23873f);
        }
    }

    @Override // com.google.android.exoplayer2.source.u
    public long seekToUs(long j10) {
        return ((u) Util.castNonNull(this.f23873f)).seekToUs(j10);
    }

    @Override // com.google.android.exoplayer2.source.u
    public long selectTracks(com.google.android.exoplayer2.trackselection.q[] qVarArr, boolean[] zArr, q0[] q0VarArr, boolean[] zArr2, long j10) {
        long j11;
        long j12 = this.f23877j;
        if (j12 == -9223372036854775807L || j10 != this.f23870b) {
            j11 = j10;
        } else {
            this.f23877j = -9223372036854775807L;
            j11 = j12;
        }
        return ((u) Util.castNonNull(this.f23873f)).selectTracks(qVarArr, zArr, q0VarArr, zArr2, j11);
    }

    public void setMediaSource(w wVar) {
        Assertions.checkState(this.f23872e == null);
        this.f23872e = wVar;
    }

    public void setPrepareListener(a aVar) {
    }

    @Override // com.google.android.exoplayer2.source.u.a, com.google.android.exoplayer2.source.r0.a
    public void onContinueLoadingRequested(u uVar) {
        ((u.a) Util.castNonNull(this.f23874g)).onContinueLoadingRequested(this);
    }
}
