package io.bidmachine.media3.extractor;

import e8.o;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.e;
import io.bidmachine.media3.extractor.h;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f61657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f61658b;

    public d(e eVar, long j10) {
        this.f61657a = eVar;
        this.f61658b = j10;
    }

    private o a(long j10, long j11) {
        return new o((j10 * 1000000) / ((long) this.f61657a.f61663e), this.f61658b + j11);
    }

    @Override // io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61657a.getDurationUs();
    }

    @Override // io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        Assertions.checkStateNotNull(this.f61657a.f61669k);
        e eVar = this.f61657a;
        e.a aVar = eVar.f61669k;
        long[] jArr = aVar.f61671a;
        long[] jArr2 = aVar.f61672b;
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, eVar.getSampleNumber(j10), true, false);
        o oVarA = a(iBinarySearchFloor == -1 ? 0L : jArr[iBinarySearchFloor], iBinarySearchFloor != -1 ? jArr2[iBinarySearchFloor] : 0L);
        if (oVarA.f54619a == j10 || iBinarySearchFloor == jArr.length - 1) {
            return new h.a(oVarA);
        }
        int i10 = iBinarySearchFloor + 1;
        return new h.a(oVarA, a(jArr[i10], jArr2[i10]));
    }

    @Override // io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return true;
    }
}
