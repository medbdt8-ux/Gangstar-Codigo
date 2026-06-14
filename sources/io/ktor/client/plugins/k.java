package io.ktor.client.plugins;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.p f68976a;

    public k(@NotNull oc.p handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f68976a = handler;
    }

    @NotNull
    public final oc.p getHandler() {
        return this.f68976a;
    }
}
