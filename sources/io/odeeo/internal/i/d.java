package io.odeeo.internal.i;

import io.odeeo.internal.i.v;

/* JADX INFO: loaded from: classes10.dex */
public class d implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f72505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f72506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f72507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f72508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f72509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f72510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f72511g;

    public d(long j10, long j11, int i10, int i11) {
        this(j10, j11, i10, i11, false);
    }

    public static long a(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    @Override // io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f72510f;
    }

    @Override // io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        if (this.f72508d == -1 && !this.f72511g) {
            return new v.a(new w(0L, this.f72506b));
        }
        long jA = a(j10);
        long timeUsAtPosition = getTimeUsAtPosition(jA);
        w wVar = new w(timeUsAtPosition, jA);
        if (this.f72508d != -1 && timeUsAtPosition < j10) {
            long j11 = jA + ((long) this.f72507c);
            if (j11 < this.f72505a) {
                return new v.a(wVar, new w(getTimeUsAtPosition(j11), j11));
            }
        }
        return new v.a(wVar);
    }

    public long getTimeUsAtPosition(long j10) {
        return a(j10, this.f72506b, this.f72509e);
    }

    @Override // io.odeeo.internal.i.v
    public boolean isSeekable() {
        return this.f72508d != -1 || this.f72511g;
    }

    public d(long j10, long j11, int i10, int i11, boolean z10) {
        this.f72505a = j10;
        this.f72506b = j11;
        this.f72507c = i11 == -1 ? 1 : i11;
        this.f72509e = i10;
        this.f72511g = z10;
        if (j10 == -1) {
            this.f72508d = -1L;
            this.f72510f = -9223372036854775807L;
        } else {
            this.f72508d = j10 - j11;
            this.f72510f = a(j10, j11, i10);
        }
    }

    public final long a(long j10) {
        long j11 = (j10 * ((long) this.f72509e)) / 8000000;
        long j12 = this.f72507c;
        long jMin = (j11 / j12) * j12;
        long j13 = this.f72508d;
        if (j13 != -1) {
            jMin = Math.min(jMin, j13 - j12);
        }
        return this.f72506b + Math.max(jMin, 0L);
    }
}
