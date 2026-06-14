package io.ktor.client.plugins.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CreatePluginUtilsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m b() {
        return kotlin.m.f77947a;
    }

    @NotNull
    public static final <PluginConfigT> b createClientPlugin(@NotNull String name, @NotNull oc.a createConfiguration, @NotNull oc.l body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createConfiguration, "createConfiguration");
        Intrinsics.checkNotNullParameter(body, "body");
        return new e(name, createConfiguration, body);
    }

    @NotNull
    public static final b createClientPlugin(@NotNull String name, @NotNull oc.l body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        return createClientPlugin(name, new oc.a() { // from class: io.ktor.client.plugins.api.h
            @Override // oc.a
            public final Object invoke() {
                return CreatePluginUtilsKt.b();
            }
        }, body);
    }
}
