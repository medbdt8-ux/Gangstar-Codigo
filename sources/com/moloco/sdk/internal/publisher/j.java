package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f48594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AdShowListener f48595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.w f48596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f48597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AdFormatType f48598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MetricsRecorder f48599f;

    public j(@NotNull AdShowListener adShowListener, @NotNull com.moloco.sdk.internal.services.w appLifecycleTrackerService, @NotNull a customUserEventBuilderService, @NotNull oc.a provideSdkEvents, @NotNull oc.a provideBUrlData, @NotNull AdFormatType adFormatType, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(adShowListener, "adShowListener");
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(provideSdkEvents, "provideSdkEvents");
        Intrinsics.checkNotNullParameter(provideBUrlData, "provideBUrlData");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f48594a = A.a(adShowListener, appLifecycleTrackerService, customUserEventBuilderService, provideSdkEvents, provideBUrlData, (608 & 32) != 0 ? com.moloco.sdk.internal.y.b() : null, (608 & 64) != 0 ? com.moloco.sdk.internal.h.a() : null, adFormatType, metricsRecorder, (608 & 512) != 0 ? new com.moloco.sdk.internal.client_metrics_data.a(metricsRecorder) : null);
        this.f48595b = adShowListener;
        this.f48596c = appLifecycleTrackerService;
        this.f48597d = customUserEventBuilderService;
        this.f48598e = adFormatType;
        this.f48599f = metricsRecorder;
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void a(@NotNull com.moloco.sdk.internal.s internalError) {
        Intrinsics.checkNotNullParameter(internalError, "internalError");
        this.f48594a.a(internalError);
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void onAdClicked(@NotNull MolocoAd molocoAd) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        this.f48594a.onAdClicked(molocoAd);
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void onAdHidden(@NotNull MolocoAd molocoAd) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        this.f48594a.onAdHidden(molocoAd);
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void onAdShowSuccess(@NotNull MolocoAd molocoAd) {
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        this.f48594a.onAdShowSuccess(molocoAd);
    }

    @NotNull
    public final AdShowListener a() {
        return this.f48595b;
    }
}
