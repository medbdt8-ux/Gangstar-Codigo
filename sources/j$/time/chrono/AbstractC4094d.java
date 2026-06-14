package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.chrono.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC4094d implements InterfaceC4092b, j$.time.temporal.l, j$.time.temporal.m, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    abstract InterfaceC4092b C(long j10);

    abstract InterfaceC4092b K(long j10);

    abstract InterfaceC4092b V(long j10);

    @Override // j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public /* bridge */ /* synthetic */ j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        return c(j10, tVar);
    }

    static InterfaceC4092b r(m mVar, j$.time.temporal.l lVar) {
        InterfaceC4092b interfaceC4092b = (InterfaceC4092b) lVar;
        if (mVar.equals(interfaceC4092b.f())) {
            return interfaceC4092b;
        }
        throw new ClassCastException("Chronology mismatch, expected: " + mVar.s() + ", actual: " + interfaceC4092b.f().s());
    }

    AbstractC4094d() {
    }

    @Override // j$.time.temporal.l
    public InterfaceC4092b l(long j10, j$.time.temporal.t tVar) {
        boolean z10 = tVar instanceof ChronoUnit;
        if (!z10) {
            if (!z10) {
                return r(f(), tVar.p(this, j10));
            }
            throw new j$.time.temporal.u("Unsupported unit: " + tVar);
        }
        switch (AbstractC4093c.f76999a[((ChronoUnit) tVar).ordinal()]) {
            case 1:
                return C(j10);
            case 2:
                return C(Math.multiplyExact(j10, 7));
            case 3:
                return K(j10);
            case 4:
                return V(j10);
            case 5:
                return V(Math.multiplyExact(j10, 10));
            case 6:
                return V(Math.multiplyExact(j10, 100));
            case 7:
                return V(Math.multiplyExact(j10, 1000));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return h(Math.addExact(e(aVar), j10), (j$.time.temporal.q) aVar);
            default:
                throw new j$.time.temporal.u("Unsupported unit: " + tVar);
        }
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC4092b) && compareTo((InterfaceC4092b) obj) == 0;
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public int hashCode() {
        long jV = v();
        return ((int) (jV ^ (jV >>> 32))) ^ f().hashCode();
    }

    @Override // j$.time.temporal.l
    public InterfaceC4092b m(j$.time.temporal.m mVar) {
        return r(f(), mVar.b(this));
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public String toString() {
        long jE = e(j$.time.temporal.a.YEAR_OF_ERA);
        long jE2 = e(j$.time.temporal.a.MONTH_OF_YEAR);
        long jE3 = e(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb2 = new StringBuilder(30);
        sb2.append(f().toString());
        sb2.append(" ");
        sb2.append(u());
        sb2.append(" ");
        sb2.append(jE);
        sb2.append(jE2 < 10 ? "-0" : "-");
        sb2.append(jE2);
        sb2.append(jE3 < 10 ? "-0" : "-");
        sb2.append(jE3);
        return sb2.toString();
    }

    @Override // j$.time.temporal.l
    public InterfaceC4092b h(long j10, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.u(j$.time.d.a("Unsupported field: ", qVar));
        }
        return r(f(), qVar.p(this, j10));
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public InterfaceC4092b O(j$.time.temporal.p pVar) {
        return r(f(), pVar.p(this));
    }
}
