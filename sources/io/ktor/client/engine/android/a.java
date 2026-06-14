package io.ktor.client.engine.android;

import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.engine.HttpClientEngineFactory;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements HttpClientEngineFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f68713a = new a();

    private a() {
    }

    @Override // io.ktor.client.engine.HttpClientEngineFactory
    @NotNull
    public HttpClientEngine create(@NotNull l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        e eVar = new e();
        block.invoke(eVar);
        return new AndroidClientEngine(eVar);
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj || (obj instanceof a);
    }

    public int hashCode() {
        return 885084173;
    }

    @NotNull
    public String toString() {
        return "Android";
    }
}
