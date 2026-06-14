package j$.time.chrono;

import androidx.exifinterface.media.ExifInterface;
import j$.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: j$.time.chrono.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4091a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap f76996a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f76997b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f76998c = 0;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return s().compareTo(((m) obj).s());
    }

    static {
        new Locale("ja", "JP", "JP");
    }

    static m C(AbstractC4091a abstractC4091a, String str) {
        String strU;
        m mVar = (m) f76996a.putIfAbsent(str, abstractC4091a);
        if (mVar == null && (strU = abstractC4091a.U()) != null) {
            f76997b.putIfAbsent(strU, abstractC4091a);
        }
        return mVar;
    }

    static m r(String str) {
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap = f76996a;
            m mVar = (m) concurrentHashMap.get(str);
            if (mVar == null) {
                mVar = (m) f76997b.get(str);
            }
            if (mVar != null) {
                return mVar;
            }
            if (concurrentHashMap.get(ExifInterface.TAG_RW2_ISO) != null) {
                for (m mVar2 : ServiceLoader.load(m.class)) {
                    if (str.equals(mVar2.s()) || str.equals(mVar2.U())) {
                        return mVar2;
                    }
                }
                throw new j$.time.c("Unknown chronology: ".concat(str));
            }
            p pVar = p.f77014o;
            C(pVar, pVar.s());
            w wVar = w.f77035d;
            C(wVar, wVar.s());
            B b10 = B.f76985d;
            C(b10, b10.s());
            H h10 = H.f76992d;
            C(h10, h10.s());
            try {
                for (AbstractC4091a abstractC4091a : Arrays.asList(new AbstractC4091a[0])) {
                    if (!abstractC4091a.s().equals(ExifInterface.TAG_RW2_ISO)) {
                        C(abstractC4091a, abstractC4091a.s());
                    }
                }
                t tVar = t.f77032d;
                C(tVar, tVar.s());
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    protected AbstractC4091a() {
    }

    @Override // j$.time.chrono.m
    public InterfaceC4092b S(Map map, j$.time.format.F f10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        if (map.containsKey(aVar)) {
            return q(((Long) map.remove(aVar)).longValue());
        }
        V(map, f10);
        InterfaceC4092b interfaceC4092bZ = Z(map, f10);
        if (interfaceC4092bZ != null) {
            return interfaceC4092bZ;
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
        if (!map.containsKey(aVar2)) {
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
        if (map.containsKey(aVar3)) {
            if (map.containsKey(j$.time.temporal.a.DAY_OF_MONTH)) {
                return W(map, f10);
            }
            j$.time.temporal.a aVar4 = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
            if (map.containsKey(aVar4)) {
                j$.time.temporal.a aVar5 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map.containsKey(aVar5)) {
                    int iA = X(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (f10 == j$.time.format.F.LENIENT) {
                        long jSubtractExact = Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L);
                        return H(iA, 1, 1).l(jSubtractExact, (j$.time.temporal.t) ChronoUnit.MONTHS).l(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), (j$.time.temporal.t) ChronoUnit.WEEKS).l(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), (j$.time.temporal.t) ChronoUnit.DAYS);
                    }
                    int iA2 = X(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    int iA3 = X(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4);
                    InterfaceC4092b interfaceC4092bL = H(iA, iA2, 1).l((X(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5) - 1) + ((iA3 - 1) * 7), (j$.time.temporal.t) ChronoUnit.DAYS);
                    if (f10 != j$.time.format.F.STRICT || interfaceC4092bL.g(aVar3) == iA2) {
                        return interfaceC4092bL;
                    }
                    throw new j$.time.c("Strict mode rejected resolved date as it is in a different month");
                }
                j$.time.temporal.a aVar6 = j$.time.temporal.a.DAY_OF_WEEK;
                if (map.containsKey(aVar6)) {
                    int iA4 = X(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (f10 == j$.time.format.F.LENIENT) {
                        return K(H(iA4, 1, 1), Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar6)).longValue(), 1L));
                    }
                    int iA5 = X(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                    InterfaceC4092b interfaceC4092bM = H(iA4, iA5, 1).l((X(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7, (j$.time.temporal.t) ChronoUnit.DAYS).m(new j$.time.temporal.n(j$.time.e.r(X(aVar6).a(((Long) map.remove(aVar6)).longValue(), aVar6)).p(), 0));
                    if (f10 != j$.time.format.F.STRICT || interfaceC4092bM.g(aVar3) == iA5) {
                        return interfaceC4092bM;
                    }
                    throw new j$.time.c("Strict mode rejected resolved date as it is in a different month");
                }
            }
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_YEAR;
        if (map.containsKey(aVar7)) {
            int iA6 = X(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (f10 != j$.time.format.F.LENIENT) {
                return A(iA6, X(aVar7).a(((Long) map.remove(aVar7)).longValue(), aVar7));
            }
            return A(iA6, 1).l(Math.subtractExact(((Long) map.remove(aVar7)).longValue(), 1L), (j$.time.temporal.t) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
        if (!map.containsKey(aVar8)) {
            return null;
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map.containsKey(aVar9)) {
            int iA7 = X(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
            if (f10 == j$.time.format.F.LENIENT) {
                return A(iA7, 1).l(Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), (j$.time.temporal.t) ChronoUnit.WEEKS).l(Math.subtractExact(((Long) map.remove(aVar9)).longValue(), 1L), (j$.time.temporal.t) ChronoUnit.DAYS);
            }
            int iA8 = X(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8);
            InterfaceC4092b interfaceC4092bL2 = A(iA7, 1).l((X(aVar9).a(((Long) map.remove(aVar9)).longValue(), aVar9) - 1) + ((iA8 - 1) * 7), (j$.time.temporal.t) ChronoUnit.DAYS);
            if (f10 != j$.time.format.F.STRICT || interfaceC4092bL2.g(aVar2) == iA7) {
                return interfaceC4092bL2;
            }
            throw new j$.time.c("Strict mode rejected resolved date as it is in a different year");
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.DAY_OF_WEEK;
        if (!map.containsKey(aVar10)) {
            return null;
        }
        int iA9 = X(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        if (f10 == j$.time.format.F.LENIENT) {
            return K(A(iA9, 1), 0L, Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar10)).longValue(), 1L));
        }
        InterfaceC4092b interfaceC4092bM2 = A(iA9, 1).l((X(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7, (j$.time.temporal.t) ChronoUnit.DAYS).m(new j$.time.temporal.n(j$.time.e.r(X(aVar10).a(((Long) map.remove(aVar10)).longValue(), aVar10)).p(), 0));
        if (f10 != j$.time.format.F.STRICT || interfaceC4092bM2.g(aVar2) == iA9) {
            return interfaceC4092bM2;
        }
        throw new j$.time.c("Strict mode rejected resolved date as it is in a different year");
    }

    void V(Map map, j$.time.format.F f10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l10 = (Long) map.remove(aVar);
        if (l10 != null) {
            if (f10 != j$.time.format.F.LENIENT) {
                aVar.d0(l10.longValue());
            }
            InterfaceC4092b interfaceC4092bH = N().h(1L, (j$.time.temporal.q) j$.time.temporal.a.DAY_OF_MONTH).h(l10.longValue(), (j$.time.temporal.q) aVar);
            p(map, j$.time.temporal.a.MONTH_OF_YEAR, interfaceC4092bH.g(r0));
            p(map, j$.time.temporal.a.YEAR, interfaceC4092bH.g(r0));
        }
    }

    InterfaceC4092b Z(Map map, j$.time.format.F f10) {
        int intExact;
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l10 = (Long) map.remove(aVar);
        if (l10 != null) {
            Long l11 = (Long) map.remove(j$.time.temporal.a.ERA);
            if (f10 != j$.time.format.F.LENIENT) {
                intExact = X(aVar).a(l10.longValue(), aVar);
            } else {
                intExact = Math.toIntExact(l10.longValue());
            }
            if (l11 != null) {
                p(map, j$.time.temporal.a.YEAR, w(Q(X(r2).a(l11.longValue(), r2)), intExact));
                return null;
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
            if (map.containsKey(aVar2)) {
                p(map, aVar2, w(A(X(aVar2).a(((Long) map.get(aVar2)).longValue(), aVar2), 1).u(), intExact));
                return null;
            }
            if (f10 == j$.time.format.F.STRICT) {
                map.put(aVar, l10);
                return null;
            }
            if (D().isEmpty()) {
                p(map, aVar2, intExact);
                return null;
            }
            p(map, aVar2, w((n) r9.get(r9.size() - 1), intExact));
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        if (!map.containsKey(aVar3)) {
            return null;
        }
        X(aVar3).b(((Long) map.get(aVar3)).longValue(), aVar3);
        return null;
    }

    InterfaceC4092b W(Map map, j$.time.format.F f10) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iA = X(aVar).a(((Long) map.remove(aVar)).longValue(), aVar);
        if (f10 == j$.time.format.F.LENIENT) {
            long jSubtractExact = Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L);
            return H(iA, 1, 1).l(jSubtractExact, (j$.time.temporal.t) ChronoUnit.MONTHS).l(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L), (j$.time.temporal.t) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iA2 = X(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iA3 = X(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (f10 != j$.time.format.F.SMART) {
            return H(iA, iA2, iA3);
        }
        try {
            return H(iA, iA2, iA3);
        } catch (j$.time.c unused) {
            return H(iA, iA2, 1).m(new j$.time.temporal.o(0));
        }
    }

    static InterfaceC4092b K(InterfaceC4092b interfaceC4092b, long j10, long j11, long j12) {
        long j13;
        InterfaceC4092b interfaceC4092bL = interfaceC4092b.l(j10, (j$.time.temporal.t) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        InterfaceC4092b interfaceC4092bL2 = interfaceC4092bL.l(j11, (j$.time.temporal.t) chronoUnit);
        if (j12 > 7) {
            long j14 = j12 - 1;
            interfaceC4092bL2 = interfaceC4092bL2.l(j14 / 7, (j$.time.temporal.t) chronoUnit);
            j13 = j14 % 7;
        } else {
            if (j12 < 1) {
                interfaceC4092bL2 = interfaceC4092bL2.l(Math.subtractExact(j12, 7L) / 7, (j$.time.temporal.t) chronoUnit);
                j13 = (j12 + 6) % 7;
            }
            return interfaceC4092bL2.m(new j$.time.temporal.n(j$.time.e.r((int) j12).p(), 0));
        }
        j12 = j13 + 1;
        return interfaceC4092bL2.m(new j$.time.temporal.n(j$.time.e.r((int) j12).p(), 0));
    }

    static void p(Map map, j$.time.temporal.a aVar, long j10) {
        Long l10 = (Long) map.get(aVar);
        if (l10 != null && l10.longValue() != j10) {
            throw new j$.time.c("Conflict found: " + aVar + " " + l10 + " differs from " + aVar + " " + j10);
        }
        map.put(aVar, Long.valueOf(j10));
    }

    @Override // j$.time.chrono.m
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC4091a) && s().compareTo(((AbstractC4091a) obj).s()) == 0;
    }

    @Override // j$.time.chrono.m
    public final int hashCode() {
        return getClass().hashCode() ^ s().hashCode();
    }

    @Override // j$.time.chrono.m
    public final String toString() {
        return s();
    }
}
