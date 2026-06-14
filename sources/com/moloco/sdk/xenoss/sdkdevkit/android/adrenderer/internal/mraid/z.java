package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface z extends y, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v {
    void B();

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.y, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b
    /* synthetic */ boolean I();

    @NotNull
    kotlinx.coroutines.flow.e a();

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.y, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b
    /* synthetic */ void b(@NotNull a.AbstractC0733a.f fVar);

    @NotNull
    WebView c();

    /* synthetic */ void destroy();

    @NotNull
    kotlinx.coroutines.flow.u e();

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.y, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d
    @NotNull
    /* synthetic */ kotlinx.coroutines.flow.u l();
}
