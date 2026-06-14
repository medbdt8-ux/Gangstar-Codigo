package io.bidmachine.media3.extractor;

import e8.o;
import io.bidmachine.media3.extractor.h;

/* JADX INFO: loaded from: classes9.dex */
public class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f61649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f61650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f61651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f61652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f61653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f61654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f61655g;

    public b(long j10, long j11, int i10, int i11) {
        this(j10, j11, i10, i11, false);
    }

    private long a(long j10) {
        long j11 = (j10 * ((long) this.f61653e)) / 8000000;
        int i10 = this.f61651c;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.f61652d;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.f61650b + Math.max(jMin, 0L);
    }

    private static long b(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    @Override // io.bidmachine.media3.extractor.h
    public long getDurationUs() {
        return this.f61654f;
    }

    @Override // io.bidmachine.media3.extractor.h
    public h.a getSeekPoints(long j10) {
        if (this.f61652d == -1 && !this.f61655g) {
            return new h.a(new o(0L, this.f61650b));
        }
        long jA = a(j10);
        long timeUsAtPosition = getTimeUsAtPosition(jA);
        o oVar = new o(timeUsAtPosition, jA);
        if (this.f61652d != -1 && timeUsAtPosition < j10) {
            int i10 = this.f61651c;
            if (((long) i10) + jA < this.f61649a) {
                long j11 = jA + ((long) i10);
                return new h.a(oVar, new o(getTimeUsAtPosition(j11), j11));
            }
        }
        return new h.a(oVar);
    }

    public long getTimeUsAtPosition(long j10) {
        return b(j10, this.f61650b, this.f61653e);
    }

    @Override // io.bidmachine.media3.extractor.h
    public boolean isSeekable() {
        return this.f61652d != -1 || this.f61655g;
    }

    public b(long j10, long j11, int i10, int i11, boolean z10) {
        this.f61649a = j10;
        this.f61650b = j11;
        this.f61651c = i11 == -1 ? 1 : i11;
        this.f61653e = i10;
        this.f61655g = z10;
        if (j10 == -1) {
            this.f61652d = -1L;
            this.f61654f = -9223372036854775807L;
        } else {
            this.f61652d = j10 - j11;
            this.f61654f = b(j10, j11, i10);
        }
    }
}
