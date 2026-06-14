package j$.time.chrono;

import com.tapjoy.TapjoyCacheKt;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;

/* JADX INFO: renamed from: j$.time.chrono.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4100j extends j$.time.temporal.l, Comparable {
    InterfaceC4095e B();

    ZoneOffset F();

    InterfaceC4100j J(ZoneId zoneId);

    ZoneId T();

    @Override // j$.time.temporal.TemporalAccessor
    default j$.time.temporal.v k(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            if (qVar == j$.time.temporal.a.INSTANT_SECONDS || qVar == j$.time.temporal.a.OFFSET_SECONDS) {
                return ((j$.time.temporal.a) qVar).C();
            }
            return B().k(qVar);
        }
        return qVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i10 = AbstractC4099i.f77008a[((j$.time.temporal.a) qVar).ordinal()];
            if (i10 == 1) {
                throw new j$.time.temporal.u("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
            }
            if (i10 == 2) {
                return F().e0();
            }
            return B().g(qVar);
        }
        return super.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    default long e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            int i10 = AbstractC4099i.f77008a[((j$.time.temporal.a) qVar).ordinal()];
            if (i10 == 1) {
                return R();
            }
            if (i10 == 2) {
                return F().e0();
            }
            return B().e(qVar);
        }
        return qVar.r(this);
    }

    default InterfaceC4092b o() {
        return B().o();
    }

    default j$.time.l n() {
        return B().n();
    }

    default m f() {
        return o().f();
    }

    @Override // j$.time.temporal.l
    default InterfaceC4100j m(j$.time.temporal.m mVar) {
        return l.r(f(), mVar.b(this));
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    default InterfaceC4100j c(long j10, ChronoUnit chronoUnit) {
        return l.r(f(), super.c(j10, chronoUnit));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.g()) {
            return T();
        }
        if (sVar == j$.time.temporal.r.d()) {
            return F();
        }
        if (sVar == j$.time.temporal.r.c()) {
            return n();
        }
        if (sVar == j$.time.temporal.r.a()) {
            return f();
        }
        if (sVar == j$.time.temporal.r.e()) {
            return ChronoUnit.NANOS;
        }
        return sVar.i(this);
    }

    default long R() {
        return ((o().v() * TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) + ((long) n().o0())) - ((long) F().e0());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    default int compareTo(InterfaceC4100j interfaceC4100j) {
        int iCompare = Long.compare(R(), interfaceC4100j.R());
        if (iCompare != 0) {
            return iCompare;
        }
        int iZ = n().Z() - interfaceC4100j.n().Z();
        if (iZ != 0) {
            return iZ;
        }
        int iCompareTo = B().compareTo(interfaceC4100j.B());
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = T().s().compareTo(interfaceC4100j.T().s());
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        return ((AbstractC4091a) f()).s().compareTo(interfaceC4100j.f().s());
    }
}
