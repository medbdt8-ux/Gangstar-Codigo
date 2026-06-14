package io.bidmachine.media3.extractor;

import io.bidmachine.media3.extractor.h;

/* JADX INFO: loaded from: classes9.dex */
public class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f61673a;

    public f(h hVar) {
        this.f61673a = hVar;
    }

    @Override // io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61673a.getDurationUs();
    }

    @Override // io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        return this.f61673a.getSeekPoints(j10);
    }

    @Override // io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return this.f61673a.isSeekable();
    }
}
