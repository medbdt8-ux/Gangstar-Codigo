package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.util.AttributeKey;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface b extends HttpClientPlugin {
    @Override // io.ktor.client.plugins.HttpClientPlugin
    @NotNull
    /* synthetic */ AttributeKey getKey();

    @Override // io.ktor.client.plugins.HttpClientPlugin
    /* synthetic */ void install(@NotNull Object obj, @NotNull HttpClient httpClient);

    @Override // io.ktor.client.plugins.HttpClientPlugin
    @NotNull
    /* synthetic */ Object prepare(@NotNull oc.l lVar);
}
