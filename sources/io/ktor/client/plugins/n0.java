package io.ktor.client.plugins;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class n0 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.q f68982a;

    public n0(@NotNull oc.q handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f68982a = handler;
    }

    @NotNull
    public final oc.q getHandler() {
        return this.f68982a;
    }
}
