package com.moloco.sdk.internal.publisher;

import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.w;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAd;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 implements q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f48524f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f48525g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdLoad.Listener f48526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.w f48527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.acm.g f48528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AdFormatType f48529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MetricsRecorder f48530e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    public c0(@Nullable AdLoad.Listener listener, @NotNull com.moloco.sdk.internal.w sdkEventUrlTracker, @NotNull com.moloco.sdk.acm.g acmLoadTimerEvent, @NotNull AdFormatType adFormatType, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(sdkEventUrlTracker, "sdkEventUrlTracker");
        Intrinsics.checkNotNullParameter(acmLoadTimerEvent, "acmLoadTimerEvent");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f48526a = listener;
        this.f48527b = sdkEventUrlTracker;
        this.f48528c = acmLoadTimerEvent;
        this.f48529d = adFormatType;
        this.f48530e = metricsRecorder;
    }

    @Override // com.moloco.sdk.internal.publisher.q0
    public void a(@NotNull MolocoAd molocoAd, long j10, @Nullable com.moloco.sdk.internal.ortb.model.x xVar) {
        String strG;
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdLoadListenerTrackerImpl", "onAdLoadStarted: " + molocoAd + ", " + j10, null, false, 12, null);
        if (xVar == null || (strG = xVar.g()) == null) {
            return;
        }
        w.a.a(this.f48527b, strG, j10, null, 4, null);
    }

    @Override // com.moloco.sdk.internal.publisher.q0
    public void a(@NotNull MolocoAd molocoAd, @Nullable com.moloco.sdk.internal.ortb.model.x xVar) {
        String strI;
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdLoadListenerTrackerImpl", "onAdLoadSuccess: " + molocoAd, null, false, 12, null);
        if (xVar != null && (strI = xVar.i()) != null) {
            w.a.a(this.f48527b, strI, System.currentTimeMillis(), null, 4, null);
        }
        MetricsRecorder metricsRecorder = this.f48530e;
        com.moloco.sdk.acm.g gVarWithTag = this.f48528c.withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), "success");
        com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47935c;
        String strC = dVar.c();
        String strName = this.f48529d.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        metricsRecorder.recordTimerEvent(gVarWithTag.withTag(strC, lowerCase));
        MetricsRecorder metricsRecorder2 = this.f48530e;
        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47916m.c());
        String strC2 = dVar.c();
        String lowerCase2 = this.f48529d.name().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        metricsRecorder2.recordCountEvent(cVar.withTag(strC2, lowerCase2));
        AdLoad.Listener listener = this.f48526a;
        if (listener != null) {
            listener.onAdLoadSuccess(molocoAd);
        }
    }

    @Override // com.moloco.sdk.internal.publisher.q0
    public void a(@NotNull com.moloco.sdk.internal.s internalError, @Nullable com.moloco.sdk.internal.ortb.model.x xVar) {
        String strE;
        Intrinsics.checkNotNullParameter(internalError, "internalError");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdLoadListenerTrackerImpl", "onAdLoadFailed: " + internalError, null, false, 12, null);
        if (xVar != null && (strE = xVar.e()) != null) {
            this.f48527b.a(strE, System.currentTimeMillis(), internalError);
        }
        MetricsRecorder metricsRecorder = this.f48530e;
        com.moloco.sdk.acm.g gVarWithTag = this.f48528c.withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
        com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
        com.moloco.sdk.acm.g gVarWithTag2 = gVarWithTag.withTag(dVar.c(), internalError.d().a());
        com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.f47935c;
        String strC = dVar2.c();
        String strName = this.f48529d.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        metricsRecorder.recordTimerEvent(gVarWithTag2.withTag(strC, lowerCase));
        MetricsRecorder metricsRecorder2 = this.f48530e;
        com.moloco.sdk.acm.c cVarWithTag = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47917n.c()).withTag("network", internalError.c().getNetworkName()).withTag(dVar.c(), internalError.d().a());
        String strC2 = dVar2.c();
        String lowerCase2 = this.f48529d.name().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        metricsRecorder2.recordCountEvent(cVarWithTag.withTag(strC2, lowerCase2));
        AdLoad.Listener listener = this.f48526a;
        if (listener != null) {
            listener.onAdLoadFailed(internalError.c());
        }
    }
}
