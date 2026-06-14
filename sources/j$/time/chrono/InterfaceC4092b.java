package j$.time.chrono;

import j$.time.temporal.ChronoUnit;

/* JADX INFO: renamed from: j$.time.chrono.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4092b extends j$.time.temporal.l, j$.time.temporal.m, Comparable {
    InterfaceC4092b O(j$.time.temporal.p pVar);

    boolean equals(Object obj);

    m f();

    @Override // j$.time.temporal.l
    InterfaceC4092b h(long j10, j$.time.temporal.q qVar);

    int hashCode();

    @Override // j$.time.temporal.l
    InterfaceC4092b l(long j10, j$.time.temporal.t tVar);

    InterfaceC4092b m(j$.time.temporal.m mVar);

    String toString();

    default n u() {
        return f().Q(g(j$.time.temporal.a.ERA));
    }

    default boolean P() {
        return f().E(e(j$.time.temporal.a.YEAR));
    }

    default int L() {
        return P() ? 366 : 365;
    }

    @Override // j$.time.temporal.TemporalAccessor
    default boolean d(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).W();
        }
        return qVar != null && qVar.Z(this);
    }

    @Override // j$.time.temporal.l
    default InterfaceC4092b c(long j10, j$.time.temporal.t tVar) {
        return AbstractC4094d.r(f(), super.c(j10, tVar));
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object a(j$.time.temporal.s sVar) {
        if (sVar == j$.time.temporal.r.g() || sVar == j$.time.temporal.r.f() || sVar == j$.time.temporal.r.d() || sVar == j$.time.temporal.r.c()) {
            return null;
        }
        if (sVar == j$.time.temporal.r.a()) {
            return f();
        }
        if (sVar == j$.time.temporal.r.e()) {
            return ChronoUnit.DAYS;
        }
        return sVar.i(this);
    }

    @Override // j$.time.temporal.m
    default j$.time.temporal.l b(j$.time.temporal.l lVar) {
        return lVar.h(v(), j$.time.temporal.a.EPOCH_DAY);
    }

    default InterfaceC4095e M(j$.time.l lVar) {
        return C4097g.C(this, lVar);
    }

    default long v() {
        return e(j$.time.temporal.a.EPOCH_DAY);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: Y */
    default int compareTo(InterfaceC4092b interfaceC4092b) {
        int iCompare = Long.compare(v(), interfaceC4092b.v());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((AbstractC4091a) f()).s().compareTo(interfaceC4092b.f().s());
    }
}
