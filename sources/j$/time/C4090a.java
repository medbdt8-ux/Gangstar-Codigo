package j$.time;

import com.ironsource.C3411b4;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C4090a extends b implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final C4090a f76982b;
    private static final long serialVersionUID = 6740630888130243051L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ZoneId f76983a;

    static {
        System.currentTimeMillis();
        f76982b = new C4090a(ZoneOffset.UTC);
    }

    C4090a(ZoneId zoneId) {
        this.f76983a = zoneId;
    }

    @Override // j$.time.b
    public final ZoneId a() {
        return this.f76983a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4090a)) {
            return false;
        }
        return this.f76983a.equals(((C4090a) obj).f76983a);
    }

    public final int hashCode() {
        return this.f76983a.hashCode() + 1;
    }

    public final String toString() {
        return "SystemClock[" + this.f76983a + C3411b4.j.f36702e;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
    }
}
