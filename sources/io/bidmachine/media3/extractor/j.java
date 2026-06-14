package io.bidmachine.media3.extractor;

import e8.o;
import io.bidmachine.media3.extractor.h;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f61719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f61720b;

    public j(long j10) {
        this(j10, 0L);
    }

    @Override // io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61719a;
    }

    @Override // io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        return new h.a(new o(j10, this.f61720b));
    }

    @Override // io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return true;
    }

    public j(long j10, long j11) {
        this.f61719a = j10;
        this.f61720b = j11;
    }
}
