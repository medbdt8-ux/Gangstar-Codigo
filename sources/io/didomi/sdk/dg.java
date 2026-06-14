package io.didomi.sdk;

import io.didomi.sdk.cg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class dg extends gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final u4 f65577a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg(@NotNull u4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65577a = binding;
    }

    public final void a(@NotNull cg.e title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f65577a.f67960b.setText(title.c());
    }
}
