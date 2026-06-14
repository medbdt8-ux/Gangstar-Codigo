package j$.time.zone;

import j$.time.Duration;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable, Serializable {
    private static final long serialVersionUID = -6946044323557704546L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f77251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocalDateTime f77252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ZoneOffset f77253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ZoneOffset f77254d;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f77251a, ((b) obj).f77251a);
    }

    b(LocalDateTime localDateTime, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f77251a = localDateTime.b0(zoneOffset);
        this.f77252b = localDateTime;
        this.f77253c = zoneOffset;
        this.f77254d = zoneOffset2;
    }

    b(long j10, ZoneOffset zoneOffset, ZoneOffset zoneOffset2) {
        this.f77251a = j10;
        this.f77252b = LocalDateTime.g0(j10, 0, zoneOffset);
        this.f77253c = zoneOffset;
        this.f77254d = zoneOffset2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    final void writeExternal(ObjectOutput objectOutput) {
        a.c(this.f77251a, objectOutput);
        a.d(this.f77253c, objectOutput);
        a.d(this.f77254d, objectOutput);
    }

    public final long R() {
        return this.f77251a;
    }

    public final LocalDateTime r() {
        return this.f77252b;
    }

    public final ZoneOffset V() {
        return this.f77253c;
    }

    public final ZoneOffset K() {
        return this.f77254d;
    }

    public final Duration C() {
        return Duration.K(this.f77254d.e0() - this.f77253c.e0());
    }

    public final LocalDateTime p() {
        return this.f77252b.j0(this.f77254d.e0() - this.f77253c.e0());
    }

    public final boolean Z() {
        return this.f77254d.e0() > this.f77253c.e0();
    }

    final List W() {
        return Z() ? Collections.emptyList() : j$.time.f.c(new Object[]{this.f77253c, this.f77254d});
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f77251a == bVar.f77251a && this.f77253c.equals(bVar.f77253c) && this.f77254d.equals(bVar.f77254d);
    }

    public final int hashCode() {
        return (this.f77252b.hashCode() ^ this.f77253c.hashCode()) ^ Integer.rotateLeft(this.f77254d.hashCode(), 16);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Transition[");
        sb2.append(Z() ? "Gap" : "Overlap");
        sb2.append(" at ");
        sb2.append(this.f77252b);
        sb2.append(this.f77253c);
        sb2.append(" to ");
        sb2.append(this.f77254d);
        sb2.append(']');
        return sb2.toString();
    }
}
