package j0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f77292a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f77293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f77294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f77295d;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f77296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f77297b;

        a(Object obj, int i10) {
            this.f77296a = obj;
            this.f77297b = i10;
        }
    }

    public b(long j10) {
        this.f77293b = j10;
        this.f77294c = j10;
    }

    private void a() {
        d(this.f77294c);
    }

    protected int b(Object obj) {
        return 1;
    }

    public void clearMemory() {
        d(0L);
    }

    public synchronized boolean contains(@NonNull Object obj) {
        return this.f77292a.containsKey(obj);
    }

    protected synchronized void d(long j10) {
        while (this.f77295d > j10) {
            Iterator it = this.f77292a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.f77295d -= (long) aVar.f77297b;
            Object key = entry.getKey();
            it.remove();
            c(key, aVar.f77296a);
        }
    }

    @Nullable
    public synchronized Object get(@NonNull Object obj) {
        a aVar;
        aVar = (a) this.f77292a.get(obj);
        return aVar != null ? aVar.f77296a : null;
    }

    public synchronized long getCurrentSize() {
        return this.f77295d;
    }

    public synchronized long getMaxSize() {
        return this.f77294c;
    }

    @Nullable
    public synchronized Object put(@NonNull Object obj, @Nullable Object obj2) {
        int iB = b(obj2);
        long j10 = iB;
        if (j10 >= this.f77294c) {
            c(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f77295d += j10;
        }
        a aVar = (a) this.f77292a.put(obj, obj2 == null ? null : new a(obj2, iB));
        if (aVar != null) {
            this.f77295d -= (long) aVar.f77297b;
            if (!aVar.f77296a.equals(obj2)) {
                c(obj, aVar.f77296a);
            }
        }
        a();
        return aVar != null ? aVar.f77296a : null;
    }

    @Nullable
    public synchronized Object remove(@NonNull Object obj) {
        a aVar = (a) this.f77292a.remove(obj);
        if (aVar == null) {
            return null;
        }
        this.f77295d -= (long) aVar.f77297b;
        return aVar.f77296a;
    }

    public synchronized void setSizeMultiplier(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
        this.f77294c = Math.round(this.f77293b * f10);
        a();
    }

    protected void c(Object obj, Object obj2) {
    }
}
