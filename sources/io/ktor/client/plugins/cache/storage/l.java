package io.ktor.client.plugins.cache.storage;

import io.ktor.http.Url;
import io.ktor.util.collections.ConcurrentSetKt;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class l extends HttpCacheStorage {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final sa.c f68939d = new sa.c(0, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set e() {
        return ConcurrentSetKt.ConcurrentSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set f() {
        return ConcurrentSetKt.ConcurrentSet();
    }

    @Override // io.ktor.client.plugins.cache.storage.HttpCacheStorage
    @Nullable
    public io.ktor.client.plugins.cache.b find(@NotNull Url url, @NotNull Map<String, String> varyKeys) {
        Object next;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(varyKeys, "varyKeys");
        Iterator it = ((Set) this.f68939d.computeIfAbsent(url, new oc.a() { // from class: io.ktor.client.plugins.cache.storage.k
            @Override // oc.a
            public final Object invoke() {
                return l.e();
            }
        })).iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            io.ktor.client.plugins.cache.b bVar = (io.ktor.client.plugins.cache.b) next;
            if (!varyKeys.isEmpty()) {
                for (Map.Entry<String, String> entry : varyKeys.entrySet()) {
                    String key = entry.getKey();
                    if (!Intrinsics.areEqual(bVar.getVaryKeys().get(key), entry.getValue())) {
                        break;
                    }
                }
                break loop0;
            }
            break;
        }
        return (io.ktor.client.plugins.cache.b) next;
    }

    @Override // io.ktor.client.plugins.cache.storage.HttpCacheStorage
    @NotNull
    public Set<io.ktor.client.plugins.cache.b> findByUrl(@NotNull Url url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Set<io.ktor.client.plugins.cache.b> set = (Set) this.f68939d.get(url);
        return set == null ? s0.emptySet() : set;
    }

    @Override // io.ktor.client.plugins.cache.storage.HttpCacheStorage
    public void store(@NotNull Url url, @NotNull io.ktor.client.plugins.cache.b value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(value, "value");
        Set set = (Set) this.f68939d.computeIfAbsent(url, new oc.a() { // from class: io.ktor.client.plugins.cache.storage.j
            @Override // oc.a
            public final Object invoke() {
                return l.f();
            }
        });
        if (set.add(value)) {
            return;
        }
        set.remove(value);
        set.add(value);
    }
}
