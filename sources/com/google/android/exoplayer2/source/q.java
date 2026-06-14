package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.s3;

/* JADX INFO: loaded from: classes5.dex */
public abstract class q extends s3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final s3 f23863c;

    public q(s3 s3Var) {
        this.f23863c = s3Var;
    }

    @Override // com.google.android.exoplayer2.s3
    public int getFirstWindowIndex(boolean z10) {
        return this.f23863c.getFirstWindowIndex(z10);
    }

    @Override // com.google.android.exoplayer2.s3
    public int getIndexOfPeriod(Object obj) {
        return this.f23863c.getIndexOfPeriod(obj);
    }

    @Override // com.google.android.exoplayer2.s3
    public int getLastWindowIndex(boolean z10) {
        return this.f23863c.getLastWindowIndex(z10);
    }

    @Override // com.google.android.exoplayer2.s3
    public int getNextWindowIndex(int i10, int i11, boolean z10) {
        return this.f23863c.getNextWindowIndex(i10, i11, z10);
    }

    @Override // com.google.android.exoplayer2.s3
    public s3.b getPeriod(int i10, s3.b bVar, boolean z10) {
        return this.f23863c.getPeriod(i10, bVar, z10);
    }

    @Override // com.google.android.exoplayer2.s3
    public int getPeriodCount() {
        return this.f23863c.getPeriodCount();
    }

    @Override // com.google.android.exoplayer2.s3
    public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
        return this.f23863c.getPreviousWindowIndex(i10, i11, z10);
    }

    @Override // com.google.android.exoplayer2.s3
    public Object getUidOfPeriod(int i10) {
        return this.f23863c.getUidOfPeriod(i10);
    }

    @Override // com.google.android.exoplayer2.s3
    public s3.d getWindow(int i10, s3.d dVar, long j10) {
        return this.f23863c.getWindow(i10, dVar, j10);
    }

    @Override // com.google.android.exoplayer2.s3
    public int getWindowCount() {
        return this.f23863c.getWindowCount();
    }
}
