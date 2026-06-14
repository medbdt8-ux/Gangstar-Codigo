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
public final class OffsetDateTime implements j$.time.temporal.l, j$.time.temporal.m, Comparable<OffsetDateTime>, Serializable {
    private static final long serialVersionUID = 2287754244819255394L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocalDateTime f76970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ZoneOffset f76971b;

    @Override // java.lang.Comparable
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int iZ;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        ZoneOffset zoneOffset = offsetDateTime2.f76971b;
        ZoneOffset zoneOffset2 = this.f76971b;
        if (zoneOffset2.equals(zoneOffset)) {
            iZ = toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime());
        } else {
            LocalDateTime localDateTime = this.f76970a;
            long jB0 = localDateTime.b0(zoneOffset2);
            ZoneOffset zoneOffset3 = offsetDateTime2.f76971b;
            LocalDateTime localDateTime2 = offsetDateTime2.f76970a;
            int iCompare = Long.compare(jB0, localDateTime2.b0(zoneOffset3));
            iZ = iCompare == 0 ? localDateTime.n().Z() - localDateTime2.n().Z() : iCompare;
        }
        return iZ == 0 ? toLocalDateTime().compareTo(offsetDateTime2.toLocalDateTime()) : iZ;
    }

    static {
        LocalDateTime localDateTime = LocalDateTime.f76966c;
        ZoneOffset zoneOffset = ZoneOffset.f76976g;
        localDateTime.getClass();
        r(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.f76967d;
        ZoneOffset zoneOffset2 = ZoneOffset.f76975f;
        localDateTime2.getClass();
        r(localDateTime2, zoneOffset2);
    }

    public static OffsetDateTime r(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return new OffsetDateTime(localDateTime, zoneOffset);
    }

    public static OffsetDateTime C(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset zoneOffsetD = zoneId.C().d(instant);
        return new OffsetDateTime(LocalDateTime.g0(instant.getEpochSecond(), instant.getNano(), zoneOffsetD), zoneOffsetD);
    }

    private OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "dateTime");
        this.f76970a = localDateTime;
        Objects.requireNonNull(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        this.f76971b = zoneOffset;
    }

    private OffsetDateTime W(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f76970a == localDateTime && this.f76971b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        return (qVar instanceof j$.time.temporal.a) || (qVar != null && qVar.Z(this));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) qVar).C();
            }
            return this.f76970a.k(qVar);
        }
        return qVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i10 = q.f77178a[((j$.time.temporal.a) qVar).ordinal()];
            if (i10 == 1) {
                throw new j$.time.temporal.u("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i10 == 2) {
                return this.f76971b.e0();
            }
            return this.f76970a.g(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i10 = q.f77178a[((j$.time.temporal.a) qVar).ordinal()];
            ZoneOffset zoneOffset = this.f76971b;
            LocalDateTime localDateTime = this.f76970a;
            if (i10 == 1) {
                return localDateTime.b0(zoneOffset);
            }
            if (i10 == 2) {
                return zoneOffset.e0();
            }
            return localDateTime.e(qVar);
        }
        return qVar.r(this);
    }

    public LocalDateTime toLocalDateTime() {
        return this.f76970a;
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(i iVar) {
        return W(this.f76970a.n0(iVar), this.f76971b);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l h(long j10, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i10 = q.f77178a[aVar.ordinal()];
            ZoneOffset zoneOffset = this.f76971b;
            LocalDateTime localDateTime = this.f76970a;
            if (i10 == 1) {
                return C(Instant.ofEpochSecond(j10, localDateTime.K()), zoneOffset);
            }
            if (i10 == 2) {
                return W(localDateTime, ZoneOffset.h0(aVar.c0(j10)));
            }
            return W(localDateTime.h(j10, qVar), zoneOffset);
        }
        return (OffsetDateTime) qVar.p(this, j10);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime l(long j10, j$.time.temporal.t tVar) {
        if (tVar instanceof ChronoUnit) {
            return W(this.f76970a.l(j10, tVar), this.f76971b);
        }
        return (OffsetDateTime) tVar.p(this, j10);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, tVar).l(1L, tVar) : l(-j10, tVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.d() || sVar == j$.time.temporal.r.f()) {
            return this.f76971b;
        }
        if (sVar == j$.time.temporal.r.g()) {
            return null;
        }
        j$.time.temporal.s sVarB = j$.time.temporal.r.b();
        LocalDateTime localDateTime = this.f76970a;
        if (sVar == sVarB) {
            return localDateTime.l0();
        }
        if (sVar == j$.time.temporal.r.c()) {
            return localDateTime.n();
        }
        if (sVar == j$.time.temporal.r.a()) {
            return j$.time.chrono.t.f77032d;
        }
        if (sVar == j$.time.temporal.r.e()) {
            return ChronoUnit.NANOS;
        }
        return sVar.i(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.l b(j$.time.temporal.l lVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        LocalDateTime localDateTime = this.f76970a;
        return lVar.h(localDateTime.l0().v(), aVar).h(localDateTime.n().n0(), j$.time.temporal.a.NANO_OF_DAY).h(this.f76971b.e0(), j$.time.temporal.a.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OffsetDateTime)) {
            return false;
        }
        OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
        return this.f76970a.equals(offsetDateTime.f76970a) && this.f76971b.equals(offsetDateTime.f76971b);
    }

    public final int hashCode() {
        return this.f76970a.hashCode() ^ this.f76971b.hashCode();
    }

    public final String toString() {
        return this.f76970a.toString() + this.f76971b.toString();
    }

    private Object writeReplace() {
        return new t((byte) 10, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        this.f76970a.p0(objectOutput);
        this.f76971b.k0(objectOutput);
    }

    static OffsetDateTime V(ObjectInput objectInput) {
        LocalDateTime localDateTime = LocalDateTime.f76966c;
        i iVar = i.f77156d;
        return new OffsetDateTime(LocalDateTime.f0(i.i0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.m0(objectInput)), ZoneOffset.j0(objectInput));
    }
}
