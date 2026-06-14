package j$.time;

import j$.time.temporal.TemporalAccessor;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements TemporalAccessor, j$.time.temporal.m, Comparable, Serializable {
    private static final long serialVersionUID = -939150713474957432L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77177b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        p pVar = (p) obj;
        int i10 = this.f77176a - pVar.f77176a;
        return i10 == 0 ? this.f77177b - pVar.f77177b : i10;
    }

    static {
        j$.time.format.v vVar = new j$.time.format.v();
        vVar.f("--");
        vVar.o(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        vVar.e('-');
        vVar.o(j$.time.temporal.a.DAY_OF_MONTH, 2);
        vVar.y(Locale.getDefault());
    }

    private p(int i10, int i11) {
        this.f77176a = i10;
        this.f77177b = i11;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.MONTH_OF_YEAR || qVar == j$.time.temporal.a.DAY_OF_MONTH : qVar != null && qVar.Z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.MONTH_OF_YEAR) {
            return qVar.C();
        }
        if (qVar != j$.time.temporal.a.DAY_OF_MONTH) {
            return super.k(qVar);
        }
        n nVarV = n.V(this.f77176a);
        nVarV.getClass();
        int i10 = m.f77172a[nVarV.ordinal()];
        return j$.time.temporal.v.k(1L, i10 != 1 ? (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) ? 30 : 31 : 28, n.V(r8).K());
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        return k(qVar).a(e(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        int i10;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.r(this);
        }
        int i11 = o.f77175a[((j$.time.temporal.a) qVar).ordinal()];
        if (i11 == 1) {
            i10 = this.f77177b;
        } else {
            if (i11 != 2) {
                throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
            }
            i10 = this.f77176a;
        }
        return i10;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.a()) {
            return j$.time.chrono.t.f77032d;
        }
        return super.a(sVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.l b(j$.time.temporal.l lVar) {
        if (!j$.time.chrono.m.G(lVar).equals(j$.time.chrono.t.f77032d)) {
            throw new c("Adjustment only supported on ISO date-time");
        }
        j$.time.temporal.l lVarH = lVar.h(this.f77176a, j$.time.temporal.a.MONTH_OF_YEAR);
        j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_MONTH;
        return lVarH.h(Math.min(lVarH.k(aVar).d(), this.f77177b), aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f77176a == pVar.f77176a && this.f77177b == pVar.f77177b;
    }

    public final int hashCode() {
        return (this.f77176a << 6) + this.f77177b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(10);
        sb2.append("--");
        int i10 = this.f77176a;
        sb2.append(i10 < 10 ? "0" : "");
        sb2.append(i10);
        int i11 = this.f77177b;
        sb2.append(i11 < 10 ? "-0" : "-");
        sb2.append(i11);
        return sb2.toString();
    }

    private Object writeReplace() {
        return new t((byte) 13, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void C(DataOutput dataOutput) {
        dataOutput.writeByte(this.f77176a);
        dataOutput.writeByte(this.f77177b);
    }

    static p r(ObjectInput objectInput) throws IOException {
        byte b10 = objectInput.readByte();
        byte b11 = objectInput.readByte();
        n nVarV = n.V(b10);
        Objects.requireNonNull(nVarV, "month");
        j$.time.temporal.a.DAY_OF_MONTH.d0(b11);
        if (b11 > nVarV.K()) {
            throw new c("Illegal value for DayOfMonth field, value " + ((int) b11) + " is not valid for month " + nVarV.name());
        }
        return new p(nVarV.p(), b11);
    }
}
