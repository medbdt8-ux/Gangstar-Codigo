package sa;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f82539a = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "current");

    @NotNull
    private volatile /* synthetic */ Object current = o0.emptyMap();

    @NotNull
    public final Object computeIfAbsent(@NotNull Object key, @NotNull l producer) {
        Map map;
        HashMap map2;
        Object objInvoke;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(producer, "producer");
        do {
            map = (Map) this.current;
            Object obj = map.get(key);
            if (obj != null) {
                return obj;
            }
            map2 = new HashMap(map);
            objInvoke = producer.invoke(key);
            map2.put(key, objInvoke);
        } while (!androidx.concurrent.futures.a.a(f82539a, this, map, map2));
        return objInvoke;
    }

    @Nullable
    public final Object get(@NotNull Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Map) this.current).get(key);
    }

    @Nullable
    public final Object put(@NotNull Object key, @NotNull Object value) {
        Map map;
        HashMap map2;
        Object objPut;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        do {
            map = (Map) this.current;
            if (map.get(key) == value) {
                return value;
            }
            map2 = new HashMap(map);
            objPut = map2.put(key, value);
        } while (!androidx.concurrent.futures.a.a(f82539a, this, map, map2));
        return objPut;
    }

    @Nullable
    public final Object remove(@NotNull Object key) {
        Map map;
        HashMap map2;
        Object objRemove;
        Intrinsics.checkNotNullParameter(key, "key");
        do {
            map = (Map) this.current;
            if (map.get(key) == null) {
                return null;
            }
            map2 = new HashMap(map);
            objRemove = map2.remove(key);
        } while (!androidx.concurrent.futures.a.a(f82539a, this, map, map2));
        return objRemove;
    }

    public final void set(@NotNull Object key, @NotNull Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        put(key, value);
    }
}
