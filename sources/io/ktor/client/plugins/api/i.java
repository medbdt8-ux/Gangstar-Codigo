package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f68859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f68860b;

    public i(@NotNull a hook, Object obj) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        this.f68859a = hook;
        this.f68860b = obj;
    }

    public final void install(@NotNull HttpClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f68859a.install(client, this.f68860b);
    }
}
