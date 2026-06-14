package io.didomi.sdk;

import io.didomi.sdk.kg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class mf extends ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final n4 f66624a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf(@NotNull n4 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f66624a = binding;
    }

    public final void a(@NotNull kg.a header) {
        Intrinsics.checkNotNullParameter(header, "header");
        this.f66624a.getRoot().setText(header.c());
    }
}
