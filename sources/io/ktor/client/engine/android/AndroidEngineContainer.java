package io.ktor.client.engine.android;

import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.client.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class AndroidEngineContainer implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpClientEngineFactory f68712a = a.f68713a;

    @Override // io.ktor.client.i
    @NotNull
    public HttpClientEngineFactory getFactory() {
        return this.f68712a;
    }

    @NotNull
    public String toString() {
        return "Android";
    }
}
