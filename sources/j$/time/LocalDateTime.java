package j$.time;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.tapjoy.TapjoyCacheKt;
import com.vungle.ads.internal.signals.SignalManager;
import io.didomi.sdk.config.app.SyncConfiguration;
import j$.time.chrono.InterfaceC4092b;
import j$.time.chrono.InterfaceC4095e;
import j$.time.chrono.InterfaceC4100j;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class LocalDateTime implements j$.time.temporal.l, j$.time.temporal.m, InterfaceC4095e, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LocalDateTime f76966c = f0(i.f77156d, l.f77164e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LocalDateTime f76967d = f0(i.f77157e, l.f77165f);
    private static final long serialVersionUID = 6207766400415563566L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f76968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f76969b;

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        ChronoUnit chronoUnit = (ChronoUnit) tVar;
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, chronoUnit).l(1L, chronoUnit) : l(-j10, chronoUnit);
    }

    @Override // j$.time.chrono.InterfaceC4095e
    public final InterfaceC4092b o() {
        return this.f76968a;
    }

    @Override // j$.time.chrono.InterfaceC4095e
    public final InterfaceC4100j I(ZoneId zoneId) {
        return ZonedDateTime.V(this, zoneId, null);
    }

    public static LocalDateTime d0(int i10) {
        return new LocalDateTime(i.i0(i10, 12, 31), l.d0(0));
    }

    public static LocalDateTime e0(int i10, int i11, int i12, int i13, int i14, int i15) {
        return new LocalDateTime(i.i0(i10, i11, i12), l.e0(i13, i14, i15, 0));
    }

    public static LocalDateTime f0(i iVar, l lVar) {
        Objects.requireNonNull(iVar, "date");
        Objects.requireNonNull(lVar, "time");
        return new LocalDateTime(iVar, lVar);
    }

    public static LocalDateTime ofInstant(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return g0(instant.getEpochSecond(), instant.getNano(), zoneId.C().d(instant));
    }

    public static LocalDateTime g0(long j10, int i10, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        long j11 = i10;
        j$.time.temporal.a.NANO_OF_SECOND.d0(j11);
        long jE0 = j10 + ((long) zoneOffset.e0());
        long j12 = SyncConfiguration.DEFAULT_FREQUENCY;
        return new LocalDateTime(i.k0(Math.floorDiv(jE0, j12)), l.f0((((long) ((int) Math.floorMod(jE0, j12))) * 1000000000) + j11));
    }

    public static LocalDateTime C(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (temporalAccessor instanceof ZonedDateTime) {
            return ((ZonedDateTime) temporalAccessor).c0();
        }
        if (temporalAccessor instanceof OffsetDateTime) {
            return ((OffsetDateTime) temporalAccessor).toLocalDateTime();
        }
        try {
            return new LocalDateTime(i.K(temporalAccessor), l.K(temporalAccessor));
        } catch (c e10) {
            throw new c("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e10);
        }
    }

    private LocalDateTime(i iVar, l lVar) {
        this.f76968a = iVar;
        this.f76969b = lVar;
    }

    private LocalDateTime o0(i iVar, l lVar) {
        return (this.f76968a == iVar && this.f76969b == lVar) ? this : new LocalDateTime(iVar, lVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar != null && qVar.Z(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        return aVar.W() || aVar.e0();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).e0() ? this.f76969b.k(qVar) : this.f76968a.k(qVar);
        }
        return qVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).e0() ? this.f76969b.g(qVar) : this.f76968a.g(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).e0() ? this.f76969b.e(qVar) : this.f76968a.e(qVar);
        }
        return qVar.r(this);
    }

    private int r(LocalDateTime localDateTime) {
        int iR = this.f76968a.r(localDateTime.f76968a);
        return iR == 0 ? this.f76969b.compareTo(localDateTime.f76969b) : iR;
    }

    public final i l0() {
        return this.f76968a;
    }

    public final int W() {
        return this.f76968a.d0();
    }

    @Override // j$.time.chrono.InterfaceC4095e
    public final l n() {
        return this.f76969b;
    }

    public final int V() {
        return this.f76969b.c0();
    }

    public final int K() {
        return this.f76969b.Z();
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(i iVar) {
        return o0(iVar, this.f76969b);
    }

    public final LocalDateTime n0(i iVar) {
        return o0(iVar, this.f76969b);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime h(long j10, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            boolean zE0 = ((j$.time.temporal.a) qVar).e0();
            l lVar = this.f76969b;
            i iVar = this.f76968a;
            if (zE0) {
                return o0(iVar, lVar.h(j10, qVar));
            }
            return o0(iVar.h(j10, qVar), lVar);
        }
        return (LocalDateTime) qVar.p(this, j10);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime l(long j10, j$.time.temporal.t tVar) {
        if (!(tVar instanceof ChronoUnit)) {
            return (LocalDateTime) tVar.p(this, j10);
        }
        switch (j.f77161a[((ChronoUnit) tVar).ordinal()]) {
            case 1:
                return k0(this.f76968a, 0L, 0L, 0L, j10);
            case 2:
                LocalDateTime localDateTimeI0 = i0(j10 / 86400000000L);
                return localDateTimeI0.k0(localDateTimeI0.f76968a, 0L, 0L, 0L, (j10 % 86400000000L) * 1000);
            case 3:
                LocalDateTime localDateTimeI02 = i0(j10 / SignalManager.TWENTY_FOUR_HOURS_MILLIS);
                return localDateTimeI02.k0(localDateTimeI02.f76968a, 0L, 0L, 0L, (j10 % SignalManager.TWENTY_FOUR_HOURS_MILLIS) * 1000000);
            case 4:
                return j0(j10);
            case 5:
                return k0(this.f76968a, 0L, j10, 0L, 0L);
            case 6:
                return k0(this.f76968a, j10, 0L, 0L, 0L);
            case 7:
                LocalDateTime localDateTimeI03 = i0(j10 / 256);
                return localDateTimeI03.k0(localDateTimeI03.f76968a, (j10 % 256) * 12, 0L, 0L, 0L);
            default:
                return o0(this.f76968a.l(j10, tVar), this.f76969b);
        }
    }

    public final LocalDateTime i0(long j10) {
        return o0(this.f76968a.n0(j10), this.f76969b);
    }

    public final LocalDateTime j0(long j10) {
        return k0(this.f76968a, 0L, 0L, j10, 0L);
    }

    @Override // j$.time.chrono.InterfaceC4095e
    /* JADX INFO: renamed from: j */
    public final InterfaceC4095e c(long j10, ChronoUnit chronoUnit) {
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, chronoUnit).l(1L, chronoUnit) : l(-j10, chronoUnit);
    }

    private LocalDateTime k0(i iVar, long j10, long j11, long j12, long j13) {
        long j14 = j10 | j11 | j12 | j13;
        l lVarF0 = this.f76969b;
        if (j14 == 0) {
            return o0(iVar, lVarF0);
        }
        long j15 = j10 / 24;
        long j16 = j15 + (j11 / 1440) + (j12 / TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) + (j13 / 86400000000000L);
        long j17 = 1;
        long j18 = ((j10 % 24) * 3600000000000L) + ((j11 % 1440) * 60000000000L) + ((j12 % TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) * 1000000000) + (j13 % 86400000000000L);
        long jN0 = lVarF0.n0();
        long j19 = (j18 * j17) + jN0;
        long jFloorDiv = Math.floorDiv(j19, 86400000000000L) + (j16 * j17);
        long jFloorMod = Math.floorMod(j19, 86400000000000L);
        if (jFloorMod != jN0) {
            lVarF0 = l.f0(jFloorMod);
        }
        return o0(iVar.n0(jFloorDiv), lVarF0);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.b()) {
            return this.f76968a;
        }
        return super.a(sVar);
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.a(this);
    }

    @Override // j$.time.chrono.InterfaceC4095e, java.lang.Comparable
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final int compareTo(InterfaceC4095e interfaceC4095e) {
        if (interfaceC4095e instanceof LocalDateTime) {
            return r((LocalDateTime) interfaceC4095e);
        }
        return super.compareTo(interfaceC4095e);
    }

    public final boolean Z(LocalDateTime localDateTime) {
        if (localDateTime != null) {
            return r(localDateTime) > 0;
        }
        long jV = this.f76968a.v();
        long jV2 = localDateTime.f76968a.v();
        return jV > jV2 || (jV == jV2 && this.f76969b.n0() > localDateTime.f76969b.n0());
    }

    public final boolean c0(LocalDateTime localDateTime) {
        if (localDateTime != null) {
            return r(localDateTime) < 0;
        }
        long jV = this.f76968a.v();
        long jV2 = localDateTime.f76968a.v();
        return jV < jV2 || (jV == jV2 && this.f76969b.n0() < localDateTime.f76969b.n0());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalDateTime)) {
            return false;
        }
        LocalDateTime localDateTime = (LocalDateTime) obj;
        return this.f76968a.equals(localDateTime.f76968a) && this.f76969b.equals(localDateTime.f76969b);
    }

    public final int hashCode() {
        return this.f76968a.hashCode() ^ this.f76969b.hashCode();
    }

    public final String toString() {
        return this.f76968a.toString() + "T" + this.f76969b.toString();
    }

    private Object writeReplace() {
        return new t((byte) 5, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void p0(DataOutput dataOutput) {
        this.f76968a.w0(dataOutput);
        this.f76969b.r0(dataOutput);
    }
}
