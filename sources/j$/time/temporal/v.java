package j$.time.temporal;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f77218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f77219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f77220d;

    public static v j(long j10, long j11) {
        if (j10 > j11) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new v(j10, j10, j11, j11);
    }

    public static v k(long j10, long j11, long j12) {
        if (j10 > 1) {
            throw new IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j11 > j12) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j12) {
            throw new IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new v(j10, 1L, j11, j12);
    }

    private v(long j10, long j11, long j12, long j13) {
        this.f77217a = j10;
        this.f77218b = j11;
        this.f77219c = j12;
        this.f77220d = j13;
    }

    public final boolean g() {
        return this.f77217a == this.f77218b && this.f77219c == this.f77220d;
    }

    public final long e() {
        return this.f77217a;
    }

    public final long f() {
        return this.f77219c;
    }

    public final long d() {
        return this.f77220d;
    }

    public final boolean h() {
        return this.f77217a >= -2147483648L && this.f77220d <= 2147483647L;
    }

    public final boolean i(long j10) {
        return j10 >= this.f77217a && j10 <= this.f77220d;
    }

    public final int a(long j10, q qVar) {
        if (h() && i(j10)) {
            return (int) j10;
        }
        throw new j$.time.c(c(j10, qVar));
    }

    public final void b(long j10, q qVar) {
        if (!i(j10)) {
            throw new j$.time.c(c(j10, qVar));
        }
    }

    private String c(long j10, q qVar) {
        if (qVar != null) {
            return "Invalid value for " + qVar + " (valid values " + this + "): " + j10;
        }
        return "Invalid value (valid values " + this + "): " + j10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j10 = this.f77217a;
        long j11 = this.f77218b;
        if (j10 > j11) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j12 = this.f77219c;
        long j13 = this.f77220d;
        if (j12 > j13) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j11 > j13) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f77217a == vVar.f77217a && this.f77218b == vVar.f77218b && this.f77219c == vVar.f77219c && this.f77220d == vVar.f77220d;
    }

    public final int hashCode() {
        long j10 = this.f77218b;
        long j11 = this.f77217a + (j10 << 16) + (j10 >> 48);
        long j12 = this.f77219c;
        long j13 = j11 + (j12 << 32) + (j12 >> 32);
        long j14 = this.f77220d;
        long j15 = j13 + (j14 << 48) + (j14 >> 16);
        return (int) ((j15 >>> 32) ^ j15);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        long j10 = this.f77217a;
        sb2.append(j10);
        long j11 = this.f77218b;
        if (j10 != j11) {
            sb2.append('/');
            sb2.append(j11);
        }
        sb2.append(" - ");
        long j12 = this.f77219c;
        sb2.append(j12);
        long j13 = this.f77220d;
        if (j12 != j13) {
            sb2.append('/');
            sb2.append(j13);
        }
        return sb2.toString();
    }
}
