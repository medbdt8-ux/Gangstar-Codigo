package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends AbstractC4091a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B f76985d = new B();
    private static final long serialVersionUID = 1039765215346859963L;

    private B() {
    }

    @Override // j$.time.chrono.m
    public final String s() {
        return "Minguo";
    }

    @Override // j$.time.chrono.m
    public final n Q(int i10) {
        if (i10 == 0) {
            return E.BEFORE_ROC;
        }
        if (i10 == 1) {
            return E.ROC;
        }
        throw new j$.time.c("Invalid era: " + i10);
    }

    @Override // j$.time.chrono.m
    public final String U() {
        return "roc";
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b H(int i10, int i11, int i12) {
        return new D(j$.time.i.i0(i10 + 1911, i11, i12));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b A(int i10, int i11) {
        return new D(j$.time.i.l0(i10 + 1911, i11));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b q(long j10) {
        return new D(j$.time.i.k0(j10));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b N() {
        return new D(j$.time.i.K(j$.time.i.h0(j$.time.b.b())));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b t(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof D) {
            return (D) temporalAccessor;
        }
        return new D(j$.time.i.K(temporalAccessor));
    }

    @Override // j$.time.chrono.m
    public final boolean E(long j10) {
        return t.f77032d.E(j10 + 1911);
    }

    @Override // j$.time.chrono.m
    public final int w(n nVar, int i10) {
        if (nVar instanceof E) {
            return nVar == E.ROC ? i10 : 1 - i10;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // j$.time.chrono.m
    public final List D() {
        return j$.time.f.c(E.values());
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.v X(j$.time.temporal.a aVar) {
        int i10 = A.f76984a[aVar.ordinal()];
        if (i10 == 1) {
            j$.time.temporal.v vVarC = j$.time.temporal.a.PROLEPTIC_MONTH.C();
            return j$.time.temporal.v.j(vVarC.e() - 22932, vVarC.d() - 22932);
        }
        if (i10 == 2) {
            j$.time.temporal.v vVarC2 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.v.k(1L, vVarC2.d() - 1911, (-vVarC2.e()) + 1912);
        }
        if (i10 == 3) {
            j$.time.temporal.v vVarC3 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.v.j(vVarC3.e() - 1911, vVarC3.d() - 1911);
        }
        return aVar.C();
    }

    @Override // j$.time.chrono.AbstractC4091a, j$.time.chrono.m
    public final InterfaceC4092b S(Map map, j$.time.format.F f10) {
        return (D) super.S(map, f10);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4100j y(Instant instant, ZoneId zoneId) {
        return l.K(this, instant, zoneId);
    }

    Object writeReplace() {
        return new F((byte) 1, this);
    }
}
