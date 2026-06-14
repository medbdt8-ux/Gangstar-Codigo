package j$.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.ironsource.C3411b4;
import j$.time.chrono.InterfaceC4092b;
import j$.time.chrono.InterfaceC4095e;
import j$.time.chrono.InterfaceC4100j;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ZonedDateTime implements j$.time.temporal.l, InterfaceC4100j, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocalDateTime f76979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ZoneOffset f76980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ZoneId f76981c;

    @Override // j$.time.chrono.InterfaceC4100j
    public final InterfaceC4095e B() {
        return this.f76979a;
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        ChronoUnit chronoUnit = (ChronoUnit) tVar;
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, chronoUnit).l(1L, chronoUnit) : l(-j10, chronoUnit);
    }

    public static ZonedDateTime now() {
        return K(Instant.ofEpochMilli(System.currentTimeMillis()), b.b().a());
    }

    public static ZonedDateTime V(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        j$.time.zone.f fVarC = zoneId.C();
        List listG = fVarC.g(localDateTime);
        if (listG.size() == 1) {
            zoneOffset = (ZoneOffset) listG.get(0);
        } else if (listG.size() == 0) {
            j$.time.zone.b bVarF = fVarC.f(localDateTime);
            localDateTime = localDateTime.j0(bVarF.C().getSeconds());
            zoneOffset = bVarF.K();
        } else if (zoneOffset == null || !listG.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) listG.get(0);
            Objects.requireNonNull(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    public static ZonedDateTime K(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return r(instant.getEpochSecond(), instant.getNano(), zoneId);
    }

    private static ZonedDateTime r(long j10, int i10, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.C().d(Instant.ofEpochSecond(j10, i10));
        return new ZonedDateTime(LocalDateTime.g0(j10, i10, zoneOffsetD), zoneId, zoneOffsetD);
    }

    public static ZonedDateTime C(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof ZonedDateTime) {
            return (ZonedDateTime) temporalAccessor;
        }
        try {
            ZoneId zoneIdR = ZoneId.r(temporalAccessor);
            j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
            if (!temporalAccessor.d(aVar)) {
                return V(LocalDateTime.f0(i.K(temporalAccessor), l.K(temporalAccessor)), zoneIdR, null);
            }
            return r(temporalAccessor.e(aVar), temporalAccessor.g(j$.time.temporal.a.NANO_OF_SECOND), zoneIdR);
        } catch (c e10) {
            throw new c("Unable to obtain ZonedDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e10);
        }
    }

    public static ZonedDateTime parse(CharSequence charSequence, DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (ZonedDateTime) dateTimeFormatter.e(charSequence, new z());
    }

    private ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f76979a = localDateTime;
        this.f76980b = zoneOffset;
        this.f76981c = zoneId;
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
            return this.f76979a.k(qVar);
        }
        return qVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i10 = A.f76960a[((j$.time.temporal.a) qVar).ordinal()];
            if (i10 == 1) {
                throw new j$.time.temporal.u("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i10 == 2) {
                return this.f76980b.e0();
            }
            return this.f76979a.g(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i10 = A.f76960a[((j$.time.temporal.a) qVar).ordinal()];
            if (i10 == 1) {
                return R();
            }
            if (i10 == 2) {
                return this.f76980b.e0();
            }
            return this.f76979a.e(qVar);
        }
        return qVar.r(this);
    }

    @Override // j$.time.chrono.InterfaceC4100j
    public final ZoneOffset F() {
        return this.f76980b;
    }

    @Override // j$.time.chrono.InterfaceC4100j
    public final ZoneId T() {
        return this.f76981c;
    }

    @Override // j$.time.chrono.InterfaceC4100j
    public final InterfaceC4100j J(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f76981c.equals(zoneId) ? this : V(this.f76979a, zoneId, this.f76980b);
    }

    public final LocalDateTime c0() {
        return this.f76979a;
    }

    @Override // j$.time.chrono.InterfaceC4100j
    public final InterfaceC4092b o() {
        return this.f76979a.l0();
    }

    @Override // j$.time.chrono.InterfaceC4100j
    public final l n() {
        return this.f76979a.n();
    }

    @Override // j$.time.chrono.InterfaceC4100j
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime m(i iVar) {
        return V(LocalDateTime.f0(iVar, this.f76979a.n()), this.f76981c, this.f76980b);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l h(long j10, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i10 = A.f76960a[aVar.ordinal()];
            LocalDateTime localDateTime = this.f76979a;
            ZoneId zoneId = this.f76981c;
            if (i10 == 1) {
                return r(j10, localDateTime.K(), zoneId);
            }
            ZoneOffset zoneOffset = this.f76980b;
            if (i10 != 2) {
                return V(localDateTime.h(j10, qVar), zoneId, zoneOffset);
            }
            ZoneOffset zoneOffsetH0 = ZoneOffset.h0(aVar.c0(j10));
            return (zoneOffsetH0.equals(zoneOffset) || !zoneId.C().g(localDateTime).contains(zoneOffsetH0)) ? this : new ZonedDateTime(localDateTime, zoneId, zoneOffsetH0);
        }
        return (ZonedDateTime) qVar.p(this, j10);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime l(long j10, j$.time.temporal.t tVar) {
        if (tVar instanceof ChronoUnit) {
            ChronoUnit chronoUnit = (ChronoUnit) tVar;
            int iCompareTo = chronoUnit.compareTo(ChronoUnit.DAYS);
            ZoneOffset zoneOffset = this.f76980b;
            ZoneId zoneId = this.f76981c;
            LocalDateTime localDateTime = this.f76979a;
            if (iCompareTo >= 0 && chronoUnit != ChronoUnit.FOREVER) {
                return V(localDateTime.l(j10, tVar), zoneId, zoneOffset);
            }
            LocalDateTime localDateTimeL = localDateTime.l(j10, tVar);
            Objects.requireNonNull(localDateTimeL, "localDateTime");
            Objects.requireNonNull(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
            Objects.requireNonNull(zoneId, "zone");
            if (zoneId.C().g(localDateTimeL).contains(zoneOffset)) {
                return new ZonedDateTime(localDateTimeL, zoneId, zoneOffset);
            }
            return r(localDateTimeL.b0(zoneOffset), localDateTimeL.K(), zoneId);
        }
        return (ZonedDateTime) tVar.p(this, j10);
    }

    @Override // j$.time.chrono.InterfaceC4100j
    /* JADX INFO: renamed from: j */
    public final InterfaceC4100j c(long j10, ChronoUnit chronoUnit) {
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, chronoUnit).l(1L, chronoUnit) : l(-j10, chronoUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.b()) {
            return this.f76979a.l0();
        }
        return super.a(sVar);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.a(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZonedDateTime)) {
            return false;
        }
        ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
        return this.f76979a.equals(zonedDateTime.f76979a) && this.f76980b.equals(zonedDateTime.f76980b) && this.f76981c.equals(zonedDateTime.f76981c);
    }

    public int hashCode() {
        return (this.f76979a.hashCode() ^ this.f76980b.hashCode()) ^ Integer.rotateLeft(this.f76981c.hashCode(), 3);
    }

    public final String toString() {
        String string = this.f76979a.toString();
        ZoneOffset zoneOffset = this.f76980b;
        String str = string + zoneOffset.toString();
        ZoneId zoneId = this.f76981c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + C3411b4.j.f36700d + zoneId.toString() + C3411b4.j.f36702e;
    }

    private Object writeReplace() {
        return new t((byte) 6, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void e0(DataOutput dataOutput) {
        this.f76979a.p0(dataOutput);
        this.f76980b.k0(dataOutput);
        this.f76981c.c0((ObjectOutput) dataOutput);
    }

    static ZonedDateTime Z(ObjectInput objectInput) throws IOException {
        LocalDateTime localDateTime = LocalDateTime.f76966c;
        i iVar = i.f77156d;
        LocalDateTime localDateTimeF0 = LocalDateTime.f0(i.i0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), l.m0(objectInput));
        ZoneOffset zoneOffsetJ0 = ZoneOffset.j0(objectInput);
        ZoneId zoneId = (ZoneId) t.a(objectInput);
        Objects.requireNonNull(zoneId, "zone");
        if ((zoneId instanceof ZoneOffset) && !zoneOffsetJ0.equals(zoneId)) {
            throw new IllegalArgumentException("ZoneId must match ZoneOffset");
        }
        return new ZonedDateTime(localDateTimeF0, zoneId, zoneOffsetJ0);
    }
}
