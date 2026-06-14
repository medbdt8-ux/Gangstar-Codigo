package j$.time.temporal;

import j$.time.format.F;
import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
abstract class g implements q {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f77194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ g[] f77195b;

    @Override // j$.time.temporal.q
    public final boolean W() {
        return true;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f77195b.clone();
    }

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.q
            public final v C() {
                return v.k(1L, 90L, 92L);
            }

            @Override // j$.time.temporal.q
            public final boolean Z(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.d(a.DAY_OF_YEAR) && temporalAccessor.d(a.MONTH_OF_YEAR) && temporalAccessor.d(a.YEAR)) {
                    q qVar = i.f77198a;
                    if (j$.time.chrono.m.G(temporalAccessor).equals(j$.time.chrono.t.f77032d)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.q
            public final v K(TemporalAccessor temporalAccessor) {
                if (!Z(temporalAccessor)) {
                    throw new u("Unsupported field: DayOfQuarter");
                }
                long jE = temporalAccessor.e(g.QUARTER_OF_YEAR);
                if (jE == 1) {
                    return j$.time.chrono.t.f77032d.E(temporalAccessor.e(a.YEAR)) ? v.j(1L, 91L) : v.j(1L, 90L);
                }
                if (jE == 2) {
                    return v.j(1L, 91L);
                }
                if (jE == 3 || jE == 4) {
                    return v.j(1L, 92L);
                }
                return C();
            }

            @Override // j$.time.temporal.q
            public final long r(TemporalAccessor temporalAccessor) {
                if (!Z(temporalAccessor)) {
                    throw new u("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.g(a.DAY_OF_YEAR) - g.f77194a[((temporalAccessor.g(a.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.t.f77032d.E(temporalAccessor.e(a.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.q
            public final l p(l lVar, long j10) {
                long jR = r(lVar);
                C().b(j10, this);
                a aVar = a.DAY_OF_YEAR;
                return lVar.h((j10 - jR) + lVar.e(aVar), aVar);
            }

            @Override // j$.time.temporal.q
            public final TemporalAccessor V(HashMap map, TemporalAccessor temporalAccessor, F f10) {
                long jSubtractExact;
                j$.time.i iVarO0;
                a aVar = a.YEAR;
                Long l10 = (Long) map.get(aVar);
                q qVar = g.QUARTER_OF_YEAR;
                Long l11 = (Long) map.get(qVar);
                if (l10 == null || l11 == null) {
                    return null;
                }
                int iC0 = aVar.c0(l10.longValue());
                long jLongValue = ((Long) map.get(g.DAY_OF_QUARTER)).longValue();
                q qVar2 = i.f77198a;
                if (!j$.time.chrono.m.G(temporalAccessor).equals(j$.time.chrono.t.f77032d)) {
                    throw new j$.time.c("Resolve requires IsoChronology");
                }
                if (f10 == F.LENIENT) {
                    iVarO0 = j$.time.i.i0(iC0, 1, 1).o0(Math.multiplyExact(Math.subtractExact(l11.longValue(), 1L), 3));
                    jSubtractExact = Math.subtractExact(jLongValue, 1L);
                } else {
                    j$.time.i iVarI0 = j$.time.i.i0(iC0, ((qVar.C().a(l11.longValue(), qVar) - 1) * 3) + 1, 1);
                    if (jLongValue < 1 || jLongValue > 90) {
                        if (f10 == F.STRICT) {
                            K(iVarI0).b(jLongValue, this);
                        } else {
                            C().b(jLongValue, this);
                        }
                    }
                    jSubtractExact = jLongValue - 1;
                    iVarO0 = iVarI0;
                }
                map.remove(this);
                map.remove(aVar);
                map.remove(qVar);
                return iVarO0.n0(jSubtractExact);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.q
            public final v C() {
                return v.j(1L, 4L);
            }

            @Override // j$.time.temporal.q
            public final boolean Z(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.d(a.MONTH_OF_YEAR)) {
                    q qVar = i.f77198a;
                    if (j$.time.chrono.m.G(temporalAccessor).equals(j$.time.chrono.t.f77032d)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.q
            public final long r(TemporalAccessor temporalAccessor) {
                if (!Z(temporalAccessor)) {
                    throw new u("Unsupported field: QuarterOfYear");
                }
                return (temporalAccessor.e(a.MONTH_OF_YEAR) + 2) / 3;
            }

            @Override // j$.time.temporal.q
            public final v K(TemporalAccessor temporalAccessor) {
                if (!Z(temporalAccessor)) {
                    throw new u("Unsupported field: QuarterOfYear");
                }
                return C();
            }

            @Override // j$.time.temporal.q
            public final l p(l lVar, long j10) {
                long jR = r(lVar);
                C().b(j10, this);
                a aVar = a.MONTH_OF_YEAR;
                return lVar.h(((j10 - jR) * 3) + lVar.e(aVar), aVar);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.q
            public final v C() {
                return v.k(1L, 52L, 53L);
            }

            @Override // j$.time.temporal.q
            public final boolean Z(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.d(a.EPOCH_DAY)) {
                    q qVar = i.f77198a;
                    if (j$.time.chrono.m.G(temporalAccessor).equals(j$.time.chrono.t.f77032d)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.q
            public final v K(TemporalAccessor temporalAccessor) {
                if (!Z(temporalAccessor)) {
                    throw new u("Unsupported field: WeekOfWeekBasedYear");
                }
                return g.g0(j$.time.i.K(temporalAccessor));
            }

            @Override // j$.time.temporal.q
            public final long r(TemporalAccessor temporalAccessor) {
                if (!Z(temporalAccessor)) {
                    throw new u("Unsupported field: WeekOfWeekBasedYear");
                }
                return g.d0(j$.time.i.K(temporalAccessor));
            }

            @Override // j$.time.temporal.q
            public final l p(l lVar, long j10) {
                C().b(j10, this);
                return lVar.l(Math.subtractExact(j10, r(lVar)), ChronoUnit.WEEKS);
            }

            @Override // j$.time.temporal.q
            public final TemporalAccessor V(HashMap map, TemporalAccessor temporalAccessor, F f10) {
                j$.time.i iVarH;
                long j10;
                long j11;
                q qVar = g.WEEK_BASED_YEAR;
                Long l10 = (Long) map.get(qVar);
                a aVar = a.DAY_OF_WEEK;
                Long l11 = (Long) map.get(aVar);
                if (l10 == null || l11 == null) {
                    return null;
                }
                int iA = qVar.C().a(l10.longValue(), qVar);
                long jLongValue = ((Long) map.get(g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                q qVar2 = i.f77198a;
                if (j$.time.chrono.m.G(temporalAccessor).equals(j$.time.chrono.t.f77032d)) {
                    j$.time.i iVarI0 = j$.time.i.i0(iA, 1, 4);
                    if (f10 == F.LENIENT) {
                        long jLongValue2 = l11.longValue();
                        if (jLongValue2 > 7) {
                            long j12 = jLongValue2 - 1;
                            iVarI0 = iVarI0.p0(j12 / 7);
                            j11 = j12 % 7;
                        } else {
                            j10 = 1;
                            if (jLongValue2 < 1) {
                                iVarI0 = iVarI0.p0(Math.subtractExact(jLongValue2, 7L) / 7);
                                j11 = (jLongValue2 + 6) % 7;
                            }
                            iVarH = iVarI0.p0(Math.subtractExact(jLongValue, j10)).h(jLongValue2, aVar);
                        }
                        j10 = 1;
                        jLongValue2 = j11 + 1;
                        iVarH = iVarI0.p0(Math.subtractExact(jLongValue, j10)).h(jLongValue2, aVar);
                    } else {
                        int iC0 = aVar.c0(l11.longValue());
                        if (jLongValue < 1 || jLongValue > 52) {
                            if (f10 == F.STRICT) {
                                g.g0(iVarI0).b(jLongValue, this);
                            } else {
                                C().b(jLongValue, this);
                            }
                        }
                        iVarH = iVarI0.p0(jLongValue - 1).h(iC0, aVar);
                    }
                    map.remove(this);
                    map.remove(qVar);
                    map.remove(aVar);
                    return iVarH;
                }
                throw new j$.time.c("Resolve requires IsoChronology");
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.q
            public final v C() {
                return a.YEAR.C();
            }

            @Override // j$.time.temporal.q
            public final boolean Z(TemporalAccessor temporalAccessor) {
                if (temporalAccessor.d(a.EPOCH_DAY)) {
                    q qVar = i.f77198a;
                    if (j$.time.chrono.m.G(temporalAccessor).equals(j$.time.chrono.t.f77032d)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // j$.time.temporal.q
            public final long r(TemporalAccessor temporalAccessor) {
                if (!Z(temporalAccessor)) {
                    throw new u("Unsupported field: WeekBasedYear");
                }
                return g.h0(j$.time.i.K(temporalAccessor));
            }

            @Override // j$.time.temporal.q
            public final v K(TemporalAccessor temporalAccessor) {
                if (!Z(temporalAccessor)) {
                    throw new u("Unsupported field: WeekBasedYear");
                }
                return C();
            }

            @Override // j$.time.temporal.q
            public final l p(l lVar, long j10) {
                if (!Z(lVar)) {
                    throw new u("Unsupported field: WeekBasedYear");
                }
                int iA = a.YEAR.C().a(j10, g.WEEK_BASED_YEAR);
                j$.time.i iVarK = j$.time.i.K(lVar);
                int iG = iVarK.g(a.DAY_OF_WEEK);
                int iD0 = g.d0(iVarK);
                if (iD0 == 53 && g.i0(iA) == 52) {
                    iD0 = 52;
                }
                return lVar.m(j$.time.i.i0(iA, 1, 4).n0(((iD0 - 1) * 7) + (iG - r6.g(r0))));
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = gVar4;
        f77195b = new g[]{gVar, gVar2, gVar3, gVar4};
        f77194a = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    static v g0(j$.time.i iVar) {
        return v.j(1L, i0(h0(iVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i0(int i10) {
        j$.time.i iVarI0 = j$.time.i.i0(i10, 1, 1);
        if (iVarI0.W() != j$.time.e.THURSDAY) {
            return (iVarI0.W() == j$.time.e.WEDNESDAY && iVarI0.P()) ? 53 : 52;
        }
        return 53;
    }

    static int d0(j$.time.i iVar) {
        int iOrdinal = iVar.W().ordinal();
        int i10 = 1;
        int iZ = iVar.Z() - 1;
        int i11 = (3 - iOrdinal) + iZ;
        int i12 = i11 - ((i11 / 7) * 7);
        int i13 = i12 - 3;
        if (i13 < -3) {
            i13 = i12 + 4;
        }
        if (iZ < i13) {
            return (int) v.j(1L, i0(h0(iVar.u0(180).q0(-1L)))).d();
        }
        int i14 = ((iZ - i13) / 7) + 1;
        if (i14 != 53 || i13 == -3 || (i13 == -2 && iVar.P())) {
            i10 = i14;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h0(j$.time.i iVar) {
        int iD0 = iVar.d0();
        int iZ = iVar.Z();
        if (iZ <= 3) {
            return iZ - iVar.W().ordinal() < -2 ? iD0 - 1 : iD0;
        }
        if (iZ >= 363) {
            return ((iZ - 363) - (iVar.P() ? 1 : 0)) - iVar.W().ordinal() >= 0 ? iD0 + 1 : iD0;
        }
        return iD0;
    }
}
