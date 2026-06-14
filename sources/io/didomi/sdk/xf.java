package io.didomi.sdk;

import io.didomi.sdk.cg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class xf extends gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final s4 f68459a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf(@NotNull s4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68459a = binding;
    }

    public final void a(@NotNull cg.b disclaimer) {
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        this.f68459a.getRoot().setText(disclaimer.c());
    }
}
