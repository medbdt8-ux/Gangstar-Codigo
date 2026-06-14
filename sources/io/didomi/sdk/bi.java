package io.didomi.sdk;

import io.didomi.sdk.ai;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class bi extends ci {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final h5 f65379a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(@NotNull h5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65379a = binding;
    }

    public final void a(@NotNull ai.d title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f65379a.f65955c.setText(title.d());
        this.f65379a.f65954b.setText(title.c());
    }
}
