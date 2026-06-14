package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface w extends u, m, l, x, v {
    /* synthetic */ void a(long j10, @Nullable m.a aVar);

    void a(@NotNull o oVar, @Nullable p pVar);

    /* synthetic */ void destroy();

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u
    @Nullable
    /* synthetic */ i getCreativeType();

    @NotNull
    /* synthetic */ kotlinx.coroutines.flow.u isLoaded();

    @NotNull
    /* synthetic */ kotlinx.coroutines.flow.u k();

    @NotNull
    /* synthetic */ kotlinx.coroutines.flow.u l();
}
