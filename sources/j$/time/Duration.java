package j$.time;

import androidx.media3.common.PlaybackException;
import j$.time.temporal.ChronoUnit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class Duration implements j$.time.temporal.p, Comparable<Duration>, Serializable {
    public static final Duration ZERO = new Duration(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f76961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f76962b;

    static {
        BigInteger.valueOf(1000000000L);
    }

    public static Duration ofMinutes(long j10) {
        return r(Math.multiplyExact(j10, 60), 0);
    }

    public static Duration K(long j10) {
        return r(j10, 0);
    }

    public static Duration V(long j10, long j11) {
        return r(Math.addExact(j10, Math.floorDiv(j11, 1000000000L)), (int) Math.floorMod(j11, 1000000000L));
    }

    public static Duration ofMillis(long j10) {
        long j11 = j10 / 1000;
        int i10 = (int) (j10 % 1000);
        if (i10 < 0) {
            i10 += 1000;
            j11--;
        }
        return r(j11, i10 * PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }

    public static Duration C(long j10) {
        long j11 = j10 / 1000000000;
        int i10 = (int) (j10 % 1000000000);
        if (i10 < 0) {
            i10 = (int) (((long) i10) + 1000000000);
            j11--;
        }
        return r(j11, i10);
    }

    private static Duration r(long j10, int i10) {
        if ((((long) i10) | j10) == 0) {
            return ZERO;
        }
        return new Duration(j10, i10);
    }

    private Duration(long j10, int i10) {
        this.f76961a = j10;
        this.f76962b = i10;
    }

    public boolean isZero() {
        return (((long) this.f76962b) | this.f76961a) == 0;
    }

    public boolean isNegative() {
        return this.f76961a < 0;
    }

    public long getSeconds() {
        return this.f76961a;
    }

    public int getNano() {
        return this.f76962b;
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.l p(j$.time.temporal.l lVar) {
        long j10 = this.f76961a;
        if (j10 != 0) {
            lVar = lVar.l(j10, ChronoUnit.SECONDS);
        }
        int i10 = this.f76962b;
        return i10 != 0 ? lVar.l(i10, ChronoUnit.NANOS) : lVar;
    }

    public long toMillis() {
        long j10 = this.f76962b;
        long j11 = this.f76961a;
        if (j11 < 0) {
            j11++;
            j10 -= 1000000000;
        }
        return Math.addExact(Math.multiplyExact(j11, 1000), j10 / 1000000);
    }

    public long toNanos() {
        long j10 = this.f76962b;
        long j11 = this.f76961a;
        if (j11 < 0) {
            j11++;
            j10 -= 1000000000;
        }
        return Math.addExact(Math.multiplyExact(j11, 1000000000L), j10);
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        int iCompare = Long.compare(this.f76961a, duration.f76961a);
        return iCompare != 0 ? iCompare : this.f76962b - duration.f76962b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Duration)) {
            return false;
        }
        Duration duration = (Duration) obj;
        return this.f76961a == duration.f76961a && this.f76962b == duration.f76962b;
    }

    public final int hashCode() {
        long j10 = this.f76961a;
        return (this.f76962b * 51) + ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        if (this == ZERO) {
            return "PT0S";
        }
        long j10 = this.f76961a;
        int i10 = this.f76962b;
        long j11 = (j10 >= 0 || i10 <= 0) ? j10 : 1 + j10;
        long j12 = j11 / 3600;
        int i11 = (int) ((j11 % 3600) / 60);
        int i12 = (int) (j11 % 60);
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("PT");
        if (j12 != 0) {
            sb2.append(j12);
            sb2.append('H');
        }
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('M');
        }
        if (i12 == 0 && i10 == 0 && sb2.length() > 2) {
            return sb2.toString();
        }
        if (j10 < 0 && i10 > 0 && i12 == 0) {
            sb2.append("-0");
        } else {
            sb2.append(i12);
        }
        if (i10 > 0) {
            int length = sb2.length();
            if (j10 < 0) {
                sb2.append(2000000000 - ((long) i10));
            } else {
                sb2.append(((long) i10) + 1000000000);
            }
            while (sb2.charAt(sb2.length() - 1) == '0') {
                sb2.setLength(sb2.length() - 1);
            }
            sb2.setCharAt(length, '.');
        }
        sb2.append('S');
        return sb2.toString();
    }

    private Object writeReplace() {
        return new t((byte) 1, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeLong(this.f76961a);
        objectOutput.writeInt(this.f76962b);
    }
}
