package io.ktor.client.plugins.cache.storage;

import io.ktor.http.Url;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f68937b = new e();

    private e() {
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object find(@NotNull Url url, @NotNull Map<String, String> map, @NotNull jc.c<? super c> cVar) {
        return null;
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object findAll(@NotNull Url url, @NotNull jc.c<? super Set<c>> cVar) {
        return s0.emptySet();
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object remove(@NotNull Url url, @NotNull Map<String, String> map, @NotNull jc.c<? super kotlin.m> cVar) {
        return kotlin.m.f77947a;
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object removeAll(@NotNull Url url, @NotNull jc.c<? super kotlin.m> cVar) {
        return kotlin.m.f77947a;
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object store(@NotNull Url url, @NotNull c cVar, @NotNull jc.c<? super kotlin.m> cVar2) {
        return kotlin.m.f77947a;
    }
}
