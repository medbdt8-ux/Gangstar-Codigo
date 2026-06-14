package io.ktor.client.plugins.cache.storage;

import io.ktor.client.plugins.cache.storage.b;
import io.ktor.http.Url;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f68923a = a.f68924a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f68924a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final oc.a f68925b = new oc.a() { // from class: io.ktor.client.plugins.cache.storage.a
            @Override // oc.a
            public final Object invoke() {
                return b.a.b();
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f68926c = e.f68937b;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p b() {
            return new p();
        }

        @NotNull
        public final b getDisabled() {
            return f68926c;
        }

        @NotNull
        public final oc.a getUnlimited() {
            return f68925b;
        }
    }

    @Nullable
    Object find(@NotNull Url url, @NotNull Map<String, String> map, @NotNull jc.c<? super c> cVar);

    @Nullable
    Object findAll(@NotNull Url url, @NotNull jc.c<? super Set<c>> cVar);

    @Nullable
    Object remove(@NotNull Url url, @NotNull Map<String, String> map, @NotNull jc.c<? super kotlin.m> cVar);

    @Nullable
    Object removeAll(@NotNull Url url, @NotNull jc.c<? super kotlin.m> cVar);

    @Nullable
    Object store(@NotNull Url url, @NotNull c cVar, @NotNull jc.c<? super kotlin.m> cVar2);
}
