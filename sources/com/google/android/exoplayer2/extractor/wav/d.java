package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Util;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f22890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f22893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f22894e;

    public d(c cVar, int i10, long j10, long j11) {
        this.f22890a = cVar;
        this.f22891b = i10;
        this.f22892c = j10;
        long j12 = (j11 - j10) / ((long) cVar.f22887e);
        this.f22893d = j12;
        this.f22894e = a(j12);
    }

    private long a(long j10) {
        return Util.scaleLargeTimestamp(j10 * ((long) this.f22891b), 1000000L, this.f22890a.f22885c);
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f22894e;
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        long jConstrainValue = Util.constrainValue((((long) this.f22890a.f22885c) * j10) / (((long) this.f22891b) * 1000000), 0L, this.f22893d - 1);
        long j11 = this.f22892c + (((long) this.f22890a.f22887e) * jConstrainValue);
        long jA = a(jConstrainValue);
        o oVar = new o(jA, j11);
        if (jA >= j10 || jConstrainValue == this.f22893d - 1) {
            return new g.a(oVar);
        }
        long j12 = jConstrainValue + 1;
        return new g.a(oVar, new o(a(j12), this.f22892c + (((long) this.f22890a.f22887e) * j12)));
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return true;
    }
}
