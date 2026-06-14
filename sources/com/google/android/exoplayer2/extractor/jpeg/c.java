package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.util.Assertions;
import l2.g;
import l2.k;

/* JADX INFO: loaded from: classes5.dex */
final class c extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22130b;

    public c(g gVar, long j10) {
        super(gVar);
        Assertions.checkArgument(gVar.getPosition() >= j10);
        this.f22130b = j10;
    }

    @Override // l2.k, l2.g
    public long getLength() {
        return super.getLength() - this.f22130b;
    }

    @Override // l2.k, l2.g
    public long getPeekPosition() {
        return super.getPeekPosition() - this.f22130b;
    }

    @Override // l2.k, l2.g
    public long getPosition() {
        return super.getPosition() - this.f22130b;
    }

    @Override // l2.k, l2.g
    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        super.setRetryPosition(j10 + this.f22130b, e10);
    }
}
