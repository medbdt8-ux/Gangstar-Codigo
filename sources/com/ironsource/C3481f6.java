package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.f6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3481f6 {
    @NotNull
    public final C3464e6 a(@NotNull InterfaceC3498g6 listener, @NotNull C3612n0 adTools, @NotNull C3475f0 adProperties, @NotNull InterfaceC3685r6 fullscreenAdUnitFactory) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(adTools, "adTools");
        Intrinsics.checkNotNullParameter(adProperties, "adProperties");
        Intrinsics.checkNotNullParameter(fullscreenAdUnitFactory, "fullscreenAdUnitFactory");
        return new C3464e6(listener, adTools, adProperties, null, fullscreenAdUnitFactory, 8, null);
    }
}
