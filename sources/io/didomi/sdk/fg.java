package io.didomi.sdk;

import io.didomi.sdk.cg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class fg extends gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final v4 f65755a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg(@NotNull v4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65755a = binding;
    }

    public final void a(@NotNull cg.g title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f65755a.f68184b.setText(title.c());
    }
}
