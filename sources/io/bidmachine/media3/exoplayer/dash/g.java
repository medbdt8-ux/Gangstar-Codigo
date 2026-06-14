package io.bidmachine.media3.exoplayer.dash;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.extractor.a f59080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f59081b;

    public g(io.bidmachine.media3.extractor.a aVar, long j10) {
        this.f59080a = aVar;
        this.f59081b = j10;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getAvailableSegmentCount(long j10, long j11) {
        return this.f59080a.f61593a;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getDurationUs(long j10, long j11) {
        return this.f59080a.f61596d[(int) j10];
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getFirstAvailableSegmentNum(long j10, long j11) {
        return 0L;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getFirstSegmentNum() {
        return 0L;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getNextSegmentAvailableTimeUs(long j10, long j11) {
        return -9223372036854775807L;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getSegmentCount(long j10) {
        return this.f59080a.f61593a;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getSegmentNum(long j10, long j11) {
        return this.f59080a.getChunkIndex(j10 + this.f59081b);
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public s7.h getSegmentUrl(long j10) {
        return new s7.h(null, this.f59080a.f61595c[(int) j10], r0.f61594b[r8]);
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getTimeUs(long j10) {
        return this.f59080a.f61597e[(int) j10] - this.f59081b;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public boolean isExplicit() {
        return true;
    }
}
