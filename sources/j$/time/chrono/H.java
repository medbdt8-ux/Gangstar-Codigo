package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class H extends AbstractC4091a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H f76992d = new H();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    @Override // j$.time.chrono.m
    public final n Q(int i10) {
        if (i10 == 0) {
            return K.BEFORE_BE;
        }
        if (i10 == 1) {
            return K.BE;
        }
        throw new j$.time.c("Invalid era: " + i10);
    }

    private H() {
    }

    @Override // j$.time.chrono.m
    public final String s() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.m
    public final String U() {
        return "buddhist";
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b H(int i10, int i11, int i12) {
        return new J(j$.time.i.i0(i10 - 543, i11, i12));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b A(int i10, int i11) {
        return new J(j$.time.i.l0(i10 - 543, i11));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b q(long j10) {
        return new J(j$.time.i.k0(j10));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b N() {
        return new J(j$.time.i.K(j$.time.i.h0(j$.time.b.b())));
    }

    @Override // j$.time.chrono.m
    public final InterfaceC4092b t(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof J) {
            return (J) temporalAccessor;
        }
        return new J(j$.time.i.K(temporalAccessor));
    }

    @Override // j$.time.chrono.m
    public final boolean E(long j10) {
        return t.f77032d.E(j10 - 543);
    }

    @Override // j$.time.chrono.m
    public final int w(n nVar, int i10) {
        if (nVar instanceof K) {
            return nVar == K.BE ? i10 : 1 - i10;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    @Override // j$.time.chrono.m
    public final List D() {
        return j$.time.f.c(K.values());
    }

    @Override // j$.time.chrono.m
    public final j$.time.temporal.v X(j$.time.temporal.a aVar) {
        int i10 = G.f76991a[aVar.ordinal()];
        if (i10 == 1) {
            j$.time.temporal.v vVarC = j$.time.temporal.a.PROLEPTIC_MONTH.C();
            return j$.time.temporal.v.j(vVarC.e() + 6516, vVarC.d() + 6516);
        }
        if (i10 == 2) {
            j$.time.temporal.v vVarC2 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.v.k(1L, (-(vVarC2.e() + 543)) + 1, vVarC2.d() + 543);
        }
        if (i10 == 3) {
            j$.time.temporal.v vVarC3 = j$.time.temporal.a.YEAR.C();
            return j$.time.temporal.v.j(vVarC3.e() + 543, vVarC3.d() + 543);
        }
        return aVar.C();
    }

    @Override // j$.time.chrono.AbstractC4091a, j$.time.chrono.m
    public final InterfaceC4092b S(Map map, j$.time.format.F f10) {
        return (J) super.S(map, f10);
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
