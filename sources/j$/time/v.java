package j$.time;

import j$.time.format.G;
import j$.time.temporal.ChronoUnit;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements j$.time.temporal.l, j$.time.temporal.m, Comparable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f77240b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77241a;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f77241a - ((v) obj).f77241a;
    }

    static {
        j$.time.format.v vVar = new j$.time.format.v();
        vVar.p(j$.time.temporal.a.YEAR, 4, 10, G.EXCEEDS_PAD);
        vVar.y(Locale.getDefault());
    }

    public static v r(int i10) {
        j$.time.temporal.a.YEAR.d0(i10);
        return new v(i10);
    }

    private v(int i10) {
        this.f77241a = i10;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.YEAR || qVar == j$.time.temporal.a.YEAR_OF_ERA || qVar == j$.time.temporal.a.ERA : qVar != null && qVar.Z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        if (qVar == j$.time.temporal.a.YEAR_OF_ERA) {
            return j$.time.temporal.v.j(1L, this.f77241a <= 0 ? 1000000000L : 999999999L);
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
        int i10 = u.f77238a[((j$.time.temporal.a) qVar).ordinal()];
        int i11 = this.f77241a;
        if (i10 == 1) {
            if (i11 < 1) {
                i11 = 1 - i11;
            }
            return i11;
        }
        if (i10 == 2) {
            return i11;
        }
        if (i10 == 3) {
            return i11 < 1 ? 0 : 1;
        }
        throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(i iVar) {
        return (v) iVar.b(this);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final v h(long j10, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (v) qVar.p(this, j10);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.d0(j10);
        int i10 = u.f77238a[aVar.ordinal()];
        int i11 = this.f77241a;
        if (i10 == 1) {
            if (i11 < 1) {
                j10 = 1 - j10;
            }
            return r((int) j10);
        }
        if (i10 == 2) {
            return r((int) j10);
        }
        if (i10 == 3) {
            return e(j$.time.temporal.a.ERA) == j10 ? this : r(1 - i11);
        }
        throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final v l(long j10, j$.time.temporal.t tVar) {
        if (!(tVar instanceof ChronoUnit)) {
            return (v) tVar.p(this, j10);
        }
        int i10 = u.f77239b[((ChronoUnit) tVar).ordinal()];
        if (i10 == 1) {
            return K(j10);
        }
        if (i10 == 2) {
            return K(Math.multiplyExact(j10, 10));
        }
        if (i10 == 3) {
            return K(Math.multiplyExact(j10, 100));
        }
        if (i10 == 4) {
            return K(Math.multiplyExact(j10, 1000));
        }
        if (i10 == 5) {
            j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
            return h(Math.addExact(e(aVar), j10), aVar);
        }
        throw new j$.time.temporal.u("Unsupported unit: " + tVar);
    }

    public final v K(long j10) {
        return j10 == 0 ? this : r(j$.time.temporal.a.YEAR.c0(((long) this.f77241a) + j10));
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
            return ChronoUnit.YEARS;
        }
        return super.a(sVar);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.l b(j$.time.temporal.l lVar) {
        if (!j$.time.chrono.m.G(lVar).equals(j$.time.chrono.t.f77032d)) {
            throw new c("Adjustment only supported on ISO date-time");
        }
        return lVar.h(this.f77241a, j$.time.temporal.a.YEAR);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            return this.f77241a == ((v) obj).f77241a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f77241a;
    }

    public final String toString() {
        return Integer.toString(this.f77241a);
    }

    private Object writeReplace() {
        return new t((byte) 11, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void W(DataOutput dataOutput) {
        dataOutput.writeInt(this.f77241a);
    }
}
