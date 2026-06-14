package j$.time.temporal;

import com.ironsource.C3411b4;
import j$.time.chrono.InterfaceC4092b;
import j$.time.format.F;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
final class w implements q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final v f77221f = v.j(1, 7);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final v f77222g = v.k(0, 4, 6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final v f77223h = v.k(0, 52, 54);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final v f77224i = v.k(1, 52, 53);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f77226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Enum f77227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Enum f77228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f77229e;

    @Override // j$.time.temporal.q
    public final boolean W() {
        return true;
    }

    static w e(x xVar) {
        return new w("DayOfWeek", xVar, ChronoUnit.DAYS, ChronoUnit.WEEKS, f77221f);
    }

    static w h(x xVar) {
        return new w("WeekOfMonth", xVar, ChronoUnit.WEEKS, ChronoUnit.MONTHS, f77222g);
    }

    static w i(x xVar) {
        return new w("WeekOfWeekBasedYear", xVar, ChronoUnit.WEEKS, i.f77201d, f77224i);
    }

    static w g(x xVar) {
        return new w("WeekBasedYear", xVar, i.f77201d, ChronoUnit.FOREVER, a.YEAR.C());
    }

    private InterfaceC4092b f(j$.time.chrono.m mVar, int i10, int i11, int i12) {
        InterfaceC4092b interfaceC4092bH = mVar.H(i10, 1, 1);
        int iL = l(1, b(interfaceC4092bH));
        int i13 = i12 - 1;
        return interfaceC4092bH.l(((Math.min(i11, a(iL, this.f77226b.f() + interfaceC4092bH.L()) - 1) - 1) * 7) + i13 + (-iL), (t) ChronoUnit.DAYS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private w(String str, x xVar, t tVar, t tVar2, v vVar) {
        this.f77225a = str;
        this.f77226b = xVar;
        this.f77227c = (Enum) tVar;
        this.f77228d = (Enum) tVar2;
        this.f77229e = vVar;
    }

    @Override // j$.time.temporal.q
    public final long r(TemporalAccessor temporalAccessor) {
        int iC;
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r12 = this.f77228d;
        if (r12 == chronoUnit) {
            iC = b(temporalAccessor);
        } else if (r12 != ChronoUnit.MONTHS) {
            if (r12 != ChronoUnit.YEARS) {
                if (r12 == x.f77231h) {
                    iC = d(temporalAccessor);
                } else if (r12 == ChronoUnit.FOREVER) {
                    iC = c(temporalAccessor);
                } else {
                    throw new IllegalStateException("unreachable, rangeUnit: " + r12 + ", this: " + this);
                }
            } else {
                int iB = b(temporalAccessor);
                int iG = temporalAccessor.g(a.DAY_OF_YEAR);
                return a(l(iG, iB), iG);
            }
        } else {
            int iB2 = b(temporalAccessor);
            int iG2 = temporalAccessor.g(a.DAY_OF_MONTH);
            return a(l(iG2, iB2), iG2);
        }
        return iC;
    }

    private int b(TemporalAccessor temporalAccessor) {
        return Math.floorMod(temporalAccessor.g(a.DAY_OF_WEEK) - this.f77226b.e().p(), 7) + 1;
    }

    private int c(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iG = temporalAccessor.g(a.YEAR);
        a aVar = a.DAY_OF_YEAR;
        int iG2 = temporalAccessor.g(aVar);
        int iL = l(iG2, iB);
        int iA = a(iL, iG2);
        if (iA == 0) {
            return iG - 1;
        }
        return iA >= a(iL, this.f77226b.f() + ((int) temporalAccessor.k(aVar).d())) ? iG + 1 : iG;
    }

    private int d(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        a aVar = a.DAY_OF_YEAR;
        int iG = temporalAccessor.g(aVar);
        int iL = l(iG, iB);
        int iA = a(iL, iG);
        if (iA == 0) {
            return d(j$.time.chrono.m.G(temporalAccessor).t(temporalAccessor).c(iG, (t) ChronoUnit.DAYS));
        }
        if (iA <= 50) {
            return iA;
        }
        int iA2 = a(iL, this.f77226b.f() + ((int) temporalAccessor.k(aVar).d()));
        return iA >= iA2 ? (iA - iA2) + 1 : iA;
    }

    private int l(int i10, int i11) {
        int iFloorMod = Math.floorMod(i10 - i11, 7);
        return iFloorMod + 1 > this.f77226b.f() ? 7 - iFloorMod : -iFloorMod;
    }

    private static int a(int i10, int i11) {
        return ((i11 - 1) + (i10 + 7)) / 7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [j$.time.temporal.t, java.lang.Enum] */
    @Override // j$.time.temporal.q
    public final l p(l lVar, long j10) {
        if (this.f77229e.a(j10, this) == lVar.g(this)) {
            return lVar;
        }
        if (this.f77228d == ChronoUnit.FOREVER) {
            x xVar = this.f77226b;
            return f(j$.time.chrono.m.G(lVar), (int) j10, lVar.g(xVar.f77236e), lVar.g(xVar.f77234c));
        }
        return lVar.l(r0 - r1, this.f77227c);
    }

    @Override // j$.time.temporal.q
    public final TemporalAccessor V(HashMap map, TemporalAccessor temporalAccessor, F f10) {
        InterfaceC4092b interfaceC4092bL;
        InterfaceC4092b interfaceC4092bL2;
        InterfaceC4092b interfaceC4092bL3;
        long jLongValue = ((Long) map.get(this)).longValue();
        int intExact = Math.toIntExact(jLongValue);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r72 = this.f77228d;
        v vVar = this.f77229e;
        x xVar = this.f77226b;
        if (r72 == chronoUnit) {
            long jFloorMod = Math.floorMod((vVar.a(jLongValue, this) - 1) + (xVar.e().p() - 1), 7) + 1;
            map.remove(this);
            map.put(a.DAY_OF_WEEK, Long.valueOf(jFloorMod));
        } else {
            a aVar = a.DAY_OF_WEEK;
            if (map.containsKey(aVar)) {
                int iFloorMod = Math.floorMod(aVar.c0(((Long) map.get(aVar)).longValue()) - xVar.e().p(), 7) + 1;
                j$.time.chrono.m mVarG = j$.time.chrono.m.G(temporalAccessor);
                a aVar2 = a.YEAR;
                if (map.containsKey(aVar2)) {
                    int iC0 = aVar2.c0(((Long) map.get(aVar2)).longValue());
                    ChronoUnit chronoUnit2 = ChronoUnit.MONTHS;
                    if (r72 == chronoUnit2) {
                        a aVar3 = a.MONTH_OF_YEAR;
                        if (map.containsKey(aVar3)) {
                            long jLongValue2 = ((Long) map.get(aVar3)).longValue();
                            long j10 = intExact;
                            if (f10 == F.LENIENT) {
                                InterfaceC4092b interfaceC4092bL4 = mVarG.H(iC0, 1, 1).l(Math.subtractExact(jLongValue2, 1L), (t) chronoUnit2);
                                int iB = b(interfaceC4092bL4);
                                int iG = interfaceC4092bL4.g(a.DAY_OF_MONTH);
                                interfaceC4092bL3 = interfaceC4092bL4.l(Math.addExact(Math.multiplyExact(Math.subtractExact(j10, a(l(iG, iB), iG)), 7), iFloorMod - b(interfaceC4092bL4)), (t) ChronoUnit.DAYS);
                            } else {
                                InterfaceC4092b interfaceC4092bH = mVarG.H(iC0, aVar3.c0(jLongValue2), 1);
                                long jA = vVar.a(j10, this);
                                int iB2 = b(interfaceC4092bH);
                                int iG2 = interfaceC4092bH.g(a.DAY_OF_MONTH);
                                InterfaceC4092b interfaceC4092bL5 = interfaceC4092bH.l((((int) (jA - ((long) a(l(iG2, iB2), iG2)))) * 7) + (iFloorMod - b(interfaceC4092bH)), (t) ChronoUnit.DAYS);
                                if (f10 == F.STRICT && interfaceC4092bL5.e(aVar3) != jLongValue2) {
                                    throw new j$.time.c("Strict mode rejected resolved date as it is in a different month");
                                }
                                interfaceC4092bL3 = interfaceC4092bL5;
                            }
                            map.remove(this);
                            map.remove(aVar2);
                            map.remove(aVar3);
                            map.remove(aVar);
                            return interfaceC4092bL3;
                        }
                    }
                    if (r72 == ChronoUnit.YEARS) {
                        long j11 = intExact;
                        InterfaceC4092b interfaceC4092bH2 = mVarG.H(iC0, 1, 1);
                        if (f10 == F.LENIENT) {
                            int iB3 = b(interfaceC4092bH2);
                            int iG3 = interfaceC4092bH2.g(a.DAY_OF_YEAR);
                            interfaceC4092bL2 = interfaceC4092bH2.l(Math.addExact(Math.multiplyExact(Math.subtractExact(j11, a(l(iG3, iB3), iG3)), 7), iFloorMod - b(interfaceC4092bH2)), (t) ChronoUnit.DAYS);
                        } else {
                            long jA2 = vVar.a(j11, this);
                            int iB4 = b(interfaceC4092bH2);
                            int iG4 = interfaceC4092bH2.g(a.DAY_OF_YEAR);
                            InterfaceC4092b interfaceC4092bL6 = interfaceC4092bH2.l((((int) (jA2 - ((long) a(l(iG4, iB4), iG4)))) * 7) + (iFloorMod - b(interfaceC4092bH2)), (t) ChronoUnit.DAYS);
                            if (f10 == F.STRICT && interfaceC4092bL6.e(aVar2) != iC0) {
                                throw new j$.time.c("Strict mode rejected resolved date as it is in a different year");
                            }
                            interfaceC4092bL2 = interfaceC4092bL6;
                        }
                        map.remove(this);
                        map.remove(aVar2);
                        map.remove(aVar);
                        return interfaceC4092bL2;
                    }
                } else if ((r72 == x.f77231h || r72 == ChronoUnit.FOREVER) && map.containsKey(xVar.f77237f) && map.containsKey(xVar.f77236e)) {
                    int iA = ((w) xVar.f77237f).f77229e.a(((Long) map.get(xVar.f77237f)).longValue(), xVar.f77237f);
                    if (f10 == F.LENIENT) {
                        interfaceC4092bL = f(mVarG, iA, 1, iFloorMod).l(Math.subtractExact(((Long) map.get(xVar.f77236e)).longValue(), 1L), (t) chronoUnit);
                    } else {
                        InterfaceC4092b interfaceC4092bF = f(mVarG, iA, ((w) xVar.f77236e).f77229e.a(((Long) map.get(xVar.f77236e)).longValue(), xVar.f77236e), iFloorMod);
                        if (f10 == F.STRICT && c(interfaceC4092bF) != iA) {
                            throw new j$.time.c("Strict mode rejected resolved date as it is in a different week-based-year");
                        }
                        interfaceC4092bL = interfaceC4092bF;
                    }
                    map.remove(this);
                    map.remove(xVar.f77237f);
                    map.remove(xVar.f77236e);
                    map.remove(aVar);
                    return interfaceC4092bL;
                }
            }
        }
        return null;
    }

    @Override // j$.time.temporal.q
    public final v C() {
        return this.f77229e;
    }

    @Override // j$.time.temporal.q
    public final boolean Z(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.d(a.DAY_OF_WEEK)) {
            return false;
        }
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r12 = this.f77228d;
        if (r12 == chronoUnit) {
            return true;
        }
        if (r12 == ChronoUnit.MONTHS) {
            return temporalAccessor.d(a.DAY_OF_MONTH);
        }
        if (r12 == ChronoUnit.YEARS) {
            return temporalAccessor.d(a.DAY_OF_YEAR);
        }
        if (r12 == x.f77231h) {
            return temporalAccessor.d(a.DAY_OF_YEAR);
        }
        if (r12 == ChronoUnit.FOREVER) {
            return temporalAccessor.d(a.YEAR);
        }
        return false;
    }

    @Override // j$.time.temporal.q
    public final v K(TemporalAccessor temporalAccessor) {
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        Enum r12 = this.f77228d;
        if (r12 == chronoUnit) {
            return this.f77229e;
        }
        if (r12 == ChronoUnit.MONTHS) {
            return j(temporalAccessor, a.DAY_OF_MONTH);
        }
        if (r12 == ChronoUnit.YEARS) {
            return j(temporalAccessor, a.DAY_OF_YEAR);
        }
        if (r12 == x.f77231h) {
            return k(temporalAccessor);
        }
        if (r12 == ChronoUnit.FOREVER) {
            return a.YEAR.C();
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + r12 + ", this: " + this);
    }

    private v j(TemporalAccessor temporalAccessor, a aVar) {
        int iL = l(temporalAccessor.g(aVar), b(temporalAccessor));
        v vVarK = temporalAccessor.k(aVar);
        return v.j(a(iL, (int) vVarK.e()), a(iL, (int) vVarK.d()));
    }

    private v k(TemporalAccessor temporalAccessor) {
        a aVar = a.DAY_OF_YEAR;
        if (!temporalAccessor.d(aVar)) {
            return f77223h;
        }
        int iB = b(temporalAccessor);
        int iG = temporalAccessor.g(aVar);
        int iL = l(iG, iB);
        int iA = a(iL, iG);
        if (iA == 0) {
            return k(j$.time.chrono.m.G(temporalAccessor).t(temporalAccessor).c(iG + 7, (t) ChronoUnit.DAYS));
        }
        if (iA >= a(iL, this.f77226b.f() + ((int) temporalAccessor.k(aVar).d()))) {
            return k(j$.time.chrono.m.G(temporalAccessor).t(temporalAccessor).l((r0 - iG) + 8, (t) ChronoUnit.DAYS));
        }
        return v.j(1L, r1 - 1);
    }

    public final String toString() {
        return this.f77225a + C3411b4.j.f36700d + this.f77226b.toString() + C3411b4.j.f36702e;
    }
}
