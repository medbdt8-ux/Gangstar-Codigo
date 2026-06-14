package j$.time;

import j$.time.temporal.ChronoUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements j$.time.temporal.p, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f77181d = new s(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f77184c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        f.c(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    public static s b(int i10) {
        if (i10 == 0) {
            return f77181d;
        }
        return new s(0, 0, i10);
    }

    private s(int i10, int i11, int i12) {
        this.f77182a = i10;
        this.f77183b = i11;
        this.f77184c = i12;
    }

    public final int a() {
        return this.f77184c;
    }

    public final long d() {
        return (((long) this.f77182a) * 12) + ((long) this.f77183b);
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.l p(j$.time.temporal.l lVar) {
        j$.time.chrono.m mVar = (j$.time.chrono.m) lVar.a(j$.time.temporal.r.a());
        if (mVar == null || j$.time.chrono.t.f77032d.equals(mVar)) {
            if (this.f77183b == 0) {
                int i10 = this.f77182a;
                if (i10 != 0) {
                    lVar = lVar.l(i10, ChronoUnit.YEARS);
                }
            } else {
                long jD = d();
                if (jD != 0) {
                    lVar = lVar.l(jD, ChronoUnit.MONTHS);
                }
            }
            int i11 = this.f77184c;
            return i11 != 0 ? lVar.l(i11, ChronoUnit.DAYS) : lVar;
        }
        throw new c("Chronology mismatch, expected: ISO, actual: " + mVar.s());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f77182a == sVar.f77182a && this.f77183b == sVar.f77183b && this.f77184c == sVar.f77184c;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f77184c, 16) + Integer.rotateLeft(this.f77183b, 8) + this.f77182a;
    }

    public final String toString() {
        if (this == f77181d) {
            return "P0D";
        }
        StringBuilder sb2 = new StringBuilder("P");
        int i10 = this.f77182a;
        if (i10 != 0) {
            sb2.append(i10);
            sb2.append('Y');
        }
        int i11 = this.f77183b;
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('M');
        }
        int i12 = this.f77184c;
        if (i12 != 0) {
            sb2.append(i12);
            sb2.append('D');
        }
        return sb2.toString();
    }

    private Object writeReplace() {
        return new t((byte) 14, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeInt(this.f77182a);
        objectOutput.writeInt(this.f77183b);
        objectOutput.writeInt(this.f77184c);
    }

    static s c(ObjectInput objectInput) throws IOException {
        int i10 = objectInput.readInt();
        int i11 = objectInput.readInt();
        int i12 = objectInput.readInt();
        if ((i10 | i11 | i12) == 0) {
            return f77181d;
        }
        return new s(i10, i11, i12);
    }
}
