package io.didomi.sdk;

import io.didomi.sdk.ij;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class zi extends mj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final q5 f68607a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi(@NotNull q5 binding) {
        super(binding);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f68607a = binding;
    }

    public final void a(@NotNull ij.c cookie) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        this.f68607a.f67341b.setText(cookie.c());
    }
}
