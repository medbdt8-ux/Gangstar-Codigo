package com.moloco.sdk.internal;

import android.content.Context;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface g {
    @NotNull
    Banner a(@NotNull Context context, @NotNull com.moloco.sdk.internal.services.w wVar, @NotNull String str, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 h0Var, @NotNull com.moloco.sdk.internal.publisher.b0 b0Var, @NotNull a aVar, @NotNull i iVar, @NotNull MetricsRecorder metricsRecorder);

    @NotNull
    InterstitialAd a(@NotNull Context context, @NotNull com.moloco.sdk.internal.services.w wVar, @NotNull String str, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m mVar, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 h0Var, @NotNull com.moloco.sdk.internal.publisher.b0 b0Var, @NotNull MetricsRecorder metricsRecorder);

    @NotNull
    NativeAd a(@NotNull Context context, @NotNull com.moloco.sdk.internal.services.w wVar, @NotNull com.moloco.sdk.internal.services.d0 d0Var, @NotNull String str, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var2, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m mVar, @NotNull a aVar, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 h0Var, @NotNull com.moloco.sdk.internal.publisher.b0 b0Var, @NotNull com.moloco.sdk.internal.services.l lVar, @NotNull MetricsRecorder metricsRecorder);

    @NotNull
    Banner b(@NotNull Context context, @NotNull com.moloco.sdk.internal.services.w wVar, @NotNull String str, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 h0Var, @NotNull com.moloco.sdk.internal.publisher.b0 b0Var, @NotNull a aVar, @NotNull i iVar, @NotNull MetricsRecorder metricsRecorder);

    @NotNull
    RewardedInterstitialAd b(@NotNull Context context, @NotNull com.moloco.sdk.internal.services.w wVar, @NotNull String str, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m mVar, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 h0Var, @NotNull com.moloco.sdk.internal.publisher.b0 b0Var, @NotNull MetricsRecorder metricsRecorder);

    @NotNull
    Banner c(@NotNull Context context, @NotNull com.moloco.sdk.internal.services.w wVar, @NotNull String str, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0 d0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 h0Var, @NotNull com.moloco.sdk.internal.publisher.b0 b0Var, @NotNull a aVar, @NotNull i iVar, @NotNull MetricsRecorder metricsRecorder);
}
