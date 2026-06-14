package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.webkit.WebView;
import com.moloco.sdk.internal.l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface x extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v {
    @NotNull
    kotlinx.coroutines.flow.u G();

    @Nullable
    Object a(@NotNull String str, @NotNull jc.c<? super l0> cVar);

    void a(@NotNull b0 b0Var, @NotNull String str);

    void a(@NotNull d0 d0Var);

    void a(@NotNull r rVar);

    void a(@NotNull t tVar);

    void a(boolean z10);

    void a(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14);

    @NotNull
    WebView c();

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    /* synthetic */ void destroy();

    void j();

    @NotNull
    kotlinx.coroutines.flow.q v();

    @NotNull
    kotlinx.coroutines.flow.u w();
}
