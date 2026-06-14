package io.bidmachine.media3.extractor;

import e8.o;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.p;
import io.bidmachine.media3.extractor.h;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f61705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f61706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f61707c;

    public g(long[] jArr, long[] jArr2, long j10) {
        Assertions.checkArgument(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f61705a = new p(length);
            this.f61706b = new p(length);
        } else {
            int i10 = length + 1;
            p pVar = new p(i10);
            this.f61705a = pVar;
            p pVar2 = new p(i10);
            this.f61706b = pVar2;
            pVar.add(0L);
            pVar2.add(0L);
        }
        this.f61705a.addAll(jArr);
        this.f61706b.addAll(jArr2);
        this.f61707c = j10;
    }

    public void addSeekPoint(long j10, long j11) {
        if (this.f61706b.size() == 0 && j10 > 0) {
            this.f61705a.add(0L);
            this.f61706b.add(0L);
        }
        this.f61705a.add(j11);
        this.f61706b.add(j10);
    }

    @Override // io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61707c;
    }

    @Override // io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        if (this.f61706b.size() == 0) {
            return new h.a(o.f54618c);
        }
        int iBinarySearchFloor = Util.binarySearchFloor(this.f61706b, j10, true, true);
        o oVar = new o(this.f61706b.get(iBinarySearchFloor), this.f61705a.get(iBinarySearchFloor));
        if (oVar.f54619a == j10 || iBinarySearchFloor == this.f61706b.size() - 1) {
            return new h.a(oVar);
        }
        int i10 = iBinarySearchFloor + 1;
        return new h.a(oVar, new o(this.f61706b.get(i10), this.f61705a.get(i10)));
    }

    public long getTimeUs(long j10) {
        if (this.f61706b.size() == 0) {
            return -9223372036854775807L;
        }
        return this.f61706b.get(Util.binarySearchFloor(this.f61705a, j10, true, true));
    }

    @Override // io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return this.f61706b.size() > 0;
    }

    public boolean isTimeUsInIndex(long j10, long j11) {
        if (this.f61706b.size() == 0) {
            return false;
        }
        p pVar = this.f61706b;
        return j10 - pVar.get(pVar.size() - 1) < j11;
    }

    public void setDurationUs(long j10) {
        this.f61707c = j10;
    }
}
