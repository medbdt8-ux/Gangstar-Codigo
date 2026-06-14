package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.m;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f22225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f22226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f22227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f22228d;

    public b(long j10, long j11, long j12) {
        this.f22228d = j10;
        this.f22225a = j12;
        m mVar = new m();
        this.f22226b = mVar;
        m mVar2 = new m();
        this.f22227c = mVar2;
        mVar.add(0L);
        mVar2.add(j11);
    }

    void a(long j10) {
        this.f22228d = j10;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getDataEndPosition() {
        return this.f22225a;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f22228d;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        int iBinarySearchFloor = Util.binarySearchFloor(this.f22226b, j10, true, true);
        o oVar = new o(this.f22226b.get(iBinarySearchFloor), this.f22227c.get(iBinarySearchFloor));
        if (oVar.f79717a == j10 || iBinarySearchFloor == this.f22226b.size() - 1) {
            return new g.a(oVar);
        }
        int i10 = iBinarySearchFloor + 1;
        return new g.a(oVar, new o(this.f22226b.get(i10), this.f22227c.get(i10)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getTimeUs(long j10) {
        return this.f22226b.get(Util.binarySearchFloor(this.f22227c, j10, true, true));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f, com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return true;
    }

    public boolean isTimeUsInIndex(long j10) {
        m mVar = this.f22226b;
        return j10 - mVar.get(mVar.size() - 1) < 100000;
    }

    public void maybeAddSeekPoint(long j10, long j11) {
        if (isTimeUsInIndex(j10)) {
            return;
        }
        this.f22226b.add(j10);
        this.f22227c.add(j11);
    }
}
