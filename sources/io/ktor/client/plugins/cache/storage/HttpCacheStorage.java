package io.ktor.client.plugins.cache.storage;

import io.ktor.http.Url;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class HttpCacheStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f68914a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final oc.a f68915b = new oc.a() { // from class: io.ktor.client.plugins.cache.storage.i
        @Override // oc.a
        public final Object invoke() {
            return HttpCacheStorage.b();
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final HttpCacheStorage f68916c = d.f68936d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final HttpCacheStorage getDisabled() {
            return HttpCacheStorage.f68916c;
        }

        @NotNull
        public final oc.a getUnlimited() {
            return HttpCacheStorage.f68915b;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l b() {
        return new l();
    }

    @Nullable
    public abstract io.ktor.client.plugins.cache.b find(@NotNull Url url, @NotNull Map<String, String> map);

    @NotNull
    public abstract Set<io.ktor.client.plugins.cache.b> findByUrl(@NotNull Url url);

    public abstract void store(@NotNull Url url, @NotNull io.ktor.client.plugins.cache.b bVar);
}
