package j$.time;

import androidx.media3.common.PlaybackException;
import io.didomi.sdk.config.app.SyncConfiguration;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class Instant implements j$.time.temporal.l, j$.time.temporal.m, Comparable<Instant>, Serializable {
    private static final long serialVersionUID = -665713676816604388L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f76964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f76965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Instant f76963c = new Instant(0, 0);
    public static final Instant MIN = ofEpochSecond(-31557014167219200L, 0);
    public static final Instant MAX = ofEpochSecond(31556889864403199L, 999999999);

    public static Instant now() {
        C4090a.f76982b.getClass();
        return ofEpochMilli(System.currentTimeMillis());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int iCompare = Long.compare(this.f76964a, instant2.f76964a);
        return iCompare != 0 ? iCompare : this.f76965b - instant2.f76965b;
    }

    public static Instant C(long j10) {
        return r(j10, 0);
    }

    public static Instant ofEpochSecond(long j10, long j11) {
        return r(Math.addExact(j10, Math.floorDiv(j11, 1000000000L)), (int) Math.floorMod(j11, 1000000000L));
    }

    public static Instant ofEpochMilli(long j10) {
        long j11 = 1000;
        return r(Math.floorDiv(j10, j11), ((int) Math.floorMod(j10, j11)) * PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    public static Instant from(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof Instant) {
            return (Instant) temporalAccessor;
        }
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            return ofEpochSecond(temporalAccessor.e(j$.time.temporal.a.INSTANT_SECONDS), temporalAccessor.g(j$.time.temporal.a.NANO_OF_SECOND));
        } catch (c e10) {
            throw new c("Unable to obtain Instant from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName(), e10);
        }
    }

    private static Instant r(long j10, int i10) {
        if ((((long) i10) | j10) == 0) {
            return f76963c;
        }
        if (j10 < -31557014167219200L || j10 > 31556889864403199L) {
            throw new c("Instant exceeds minimum or maximum instant");
        }
        return new Instant(j10, i10);
    }

    private Instant(long j10, int i10) {
        this.f76964a = j10;
        this.f76965b = i10;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        return qVar instanceof j$.time.temporal.a ? qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.NANO_OF_SECOND || qVar == j$.time.temporal.a.MICRO_OF_SECOND || qVar == j$.time.temporal.a.MILLI_OF_SECOND : qVar != null && qVar.Z(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return super.k(qVar).a(qVar.r(this), qVar);
        }
        int i10 = g.f77152a[((j$.time.temporal.a) qVar).ordinal()];
        int i11 = this.f76965b;
        if (i10 == 1) {
            return i11;
        }
        if (i10 == 2) {
            return i11 / 1000;
        }
        if (i10 == 3) {
            return i11 / PlaybackException.CUSTOM_ERROR_CODE_BASE;
        }
        if (i10 == 4) {
            j$.time.temporal.a.INSTANT_SECONDS.c0(this.f76964a);
        }
        throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        int i10;
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar.r(this);
        }
        int i11 = g.f77152a[((j$.time.temporal.a) qVar).ordinal()];
        int i12 = this.f76965b;
        if (i11 == 1) {
            return i12;
        }
        if (i11 == 2) {
            i10 = i12 / 1000;
        } else {
            if (i11 != 3) {
                if (i11 == 4) {
                    return this.f76964a;
                }
                throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
            }
            i10 = i12 / PlaybackException.CUSTOM_ERROR_CODE_BASE;
        }
        return i10;
    }

    public long getEpochSecond() {
        return this.f76964a;
    }

    public int getNano() {
        return this.f76965b;
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(i iVar) {
        return (Instant) iVar.b(this);
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l h(long j10, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return (Instant) qVar.p(this, j10);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        aVar.d0(j10);
        int i10 = g.f77152a[aVar.ordinal()];
        int i11 = this.f76965b;
        long j11 = this.f76964a;
        if (i10 != 1) {
            if (i10 == 2) {
                int i12 = ((int) j10) * 1000;
                if (i12 != i11) {
                    return r(j11, i12);
                }
            } else if (i10 == 3) {
                int i13 = ((int) j10) * PlaybackException.CUSTOM_ERROR_CODE_BASE;
                if (i13 != i11) {
                    return r(j11, i13);
                }
            } else {
                if (i10 != 4) {
                    throw new j$.time.temporal.u(d.a("Unsupported field: ", qVar));
                }
                if (j10 != j11) {
                    return r(j10, i11);
                }
            }
        } else if (j10 != i11) {
            return r(j11, (int) j10);
        }
        return this;
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final Instant l(long j10, j$.time.temporal.t tVar) {
        if (!(tVar instanceof ChronoUnit)) {
            return (Instant) tVar.p(this, j10);
        }
        switch (g.f77153b[((ChronoUnit) tVar).ordinal()]) {
            case 1:
                return K(0L, j10);
            case 2:
                return K(j10 / 1000000, (j10 % 1000000) * 1000);
            case 3:
                return K(j10 / 1000, (j10 % 1000) * 1000000);
            case 4:
                return K(j10, 0L);
            case 5:
                return K(Math.multiplyExact(j10, 60), 0L);
            case 6:
                return K(Math.multiplyExact(j10, 3600), 0L);
            case 7:
                return K(Math.multiplyExact(j10, 43200), 0L);
            case 8:
                return K(Math.multiplyExact(j10, SyncConfiguration.DEFAULT_FREQUENCY), 0L);
            default:
                throw new j$.time.temporal.u("Unsupported unit: " + tVar);
        }
    }

    private Instant K(long j10, long j11) {
        if ((j10 | j11) == 0) {
            return this;
        }
        return ofEpochSecond(Math.addExact(Math.addExact(this.f76964a, j10), j11 / 1000000000), ((long) this.f76965b) + (j11 % 1000000000));
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l c(long j10, j$.time.temporal.t tVar) {
        return j10 == Long.MIN_VALUE ? l(Long.MAX_VALUE, tVar).l(1L, tVar) : l(-j10, tVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.e()) {
            return ChronoUnit.NANOS;
        }
        if (sVar == j$.time.temporal.r.a() || sVar == j$.time.temporal.r.g() || sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.d() || sVar == j$.time.temporal.r.b() || sVar == j$.time.temporal.r.c()) {
            return null;
        }
        return sVar.i(this);
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.l b(j$.time.temporal.l lVar) {
        return lVar.h(this.f76964a, j$.time.temporal.a.INSTANT_SECONDS).h(this.f76965b, j$.time.temporal.a.NANO_OF_SECOND);
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.C(this, zoneOffset);
    }

    public long toEpochMilli() {
        long j10 = this.f76964a;
        return (j10 >= 0 || this.f76965b <= 0) ? Math.addExact(Math.multiplyExact(j10, 1000), r5 / PlaybackException.CUSTOM_ERROR_CODE_BASE) : Math.addExact(Math.multiplyExact(j10 + 1, 1000), (r5 / PlaybackException.CUSTOM_ERROR_CODE_BASE) - 1000);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.f76964a == instant.f76964a && this.f76965b == instant.f76965b;
    }

    public int hashCode() {
        long j10 = this.f76964a;
        return (this.f76965b * 51) + ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return DateTimeFormatter.f77055f.a(this);
    }

    private Object writeReplace() {
        return new t((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void W(DataOutput dataOutput) {
        dataOutput.writeLong(this.f76964a);
        dataOutput.writeInt(this.f76965b);
    }
}
