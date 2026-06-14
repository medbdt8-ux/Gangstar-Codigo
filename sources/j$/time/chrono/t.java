package j$.time.chrono;

import androidx.exifinterface.media.ExifInterface;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends AbstractC4091a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f77032d = new t();
    private static final long serialVersionUID = -1440403870442975015L;

    @Override // j$.time.chrono.m
    public final n Q(int i10) {
        if (i10 == 0) {
            return u.BCE;
        }
        if (i10 == 1) {
            return u.CE;
        }
        throw new j$.time.c("Invalid era: " + i10);
    }

    private t() {
    }

    @Override // j$.time.chrono.m
    public final String s() {
        return ExifInterface.TAG_RW2_ISO;
    }

    @Override // j$.time.chrono.m
    public final String U() {
        return "iso8601";
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b H(int i10, int i11, int i12) {
        return j$.time.i.i0(i10, i11, i12);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b A(int i10, int i11) {
        return j$.time.i.l0(i10, i11);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b q(long j10) {
        return j$.time.i.k0(j10);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b t(TemporalAccessor temporalAccessor) {
        return j$.time.i.K(temporalAccessor);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4095e x(LocalDateTime localDateTime) {
        return LocalDateTime.C(localDateTime);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4100j y(Instant instant, ZoneId zoneId) {
        return ZonedDateTime.K(instant, zoneId);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b N() {
        return j$.time.i.K(j$.time.i.h0(j$.time.b.b()));
    }

    @Override // j$.time.chrono.m
    public final boolean E(long j10) {
        return (3 & j10) == 0 && (j10 % 100 != 0 || j10 % 400 == 0);
    }

    @Override // j$.time.chrono.m
    public final int w(n nVar, int i10) {
        if (nVar instanceof u) {
            return nVar == u.CE ? i10 : 1 - i10;
        }
        throw new ClassCastException("Era must be IsoEra");
    }

    @Override // j$.time.chrono.m
    public final List D() {
        return j$.time.f.c(u.values());
    }

    @Override // j$.time.chrono.AbstractC4091a, j$.time.chrono.m
    public final InterfaceC4092b S(Map map, j$.time.format.F f10) {
        return (j$.time.i) super.S(map, f10);
    }

    @Override // j$.time.chrono.AbstractC4091a
    final void V(Map map, j$.time.format.F f10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l10 = (Long) map.remove(aVar);
        if (l10 != null) {
            if (f10 != j$.time.format.F.LENIENT) {
                aVar.d0(l10.longValue());
            }
            AbstractC4091a.p(map, j$.time.temporal.a.MONTH_OF_YEAR, ((int) Math.floorMod(l10.longValue(), r4)) + 1);
            AbstractC4091a.p(map, j$.time.temporal.a.YEAR, Math.floorDiv(l10.longValue(), 12));
        }
    }

    @Override // j$.time.chrono.AbstractC4091a
    final InterfaceC4092b Z(Map map, j$.time.format.F f10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l10 = (Long) map.remove(aVar);
        if (l10 != null) {
            if (f10 != j$.time.format.F.LENIENT) {
                aVar.d0(l10.longValue());
            }
            Long l11 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (l11 != null) {
                if (l11.longValue() == 1) {
                    AbstractC4091a.p(map, j$.time.temporal.a.YEAR, l10.longValue());
                    return null;
                }
                if (l11.longValue() == 0) {
                    AbstractC4091a.p(map, j$.time.temporal.a.YEAR, Math.subtractExact(1L, l10.longValue()));
                    return null;
                }
                throw new j$.time.c("Invalid value for era: " + l11);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            Long l12 = (Long) map.get(aVar2);
            if (f10 != j$.time.format.F.STRICT) {
                AbstractC4091a.p(map, aVar2, (l12 == null || l12.longValue() > 0) ? l10.longValue() : Math.subtractExact(1L, l10.longValue()));
                return null;
            }
            if (l12 != null) {
                long jLongValue = l12.longValue();
                long jLongValue2 = l10.longValue();
                if (jLongValue <= 0) {
                    jLongValue2 = Math.subtractExact(1L, jLongValue2);
                }
                AbstractC4091a.p(map, aVar2, jLongValue2);
                return null;
            }
            map.put(aVar, l10);
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        aVar3.d0(((Long) map.get(aVar3)).longValue());
        return null;
    }

    @Override // j$.time.chrono.AbstractC4091a
    final InterfaceC4092b W(Map map, j$.time.format.F f10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iC0 = aVar.c0(((Long) map.remove(aVar)).longValue());
        boolean z10 = true;
        if (f10 == j$.time.format.F.LENIENT) {
            return j$.time.i.i0(iC0, 1, 1).o0(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L)).n0(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L));
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iC02 = aVar2.c0(((Long) map.remove(aVar2)).longValue());
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iC03 = aVar3.c0(((Long) map.remove(aVar3)).longValue());
        if (f10 == j$.time.format.F.SMART) {
            if (iC02 == 4 || iC02 == 6 || iC02 == 9 || iC02 == 11) {
                iC03 = Math.min(iC03, 30);
            } else if (iC02 == 2) {
                j$.time.n nVar = j$.time.n.FEBRUARY;
                long j10 = iC0;
                int i10 = j$.time.v.f77240b;
                if ((3 & j10) != 0 || (j10 % 100 == 0 && j10 % 400 != 0)) {
                    z10 = false;
                }
                iC03 = Math.min(iC03, nVar.C(z10));
            }
        }
        return j$.time.i.i0(iC0, iC02, iC03);
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.v X(j$.time.temporal.a aVar) {
        return aVar.C();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    Object writeReplace() {
        return new F((byte) 1, this);
    }
}
