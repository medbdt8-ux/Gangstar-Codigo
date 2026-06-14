package j$.time.chrono;

import com.applovin.shadow.okhttp3.internal.http2.Http2Connection;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements n, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f77041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final z[] f77042e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f77043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient j$.time.i f77044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient String f77045c;

    static {
        z zVar = new z(-1, j$.time.i.i0(1868, 1, 1), "Meiji");
        f77041d = zVar;
        f77042e = new z[]{zVar, new z(0, j$.time.i.i0(1912, 7, 30), "Taisho"), new z(1, j$.time.i.i0(1926, 12, 25), "Showa"), new z(2, j$.time.i.i0(1989, 1, 8), "Heisei"), new z(3, j$.time.i.i0(2019, 5, 1), "Reiwa")};
    }

    static z r() {
        return f77042e[r0.length - 1];
    }

    static long y() {
        int iD0 = Http2Connection.DEGRADED_PONG_TIMEOUT_NS - r().f77044b.d0();
        z[] zVarArr = f77042e;
        int iD02 = zVarArr[0].f77044b.d0();
        for (int i10 = 1; i10 < zVarArr.length; i10++) {
            z zVar = zVarArr[i10];
            iD0 = Math.min(iD0, (zVar.f77044b.d0() - iD02) + 1);
            iD02 = zVar.f77044b.d0();
        }
        return iD0;
    }

    static long x() {
        long jF = j$.time.temporal.a.DAY_OF_YEAR.C().f();
        for (z zVar : f77042e) {
            jF = Math.min(jF, (zVar.f77044b.L() - zVar.f77044b.Z()) + 1);
            if (zVar.t() != null) {
                jF = Math.min(jF, zVar.t().f77044b.Z() - 1);
            }
        }
        return jF;
    }

    private z(int i10, j$.time.i iVar, String str) {
        this.f77043a = i10;
        this.f77044b = iVar;
        this.f77045c = str;
    }

    final j$.time.i s() {
        return this.f77044b;
    }

    public static z w(int i10) {
        int i11 = i10 + 1;
        if (i11 >= 0) {
            z[] zVarArr = f77042e;
            if (i11 < zVarArr.length) {
                return zVarArr[i11];
            }
        }
        throw new j$.time.c("Invalid era: " + i10);
    }

    public static z[] A() {
        z[] zVarArr = f77042e;
        return (z[]) Arrays.copyOf(zVarArr, zVarArr.length);
    }

    static z q(j$.time.i iVar) {
        if (iVar.e0(y.f77037d)) {
            throw new j$.time.c("JapaneseDate before Meiji 6 are not supported");
        }
        z[] zVarArr = f77042e;
        for (int length = zVarArr.length - 1; length >= 0; length--) {
            z zVar = zVarArr[length];
            if (iVar.compareTo(zVar.f77044b) >= 0) {
                return zVar;
            }
        }
        return null;
    }

    @Override // j$.time.chrono.n
    public final int p() {
        return this.f77043a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (qVar == aVar) {
            return w.f77035d.X(aVar);
        }
        return super.k(qVar);
    }

    final z t() {
        if (this == r()) {
            return null;
        }
        return w(this.f77043a + 1);
    }

    public final String toString() {
        return this.f77045c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 5, this);
    }

    final void C(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(this.f77043a);
    }
}
