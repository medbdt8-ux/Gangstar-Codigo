package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.l3;
import io.bidmachine.media3.exoplayer.o4;
import io.bidmachine.media3.exoplayer.source.y;
import io.bidmachine.media3.exoplayer.source.z;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class w implements y, y.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z.b f60780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f60781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c8.b f60782c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z f60783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y f60784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private y.a f60785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f60786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f60787i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f60788j = -9223372036854775807L;

    public interface a {
        void a(z.b bVar);

        void b(z.b bVar, IOException iOException);
    }

    public w(z.b bVar, c8.b bVar2, long j10) {
        this.f60780a = bVar;
        this.f60782c = bVar2;
        this.f60781b = j10;
    }

    private long a(long j10) {
        long j11 = this.f60788j;
        return j11 != -9223372036854775807L ? j11 : j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean continueLoading(l3 l3Var) {
        y yVar = this.f60784f;
        return yVar != null && yVar.continueLoading(l3Var);
    }

    public void createPeriod(z.b bVar) {
        long jA = a(this.f60781b);
        y yVarCreatePeriod = ((z) Assertions.checkNotNull(this.f60783e)).createPeriod(bVar, this.f60782c, jA);
        this.f60784f = yVarCreatePeriod;
        if (this.f60785g != null) {
            yVarCreatePeriod.prepare(this, jA);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void discardBuffer(long j10, boolean z10) {
        ((y) Util.castNonNull(this.f60784f)).discardBuffer(j10, z10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long getAdjustedSeekPositionUs(long j10, o4 o4Var) {
        return ((y) Util.castNonNull(this.f60784f)).getAdjustedSeekPositionUs(j10, o4Var);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getBufferedPositionUs() {
        return ((y) Util.castNonNull(this.f60784f)).getBufferedPositionUs();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public long getNextLoadPositionUs() {
        return ((y) Util.castNonNull(this.f60784f)).getNextLoadPositionUs();
    }

    public long getPreparePositionOverrideUs() {
        return this.f60788j;
    }

    public long getPreparePositionUs() {
        return this.f60781b;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public /* bridge */ /* synthetic */ List getStreamKeys(List list) {
        return super.getStreamKeys(list);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public TrackGroupArray getTrackGroups() {
        return ((y) Util.castNonNull(this.f60784f)).getTrackGroups();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public boolean isLoading() {
        y yVar = this.f60784f;
        return yVar != null && yVar.isLoading();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void maybeThrowPrepareError() throws IOException {
        try {
            y yVar = this.f60784f;
            if (yVar != null) {
                yVar.maybeThrowPrepareError();
            } else {
                z zVar = this.f60783e;
                if (zVar != null) {
                    zVar.maybeThrowSourceInfoRefreshError();
                }
            }
        } catch (IOException e10) {
            a aVar = this.f60786h;
            if (aVar == null) {
                throw e10;
            }
            if (this.f60787i) {
                return;
            }
            this.f60787i = true;
            aVar.b(this.f60780a, e10);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a
    public void onPrepared(y yVar) {
        ((y.a) Util.castNonNull(this.f60785g)).onPrepared(this);
        a aVar = this.f60786h;
        if (aVar != null) {
            aVar.a(this.f60780a);
        }
    }

    public void overridePreparePositionUs(long j10) {
        this.f60788j = j10;
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public void prepare(y.a aVar, long j10) {
        this.f60785g = aVar;
        y yVar = this.f60784f;
        if (yVar != null) {
            yVar.prepare(this, a(this.f60781b));
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long readDiscontinuity() {
        return ((y) Util.castNonNull(this.f60784f)).readDiscontinuity();
    }

    @Override // io.bidmachine.media3.exoplayer.source.y, io.bidmachine.media3.exoplayer.source.x0
    public void reevaluateBuffer(long j10) {
        ((y) Util.castNonNull(this.f60784f)).reevaluateBuffer(j10);
    }

    public void releasePeriod() {
        if (this.f60784f != null) {
            ((z) Assertions.checkNotNull(this.f60783e)).releasePeriod(this.f60784f);
        }
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long seekToUs(long j10) {
        return ((y) Util.castNonNull(this.f60784f)).seekToUs(j10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.y
    public long selectTracks(io.bidmachine.media3.exoplayer.trackselection.t[] tVarArr, boolean[] zArr, w0[] w0VarArr, boolean[] zArr2, long j10) {
        long j11 = this.f60788j;
        long j12 = (j11 == -9223372036854775807L || j10 != this.f60781b) ? j10 : j11;
        this.f60788j = -9223372036854775807L;
        return ((y) Util.castNonNull(this.f60784f)).selectTracks(tVarArr, zArr, w0VarArr, zArr2, j12);
    }

    public void setMediaSource(z zVar) {
        Assertions.checkState(this.f60783e == null);
        this.f60783e = zVar;
    }

    public void setPrepareListener(a aVar) {
    }

    @Override // io.bidmachine.media3.exoplayer.source.y.a, io.bidmachine.media3.exoplayer.source.x0.a
    public void onContinueLoadingRequested(y yVar) {
        ((y.a) Util.castNonNull(this.f60785g)).onContinueLoadingRequested(this);
    }
}
