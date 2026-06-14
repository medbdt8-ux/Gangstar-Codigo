package io.bidmachine.media3.extractor.jpeg;

import e8.f;
import e8.j;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
final class d extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f61741b;

    public d(f fVar, long j10) {
        super(fVar);
        Assertions.checkArgument(fVar.getPosition() >= j10);
        this.f61741b = j10;
    }

    @Override // e8.j, e8.f
    public long getLength() {
        return super.getLength() - this.f61741b;
    }

    @Override // e8.j, e8.f
    public long getPeekPosition() {
        return super.getPeekPosition() - this.f61741b;
    }

    @Override // e8.j, e8.f
    public long getPosition() {
        return super.getPosition() - this.f61741b;
    }

    @Override // e8.j, e8.f
    public <E extends Throwable> void setRetryPosition(long j10, E e10) throws Throwable {
        super.setRetryPosition(j10 + this.f61741b, e10);
    }
}
