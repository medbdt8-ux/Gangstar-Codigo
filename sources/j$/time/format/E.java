package j$.time.format;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.InterfaceC4092b;
import j$.time.temporal.TemporalAccessor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class E implements TemporalAccessor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ZoneId f77062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    j$.time.chrono.m f77063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f77064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private F f77065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InterfaceC4092b f77066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j$.time.l f77067g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final HashMap f77061a = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    j$.time.s f77068h = j$.time.s.f77181d;

    E() {
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        if (this.f77061a.containsKey(qVar)) {
            return true;
        }
        InterfaceC4092b interfaceC4092b = this.f77066f;
        if (interfaceC4092b != null && interfaceC4092b.d(qVar)) {
            return true;
        }
        j$.time.l lVar = this.f77067g;
        if (lVar == null || !lVar.d(qVar)) {
            return (qVar == null || (qVar instanceof j$.time.temporal.a) || !qVar.Z(this)) ? false : true;
        }
        return true;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        Objects.requireNonNull(qVar, "field");
        Long l10 = (Long) this.f77061a.get(qVar);
        if (l10 != null) {
            return l10.longValue();
        }
        InterfaceC4092b interfaceC4092b = this.f77066f;
        if (interfaceC4092b != null && interfaceC4092b.d(qVar)) {
            return this.f77066f.e(qVar);
        }
        j$.time.l lVar = this.f77067g;
        if (lVar != null && lVar.d(qVar)) {
            return this.f77067g.e(qVar);
        }
        if (qVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.u(j$.time.d.a("Unsupported field: ", qVar));
        }
        return qVar.r(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.g()) {
            return this.f77062b;
        }
        if (sVar == j$.time.temporal.r.a()) {
            return this.f77063c;
        }
        if (sVar == j$.time.temporal.r.b()) {
            InterfaceC4092b interfaceC4092b = this.f77066f;
            if (interfaceC4092b != null) {
                return j$.time.i.K(interfaceC4092b);
            }
            return null;
        }
        if (sVar == j$.time.temporal.r.c()) {
            return this.f77067g;
        }
        if (sVar == j$.time.temporal.r.d()) {
            Long l10 = (Long) this.f77061a.get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l10 != null) {
                return ZoneOffset.h0(l10.intValue());
            }
            ZoneId zoneId = this.f77062b;
            return zoneId instanceof ZoneOffset ? zoneId : sVar.i(this);
        }
        if (sVar == j$.time.temporal.r.f()) {
            return sVar.i(this);
        }
        if (sVar == j$.time.temporal.r.e()) {
            return null;
        }
        return sVar.i(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cc  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void r(j$.time.format.F r24) {
        /*
            Method dump skipped, instruction units count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.E.r(j$.time.format.F):void");
    }

    private void C(j$.time.temporal.q qVar, j$.time.temporal.a aVar, Long l10) {
        Long l11 = (Long) this.f77061a.put(aVar, l10);
        if (l11 == null || l11.longValue() == l10.longValue()) {
            return;
        }
        throw new j$.time.c("Conflict found: " + aVar + " " + l11 + " differs from " + aVar + " " + l10 + " while resolving  " + qVar);
    }

    private void s() {
        HashMap map = this.f77061a;
        if (map.containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
            ZoneId zoneId = this.f77062b;
            if (zoneId != null) {
                t(zoneId);
                return;
            }
            Long l10 = (Long) map.get(j$.time.temporal.a.OFFSET_SECONDS);
            if (l10 != null) {
                t(ZoneOffset.h0(l10.intValue()));
            }
        }
    }

    private void t(ZoneId zoneId) {
        HashMap map = this.f77061a;
        j$.time.temporal.a aVar = j$.time.temporal.a.INSTANT_SECONDS;
        A(this.f77063c.y(Instant.C(((Long) map.remove(aVar)).longValue()), zoneId).o());
        C(aVar, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(r5.n().o0()));
    }

    private void A(InterfaceC4092b interfaceC4092b) {
        InterfaceC4092b interfaceC4092b2 = this.f77066f;
        if (interfaceC4092b2 != null) {
            if (interfaceC4092b == null || interfaceC4092b2.equals(interfaceC4092b)) {
                return;
            }
            throw new j$.time.c("Conflict found: Fields resolved to two different dates: " + this.f77066f + " " + interfaceC4092b);
        }
        if (interfaceC4092b != null) {
            if (!this.f77063c.equals(interfaceC4092b.f())) {
                throw new j$.time.c("ChronoLocalDate must use the effective parsed chronology: " + this.f77063c);
            }
            this.f77066f = interfaceC4092b;
        }
    }

    private void x() {
        HashMap map = this.f77061a;
        j$.time.temporal.a aVar = j$.time.temporal.a.CLOCK_HOUR_OF_DAY;
        if (map.containsKey(aVar)) {
            long jLongValue = ((Long) map.remove(aVar)).longValue();
            F f10 = this.f77065e;
            if (f10 == F.STRICT || (f10 == F.SMART && jLongValue != 0)) {
                aVar.d0(jLongValue);
            }
            j$.time.temporal.a aVar2 = j$.time.temporal.a.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            C(aVar, aVar2, Long.valueOf(jLongValue));
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.CLOCK_HOUR_OF_AMPM;
        if (map.containsKey(aVar3)) {
            long jLongValue2 = ((Long) map.remove(aVar3)).longValue();
            F f11 = this.f77065e;
            if (f11 == F.STRICT || (f11 == F.SMART && jLongValue2 != 0)) {
                aVar3.d0(jLongValue2);
            }
            C(aVar3, j$.time.temporal.a.HOUR_OF_AMPM, Long.valueOf(jLongValue2 != 12 ? jLongValue2 : 0L));
        }
        j$.time.temporal.a aVar4 = j$.time.temporal.a.AMPM_OF_DAY;
        if (map.containsKey(aVar4)) {
            j$.time.temporal.a aVar5 = j$.time.temporal.a.HOUR_OF_AMPM;
            if (map.containsKey(aVar5)) {
                long jLongValue3 = ((Long) map.remove(aVar4)).longValue();
                long jLongValue4 = ((Long) map.remove(aVar5)).longValue();
                if (this.f77065e == F.LENIENT) {
                    C(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(Math.addExact(Math.multiplyExact(jLongValue3, 12), jLongValue4)));
                } else {
                    aVar4.d0(jLongValue3);
                    aVar5.d0(jLongValue3);
                    C(aVar4, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf((jLongValue3 * 12) + jLongValue4));
                }
            }
        }
        j$.time.temporal.a aVar6 = j$.time.temporal.a.NANO_OF_DAY;
        if (map.containsKey(aVar6)) {
            long jLongValue5 = ((Long) map.remove(aVar6)).longValue();
            if (this.f77065e != F.LENIENT) {
                aVar6.d0(jLongValue5);
            }
            C(aVar6, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue5 / 3600000000000L));
            C(aVar6, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((jLongValue5 / 60000000000L) % 60));
            C(aVar6, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf((jLongValue5 / 1000000000) % 60));
            C(aVar6, j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(jLongValue5 % 1000000000));
        }
        j$.time.temporal.a aVar7 = j$.time.temporal.a.MICRO_OF_DAY;
        if (map.containsKey(aVar7)) {
            long jLongValue6 = ((Long) map.remove(aVar7)).longValue();
            if (this.f77065e != F.LENIENT) {
                aVar7.d0(jLongValue6);
            }
            C(aVar7, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(jLongValue6 / 1000000));
            C(aVar7, j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue6 % 1000000));
        }
        j$.time.temporal.a aVar8 = j$.time.temporal.a.MILLI_OF_DAY;
        if (map.containsKey(aVar8)) {
            long jLongValue7 = ((Long) map.remove(aVar8)).longValue();
            if (this.f77065e != F.LENIENT) {
                aVar8.d0(jLongValue7);
            }
            C(aVar8, j$.time.temporal.a.SECOND_OF_DAY, Long.valueOf(jLongValue7 / 1000));
            C(aVar8, j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue7 % 1000));
        }
        j$.time.temporal.a aVar9 = j$.time.temporal.a.SECOND_OF_DAY;
        if (map.containsKey(aVar9)) {
            long jLongValue8 = ((Long) map.remove(aVar9)).longValue();
            if (this.f77065e != F.LENIENT) {
                aVar9.d0(jLongValue8);
            }
            C(aVar9, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue8 / 3600));
            C(aVar9, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf((jLongValue8 / 60) % 60));
            C(aVar9, j$.time.temporal.a.SECOND_OF_MINUTE, Long.valueOf(jLongValue8 % 60));
        }
        j$.time.temporal.a aVar10 = j$.time.temporal.a.MINUTE_OF_DAY;
        if (map.containsKey(aVar10)) {
            long jLongValue9 = ((Long) map.remove(aVar10)).longValue();
            if (this.f77065e != F.LENIENT) {
                aVar10.d0(jLongValue9);
            }
            C(aVar10, j$.time.temporal.a.HOUR_OF_DAY, Long.valueOf(jLongValue9 / 60));
            C(aVar10, j$.time.temporal.a.MINUTE_OF_HOUR, Long.valueOf(jLongValue9 % 60));
        }
        j$.time.temporal.a aVar11 = j$.time.temporal.a.NANO_OF_SECOND;
        if (map.containsKey(aVar11)) {
            long jLongValue10 = ((Long) map.get(aVar11)).longValue();
            F f12 = this.f77065e;
            F f13 = F.LENIENT;
            if (f12 != f13) {
                aVar11.d0(jLongValue10);
            }
            j$.time.temporal.a aVar12 = j$.time.temporal.a.MICRO_OF_SECOND;
            if (map.containsKey(aVar12)) {
                long jLongValue11 = ((Long) map.remove(aVar12)).longValue();
                if (this.f77065e != f13) {
                    aVar12.d0(jLongValue11);
                }
                jLongValue10 = (jLongValue10 % 1000) + (jLongValue11 * 1000);
                C(aVar12, aVar11, Long.valueOf(jLongValue10));
            }
            j$.time.temporal.a aVar13 = j$.time.temporal.a.MILLI_OF_SECOND;
            if (map.containsKey(aVar13)) {
                long jLongValue12 = ((Long) map.remove(aVar13)).longValue();
                if (this.f77065e != f13) {
                    aVar13.d0(jLongValue12);
                }
                C(aVar13, aVar11, Long.valueOf((jLongValue10 % 1000000) + (jLongValue12 * 1000000)));
            }
        }
        j$.time.temporal.a aVar14 = j$.time.temporal.a.HOUR_OF_DAY;
        if (map.containsKey(aVar14)) {
            j$.time.temporal.a aVar15 = j$.time.temporal.a.MINUTE_OF_HOUR;
            if (map.containsKey(aVar15)) {
                j$.time.temporal.a aVar16 = j$.time.temporal.a.SECOND_OF_MINUTE;
                if (map.containsKey(aVar16) && map.containsKey(aVar11)) {
                    w(((Long) map.remove(aVar14)).longValue(), ((Long) map.remove(aVar15)).longValue(), ((Long) map.remove(aVar16)).longValue(), ((Long) map.remove(aVar11)).longValue());
                }
            }
        }
    }

    private void w(long j10, long j11, long j12, long j13) {
        if (this.f77065e == F.LENIENT) {
            long jAddExact = Math.addExact(Math.addExact(Math.addExact(Math.multiplyExact(j10, 3600000000000L), Math.multiplyExact(j11, 60000000000L)), Math.multiplyExact(j12, 1000000000L)), j13);
            y(j$.time.l.f0(Math.floorMod(jAddExact, 86400000000000L)), j$.time.s.b((int) Math.floorDiv(jAddExact, 86400000000000L)));
            return;
        }
        int iC0 = j$.time.temporal.a.MINUTE_OF_HOUR.c0(j11);
        int iC02 = j$.time.temporal.a.NANO_OF_SECOND.c0(j13);
        if (this.f77065e == F.SMART && j10 == 24 && iC0 == 0 && j12 == 0 && iC02 == 0) {
            y(j$.time.l.f77166g, j$.time.s.b(1));
        } else {
            y(j$.time.l.e0(j$.time.temporal.a.HOUR_OF_DAY.c0(j10), iC0, j$.time.temporal.a.SECOND_OF_MINUTE.c0(j12), iC02), j$.time.s.f77181d);
        }
    }

    private void y(j$.time.l lVar, j$.time.s sVar) {
        j$.time.l lVar2 = this.f77067g;
        if (lVar2 != null) {
            if (!lVar2.equals(lVar)) {
                throw new j$.time.c("Conflict found: Fields resolved to different times: " + this.f77067g + " " + lVar);
            }
            j$.time.s sVar2 = this.f77068h;
            sVar2.getClass();
            j$.time.s sVar3 = j$.time.s.f77181d;
            if (sVar2 != sVar3 && sVar != sVar3 && !this.f77068h.equals(sVar)) {
                throw new j$.time.c("Conflict found: Fields resolved to different excess periods: " + this.f77068h + " " + sVar);
            }
            this.f77068h = sVar;
            return;
        }
        this.f77067g = lVar;
        this.f77068h = sVar;
    }

    private void q(TemporalAccessor temporalAccessor) {
        Iterator it = this.f77061a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j$.time.temporal.q qVar = (j$.time.temporal.q) entry.getKey();
            if (temporalAccessor.d(qVar)) {
                try {
                    long jE = temporalAccessor.e(qVar);
                    long jLongValue = ((Long) entry.getValue()).longValue();
                    if (jE != jLongValue) {
                        throw new j$.time.c("Conflict found: Field " + qVar + " " + jE + " differs from " + qVar + " " + jLongValue + " derived from " + temporalAccessor);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(this.f77061a);
        sb2.append(',');
        sb2.append(this.f77063c);
        if (this.f77062b != null) {
            sb2.append(',');
            sb2.append(this.f77062b);
        }
        if (this.f77066f != null || this.f77067g != null) {
            sb2.append(" resolved to ");
            InterfaceC4092b interfaceC4092b = this.f77066f;
            if (interfaceC4092b != null) {
                sb2.append(interfaceC4092b);
                if (this.f77067g != null) {
                    sb2.append('T');
                    sb2.append(this.f77067g);
                }
            } else {
                sb2.append(this.f77067g);
            }
        }
        return sb2.toString();
    }
}
