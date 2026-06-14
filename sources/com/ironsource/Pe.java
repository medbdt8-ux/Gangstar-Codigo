package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Pe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final N f35613a;

    public Pe(@Nullable N n10) {
        this.f35613a = n10;
    }

    @Nullable
    public final N a() {
        return this.f35613a;
    }

    @NotNull
    public abstract We b();

    @NotNull
    public final C3729u a(@NotNull Hb<Pe, C3729u> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper.a(this);
    }
}
