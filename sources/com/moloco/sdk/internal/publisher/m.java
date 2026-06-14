package com.moloco.sdk.internal.publisher;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.ortb.model.C3835b;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.Banner;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"ViewConstructor"})
@VisibleForTesting
public final class m<L extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0> extends Banner implements l0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f48605x = new a(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f48606y = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.w f48608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f48609c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f48611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 f48612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oc.v f48613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 f48614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b0 f48615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moloco.sdk.internal.a f48616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.moloco.sdk.internal.i f48617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.s f48618m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final MetricsRecorder f48619n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.moloco.sdk.acm.g f48620o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.moloco.sdk.acm.g f48621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final kotlinx.coroutines.s f48622q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final f0 f48623r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0 f48624s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.moloco.sdk.internal.publisher.h f48625t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public BannerAdShowListener f48626u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AdLoad f48627v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f48628w;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements oc.l {
        public b(Object obj) {
            super(1, obj, b0.class, "calculateTimeout", "calculateTimeout-5sfh64U(J)J", 0);
        }

        public final long a(long j10) {
            return ((b0) this.receiver).a(j10);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Duration.m8696boximpl(a(((Number) obj).longValue()));
        }
    }

    public /* synthetic */ class c extends FunctionReferenceImpl implements oc.l {
        public c(Object obj) {
            super(1, obj, m.class, "recreateXenossAd", "recreateXenossAd(Lcom/moloco/sdk/internal/ortb/model/Bid;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/AdLoad;", 0);
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m invoke(com.moloco.sdk.internal.ortb.model.c p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            return ((m) this.receiver).a(p02);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$listenToAdDisplayState$1$1", f = "Banner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f48630b;

        public d(jc.c<? super d> cVar) {
            super(2, cVar);
        }

        public final Object a(boolean z10, jc.c<? super Boolean> cVar) {
            return ((d) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            d dVar = new d(cVar);
            dVar.f48630b = ((Boolean) obj).booleanValue();
            return dVar;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48629a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!this.f48630b);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$listenToAdDisplayState$1$2", f = "Banner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f48632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ m<L> f48633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ f0 f48634d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(m<L> mVar, f0 f0Var, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f48633c = mVar;
            this.f48634d = f0Var;
        }

        public final Object a(boolean z10, jc.c<? super kotlin.m> cVar) {
            return ((e) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            e eVar = new e(this.f48633c, this.f48634d, cVar);
            eVar.f48632b = ((Boolean) obj).booleanValue();
            return eVar;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0> cF;
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48631a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = this.f48632b;
            if (this.f48633c.f48623r.g() && (cF = this.f48633c.f48623r.f()) != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(com.moloco.sdk.internal.j.a(this.f48633c.f48617l.b()), com.moloco.sdk.internal.j.a(this.f48633c.f48617l.a()));
                layoutParams.gravity = this.f48633c.getCurrentBannerGravity();
                cF.setLayoutParams(layoutParams);
            }
            if (z10) {
                com.moloco.sdk.acm.g gVar = this.f48633c.f48621p;
                if (gVar != null) {
                    MetricsRecorder metricsRecorder = this.f48633c.f48619n;
                    String strC = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
                    String lowerCase = com.ironsource.mediationsdk.l.f38098a.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    metricsRecorder.recordTimerEvent(gVar.withTag(strC, lowerCase));
                }
                com.moloco.sdk.internal.publisher.h hVar = this.f48633c.f48625t;
                if (hVar != null) {
                    hVar.onAdShowSuccess(MolocoAdKt.createAdInfo$default(this.f48633c.f48610e, null, null, 6, null));
                }
            } else {
                com.moloco.sdk.internal.publisher.h hVar2 = this.f48633c.f48625t;
                if (hVar2 != null) {
                    hVar2.onAdHidden(MolocoAdKt.createAdInfo$default(this.f48633c.f48610e, null, null, 6, null));
                }
                Job jobA = this.f48634d.a();
                if (jobA != null) {
                    Job.DefaultImpls.cancel$default(jobA, (CancellationException) null, 1, (Object) null);
                }
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$load$1", f = "Banner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ m<L> f48636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AdLoad.Listener f48638d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(m<L> mVar, String str, AdLoad.Listener listener, jc.c<? super f> cVar) {
            super(2, cVar);
            this.f48636b = mVar;
            this.f48637c = str;
            this.f48638d = listener;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((f) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new f(this.f48636b, this.f48637c, this.f48638d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48635a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f48636b.f48627v.load(this.f48637c, this.f48638d);
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$recreateXenossAd$touchInterceptor$1$1", f = "Banner.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.flow.q f48640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ m<L> f48641c;

        public static final class a implements kotlinx.coroutines.flow.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ m f48642a;

            public a(m<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0> mVar) {
                this.f48642a = mVar;
            }

            @Override // kotlinx.coroutines.flow.f
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(kotlin.m mVar, jc.c<? super kotlin.m> cVar) {
                this.f48642a.f48628w.a();
                return kotlin.m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(kotlinx.coroutines.flow.q qVar, m<L> mVar, jc.c<? super g> cVar) {
            super(2, cVar);
            this.f48640b = qVar;
            this.f48641c = mVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new g(this.f48640b, this.f48641c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48639a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.q qVar = this.f48640b;
                a aVar = new a(this.f48641c);
                this.f48639a = 1;
                if (qVar.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$recreateXenossAd$touchInterceptor$1$2$1", f = "Banner.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
    public static final class h extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MotionEvent f48644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v f48645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ m<L> f48646d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.flow.l f48647e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(MotionEvent motionEvent, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v vVar, m<L> mVar, kotlinx.coroutines.flow.l lVar, jc.c<? super h> cVar) {
            super(2, cVar);
            this.f48644b = motionEvent;
            this.f48645c = vVar;
            this.f48646d = mVar;
            this.f48647e = lVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((h) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new h(this.f48644b, this.f48645c, this.f48646d, this.f48647e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48643a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MotionEvent motionEvent = this.f48644b;
                if (motionEvent != null) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v vVar = this.f48645c;
                    m<L> mVar = this.f48646d;
                    kotlinx.coroutines.flow.l lVar = this.f48647e;
                    com.moloco.sdk.internal.services.s sVar = mVar.f48618m;
                    String strC = mVar.f48623r.c();
                    String strD = mVar.f48623r.d();
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.i0 i0Var = mVar.f48624s;
                    this.f48643a = 1;
                    if (vVar.a(motionEvent, sVar, strC, strD, i0Var, lVar, (64 & 64) != 0 ? com.moloco.sdk.internal.y.b() : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }
    }

    public static final class i implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m f48648a;

        public i(m<L> mVar) {
            this.f48648a = mVar;
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0
        public void a(boolean z10) {
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
        public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalShowError) {
            Intrinsics.checkNotNullParameter(internalShowError, "internalShowError");
            m mVar = this.f48648a;
            mVar.a(com.moloco.sdk.internal.t.a(mVar.f48610e, MolocoAdError.ErrorType.AD_SHOW_ERROR, internalShowError));
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
        public void a() {
            com.moloco.sdk.internal.publisher.h hVar = this.f48648a.f48625t;
            if (hVar != null) {
                hVar.onAdClicked(MolocoAdKt.createAdInfo$default(this.f48648a.f48610e, null, null, 6, null));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull Context context, @NotNull com.moloco.sdk.internal.services.w appLifecycleTrackerService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @NotNull String adUnitId, boolean z10, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 externalLinkHandler, @NotNull oc.v createXenossBannerView, @NotNull oc.l createXenossBannerAdShowListener, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 watermark, @NotNull b0 adCreateLoadTimeoutManager, @NotNull com.moloco.sdk.internal.a viewLifecycleOwner, @NotNull com.moloco.sdk.internal.i bannerSize, @NotNull com.moloco.sdk.internal.services.s clickthroughService, @NotNull MetricsRecorder metricsRecorder) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(createXenossBannerView, "createXenossBannerView");
        Intrinsics.checkNotNullParameter(createXenossBannerAdShowListener, "createXenossBannerAdShowListener");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(adCreateLoadTimeoutManager, "adCreateLoadTimeoutManager");
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        Intrinsics.checkNotNullParameter(bannerSize, "bannerSize");
        Intrinsics.checkNotNullParameter(clickthroughService, "clickthroughService");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f48607a = context;
        this.f48608b = appLifecycleTrackerService;
        this.f48609c = customUserEventBuilderService;
        this.f48610e = adUnitId;
        this.f48611f = z10;
        this.f48612g = externalLinkHandler;
        this.f48613h = createXenossBannerView;
        this.f48614i = watermark;
        this.f48615j = adCreateLoadTimeoutManager;
        this.f48616k = viewLifecycleOwner;
        this.f48617l = bannerSize;
        this.f48618m = clickthroughService;
        this.f48619n = metricsRecorder;
        if (getLayoutParams() == null) {
            setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        }
        com.moloco.sdk.acm.g gVarStartTimerEvent = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47958r.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
        String lowerCase = com.ironsource.mediationsdk.l.f38098a.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.f48620o = gVarStartTimerEvent.withTag(strC, lowerCase);
        kotlinx.coroutines.s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f48622q = sVarCoroutineScope;
        this.f48623r = new f0(null, null, null, null, null, null, false, 127, null);
        this.f48624s = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.j.a();
        this.f48627v = C3836e.a(sVarCoroutineScope, new b(adCreateLoadTimeoutManager), adUnitId, new c(this), AdFormatType.BANNER, a.C0624a.f49576a.b(), metricsRecorder);
        this.f48628w = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0) createXenossBannerAdShowListener.invoke(new i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentBannerGravity() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            return ((FrameLayout.LayoutParams) layoutParams).gravity;
        }
        return 0;
    }

    public static final com.moloco.sdk.internal.ortb.model.x l(m mVar) {
        return mVar.f48623r.e();
    }

    public static final e0 m(m mVar) {
        return mVar.f48623r.b();
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f48622q, null, 1, null);
        a(this, null, 1, null);
        setAdShowListener(null);
        this.f48625t = null;
    }

    @Override // com.moloco.sdk.publisher.Banner
    @Nullable
    public BannerAdShowListener getAdShowListener() {
        return this.f48626u;
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public long getCreateAdObjectStartTime() {
        return this.f48615j.getCreateAdObjectStartTime();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public boolean isLoaded() {
        return this.f48627v.isLoaded();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public void load(@NotNull String bidResponseJson, @Nullable AdLoad.Listener listener) {
        Intrinsics.checkNotNullParameter(bidResponseJson, "bidResponseJson");
        this.f48619n.recordTimerEvent(this.f48620o);
        this.f48621p = this.f48619n.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47957q.c());
        BuildersKt__Builders_commonKt.launch$default(this.f48622q, null, null, new f(this, bidResponseJson, listener, null), 3, null);
    }

    @Override // com.moloco.sdk.publisher.Banner
    public void setAdShowListener(@Nullable BannerAdShowListener bannerAdShowListener) {
        com.moloco.sdk.internal.publisher.h hVarA = a(bannerAdShowListener);
        this.f48625t = hVarA;
        this.f48626u = hVarA.a();
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public void setCreateAdObjectStartTime(long j10) {
        this.f48615j.setCreateAdObjectStartTime(j10);
    }

    public final com.moloco.sdk.internal.publisher.h a(BannerAdShowListener bannerAdShowListener) {
        return new com.moloco.sdk.internal.publisher.h(bannerAdShowListener, this.f48608b, this.f48609c, new oc.a() { // from class: com.moloco.sdk.internal.publisher.g0
            @Override // oc.a
            public final Object invoke() {
                return m.l(this.f48587a);
            }
        }, new oc.a() { // from class: com.moloco.sdk.internal.publisher.h0
            @Override // oc.a
            public final Object invoke() {
                return m.m(this.f48590a);
            }
        }, AdFormatType.BANNER, this.f48619n);
    }

    public static /* synthetic */ void a(m mVar, com.moloco.sdk.internal.s sVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sVar = null;
        }
        mVar.a(sVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(com.moloco.sdk.internal.s sVar) {
        com.moloco.sdk.internal.publisher.h hVar;
        com.moloco.sdk.internal.publisher.h hVar2;
        f0 f0Var = this.f48623r;
        Job jobA = f0Var.a();
        if (jobA != null) {
            Job.DefaultImpls.cancel$default(jobA, (CancellationException) null, 1, (Object) null);
        }
        f0Var.a((Job) null);
        boolean zBooleanValue = ((Boolean) a((C) this.f48623r.f()).getValue()).booleanValue();
        f0 f0Var2 = this.f48623r;
        C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0> cF = f0Var2.f();
        if (cF != null) {
            cF.destroy();
        }
        f0Var2.a((C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0>) null);
        if (sVar != null && (hVar2 = this.f48625t) != null) {
            hVar2.a(sVar);
        }
        if (zBooleanValue && (hVar = this.f48625t) != null) {
            hVar.onAdHidden(MolocoAdKt.createAdInfo$default(this.f48610e, null, null, 6, null));
        }
        this.f48623r.a((com.moloco.sdk.internal.ortb.model.x) null);
        this.f48623r.a((e0) null);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m a(com.moloco.sdk.internal.ortb.model.c cVar) {
        C3835b c3835bA;
        C3835b c3835bA2;
        a(this, null, 1, null);
        C<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0> c10 = (C) this.f48613h.invoke(this.f48607a, this.f48609c, cVar, this.f48612g, this.f48614i, this.f48616k, this.f48618m, this.f48624s);
        f0 f0Var = this.f48623r;
        f0Var.a(c10);
        f0Var.a(cVar.g().i());
        f0Var.a(cVar.c() != null ? new e0(cVar.c(), Float.valueOf(cVar.i())) : null);
        com.moloco.sdk.internal.ortb.model.s sVarC = cVar.g().c();
        f0Var.b((sVarC == null || (c3835bA2 = sVarC.a()) == null) ? null : c3835bA2.a());
        com.moloco.sdk.internal.ortb.model.s sVarC2 = cVar.g().c();
        f0Var.a((sVarC2 == null || (c3835bA = sVarC2.a()) == null) ? null : c3835bA.c());
        com.moloco.sdk.internal.ortb.model.s sVarC3 = cVar.g().c();
        f0Var.a((sVarC3 != null ? sVarC3.a() : null) != null);
        c10.setAdShowListener(this.f48628w);
        a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l) c10);
        addView(c10, new FrameLayout.LayoutParams(com.moloco.sdk.internal.j.a(this.f48617l.b()), com.moloco.sdk.internal.j.a(this.f48617l.a())));
        if (this.f48623r.g()) {
            final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v vVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v(this.f48607a);
            final kotlinx.coroutines.flow.l lVarMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
            BuildersKt__Builders_commonKt.launch$default(this.f48622q, null, null, new g(lVarMutableSharedFlow$default, this, null), 3, null);
            vVar.setOnTouchListener(new View.OnTouchListener() { // from class: com.moloco.sdk.internal.publisher.i0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return m.a(this.f48591a, vVar, lVarMutableSharedFlow$default, view, motionEvent);
                }
            });
            addView(vVar, new FrameLayout.LayoutParams(-1, com.moloco.sdk.internal.j.a(this.f48617l.a())));
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b(this.f48612g, this.f48607a, null, 0, 12, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388691;
        bVar.setPadding(12, 0, 0, 12);
        bVar.setPrivacyUrl("https://cdn-f.adsmoloco.com/moloco-cdn/privacy.html");
        bVar.setOnButtonRenderedListener(new oc.l() { // from class: com.moloco.sdk.internal.publisher.j0
            @Override // oc.l
            public final Object invoke(Object obj) {
                return m.a(this.f48600a, (a.AbstractC0733a.c) obj);
            }
        });
        bVar.setLayoutParams(layoutParams);
        addView(bVar);
        return c10;
    }

    public static final boolean a(m mVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v vVar, kotlinx.coroutines.flow.l lVar, View view, MotionEvent motionEvent) {
        BuildersKt__Builders_commonKt.launch$default(mVar.f48622q, null, null, new h(motionEvent, vVar, mVar, lVar, null), 3, null);
        return false;
    }

    public static final kotlin.m a(m mVar, a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        mVar.f48624s.a(button);
        return kotlin.m.f77947a;
    }

    public final kotlinx.coroutines.flow.u a(C<L> c10) {
        if (!this.f48611f && c10 != null) {
            return c10.l();
        }
        return isViewShown();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar) {
        f0 f0Var = this.f48623r;
        Job jobA = f0Var.a();
        if (jobA != null) {
            Job.DefaultImpls.cancel$default(jobA, (CancellationException) null, 1, (Object) null);
        }
        f0Var.a(FlowKt.launchIn(FlowKt.onEach(FlowKt.dropWhile(a((C) this.f48623r.f()), new d(null)), new e(this, f0Var, null)), this.f48622q));
    }
}
