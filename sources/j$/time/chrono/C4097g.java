package j$.time.chrono;

import com.tapjoy.TapjoyCacheKt;
import com.vungle.ads.internal.signals.SignalManager;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: renamed from: j$.time.chrono.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C4097g implements InterfaceC4095e, j$.time.temporal.l, j$.time.temporal.m, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient InterfaceC4092b f77001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient j$.time.l f77002b;

    static C4097g C(InterfaceC4092b interfaceC4092b, j$.time.l lVar) {
        return new C4097g(interfaceC4092b, lVar);
    }

    static C4097g r(m mVar, j$.time.temporal.l lVar) {
        C4097g c4097g = (C4097g) lVar;
        if (mVar.equals(c4097g.f())) {
            return c4097g;
        }
        throw new ClassCastException("Chronology mismatch, required: " + mVar.s() + ", actual: " + c4097g.f().s());
    }

    private C4097g(InterfaceC4092b interfaceC4092b, j$.time.l lVar) {
        Objects.requireNonNull(lVar, "time");
        this.f77001a = interfaceC4092b;
        this.f77002b = lVar;
    }

    private C4097g c0(j$.time.temporal.l lVar, j$.time.l lVar2) {
        InterfaceC4092b interfaceC4092b = this.f77001a;
        return (interfaceC4092b == lVar && this.f77002b == lVar2) ? this : new C4097g(AbstractC4094d.r(interfaceC4092b.f(), lVar), lVar2);
    }

    @Override // j$.time.chrono.InterfaceC4095e
    public final InterfaceC4092b o() {
        return this.f77001a;
    }

    @Override // j$.time.chrono.InterfaceC4095e
    public final j$.time.l n() {
        return this.f77002b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return qVar != null && qVar.Z(this);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        return aVar.W() || aVar.e0();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.v k(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return (((j$.time.temporal.a) qVar).e0() ? this.f77002b : this.f77001a).k(qVar);
        }
        return qVar.K(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).e0() ? this.f77002b.g(qVar) : this.f77001a.g(qVar);
        }
        return k(qVar).a(e(qVar), qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long e(j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) qVar).e0() ? this.f77002b.e(qVar) : this.f77001a.e(qVar);
        }
        return qVar.r(this);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: i */
    public final j$.time.temporal.l m(j$.time.i iVar) {
        return c0(iVar, this.f77002b);
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public final C4097g h(long j10, j$.time.temporal.q qVar) {
        boolean z10 = qVar instanceof j$.time.temporal.a;
        InterfaceC4092b interfaceC4092b = this.f77001a;
        if (z10) {
            boolean zE0 = ((j$.time.temporal.a) qVar).e0();
            j$.time.l lVar = this.f77002b;
            if (zE0) {
                return c0(interfaceC4092b, lVar.h(j10, qVar));
            }
            return c0(interfaceC4092b.h(j10, qVar), lVar);
        }
        return r(interfaceC4092b.f(), qVar.p(this, j10));
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final C4097g l(long j10, j$.time.temporal.t tVar) {
        boolean z10 = tVar instanceof ChronoUnit;
        InterfaceC4092b interfaceC4092b = this.f77001a;
        if (z10) {
            int i10 = AbstractC4096f.f77000a[((ChronoUnit) tVar).ordinal()];
            j$.time.l lVar = this.f77002b;
            switch (i10) {
                case 1:
                    return W(this.f77001a, 0L, 0L, 0L, j10);
                case 2:
                    C4097g c4097gC0 = c0(interfaceC4092b.l(j10 / 86400000000L, (j$.time.temporal.t) ChronoUnit.DAYS), lVar);
                    return c4097gC0.W(c4097gC0.f77001a, 0L, 0L, 0L, (j10 % 86400000000L) * 1000);
                case 3:
                    C4097g c4097gC02 = c0(interfaceC4092b.l(j10 / SignalManager.TWENTY_FOUR_HOURS_MILLIS, (j$.time.temporal.t) ChronoUnit.DAYS), lVar);
                    return c4097gC02.W(c4097gC02.f77001a, 0L, 0L, 0L, (j10 % SignalManager.TWENTY_FOUR_HOURS_MILLIS) * 1000000);
                case 4:
                    return V(j10);
                case 5:
                    return W(this.f77001a, 0L, j10, 0L, 0L);
                case 6:
                    return W(this.f77001a, j10, 0L, 0L, 0L);
                case 7:
                    C4097g c4097gC03 = c0(interfaceC4092b.l(j10 / 256, (j$.time.temporal.t) ChronoUnit.DAYS), lVar);
                    return c4097gC03.W(c4097gC03.f77001a, (j10 % 256) * 12, 0L, 0L, 0L);
                default:
                    return c0(interfaceC4092b.l(j10, tVar), lVar);
            }
        }
        return r(interfaceC4092b.f(), tVar.p(this, j10));
    }

    final C4097g V(long j10) {
        return W(this.f77001a, 0L, 0L, j10, 0L);
    }

    private C4097g W(InterfaceC4092b interfaceC4092b, long j10, long j11, long j12, long j13) {
        long j14 = j10 | j11 | j12 | j13;
        j$.time.l lVarF0 = this.f77002b;
        if (j14 == 0) {
            return c0(interfaceC4092b, lVarF0);
        }
        long j15 = j11 / 1440;
        long j16 = j10 / 24;
        long j17 = j16 + j15 + (j12 / TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) + (j13 / 86400000000000L);
        long j18 = (j11 % 1440) * 60000000000L;
        long j19 = ((j10 % 24) * 3600000000000L) + j18 + ((j12 % TapjoyCacheKt.DEFAULT_TIME_TO_LIVE) * 1000000000) + (j13 % 86400000000000L);
        long jN0 = lVarF0.n0();
        long j20 = j19 + jN0;
        long jFloorDiv = Math.floorDiv(j20, 86400000000000L) + j17;
        long jFloorMod = Math.floorMod(j20, 86400000000000L);
        if (jFloorMod != jN0) {
            lVarF0 = j$.time.l.f0(jFloorMod);
        }
        return c0(interfaceC4092b.l(jFloorDiv, (j$.time.temporal.t) ChronoUnit.DAYS), lVarF0);
    }

    @Override // j$.time.chrono.InterfaceC4095e
    public final InterfaceC4100j I(ZoneId zoneId) {
        return l.C(zoneId, null, this);
    }

    private Object writeReplace() {
        return new F((byte) 2, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.f77001a);
        objectOutput.writeObject(this.f77002b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC4095e) && compareTo((InterfaceC4095e) obj) == 0;
    }

    public final int hashCode() {
        return this.f77001a.hashCode() ^ this.f77002b.hashCode();
    }

    public final String toString() {
        return this.f77001a.toString() + "T" + this.f77002b.toString();
    }
}
