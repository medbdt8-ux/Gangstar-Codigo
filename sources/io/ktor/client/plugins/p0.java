package io.ktor.client.plugins;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f68996a;

    /* JADX WARN: Multi-variable type inference failed */
    public p0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public final String getAgent() {
        return this.f68996a;
    }

    public final void setAgent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f68996a = str;
    }

    public p0(@NotNull String agent) {
        Intrinsics.checkNotNullParameter(agent, "agent");
        this.f68996a = agent;
    }

    public /* synthetic */ p0(String str, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? "Ktor http-client" : str);
    }
}
