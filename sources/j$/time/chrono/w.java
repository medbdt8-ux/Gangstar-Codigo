package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends AbstractC4091a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f77035d = new w();
    private static final long serialVersionUID = 459996390165777884L;

    private w() {
    }

    @Override // j$.time.chrono.m
    public final String s() {
        return "Japanese";
    }

    @Override // j$.time.chrono.m
    public final String U() {
        return "japanese";
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b H(int i10, int i11, int i12) {
        return new y(j$.time.i.i0(i10, i11, i12));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b A(int i10, int i11) {
        return new y(j$.time.i.l0(i10, i11));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b q(long j10) {
        return new y(j$.time.i.k0(j10));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b N() {
        return new y(j$.time.i.K(j$.time.i.h0(j$.time.b.b())));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b t(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof y) {
            return (y) temporalAccessor;
        }
        return new y(j$.time.i.K(temporalAccessor));
    }

    @Override // j$.time.chrono.m
    public final boolean E(long j10) {
        return t.f77032d.E(j10);
    }

    @Override // j$.time.chrono.m
    public final int w(n nVar, int i10) {
        if (!(nVar instanceof z)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        z zVar = (z) nVar;
        int iD0 = (zVar.s().d0() + i10) - 1;
        if (i10 == 1) {
            return iD0;
        }
        if (iD0 < -999999999 || iD0 > 999999999 || iD0 < zVar.s().d0() || nVar != z.q(j$.time.i.i0(iD0, 1, 1))) {
            throw new j$.time.c("Invalid yearOfEra value");
        }
        return iD0;
    }

    @Override // j$.time.chrono.m
    public final n Q(int i10) {
        return z.w(i10);
    }

    @Override // j$.time.chrono.m
    public final List D() {
        return j$.time.f.c(z.A());
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.v X(j$.time.temporal.a aVar) {
        switch (v.f77034a[aVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                throw new j$.time.temporal.u("Unsupported field: " + aVar);
            case 5:
                return j$.time.temporal.v.k(1L, z.y(), 999999999 - z.r().s().d0());
            case 6:
                return j$.time.temporal.v.k(1L, z.x(), j$.time.temporal.a.DAY_OF_YEAR.C().d());
            case 7:
                return j$.time.temporal.v.j(y.f77037d.d0(), 999999999L);
            case 8:
                return j$.time.temporal.v.j(z.f77041d.p(), z.r().p());
            default:
                return aVar.C();
        }
    }

    @Override // j$.time.chrono.AbstractC4091a, j$.time.chrono.m
    public final InterfaceC4092b S(Map map, j$.time.format.F f10) {
        return (y) super.S(map, f10);
    }

    @Override // j$.time.chrono.AbstractC4091a
    final InterfaceC4092b Z(Map map, j$.time.format.F f10) {
        y yVarE0;
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        Long l10 = (Long) map.get(aVar);
        z zVarW = l10 != null ? z.w(X(aVar).a(l10.longValue(), aVar)) : null;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR_OF_ERA;
        Long l11 = (Long) map.get(aVar2);
        int iA = l11 != null ? X(aVar2).a(l11.longValue(), aVar2) : 0;
        if (zVarW == null && l11 != null && !map.containsKey(j$.time.temporal.a.YEAR) && f10 != j$.time.format.F.STRICT) {
            zVarW = z.A()[z.A().length - 1];
        }
        if (l11 != null && zVarW != null) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                j$.time.temporal.a aVar4 = j$.time.temporal.a.DAY_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    map.remove(aVar);
                    map.remove(aVar2);
                    if (f10 == j$.time.format.F.LENIENT) {
                        return new y(j$.time.i.i0((zVarW.s().d0() + iA) - 1, 1, 1)).Z(Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), ChronoUnit.MONTHS).Z(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), ChronoUnit.DAYS);
                    }
                    int iA2 = X(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int iA3 = X(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    if (f10 != j$.time.format.F.SMART) {
                        j$.time.i iVar = y.f77037d;
                        j$.time.i iVarI0 = j$.time.i.i0((zVarW.s().d0() + iA) - 1, iA2, iA3);
                        if (iVarI0.e0(zVarW.s()) || zVarW != z.q(iVarI0)) {
                            throw new j$.time.c("year, month, and day not valid for Era");
                        }
                        return new y(zVarW, iA, iVarI0);
                    }
                    if (iA < 1) {
                        throw new j$.time.c("Invalid YearOfEra: " + iA);
                    }
                    int iD0 = (zVarW.s().d0() + iA) - 1;
                    try {
                        yVarE0 = new y(j$.time.i.i0(iD0, iA2, iA3));
                    } catch (j$.time.c unused) {
                        yVarE0 = new y(j$.time.i.i0(iD0, iA2, 1)).e0(new j$.time.temporal.o(0));
                    }
                    if (yVarE0.W() == zVarW || yVarE0.g(j$.time.temporal.a.YEAR_OF_ERA) <= 1 || iA <= 1) {
                        return yVarE0;
                    }
                    throw new j$.time.c("Invalid YearOfEra for Era: " + zVarW + " " + iA);
                }
            }
            j$.time.temporal.a aVar5 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar5)) {
                map.remove(aVar);
                map.remove(aVar2);
                if (f10 == j$.time.format.F.LENIENT) {
                    return new y(j$.time.i.l0((zVarW.s().d0() + iA) - 1, 1)).Z(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), ChronoUnit.DAYS);
                }
                int iA4 = X(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5);
                j$.time.i iVar2 = y.f77037d;
                j$.time.i iVarL0 = iA == 1 ? j$.time.i.l0(zVarW.s().d0(), (zVarW.s().Z() + iA4) - 1) : j$.time.i.l0((zVarW.s().d0() + iA) - 1, iA4);
                if (iVarL0.e0(zVarW.s()) || zVarW != z.q(iVarL0)) {
                    throw new j$.time.c("Invalid parameters");
                }
                return new y(zVarW, iA, iVarL0);
            }
        }
        return null;
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4100j y(Instant instant, ZoneId zoneId) {
        return l.K(this, instant, zoneId);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    Object writeReplace() {
        return new F((byte) 1, this);
    }
}
