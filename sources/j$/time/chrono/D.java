package j$.time.chrono;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends AbstractC4094d {
    private static final long serialVersionUID = 1300372329181994526L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient j$.time.i f76987a;

    D(j$.time.i iVar) {
        Objects.requireNonNull(iVar, "isoDate");
        this.f76987a = iVar;
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final m f() {
        return B.f76985d;
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final int hashCode() {
        B.f76985d.getClass();
        return this.f76987a.hashCode() ^ (-1990173233);
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final n u() {
        return W() >= 1 ? E.ROC : E.BEFORE_ROC;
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
        int i10 = C.f76986a[aVar.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return this.f76987a.k(qVar);
        }
        if (i10 != 4) {
            return B.f76985d.X(aVar);
        }
        j$.time.temporal.v vVarC = j$.time.temporal.a.YEAR.C();
        return j$.time.temporal.v.j(1L, W() <= 0 ? (-vVarC.e()) + 1912 : vVarC.d() - 1911);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i10 = C.f76986a[((j$.time.temporal.a) qVar).ordinal()];
            if (i10 == 4) {
                int iW = W();
                if (iW < 1) {
                    iW = 1 - iW;
                }
                return iW;
            }
            j$.time.i iVar = this.f76987a;
            if (i10 == 5) {
                return ((((long) W()) * 12) + ((long) iVar.c0())) - 1;
            }
            if (i10 == 6) {
                return W();
            }
            if (i10 != 7) {
                return iVar.e(qVar);
            }
            return W() < 1 ? 0 : 1;
        }
        return qVar.r(this);
    }

    private int W() {
        return this.f76987a.d0() - 1911;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    @Override // j$.time.chrono.AbstractC4094d, j$.time.temporal.l
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final j$.time.chrono.D h(long r9, j$.time.temporal.q r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof j$.time.temporal.a
            if (r0 == 0) goto L99
            r0 = r11
            j$.time.temporal.a r0 = (j$.time.temporal.a) r0
            long r1 = r8.e(r0)
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 != 0) goto L10
            return r8
        L10:
            int[] r1 = j$.time.chrono.C.f76986a
            int r2 = r0.ordinal()
            r2 = r1[r2]
            j$.time.i r3 = r8.f76987a
            r4 = 7
            r5 = 6
            r6 = 4
            if (r2 == r6) goto L4b
            r7 = 5
            if (r2 == r7) goto L27
            if (r2 == r5) goto L4b
            if (r2 == r4) goto L4b
            goto L61
        L27:
            j$.time.chrono.B r11 = j$.time.chrono.B.f76985d
            j$.time.temporal.v r11 = r11.X(r0)
            r11.b(r9, r0)
            int r11 = r8.W()
            long r0 = (long) r11
            r4 = 12
            long r0 = r0 * r4
            int r11 = r3.c0()
            long r4 = (long) r11
            long r0 = r0 + r4
            r4 = 1
            long r0 = r0 - r4
            long r9 = r9 - r0
            j$.time.i r9 = r3.o0(r9)
            j$.time.chrono.D r9 = r8.c0(r9)
            return r9
        L4b:
            j$.time.chrono.B r2 = j$.time.chrono.B.f76985d
            j$.time.temporal.v r2 = r2.X(r0)
            int r2 = r2.a(r9, r0)
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r6) goto L84
            if (r0 == r5) goto L79
            if (r0 == r4) goto L6a
        L61:
            j$.time.i r9 = r3.h(r9, r11)
            j$.time.chrono.D r9 = r8.c0(r9)
            return r9
        L6a:
            int r9 = r8.W()
            int r9 = 1912 - r9
            j$.time.i r9 = r3.v0(r9)
            j$.time.chrono.D r9 = r8.c0(r9)
            return r9
        L79:
            int r2 = r2 + 1911
            j$.time.i r9 = r3.v0(r2)
            j$.time.chrono.D r9 = r8.c0(r9)
            return r9
        L84:
            int r9 = r8.W()
            r10 = 1
            if (r9 < r10) goto L8e
            int r2 = r2 + 1911
            goto L90
        L8e:
            int r2 = 1912 - r2
        L90:
            j$.time.i r9 = r3.v0(r2)
            j$.time.chrono.D r9 = r8.c0(r9)
            return r9
        L99:
            j$.time.chrono.b r9 = super.h(r9, r11)
            j$.time.chrono.D r9 = (j$.time.chrono.D) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.D.h(long, j$.time.temporal.q):j$.time.chrono.D");
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(j$.time.i iVar) {
        return (D) super.m(iVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final InterfaceC4092b m(j$.time.temporal.m mVar) {
        return (D) super.m(mVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final InterfaceC4092b O(j$.time.temporal.p pVar) {
        return (D) super.O(pVar);
    }

    @Override // j$.time.chrono.AbstractC4094d
    final InterfaceC4092b V(long j10) {
        return c0(this.f76987a.q0(j10));
    }

    @Override // j$.time.chrono.AbstractC4094d
    final InterfaceC4092b K(long j10) {
        return c0(this.f76987a.o0(j10));
    }

    @Override // j$.time.chrono.AbstractC4094d
    final InterfaceC4092b C(long j10) {
        return c0(this.f76987a.n0(j10));
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public final InterfaceC4092b l(long j10, j$.time.temporal.t tVar) {
        return (D) super.l(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.temporal.l
    public final j$.time.temporal.l l(long j10, j$.time.temporal.t tVar) {
        return (D) super.l(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public final InterfaceC4092b c(long j10, j$.time.temporal.t tVar) {
        return (D) super.c(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        return (D) super.c(j10, tVar);
    }

    private D c0(j$.time.i iVar) {
        return iVar.equals(this.f76987a) ? this : new D(iVar);
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final long v() {
        return this.f76987a.v();
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D) {
            return this.f76987a.equals(((D) obj).f76987a);
        }
        return false;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 7, this);
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final InterfaceC4095e M(j$.time.l lVar) {
        return C4097g.C(this, lVar);
    }
}
