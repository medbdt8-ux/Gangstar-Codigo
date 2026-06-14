package io.didomi.sdk;

import io.didomi.sdk.ij;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class kj extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final u5 f66402a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(@NotNull u5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66402a = binding;
    }

    public final void a(@NotNull ij.k title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f66402a.f67963b.setText(title.c());
    }
}
