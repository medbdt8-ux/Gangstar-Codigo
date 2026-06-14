package io.odeeo.internal.o;

import androidx.annotation.Nullable;
import io.odeeo.internal.f.r;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.w;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.x;

/* JADX INFO: loaded from: classes10.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f73523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f73524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f73525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f73526d;

    public f(long[] jArr, long[] jArr2, long j10, long j11) {
        this.f73523a = jArr;
        this.f73524b = jArr2;
        this.f73525c = j10;
        this.f73526d = j11;
    }

    @Nullable
    public static f create(long j10, long j11, r.a aVar, x xVar) {
        int unsignedByte;
        xVar.skipBytes(10);
        int i10 = xVar.readInt();
        if (i10 <= 0) {
            return null;
        }
        int i11 = aVar.f71815d;
        long jScaleLargeTimestamp = g0.scaleLargeTimestamp(i10, ((long) (i11 >= 32000 ? 1152 : 576)) * 1000000, i11);
        int unsignedShort = xVar.readUnsignedShort();
        int unsignedShort2 = xVar.readUnsignedShort();
        int unsignedShort3 = xVar.readUnsignedShort();
        xVar.skipBytes(2);
        long j12 = j11 + ((long) aVar.f71814c);
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        int i12 = 0;
        long j13 = j11;
        while (i12 < unsignedShort) {
            int i13 = unsignedShort2;
            long j14 = j12;
            jArr[i12] = (((long) i12) * jScaleLargeTimestamp) / ((long) unsignedShort);
            jArr2[i12] = Math.max(j13, j14);
            if (unsignedShort3 == 1) {
                unsignedByte = xVar.readUnsignedByte();
            } else if (unsignedShort3 == 2) {
                unsignedByte = xVar.readUnsignedShort();
            } else if (unsignedShort3 == 3) {
                unsignedByte = xVar.readUnsignedInt24();
            } else {
                if (unsignedShort3 != 4) {
                    return null;
                }
                unsignedByte = xVar.readUnsignedIntToInt();
            }
            j13 += (long) (unsignedByte * i13);
            i12++;
            j12 = j14;
            unsignedShort2 = i13;
        }
        if (j10 != -1 && j10 != j13) {
            p.w("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + j13);
        }
        return new f(jArr, jArr2, jScaleLargeTimestamp, j13);
    }

    @Override // io.odeeo.internal.o.e
    public long getDataEndPosition() {
        return this.f73526d;
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public long getDurationUs() {
        return this.f73525c;
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public v.a getSeekPoints(long j10) {
        int iBinarySearchFloor = g0.binarySearchFloor(this.f73523a, j10, true, true);
        w wVar = new w(this.f73523a[iBinarySearchFloor], this.f73524b[iBinarySearchFloor]);
        if (wVar.f72571a >= j10 || iBinarySearchFloor == this.f73523a.length - 1) {
            return new v.a(wVar);
        }
        int i10 = iBinarySearchFloor + 1;
        return new v.a(wVar, new w(this.f73523a[i10], this.f73524b[i10]));
    }

    @Override // io.odeeo.internal.o.e
    public long getTimeUs(long j10) {
        return this.f73523a[g0.binarySearchFloor(this.f73524b, j10, true, true)];
    }

    @Override // io.odeeo.internal.o.e, io.odeeo.internal.i.v
    public boolean isSeekable() {
        return true;
    }
}
