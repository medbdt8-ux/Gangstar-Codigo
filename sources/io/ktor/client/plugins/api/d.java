package io.ktor.client.plugins.api;

import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oc.q;
import oc.r;
import oc.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AttributeKey f68847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpClient f68848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f68849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f68850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private oc.a f68851e;

    public d(@NotNull AttributeKey<g> key, @NotNull HttpClient client, @NotNull Object pluginConfig) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(pluginConfig, "pluginConfig");
        this.f68847a = key;
        this.f68848b = client;
        this.f68849c = pluginConfig;
        this.f68850d = new ArrayList();
        this.f68851e = new oc.a() { // from class: io.ktor.client.plugins.api.c
            @Override // oc.a
            public final Object invoke() {
                return d.b();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b() {
        return kotlin.m.f77947a;
    }

    @NotNull
    public final HttpClient getClient() {
        return this.f68848b;
    }

    @NotNull
    public final List<i> getHooks$ktor_client_core() {
        return this.f68850d;
    }

    @NotNull
    public final AttributeKey<g> getKey$ktor_client_core() {
        return this.f68847a;
    }

    @NotNull
    public final oc.a getOnClose$ktor_client_core() {
        return this.f68851e;
    }

    @NotNull
    public final Object getPluginConfig() {
        return this.f68849c;
    }

    public final <HookHandler> void on(@NotNull a hook, HookHandler hookhandler) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        this.f68850d.add(new i(hook, hookhandler));
    }

    public final void onClose(@NotNull oc.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f68851e = block;
    }

    public final void onRequest(@NotNull r block) {
        Intrinsics.checkNotNullParameter(block, "block");
        on(RequestHook.f68839a, block);
    }

    public final void onResponse(@NotNull q block) {
        Intrinsics.checkNotNullParameter(block, "block");
        on(ResponseHook.f68840a, block);
    }

    public final void setOnClose$ktor_client_core(@NotNull oc.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f68851e = aVar;
    }

    public final void transformRequestBody(@NotNull s block) {
        Intrinsics.checkNotNullParameter(block, "block");
        on(TransformRequestBodyHook.f68845a, block);
    }

    public final void transformResponseBody(@NotNull s block) {
        Intrinsics.checkNotNullParameter(block, "block");
        on(TransformResponseBodyHook.f68846a, block);
    }
}
