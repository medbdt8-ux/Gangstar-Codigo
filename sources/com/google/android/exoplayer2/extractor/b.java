package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.g;
import l2.o;

/* JADX INFO: loaded from: classes5.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f22037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f22040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f22041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f22042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f22043g;

    public b(long j10, long j11, int i10, int i11) {
        this(j10, j11, i10, i11, false);
    }

    private long a(long j10) {
        long j11 = (j10 * ((long) this.f22041e)) / 8000000;
        int i10 = this.f22039c;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.f22040d;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.f22038b + Math.max(jMin, 0L);
    }

    private static long b(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public long getDurationUs() {
        return this.f22042f;
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public g.a getSeekPoints(long j10) {
        if (this.f22040d == -1 && !this.f22043g) {
            return new g.a(new o(0L, this.f22038b));
        }
        long jA = a(j10);
        long timeUsAtPosition = getTimeUsAtPosition(jA);
        o oVar = new o(timeUsAtPosition, jA);
        if (this.f22040d != -1 && timeUsAtPosition < j10) {
            int i10 = this.f22039c;
            if (((long) i10) + jA < this.f22037a) {
                long j11 = jA + ((long) i10);
                return new g.a(oVar, new o(getTimeUsAtPosition(j11), j11));
            }
        }
        return new g.a(oVar);
    }

    public long getTimeUsAtPosition(long j10) {
        return b(j10, this.f22038b, this.f22041e);
    }

    @Override // com.google.android.exoplayer2.extractor.g
    public boolean isSeekable() {
        return this.f22040d != -1 || this.f22043g;
    }

    public b(long j10, long j11, int i10, int i11, boolean z10) {
        this.f22037a = j10;
        this.f22038b = j11;
        this.f22039c = i11 == -1 ? 1 : i11;
        this.f22041e = i10;
        this.f22043g = z10;
        if (j10 == -1) {
            this.f22040d = -1L;
            this.f22042f = -9223372036854775807L;
        } else {
            this.f22040d = j10 - j11;
            this.f22042f = b(j10, j11, i10);
        }
    }
}
