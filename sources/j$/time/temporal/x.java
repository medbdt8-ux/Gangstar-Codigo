package j$.time.temporal;

import com.ironsource.C3411b4;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ConcurrentHashMap f77230g = new ConcurrentHashMap(4, 0.75f, 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f77231h;
    private static final long serialVersionUID = -1177360819670808121L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j$.time.e f77232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient q f77234c = w.e(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient q f77235d = w.h(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient q f77236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient q f77237f;

    static {
        new x(j$.time.e.MONDAY, 4);
        g(j$.time.e.SUNDAY, 1);
        f77231h = i.f77201d;
    }

    public static x g(j$.time.e eVar, int i10) {
        String str = eVar.toString() + i10;
        ConcurrentHashMap concurrentHashMap = f77230g;
        x xVar = (x) concurrentHashMap.get(str);
        if (xVar != null) {
            return xVar;
        }
        concurrentHashMap.putIfAbsent(str, new x(eVar, i10));
        return (x) concurrentHashMap.get(str);
    }

    private x(j$.time.e eVar, int i10) {
        ChronoUnit chronoUnit = ChronoUnit.NANOS;
        this.f77236e = w.i(this);
        this.f77237f = w.g(this);
        Objects.requireNonNull(eVar, "firstDayOfWeek");
        if (i10 < 1 || i10 > 7) {
            throw new IllegalArgumentException("Minimal number of days is invalid");
        }
        this.f77232a = eVar;
        this.f77233b = i10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        if (this.f77232a == null) {
            throw new InvalidObjectException("firstDayOfWeek is null");
        }
        int i10 = this.f77233b;
        if (i10 < 1 || i10 > 7) {
            throw new InvalidObjectException("Minimal number of days is invalid");
        }
    }

    private Object readResolve() throws InvalidObjectException {
        try {
            return g(this.f77232a, this.f77233b);
        } catch (IllegalArgumentException e10) {
            throw new InvalidObjectException("Invalid serialized WeekFields: " + e10.getMessage());
        }
    }

    public final j$.time.e e() {
        return this.f77232a;
    }

    public final int f() {
        return this.f77233b;
    }

    public final q d() {
        return this.f77234c;
    }

    public final q i() {
        return this.f77235d;
    }

    public final q j() {
        return this.f77236e;
    }

    public final q h() {
        return this.f77237f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && hashCode() == obj.hashCode();
    }

    public final int hashCode() {
        return (this.f77232a.ordinal() * 7) + this.f77233b;
    }

    public final String toString() {
        return "WeekFields[" + this.f77232a + "," + this.f77233b + C3411b4.j.f36702e;
    }
}
