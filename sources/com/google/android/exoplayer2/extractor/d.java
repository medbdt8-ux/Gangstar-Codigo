package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.e;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f22045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22046b;

    public d(e eVar, long j10) {
        this.f22045a = eVar;
        this.f22046b = j10;
    }

    private o a(long j10, long j11) {
        return new o((j10 * 1000000) / ((long) this.f22045a.f22051e), this.f22046b + j11);
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f22045a.getDurationUs();
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        Assertions.checkStateNotNull(this.f22045a.f22057k);
        e eVar = this.f22045a;
        e.a aVar = eVar.f22057k;
        long[] jArr = aVar.f22059a;
        long[] jArr2 = aVar.f22060b;
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, eVar.getSampleNumber(j10), true, false);
        o oVarA = a(iBinarySearchFloor == -1 ? 0L : jArr[iBinarySearchFloor], iBinarySearchFloor != -1 ? jArr2[iBinarySearchFloor] : 0L);
        if (oVarA.f79717a == j10 || iBinarySearchFloor == jArr.length - 1) {
            return new g.a(oVarA);
        }
        int i10 = iBinarySearchFloor + 1;
        return new g.a(oVarA, a(jArr[i10], jArr2[i10]));
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return true;
    }
}
