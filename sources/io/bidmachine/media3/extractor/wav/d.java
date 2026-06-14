package io.bidmachine.media3.extractor.wav;

import e8.o;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.h;

/* JADX INFO: loaded from: classes9.dex */
final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f62916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f62917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f62918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f62919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f62920e;

    public d(c cVar, int i10, long j10, long j11) {
        this.f62916a = cVar;
        this.f62917b = i10;
        this.f62918c = j10;
        long j12 = (j11 - j10) / ((long) cVar.f62913e);
        this.f62919d = j12;
        this.f62920e = a(j12);
    }

    private long a(long j10) {
        return Util.scaleLargeTimestamp(j10 * ((long) this.f62917b), 1000000L, this.f62916a.f62911c);
    }

    @Override // io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f62920e;
    }

    @Override // io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        long jConstrainValue = Util.constrainValue((((long) this.f62916a.f62911c) * j10) / (((long) this.f62917b) * 1000000), 0L, this.f62919d - 1);
        long j11 = this.f62918c + (((long) this.f62916a.f62913e) * jConstrainValue);
        long jA = a(jConstrainValue);
        o oVar = new o(jA, j11);
        if (jA >= j10 || jConstrainValue == this.f62919d - 1) {
            return new h.a(oVar);
        }
        long j12 = jConstrainValue + 1;
        return new h.a(oVar, new o(a(j12), this.f62918c + (((long) this.f62916a.f62913e) * j12)));
    }

    @Override // io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return true;
    }
}
