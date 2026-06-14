package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Ub implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Mb f35858a;

    public Ub(@NotNull Mb nativeAdBinder) {
        Intrinsics.checkNotNullParameter(nativeAdBinder, "nativeAdBinder");
        this.f35858a = nativeAdBinder;
    }

    @Override // com.ironsource.I
    public void a(@NotNull Tb nativeAdInstance) {
        Intrinsics.checkNotNullParameter(nativeAdInstance, "nativeAdInstance");
        nativeAdInstance.a(this.f35858a);
    }
}
