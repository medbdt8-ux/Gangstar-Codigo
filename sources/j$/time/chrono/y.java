package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class y extends AbstractC4094d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final j$.time.i f77037d = j$.time.i.i0(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient j$.time.i f77038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient z f77039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient int f77040c;

    @Override // j$.time.chrono.InterfaceC4092b
    public final n u() {
        return this.f77039b;
    }

    y(j$.time.i iVar) {
        if (iVar.e0(f77037d)) {
            throw new j$.time.c("JapaneseDate before Meiji 6 is not supported");
        }
        z zVarQ = z.q(iVar);
        this.f77039b = zVarQ;
        this.f77040c = (iVar.d0() - zVarQ.s().d0()) + 1;
        this.f77038a = iVar;
    }

    y(z zVar, int i10, j$.time.i iVar) {
        if (iVar.e0(f77037d)) {
            throw new j$.time.c("JapaneseDate before Meiji 6 is not supported");
        }
        this.f77039b = zVar;
        this.f77040c = i10;
        this.f77038a = iVar;
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final m f() {
        return w.f77035d;
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final int hashCode() {
        w.f77035d.getClass();
        return this.f77038a.hashCode() ^ (-688086063);
    }

    public final z W() {
        return this.f77039b;
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final int L() {
        int iL;
        z zVar = this.f77039b;
        z zVarT = zVar.t();
        j$.time.i iVar = this.f77038a;
        if (zVarT != null && zVarT.s().d0() == iVar.d0()) {
            iL = zVarT.s().Z() - 1;
        } else {
            iL = iVar.L();
        }
        return this.f77040c == 1 ? iL - (zVar.s().Z() - 1) : iL;
    }

    @Override // j$.time.chrono.InterfaceC4092b, j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH || qVar == j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH || qVar == j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).W();
        }
        return qVar != null && qVar.Z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.K(this);
        }
        if (!d(qVar)) {
            throw new j$.time.temporal.u(j$.time.d.a("Unsupported field: ", qVar));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i10 = x.f77036a[aVar.ordinal()];
        if (i10 == 1) {
            return j$.time.temporal.v.j(1L, this.f77038a.f0());
        }
        if (i10 == 2) {
            return j$.time.temporal.v.j(1L, L());
        }
        if (i10 != 3) {
            return w.f77035d.X(aVar);
        }
        z zVar = this.f77039b;
        int iD0 = zVar.s().d0();
        return zVar.t() != null ? j$.time.temporal.v.j(1L, (r6.s().d0() - iD0) + 1) : j$.time.temporal.v.j(1L, 999999999 - iD0);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.r(this);
        }
        int i10 = x.f77036a[((j$.time.temporal.a) qVar).ordinal()];
        int i11 = this.f77040c;
        z zVar = this.f77039b;
        j$.time.i iVar = this.f77038a;
        switch (i10) {
            case 2:
                return i11 == 1 ? (iVar.Z() - zVar.s().Z()) + 1 : iVar.Z();
            case 3:
                return i11;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.u(j$.time.d.a("Unsupported field: ", qVar));
            case 8:
                return zVar.p();
            default:
                return iVar.e(qVar);
        }
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.temporal.l
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final y h(long j10, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            if (e(aVar) == j10) {
                return this;
            }
            int[] iArr = x.f77036a;
            int i10 = iArr[aVar.ordinal()];
            j$.time.i iVar = this.f77038a;
            if (i10 == 3 || i10 == 8 || i10 == 9) {
                w wVar = w.f77035d;
                int iA = wVar.X(aVar).a(j10, aVar);
                int i11 = iArr[aVar.ordinal()];
                if (i11 == 3) {
                    return d0(iVar.v0(wVar.w(this.f77039b, iA)));
                }
                if (i11 == 8) {
                    return d0(iVar.v0(wVar.w(z.w(iA), this.f77040c)));
                }
                if (i11 == 9) {
                    return d0(iVar.v0(iA));
                }
            }
            return d0(iVar.h(j10, qVar));
        }
        return (y) super.h(j10, qVar);
    }

    public final y e0(j$.time.temporal.o oVar) {
        return (y) super.m(oVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(j$.time.i iVar) {
        return (y) super.m(iVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final InterfaceC4092b m(j$.time.temporal.m mVar) {
        return (y) super.m(mVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final InterfaceC4092b O(j$.time.temporal.p pVar) {
        return (y) super.O(pVar);
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final InterfaceC4095e M(j$.time.l lVar) {
        return C4097g.C(this, lVar);
    }

    @Override // j$.time.chrono.AbstractC4094d
    final InterfaceC4092b V(long j10) {
        return d0(this.f77038a.q0(j10));
    }

    @Override // j$.time.chrono.AbstractC4094d
    final InterfaceC4092b K(long j10) {
        return d0(this.f77038a.o0(j10));
    }

    @Override // j$.time.chrono.AbstractC4094d
    final InterfaceC4092b C(long j10) {
        return d0(this.f77038a.n0(j10));
    }

    public final y Z(long j10, ChronoUnit chronoUnit) {
        return (y) super.l(j10, (j$.time.temporal.t) chronoUnit);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public final InterfaceC4092b l(long j10, j$.time.temporal.t tVar) {
        return (y) super.l(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.temporal.l
    public final j$.time.temporal.l l(long j10, j$.time.temporal.t tVar) {
        return (y) super.l(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public final InterfaceC4092b c(long j10, j$.time.temporal.t tVar) {
        return (y) super.c(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        return (y) super.c(j10, tVar);
    }

    private y d0(j$.time.i iVar) {
        return iVar.equals(this.f77038a) ? this : new y(iVar);
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final long v() {
        return this.f77038a.v();
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            return this.f77038a.equals(((y) obj).f77038a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 4, this);
    }
}
