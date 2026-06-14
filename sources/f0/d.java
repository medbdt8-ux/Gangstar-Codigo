package f0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f54668a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap f54669b = new ArrayMap();

    public void clear() {
        synchronized (this.f54669b) {
            this.f54669b.clear();
        }
    }

    @Nullable
    public List<Class<?>> get(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3) {
        List<Class<?>> list;
        j0.d dVar = (j0.d) this.f54668a.getAndSet(null);
        if (dVar == null) {
            dVar = new j0.d(cls, cls2, cls3);
        } else {
            dVar.set(cls, cls2, cls3);
        }
        synchronized (this.f54669b) {
            list = (List) this.f54669b.get(dVar);
        }
        this.f54668a.set(dVar);
        return list;
    }

    public void put(@NonNull Class<?> cls, @NonNull Class<?> cls2, @NonNull Class<?> cls3, @NonNull List<Class<?>> list) {
        synchronized (this.f54669b) {
            this.f54669b.put(new j0.d(cls, cls2, cls3), list);
        }
    }
}
