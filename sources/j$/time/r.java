package j$.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import j$.time.temporal.ChronoUnit;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements j$.time.temporal.l, j$.time.temporal.m, Comparable, Serializable {
    private static final long serialVersionUID = 7264499704384272492L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f77179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ZoneOffset f77180b;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        r rVar = (r) obj;
        ZoneOffset zoneOffset = rVar.f77180b;
        ZoneOffset zoneOffset2 = this.f77180b;
        boolean zEquals = zoneOffset2.equals(zoneOffset);
        l lVar = rVar.f77179a;
        l lVar2 = this.f77179a;
        if (zEquals) {
            return lVar2.compareTo(lVar);
        }
        int iCompare = Long.compare(lVar2.n0() - (((long) zoneOffset2.e0()) * 1000000000), lVar.n0() - (((long) rVar.f77180b.e0()) * 1000000000));
        return iCompare == 0 ? lVar2.compareTo(lVar) : iCompare;
    }

    static {
        l lVar = l.f77164e;
        ZoneOffset zoneOffset = ZoneOffset.f76976g;
        lVar.getClass();
        r(lVar, zoneOffset);
        l lVar2 = l.f77165f;
        ZoneOffset zoneOffset2 = ZoneOffset.f76975f;
        lVar2.getClass();
        r(lVar2, zoneOffset2);
    }

    public static r r(l lVar, ZoneOffset zoneOffset) {
        return new r(lVar, zoneOffset);
    }

    private r(l lVar, ZoneOffset zoneOffset) {
        Objects.requireNonNull(lVar, "time");
        this.f77179a = lVar;
        Objects.requireNonNull(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        this.f77180b = zoneOffset;
    }

    private r V(l lVar, ZoneOffset zoneOffset) {
        return (this.f77179a == lVar && this.f77180b.equals(zoneOffset)) ? this : new r(lVar, zoneOffset);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? ((j$.time.temporal.a) qVar).e0() || qVar == j$.time.temporal.a.OFFSET_SECONDS : qVar != null && qVar.Z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) qVar).C();
            }
            return this.f77179a.k(qVar);
        }
        return qVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return this.f77180b.e0();
            }
            return this.f77179a.e(qVar);
        }
        return qVar.r(this);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(i iVar) {
        return (r) iVar.b(this);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l h(long j10, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = j$.time.temporal.a.OFFSET_SECONDS;
            l lVar = this.f77179a;
            if (qVar == aVar) {
                return V(lVar, ZoneOffset.h0(((j$.time.temporal.a) qVar).c0(j10)));
            }
            return V(lVar.h(j10, qVar), this.f77180b);
        }
        return (r) qVar.p(this, j10);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final r l(long j10, j$.time.temporal.t tVar) {
        if (tVar instanceof ChronoUnit) {
            return V(this.f77179a.l(j10, tVar), this.f77180b);
        }
        return (r) tVar.p(this, j10);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, tVar).l(1L, tVar) : l(-j10, tVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.d() || sVar == j$.time.temporal.r.f()) {
            return this.f77180b;
        }
        if (((sVar == j$.time.temporal.r.g()) || (sVar == j$.time.temporal.r.a())) || sVar == j$.time.temporal.r.b()) {
            return null;
        }
        if (sVar == j$.time.temporal.r.c()) {
            return this.f77179a;
        }
        if (sVar == j$.time.temporal.r.e()) {
            return ChronoUnit.NANOS;
        }
        return sVar.i(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.l b(j$.time.temporal.l lVar) {
        return lVar.h(this.f77179a.n0(), j$.time.temporal.a.NANO_OF_DAY).h(this.f77180b.e0(), j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f77179a.equals(rVar.f77179a) && this.f77180b.equals(rVar.f77180b);
    }

    public final int hashCode() {
        return this.f77179a.hashCode() ^ this.f77180b.hashCode();
    }

    public final String toString() {
        return this.f77179a.toString() + this.f77180b.toString();
    }

    private Object writeReplace() {
        return new t((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        this.f77179a.r0(objectOutput);
        this.f77180b.k0(objectOutput);
    }

    static r K(ObjectInput objectInput) {
        return new r(l.m0(objectInput), ZoneOffset.j0(objectInput));
    }
}
