package io.didomi.sdk;

import io.didomi.sdk.ij;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class dj extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final r5 f65579a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(@NotNull r5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65579a = binding;
    }

    public final void a(@NotNull ij.g disclaimer) {
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        this.f65579a.getRoot().setText(disclaimer.c());
    }
}
