package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import java.io.Closeable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AttributeKey f68855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f68856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.l f68857c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private oc.a f68858e;

    public g(@NotNull AttributeKey<g> key, @NotNull Object config, @NotNull oc.l body) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f68855a = key;
        this.f68856b = config;
        this.f68857c = body;
        this.f68858e = new oc.a() { // from class: io.ktor.client.plugins.api.f
            @Override // oc.a
            public final Object invoke() {
                return g.h();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m h() {
        return kotlin.m.f77947a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f68858e.invoke();
    }

    public final void install(@NotNull HttpClient scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        d dVar = new d(this.f68855a, scope, this.f68856b);
        this.f68857c.invoke(dVar);
        this.f68858e = dVar.getOnClose$ktor_client_core();
        Iterator<T> it = dVar.getHooks$ktor_client_core().iterator();
        while (it.hasNext()) {
            ((i) it.next()).install(scope);
        }
    }
}
