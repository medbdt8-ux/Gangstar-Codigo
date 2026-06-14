package com.moloco.sdk.internal.publisher.nativead;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.acm.g;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.C3837g;
import com.moloco.sdk.internal.publisher.b0;
import com.moloco.sdk.internal.publisher.l0;
import com.moloco.sdk.internal.publisher.nativead.c;
import com.moloco.sdk.internal.publisher.q0;
import com.moloco.sdk.internal.services.w;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class b implements NativeAd, l0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f48671q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f48672r = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f48674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.publisher.nativead.a f48675c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f48676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f48677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 f48678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f48679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f48680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MetricsRecorder f48681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public NativeAd.InteractionListener f48682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AdFormatType f48683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s f48684m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g f48685n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f48686o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Job f48687p;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.b$b, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdImpl$load$1", f = "NativeAdImpl.kt", i = {0}, l = {104}, m = "invokeSuspend", n = {"adLoadListenerWithTracker"}, s = {"L$0"})
    public static final class C0606b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48689b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AdLoad.Listener f48691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f48692e;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.b$b$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements oc.a {
            public a(Object obj) {
                super(0, obj, b.class, "handleGeneralAdClick", "handleGeneralAdClick()V", 0);
            }

            public final void a() {
                ((b) this.receiver).handleGeneralAdClick();
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return kotlin.m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0606b(AdLoad.Listener listener, String str, jc.c<? super C0606b> cVar) {
            super(2, cVar);
            this.f48691d = listener;
            this.f48692e = str;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C0606b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new C0606b(this.f48691d, this.f48692e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            q0 q0Var;
            Object objM8239unboximpl;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48689b;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                q0 q0VarA = bVar.a(bVar.f48685n, this.f48691d);
                c cVar = b.this.f48674b;
                String str = this.f48692e;
                g gVar = b.this.f48685n;
                this.f48688a = q0VarA;
                this.f48689b = 1;
                Object objB = cVar.b(str, gVar, q0VarA, this);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                q0Var = q0VarA;
                objM8239unboximpl = objB;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q0Var = (q0) this.f48688a;
                ResultKt.throwOnFailure(obj);
                objM8239unboximpl = ((Result) obj).m8239unboximpl();
            }
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8239unboximpl);
            if (thM8234exceptionOrNullimpl != null) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "NativeAdImpl", "Failed to load native ad.", thM8234exceptionOrNullimpl, false, 8, null);
                return kotlin.m.f77947a;
            }
            c.b bVar2 = (c.b) objM8239unboximpl;
            b bVar3 = b.this;
            bVar3.a(new d(bVar3.f48673a, bVar2.d(), bVar2.e(), bVar3.f48676e, bVar3.f48677f, bVar3.f48683l, bVar3.f48679h, bVar3.f48678g, bVar3.f48681j));
            bVar3.getAssets().a(bVar2.f());
            bVar3.getAssets().a(new a(bVar3));
            q0Var.a(MolocoAdKt.createAdInfo$default(bVar3.f48673a, Boxing.boxFloat(bVar2.d().i()), null, 4, null), bVar2.d().g().i());
            return kotlin.m.f77947a;
        }
    }

    public b(@NotNull String adUnitId, @NotNull c nativeAdLoader, @NotNull com.moloco.sdk.internal.publisher.nativead.a assets, @NotNull w appLifecycleTrackerService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 externalLinkHandler, @NotNull m persistentHttpRequest, @NotNull b0 createLoadTimeoutManager, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(nativeAdLoader, "nativeAdLoader");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        Intrinsics.checkNotNullParameter(createLoadTimeoutManager, "createLoadTimeoutManager");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f48673a = adUnitId;
        this.f48674b = nativeAdLoader;
        this.f48675c = assets;
        this.f48676e = appLifecycleTrackerService;
        this.f48677f = customUserEventBuilderService;
        this.f48678g = externalLinkHandler;
        this.f48679h = persistentHttpRequest;
        this.f48680i = createLoadTimeoutManager;
        this.f48681j = metricsRecorder;
        this.f48683l = AdFormatType.NATIVE;
        this.f48684m = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f48685n = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47951k.c());
    }

    @VisibleForTesting
    public static /* synthetic */ void b() {
    }

    @VisibleForTesting
    public static /* synthetic */ void d() {
    }

    @VisibleForTesting
    public static /* synthetic */ void f() {
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f48684m, null, 1, null);
        getAssets().a();
        setInteractionListener(null);
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public long getCreateAdObjectStartTime() {
        return this.f48680i.getCreateAdObjectStartTime();
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    @Nullable
    public NativeAd.InteractionListener getInteractionListener() {
        return this.f48682k;
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    public void handleGeneralAdClick() {
        NativeAd.InteractionListener interactionListener = getInteractionListener();
        if (interactionListener != null) {
            interactionListener.onGeneralClickHandled();
        }
        d dVar = this.f48686o;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    public void handleImpression() {
        NativeAd.InteractionListener interactionListener = getInteractionListener();
        if (interactionListener != null) {
            interactionListener.onImpressionHandled();
        }
        d dVar = this.f48686o;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public boolean isLoaded() {
        return getAssets().c() != null;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public synchronized void load(@NotNull String bidResponseJson, @Nullable AdLoad.Listener listener) {
        Intrinsics.checkNotNullParameter(bidResponseJson, "bidResponseJson");
        Job job = this.f48687p;
        if (job != null && job.isActive()) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "NativeAdImpl", "load() called while another load operation is in progress. Ignoring this call.", null, false, 12, null);
        } else if (isLoaded()) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "NativeAdImpl", "load() called but ad is already loaded. Ignoring this call.", null, false, 12, null);
        } else {
            this.f48687p = BuildersKt__Builders_commonKt.launch$default(this.f48684m, null, null, new C0606b(listener, bidResponseJson, null), 3, null);
        }
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public void setCreateAdObjectStartTime(long j10) {
        this.f48680i.setCreateAdObjectStartTime(j10);
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    public void setInteractionListener(@Nullable NativeAd.InteractionListener interactionListener) {
        this.f48682k = interactionListener;
    }

    @Nullable
    public final Job c() {
        return this.f48687p;
    }

    @NotNull
    public final s e() {
        return this.f48684m;
    }

    @Override // com.moloco.sdk.publisher.NativeAd
    @NotNull
    public com.moloco.sdk.internal.publisher.nativead.a getAssets() {
        return this.f48675c;
    }

    @Nullable
    public final d a() {
        return this.f48686o;
    }

    public final void a(@Nullable d dVar) {
        this.f48686o = dVar;
    }

    public final void a(@Nullable Job job) {
        this.f48687p = job;
    }

    public final q0 a(g gVar, AdLoad.Listener listener) {
        return C3837g.a(listener, gVar, this.f48683l, this.f48681j);
    }
}
