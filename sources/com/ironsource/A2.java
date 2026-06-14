package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class A2 implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final eg f34189a;

    public A2(@NotNull eg viewBinder) {
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
        this.f34189a = viewBinder;
    }

    @Override // com.ironsource.I
    public void a(@NotNull C3766w2 bannerAdInstance) {
        Intrinsics.checkNotNullParameter(bannerAdInstance, "bannerAdInstance");
        bannerAdInstance.a(this.f34189a);
    }
}
