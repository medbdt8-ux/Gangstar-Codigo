package j$.time.chrono;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AbstractC4094d {
    private static final long serialVersionUID = -5207853542612002020L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient p f77027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f77028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f77029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f77030d;

    @Override // j$.time.chrono.InterfaceC4092b
    public final m f() {
        return this.f77027a;
    }

    static r Z(p pVar, int i10, int i11, int i12) {
        return new r(pVar, i10, i11, i12);
    }

    static r c0(p pVar, long j10) {
        return new r(pVar, j10);
    }

    private r(p pVar, int i10, int i11, int i12) {
        pVar.h0(i10, i11, i12);
        this.f77027a = pVar;
        this.f77028b = i10;
        this.f77029c = i11;
        this.f77030d = i12;
    }

    private r(p pVar, long j10) {
        int[] iArrI0 = pVar.i0((int) j10);
        this.f77027a = pVar;
        this.f77028b = iArrI0[0];
        this.f77029c = iArrI0[1];
        this.f77030d = iArrI0[2];
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final n u() {
        return s.AH;
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final int L() {
        return this.f77027a.k0(this.f77028b);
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
        int i10 = q.f77026a[aVar.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? this.f77027a.X(aVar) : j$.time.temporal.v.j(1L, 5L) : j$.time.temporal.v.j(1L, L()) : j$.time.temporal.v.j(1L, r2.j0(this.f77028b, this.f77029c));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.r(this);
        }
        int i10 = q.f77026a[((j$.time.temporal.a) qVar).ordinal()];
        int i11 = this.f77029c;
        int i12 = this.f77030d;
        int i13 = this.f77028b;
        switch (i10) {
            case 1:
                return i12;
            case 2:
                return W();
            case 3:
                return ((i12 - 1) / 7) + 1;
            case 4:
                return ((int) Math.floorMod(v() + 3, 7)) + 1;
            case 5:
                return ((i12 - 1) % 7) + 1;
            case 6:
                return ((W() - 1) % 7) + 1;
            case 7:
                return v();
            case 8:
                return ((W() - 1) / 7) + 1;
            case 9:
                return i11;
            case 10:
                return ((((long) i13) * 12) + ((long) i11)) - 1;
            case 11:
                return i13;
            case 12:
                return i13;
            case 13:
                return i13 <= 1 ? 0 : 1;
            default:
                throw new j$.time.temporal.u(j$.time.d.a("Unsupported field: ", qVar));
        }
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.temporal.l
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final r h(long j10, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (r) super.h(j10, qVar);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        p pVar = this.f77027a;
        pVar.X(aVar).b(j10, aVar);
        int i10 = (int) j10;
        int i11 = q.f77026a[aVar.ordinal()];
        int i12 = this.f77030d;
        int i13 = this.f77029c;
        int i14 = this.f77028b;
        switch (i11) {
            case 1:
                return f0(i14, i13, i10);
            case 2:
                return C(Math.min(i10, L()) - W());
            case 3:
                return C((j10 - e(j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH)) * 7);
            case 4:
                return C(j10 - ((long) (((int) Math.floorMod(v() + 3, 7)) + 1)));
            case 5:
                return C(j10 - e(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 6:
                return C(j10 - e(j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 7:
                return new r(pVar, j10);
            case 8:
                return C((j10 - e(j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR)) * 7);
            case 9:
                return f0(i14, i10, i12);
            case 10:
                return K(j10 - (((((long) i14) * 12) + ((long) i13)) - 1));
            case 11:
                if (i14 < 1) {
                    i10 = 1 - i10;
                }
                return f0(i10, i13, i12);
            case 12:
                return f0(i10, i13, i12);
            case 13:
                return f0(1 - i14, i13, i12);
            default:
                throw new j$.time.temporal.u(j$.time.d.a("Unsupported field: ", qVar));
        }
    }

    private r f0(int i10, int i11, int i12) {
        p pVar = this.f77027a;
        int iJ0 = pVar.j0(i10, i11);
        if (i12 > iJ0) {
            i12 = iJ0;
        }
        return new r(pVar, i10, i11, i12);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(j$.time.i iVar) {
        return (r) super.m(iVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final InterfaceC4092b m(j$.time.temporal.m mVar) {
        return (r) super.m(mVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final InterfaceC4092b O(j$.time.temporal.p pVar) {
        return (r) super.O(pVar);
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final long v() {
        return this.f77027a.h0(this.f77028b, this.f77029c, this.f77030d);
    }

    private int W() {
        return this.f77027a.g0(this.f77028b, this.f77029c) + this.f77030d;
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final boolean P() {
        return this.f77027a.E(this.f77028b);
    }

    @Override // j$.time.chrono.AbstractC4094d
    final InterfaceC4092b V(long j10) {
        return j10 == 0 ? this : f0(Math.addExact(this.f77028b, (int) j10), this.f77029c, this.f77030d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC4094d
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final r K(long j10) {
        if (j10 == 0) {
            return this;
        }
        long j11 = (((long) this.f77028b) * 12) + ((long) (this.f77029c - 1)) + j10;
        return f0(this.f77027a.d0(Math.floorDiv(j11, 12L)), ((int) Math.floorMod(j11, 12L)) + 1, this.f77030d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // j$.time.chrono.AbstractC4094d
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final r C(long j10) {
        return new r(this.f77027a, v() + j10);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public final InterfaceC4092b l(long j10, j$.time.temporal.t tVar) {
        return (r) super.l(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.temporal.l
    public final j$.time.temporal.l l(long j10, j$.time.temporal.t tVar) {
        return (r) super.l(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public final InterfaceC4092b c(long j10, j$.time.temporal.t tVar) {
        return (r) super.c(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b, j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        return (r) super.c(j10, tVar);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f77028b == rVar.f77028b && this.f77029c == rVar.f77029c && this.f77030d == rVar.f77030d && this.f77027a.equals(rVar.f77027a);
    }

    @Override // j$.time.chrono.AbstractC4094d, j$.time.chrono.InterfaceC4092b
    public final int hashCode() {
        int iHashCode = this.f77027a.s().hashCode();
        int i10 = this.f77028b;
        return (iHashCode ^ (i10 & (-2048))) ^ (((i10 << 11) + (this.f77029c << 6)) + this.f77030d);
    }

    @Override // j$.time.chrono.InterfaceC4092b
    public final InterfaceC4095e M(j$.time.l lVar) {
        return C4097g.C(this, lVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new F((byte) 6, this);
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.f77027a);
        objectOutput.writeInt(g(j$.time.temporal.a.YEAR));
        objectOutput.writeByte(g(j$.time.temporal.a.MONTH_OF_YEAR));
        objectOutput.writeByte(g(j$.time.temporal.a.DAY_OF_MONTH));
    }
}
