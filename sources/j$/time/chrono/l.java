package j$.time.chrono;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.ironsource.C3411b4;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class l implements InterfaceC4100j, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient C4097g f77010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient ZoneOffset f77011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient ZoneId f77012c;

    static InterfaceC4100j C(ZoneId zoneId, ZoneOffset zoneOffset, C4097g c4097g) {
        Objects.requireNonNull(c4097g, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new l(zoneId, (ZoneOffset) zoneId, c4097g);
        }
        j$.time.zone.f fVarC = zoneId.C();
        LocalDateTime localDateTimeC = LocalDateTime.C(c4097g);
        List listG = fVarC.g(localDateTimeC);
        if (listG.size() == 1) {
            zoneOffset = (ZoneOffset) listG.get(0);
        } else if (listG.size() == 0) {
            j$.time.zone.b bVarF = fVarC.f(localDateTimeC);
            c4097g = c4097g.V(bVarF.C().getSeconds());
            zoneOffset = bVarF.K();
        } else if (zoneOffset == null || !listG.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) listG.get(0);
        }
        Objects.requireNonNull(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        return new l(zoneId, zoneOffset, c4097g);
    }

    static l K(m mVar, Instant instant, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.C().d(instant);
        Objects.requireNonNull(zoneOffsetD, TypedValues.CycleType.S_WAVE_OFFSET);
        return new l(zoneId, zoneOffsetD, (C4097g) mVar.x(LocalDateTime.g0(instant.getEpochSecond(), instant.getNano(), zoneOffsetD)));
    }

    static l r(m mVar, j$.time.temporal.l lVar) {
        l lVar2 = (l) lVar;
        if (mVar.equals(lVar2.f())) {
            return lVar2;
        }
        throw new ClassCastException("Chronology mismatch, required: " + mVar.s() + ", actual: " + lVar2.f().s());
    }

    private l(ZoneId zoneId, ZoneOffset zoneOffset, C4097g c4097g) {
        Objects.requireNonNull(c4097g, "dateTime");
        this.f77010a = c4097g;
        Objects.requireNonNull(zoneOffset, TypedValues.CycleType.S_WAVE_OFFSET);
        this.f77011b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.f77012c = zoneId;
    }

    @Override // j$.time.chrono.InterfaceC4100j
    public final ZoneOffset F() {
        return this.f77011b;
    }

    @Override // j$.time.chrono.InterfaceC4100j
    public final InterfaceC4095e B() {
        return this.f77010a;
    }

    @Override // j$.time.chrono.InterfaceC4100j
    public final ZoneId T() {
        return this.f77012c;
    }

    @Override // j$.time.chrono.InterfaceC4100j
    public final InterfaceC4100j J(ZoneId zoneId) {
        return C(zoneId, this.f77011b, this.f77010a);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean d(j$.time.temporal.q qVar) {
        return (qVar instanceof j$.time.temporal.a) || (qVar != null && qVar.Z(this));
    }

    @Override // j$.time.temporal.l
    public final j$.time.temporal.l h(long j10, j$.time.temporal.q qVar) {
        if (qVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
            int i10 = AbstractC4101k.f77009a[aVar.ordinal()];
            if (i10 == 1) {
                return l(j10 - R(), ChronoUnit.SECONDS);
            }
            ZoneId zoneId = this.f77012c;
            C4097g c4097g = this.f77010a;
            if (i10 != 2) {
                return C(zoneId, this.f77011b, c4097g.h(j10, qVar));
            }
            return K(f(), Instant.ofEpochSecond(c4097g.b0(ZoneOffset.h0(aVar.c0(j10))), c4097g.n().Z()), zoneId);
        }
        return r(f(), qVar.p(this, j10));
    }

    @Override // j$.time.temporal.l
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public final InterfaceC4100j l(long j10, j$.time.temporal.t tVar) {
        if (tVar instanceof ChronoUnit) {
            return m(this.f77010a.l(j10, tVar));
        }
        return r(f(), tVar.p(this, j10));
    }

    private Object writeReplace() {
        return new F((byte) 3, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.f77010a);
        objectOutput.writeObject(this.f77011b);
        objectOutput.writeObject(this.f77012c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC4100j) && compareTo((InterfaceC4100j) obj) == 0;
    }

    public final int hashCode() {
        return (this.f77010a.hashCode() ^ this.f77011b.hashCode()) ^ Integer.rotateLeft(this.f77012c.hashCode(), 3);
    }

    public final String toString() {
        String string = this.f77010a.toString();
        ZoneOffset zoneOffset = this.f77011b;
        String str = string + zoneOffset.toString();
        ZoneId zoneId = this.f77012c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + C3411b4.j.f36700d + zoneId.toString() + C3411b4.j.f36702e;
    }
}
