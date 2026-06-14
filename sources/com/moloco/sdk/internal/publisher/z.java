package com.moloco.sdk.internal.publisher;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.w;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class z implements r0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f48979k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f48980l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdShowListener f48981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.w f48982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f48983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oc.a f48984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final oc.a f48985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moloco.sdk.internal.w f48986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.moloco.sdk.internal.v f48987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AdFormatType f48988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MetricsRecorder f48989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.moloco.sdk.internal.client_metrics_data.a f48990j;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.InternalAdShowListenerImpl$onAdShowSuccess$2$1", f = "InternalAdShowListener.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48991a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f48993c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ e0 f48994d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, e0 e0Var, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f48993c = j10;
            this.f48994d = e0Var;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return z.this.new b(this.f48993c, this.f48994d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48991a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar = z.this.f48983c;
                long j10 = this.f48993c;
                a.AbstractC0733a.e eVar = a.AbstractC0733a.e.f52730a;
                String strA = this.f48994d.a();
                this.f48991a = 1;
                obj = aVar.a(j10, eVar, strA, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            z.this.f48987g.a((String) obj);
            return kotlin.m.f77947a;
        }
    }

    public z(@Nullable AdShowListener adShowListener, @NotNull com.moloco.sdk.internal.services.w appLifecycleTrackerService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @NotNull oc.a provideSdkEvents, @NotNull oc.a provideBUrlData, @NotNull com.moloco.sdk.internal.w sdkEventUrlTracker, @NotNull com.moloco.sdk.internal.v bUrlTracker, @NotNull AdFormatType adType, @NotNull MetricsRecorder metricsRecorder, @NotNull com.moloco.sdk.internal.client_metrics_data.a acmClickDeduper) {
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(provideSdkEvents, "provideSdkEvents");
        Intrinsics.checkNotNullParameter(provideBUrlData, "provideBUrlData");
        Intrinsics.checkNotNullParameter(sdkEventUrlTracker, "sdkEventUrlTracker");
        Intrinsics.checkNotNullParameter(bUrlTracker, "bUrlTracker");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        Intrinsics.checkNotNullParameter(acmClickDeduper, "acmClickDeduper");
        this.f48981a = adShowListener;
        this.f48982b = appLifecycleTrackerService;
        this.f48983c = customUserEventBuilderService;
        this.f48984d = provideSdkEvents;
        this.f48985e = provideBUrlData;
        this.f48986f = sdkEventUrlTracker;
        this.f48987g = bUrlTracker;
        this.f48988h = adType;
        this.f48989i = metricsRecorder;
        this.f48990j = acmClickDeduper;
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void onAdClicked(@NotNull MolocoAd molocoAd) {
        String strA;
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InternalAdShowListenerImpl", "onAdClicked: " + molocoAd, false, 4, null);
        this.f48982b.b();
        com.moloco.sdk.internal.ortb.model.x xVar = (com.moloco.sdk.internal.ortb.model.x) this.f48984d.invoke();
        if (xVar != null && (strA = xVar.a()) != null) {
            w.a.a(this.f48986f, strA, System.currentTimeMillis(), null, 4, null);
        }
        MetricsRecorder metricsRecorder = this.f48989i;
        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.E.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
        String lowerCase = this.f48988h.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        metricsRecorder.recordCountEvent(cVar.withTag(strC, lowerCase));
        this.f48990j.a(this.f48988h);
        AdShowListener adShowListener = this.f48981a;
        if (adShowListener != null) {
            adShowListener.onAdClicked(molocoAd);
        }
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void onAdHidden(@NotNull MolocoAd molocoAd) {
        String strC;
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InternalAdShowListenerImpl", "onAdHidden: " + molocoAd, false, 4, null);
        com.moloco.sdk.internal.ortb.model.x xVar = (com.moloco.sdk.internal.ortb.model.x) this.f48984d.invoke();
        if (xVar != null && (strC = xVar.c()) != null) {
            w.a.a(this.f48986f, strC, System.currentTimeMillis(), null, 4, null);
        }
        AdShowListener adShowListener = this.f48981a;
        if (adShowListener != null) {
            adShowListener.onAdHidden(molocoAd);
        }
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void onAdShowSuccess(@NotNull MolocoAd molocoAd) {
        String strM;
        Intrinsics.checkNotNullParameter(molocoAd, "molocoAd");
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InternalAdShowListenerImpl", "onAdShowSuccess: " + molocoAd, false, 4, null);
        com.moloco.sdk.internal.ortb.model.x xVar = (com.moloco.sdk.internal.ortb.model.x) this.f48984d.invoke();
        if (xVar != null && (strM = xVar.m()) != null) {
            w.a.a(this.f48986f, strM, System.currentTimeMillis(), null, 4, null);
        }
        this.f48990j.a();
        e0 e0Var = (e0) this.f48985e.invoke();
        if (e0Var != null) {
            BuildersKt__Builders_commonKt.launch$default(com.moloco.sdk.internal.scheduling.e.f49001a.b(), null, null, new b(System.currentTimeMillis(), e0Var, null), 3, null);
        }
        MetricsRecorder metricsRecorder = this.f48989i;
        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.C.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
        String lowerCase = this.f48988h.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        metricsRecorder.recordCountEvent(cVar.withTag(strC, lowerCase));
        AdShowListener adShowListener = this.f48981a;
        if (adShowListener != null) {
            adShowListener.onAdShowSuccess(molocoAd);
        }
    }

    @Override // com.moloco.sdk.internal.publisher.r0
    public void a(@NotNull com.moloco.sdk.internal.s internalError) {
        String strK;
        Intrinsics.checkNotNullParameter(internalError, "internalError");
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "InternalAdShowListenerImpl", "onAdShowFailed: " + internalError, false, 4, null);
        com.moloco.sdk.internal.ortb.model.x xVar = (com.moloco.sdk.internal.ortb.model.x) this.f48984d.invoke();
        if (xVar != null && (strK = xVar.k()) != null) {
            this.f48986f.a(strK, System.currentTimeMillis(), internalError);
        }
        MetricsRecorder metricsRecorder = this.f48989i;
        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.D.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
        String lowerCase = this.f48988h.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        metricsRecorder.recordCountEvent(cVar.withTag(strC, lowerCase).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47934b.c(), String.valueOf(internalError.c().getErrorType())));
        AdShowListener adShowListener = this.f48981a;
        if (adShowListener != null) {
            adShowListener.onAdShowFailed(internalError.c());
        }
    }
}
