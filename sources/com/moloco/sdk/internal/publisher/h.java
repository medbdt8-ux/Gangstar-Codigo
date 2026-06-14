package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f48588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BannerAdShowListener f48589b;

    public h(@Nullable BannerAdShowListener bannerAdShowListener, @NotNull com.moloco.sdk.internal.services.w appLifecycleTrackerService, @NotNull a customUserEventBuilderService, @NotNull oc.a provideSdkEvents, @NotNull oc.a provideBUrlData, @NotNull AdFormatType adType, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(provideSdkEvents, "provideSdkEvents");
        Intrinsics.checkNotNullParameter(provideBUrlData, "provideBUrlData");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f48588a = A.a(bannerAdShowListener, appLifecycleTrackerService, customUserEventBuilderService, provideSdkEvents, provideBUrlData, (608 & 32) != 0 ? com.moloco.sdk.internal.y.b() : null, (608 & 64) != 0 ? com.moloco.sdk.internal.h.a() : null, adType, metricsRecorder, (608 & 512) != 0 ? new com.moloco.sdk.internal.client_metrics_data.a(metricsRecorder) : null);
        this.f48589b = bannerAdShowListener;
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void a(@NotNull com.moloco.sdk.internal.s internalError) {
        Intrinsics.checkNotNullParameter(internalError, "internalError");
        this.f48588a.a(internalError);
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void onAdClicked(@NotNull MolocoAd molocoAd) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        this.f48588a.onAdClicked(molocoAd);
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void onAdHidden(@NotNull MolocoAd molocoAd) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        this.f48588a.onAdHidden(molocoAd);
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void onAdShowSuccess(@NotNull MolocoAd molocoAd) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        this.f48588a.onAdShowSuccess(molocoAd);
    }

    @Nullable
    public final BannerAdShowListener a() {
        return this.f48589b;
    }
}
