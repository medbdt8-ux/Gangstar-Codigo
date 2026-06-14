package io.ktor.client.plugins.cache.storage;

import io.ktor.http.Url;
import io.ktor.util.collections.ConcurrentSetKt;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class p implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final sa.c f68941b = new sa.c(0, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set d() {
        return ConcurrentSetKt.ConcurrentSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean e(java.util.Map r4, io.ktor.client.plugins.cache.storage.c r5) {
        /*
            java.lang.String r0 = "entry"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Lc
            goto L3b
        Lc:
            java.util.Set r0 = r4.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3b
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Map r3 = r5.getVaryKeys()
            java.lang.Object r2 = r3.get(r2)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 != 0) goto L14
            goto L4b
        L3b:
            int r4 = r4.size()
            java.util.Map r5 = r5.getVaryKeys()
            int r5 = r5.size()
            if (r4 != r5) goto L4b
            r4 = 1
            goto L4c
        L4b:
            r4 = 0
        L4c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.storage.p.e(java.util.Map, io.ktor.client.plugins.cache.storage.c):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set f() {
        return ConcurrentSetKt.ConcurrentSet();
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object find(@NotNull Url url, @NotNull Map<String, String> map, @NotNull jc.c<? super c> cVar) {
        for (Object obj : (Set) this.f68941b.computeIfAbsent(url, new oc.a() { // from class: io.ktor.client.plugins.cache.storage.m
            @Override // oc.a
            public final Object invoke() {
                return p.d();
            }
        })) {
            c cVar2 = (c) obj;
            if (map.isEmpty()) {
                return obj;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!Intrinsics.areEqual(cVar2.getVaryKeys().get(key), entry.getValue())) {
                    break;
                }
            }
            return obj;
        }
        return null;
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object findAll(@NotNull Url url, @NotNull jc.c<? super Set<c>> cVar) {
        Set set = (Set) this.f68941b.get(url);
        return set == null ? s0.emptySet() : set;
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object remove(@NotNull Url url, @NotNull final Map<String, String> map, @NotNull jc.c<? super kotlin.m> cVar) {
        Set set = (Set) this.f68941b.get(url);
        if (set != null) {
            Boxing.boxBoolean(b0.removeAll(set, new oc.l() { // from class: io.ktor.client.plugins.cache.storage.n
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(p.e(map, (c) obj));
                }
            }));
        }
        return kotlin.m.f77947a;
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object removeAll(@NotNull Url url, @NotNull jc.c<? super kotlin.m> cVar) {
        this.f68941b.remove(url);
        return kotlin.m.f77947a;
    }

    @Override // io.ktor.client.plugins.cache.storage.b
    @Nullable
    public Object store(@NotNull Url url, @NotNull c cVar, @NotNull jc.c<? super kotlin.m> cVar2) {
        Set set = (Set) this.f68941b.computeIfAbsent(url, new oc.a() { // from class: io.ktor.client.plugins.cache.storage.o
            @Override // oc.a
            public final Object invoke() {
                return p.f();
            }
        });
        if (!set.add(cVar)) {
            set.remove(cVar);
            set.add(cVar);
        }
        return kotlin.m.f77947a;
    }
}
