package io.ktor.util.pipeline;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69985a;

    public c(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f69985a = name;
    }

    @NotNull
    public final String getName() {
        return this.f69985a;
    }

    @NotNull
    public String toString() {
        return "Phase('" + this.f69985a + "')";
    }
}
