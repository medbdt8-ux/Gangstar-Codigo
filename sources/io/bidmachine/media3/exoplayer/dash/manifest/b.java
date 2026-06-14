package io.bidmachine.media3.exoplayer.dash.manifest;

import io.bidmachine.media3.exoplayer.dash.f;
import s7.h;

/* JADX INFO: loaded from: classes9.dex */
final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f59183a;

    public b(h hVar) {
        this.f59183a = hVar;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getAvailableSegmentCount(long j10, long j11) {
        return 1L;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getDurationUs(long j10, long j11) {
        return j11;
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
        return 1L;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getSegmentNum(long j10, long j11) {
        return 0L;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public h getSegmentUrl(long j10) {
        return this.f59183a;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public long getTimeUs(long j10) {
        return 0L;
    }

    @Override // io.bidmachine.media3.exoplayer.dash.f
    public boolean isExplicit() {
        return true;
    }
}
