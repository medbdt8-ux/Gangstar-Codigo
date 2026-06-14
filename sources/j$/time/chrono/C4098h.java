package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.chrono.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C4098h implements j$.time.temporal.p, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f77003e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f77004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f77005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f77006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f77007d;

    static {
        j$.time.f.c(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    C4098h(m mVar, int i10, int i11, int i12) {
        this.f77004a = mVar;
        this.f77005b = i10;
        this.f77006c = i11;
        this.f77007d = i12;
    }

    public final String toString() {
        m mVar = this.f77004a;
        int i10 = this.f77007d;
        int i11 = this.f77006c;
        int i12 = this.f77005b;
        if (i12 == 0 && i11 == 0 && i10 == 0) {
            return mVar.toString() + " P0D";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(mVar.toString());
        sb2.append(" P");
        if (i12 != 0) {
            sb2.append(i12);
            sb2.append('Y');
        }
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('M');
        }
        if (i10 != 0) {
            sb2.append(i10);
            sb2.append('D');
        }
        return sb2.toString();
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.l p(j$.time.temporal.l lVar) {
        m mVar = (m) lVar.a(j$.time.temporal.r.a());
        m mVar2 = this.f77004a;
        if (mVar == null || mVar2.equals(mVar)) {
            int i10 = this.f77005b;
            int i11 = this.f77006c;
            if (i11 != 0) {
                j$.time.temporal.v vVarX = mVar2.X(j$.time.temporal.a.MONTH_OF_YEAR);
                long jD = (vVarX.g() && vVarX.h()) ? (vVarX.d() - vVarX.e()) + 1 : -1L;
                if (jD > 0) {
                    lVar = lVar.l((((long) i10) * jD) + ((long) i11), ChronoUnit.MONTHS);
                } else {
                    if (i10 != 0) {
                        lVar = lVar.l(i10, ChronoUnit.YEARS);
                    }
                    lVar = lVar.l(i11, ChronoUnit.MONTHS);
                }
            } else if (i10 != 0) {
                lVar = lVar.l(i10, ChronoUnit.YEARS);
            }
            int i12 = this.f77007d;
            return i12 != 0 ? lVar.l(i12, ChronoUnit.DAYS) : lVar;
        }
        throw new j$.time.c("Chronology mismatch, expected: " + mVar2.s() + ", actual: " + mVar.s());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4098h)) {
            return false;
        }
        C4098h c4098h = (C4098h) obj;
        return this.f77005b == c4098h.f77005b && this.f77006c == c4098h.f77006c && this.f77007d == c4098h.f77007d && this.f77004a.equals(c4098h.f77004a);
    }

    public final int hashCode() {
        return this.f77004a.hashCode() ^ (Integer.rotateLeft(this.f77007d, 16) + (Integer.rotateLeft(this.f77006c, 8) + this.f77005b));
    }

    protected Object writeReplace() {
        return new F((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeUTF(this.f77004a.s());
        objectOutput.writeInt(this.f77005b);
        objectOutput.writeInt(this.f77006c);
        objectOutput.writeInt(this.f77007d);
    }
}
