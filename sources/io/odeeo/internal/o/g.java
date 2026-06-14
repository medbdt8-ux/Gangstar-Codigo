package io.odeeo.internal.o;

import androidx.annotation.Nullable;
import io.odeeo.internal.f.r;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.w;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.x;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f73527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f73528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f73529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f73530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f73531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final long[] f73532f;

    public g(long j10, int i10, long j11) {
        this(j10, i10, j11, -1L, null);
    }

    @Nullable
    public static g create(long j10, long j11, r.a aVar, x xVar) {
        int unsignedIntToInt;
        int i10 = aVar.f71818g;
        int i11 = aVar.f71815d;
        int i12 = xVar.readInt();
        if ((i12 & 1) != 1 || (unsignedIntToInt = xVar.readUnsignedIntToInt()) == 0) {
            return null;
        }
        long jScaleLargeTimestamp = g0.scaleLargeTimestamp(unsignedIntToInt, ((long) i10) * 1000000, i11);
        if ((i12 & 6) != 6) {
            return new g(j11, aVar.f71814c, jScaleLargeTimestamp);
        }
        long unsignedInt = xVar.readUnsignedInt();
        long[] jArr = new long[100];
        for (int i13 = 0; i13 < 100; i13++) {
            jArr[i13] = xVar.readUnsignedByte();
        }
        if (j10 != -1) {
            long j12 = j11 + unsignedInt;
            if (j10 != j12) {
                p.w("XingSeeker", "XING data size mismatch: " + j10 + ", " + j12);
            }
        }
        return new g(j11, aVar.f71814c, jScaleLargeTimestamp, unsignedInt, jArr);
    }

    public final long a(int i10) {
        return (this.f73529c * ((long) i10)) / 100;
    }

    @Override // io.odeeo.internal.o.e
    public long getDataEndPosition() {
        return this.f73531e;
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f73529c;
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        if (!isSeekable()) {
            return new v.a(new w(0L, this.f73527a + ((long) this.f73528b)));
        }
        long jConstrainValue = g0.constrainValue(j10, 0L, this.f73529c);
        double d10 = (jConstrainValue * 100.0d) / this.f73529c;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                double d12 = ((long[]) io.odeeo.internal.s0.a.checkStateNotNull(this.f73532f))[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : r3[i10 + 1]) - d12));
            }
        }
        return new v.a(new w(jConstrainValue, this.f73527a + g0.constrainValue(Math.round((d11 / 256.0d) * this.f73530d), this.f73528b, this.f73530d - 1)));
    }

    @Override // io.odeeo.internal.o.e
    public long getTimeUs(long j10) {
        long j11 = j10 - this.f73527a;
        if (!isSeekable() || j11 <= this.f73528b) {
            return 0L;
        }
        long[] jArr = (long[]) io.odeeo.internal.s0.a.checkStateNotNull(this.f73532f);
        double d10 = (j11 * 256.0d) / this.f73530d;
        int iBinarySearchFloor = g0.binarySearchFloor(jArr, (long) d10, true, true);
        long jA = a(iBinarySearchFloor);
        long j12 = jArr[iBinarySearchFloor];
        int i10 = iBinarySearchFloor + 1;
        long jA2 = a(i10);
        return jA + Math.round((j12 == (iBinarySearchFloor == 99 ? 256L : jArr[i10]) ? 0.0d : (d10 - j12) / (r0 - j12)) * (jA2 - jA));
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public boolean isSeekable() {
        return this.f73532f != null;
    }

    public g(long j10, int i10, long j11, long j12, @Nullable long[] jArr) {
        this.f73527a = j10;
        this.f73528b = i10;
        this.f73529c = j11;
        this.f73532f = jArr;
        this.f73530d = j12;
        this.f73531e = j12 != -1 ? j10 + j12 : -1L;
    }
}
