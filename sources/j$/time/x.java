package j$.time;

import j$.time.format.G;
import j$.time.temporal.ChronoUnit;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements j$.time.temporal.l, j$.time.temporal.m, Comparable, Serializable {
    private static final long serialVersionUID = 4183400860270640070L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77245b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        x xVar = (x) obj;
        int i10 = this.f77244a - xVar.f77244a;
        return i10 == 0 ? this.f77245b - xVar.f77245b : i10;
    }

    static {
        j$.time.format.v vVar = new j$.time.format.v();
        vVar.p(j$.time.temporal.a.YEAR, 4, 10, G.EXCEEDS_PAD);
        vVar.e('-');
        vVar.o(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        vVar.y(Locale.getDefault());
    }

    private x(int i10, int i11) {
        this.f77244a = i10;
        this.f77245b = i11;
    }

    private x Z(int i10, int i11) {
        return (this.f77244a == i10 && this.f77245b == i11) ? this : new x(i10, i11);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.YEAR || qVar == j$.time.temporal.a.MONTH_OF_YEAR || qVar == j$.time.temporal.a.PROLEPTIC_MONTH || qVar == j$.time.temporal.a.YEAR_OF_ERA || qVar == j$.time.temporal.a.ERA : qVar != null && qVar.Z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.v.j(1L, this.f77244a <= 0 ? 1000000000L : 999999999L);
        }
        return super.k(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        return k(qVar).a(e(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.r(this);
        }
        int i10 = w.f77242a[((j$.time.temporal.a) qVar).ordinal()];
        if (i10 == 1) {
            return this.f77245b;
        }
        if (i10 == 2) {
            return r();
        }
        int i11 = this.f77244a;
        if (i10 == 3) {
            if (i11 < 1) {
                i11 = 1 - i11;
            }
            return i11;
        }
        if (i10 == 4) {
            return i11;
        }
        if (i10 == 5) {
            return i11 < 1 ? 0 : 1;
        }
        throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
    }

    private long r() {
        return ((((long) this.f77244a) * 12) + ((long) this.f77245b)) - 1;
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(i iVar) {
        return (x) iVar.b(this);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final x h(long j10, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (x) qVar.p(this, j10);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.d0(j10);
        int i10 = w.f77242a[aVar.ordinal()];
        int i11 = this.f77244a;
        if (i10 == 1) {
            int i12 = (int) j10;
            j$.time.temporal.a.MONTH_OF_YEAR.d0(i12);
            return Z(i11, i12);
        }
        if (i10 == 2) {
            return K(j10 - r());
        }
        int i13 = this.f77245b;
        if (i10 == 3) {
            if (i11 < 1) {
                j10 = 1 - j10;
            }
            int i14 = (int) j10;
            j$.time.temporal.a.YEAR.d0(i14);
            return Z(i14, i13);
        }
        if (i10 == 4) {
            int i15 = (int) j10;
            j$.time.temporal.a.YEAR.d0(i15);
            return Z(i15, i13);
        }
        if (i10 != 5) {
            throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
        }
        if (e(j$.time.temporal.a.ERA) == j10) {
            return this;
        }
        int i16 = 1 - i11;
        j$.time.temporal.a.YEAR.d0(i16);
        return Z(i16, i13);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final x l(long j10, j$.time.temporal.t tVar) {
        if (!(tVar instanceof ChronoUnit)) {
            return (x) tVar.p(this, j10);
        }
        switch (w.f77243b[((ChronoUnit) tVar).ordinal()]) {
            case 1:
                return K(j10);
            case 2:
                return V(j10);
            case 3:
                return V(Math.multiplyExact(j10, 10));
            case 4:
                return V(Math.multiplyExact(j10, 100));
            case 5:
                return V(Math.multiplyExact(j10, 1000));
            case 6:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return h(Math.addExact(e(aVar), j10), aVar);
            default:
                throw new j$.time.temporal.u("Unsupported unit: " + tVar);
        }
    }

    public final x V(long j10) {
        return j10 == 0 ? this : Z(j$.time.temporal.a.YEAR.c0(((long) this.f77244a) + j10), this.f77245b);
    }

    public final x K(long j10) {
        if (j10 == 0) {
            return this;
        }
        long j11 = (((long) this.f77244a) * 12) + ((long) (this.f77245b - 1)) + j10;
        long j12 = 12;
        return Z(j$.time.temporal.a.YEAR.c0(Math.floorDiv(j11, j12)), ((int) Math.floorMod(j11, j12)) + 1);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, tVar).l(1L, tVar) : l(-j10, tVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.a()) {
            return j$.time.chrono.t.f77032d;
        }
        if (sVar == j$.time.temporal.r.e()) {
            return ChronoUnit.MONTHS;
        }
        return super.a(sVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.l b(j$.time.temporal.l lVar) {
        if (!j$.time.chrono.m.G(lVar).equals(j$.time.chrono.t.f77032d)) {
            throw new c("Adjustment only supported on ISO date-time");
        }
        return lVar.h(r(), j$.time.temporal.a.PROLEPTIC_MONTH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f77244a == xVar.f77244a && this.f77245b == xVar.f77245b;
    }

    public final int hashCode() {
        return (this.f77245b << 27) ^ this.f77244a;
    }

    public final String toString() {
        int i10 = this.f77244a;
        int iAbs = Math.abs(i10);
        StringBuilder sb2 = new StringBuilder(9);
        if (iAbs >= 1000) {
            sb2.append(i10);
        } else if (i10 < 0) {
            sb2.append(i10 - 10000);
            sb2.deleteCharAt(1);
        } else {
            sb2.append(i10 + 10000);
            sb2.deleteCharAt(0);
        }
        int i11 = this.f77245b;
        sb2.append(i11 < 10 ? "-0" : "-");
        sb2.append(i11);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new t((byte) 12, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void d0(DataOutput dataOutput) {
        dataOutput.writeInt(this.f77244a);
        dataOutput.writeByte(this.f77245b);
    }

    static x W(ObjectInput objectInput) throws IOException {
        int i10 = objectInput.readInt();
        byte b10 = objectInput.readByte();
        j$.time.temporal.a.YEAR.d0(i10);
        j$.time.temporal.a.MONTH_OF_YEAR.d0(b10);
        return new x(i10, b10);
    }
}
