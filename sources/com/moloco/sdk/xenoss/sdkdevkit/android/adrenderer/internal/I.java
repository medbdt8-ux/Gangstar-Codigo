package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.I;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class I implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f49742r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f49743s = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 f49745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0 f49746c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f49747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MetricsRecorder f49748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f49749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.c f49750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f49751i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.b f49752j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g f49753k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Set f49754l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a f49755m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i f49756n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f49757o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final kotlin.f f49758p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f49759q;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.TemplateFullscreenAdImpl$isAdDisplaying$2$1", f = "TemplateFullscreenAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f49761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f49762c;

        public b(jc.c<? super b> cVar) {
            super(3, cVar);
        }

        public final Object a(boolean z10, boolean z11, jc.c<? super Boolean> cVar) {
            b bVar = new b(cVar);
            bVar.f49761b = z10;
            bVar.f49762c = z11;
            return bVar.invokeSuspend(kotlin.m.f77947a);
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (jc.c) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f49760a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = this.f49761b;
            boolean z11 = this.f49762c;
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("isAdDisplaying final: ");
            boolean z12 = false;
            sb2.append(z10 && z11);
            sb2.append(", _isAdDisplaying: ");
            sb2.append(z10);
            sb2.append(", webViewIsDisplaying: ");
            sb2.append(z11);
            MolocoLogger.info$default(molocoLogger, "TemplateFullscreenAd", sb2.toString(), null, false, 12, null);
            if (z10 && z11) {
                z12 = true;
            }
            return Boxing.boxBoolean(z12);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.TemplateFullscreenAdImpl$show$1", f = "TemplateFullscreenAd.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49764b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ d f49766d;

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.TemplateFullscreenAdImpl$show$1$1", f = "TemplateFullscreenAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49767a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ List<Job> f49768b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ I f49769c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends Job> list, I i10, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f49768b = list;
                this.f49769c = i10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlin.m mVar, jc.c<? super kotlin.m> cVar) {
                return ((a) create(mVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f49768b, this.f49769c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f49767a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Iterator<T> it = this.f49768b.iterator();
                while (it.hasNext()) {
                    Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
                }
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateFullscreenAd", "Calling close()", null, false, 12, null);
                FullscreenWebviewActivity.f50741q.a();
                Handler handler = new Handler(Looper.getMainLooper());
                final I i10 = this.f49769c;
                handler.postDelayed(new Runnable() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        I.c.a.a(i10);
                    }
                }, 1000L);
                return kotlin.m.f77947a;
            }

            public static final void a(I i10) {
                i10.destroy();
            }
        }

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.TemplateFullscreenAdImpl$show$1$eventHandlers$1", f = "TemplateFullscreenAd.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f49770a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ I f49771b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ d f49772c;

            public static final class a implements kotlinx.coroutines.flow.f {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ d f49773a;

                public a(d dVar) {
                    this.f49773a = dVar;
                }

                @Override // kotlinx.coroutines.flow.f
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(kotlin.m mVar, jc.c<? super kotlin.m> cVar) {
                    this.f49773a.a();
                    return kotlin.m.f77947a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(I i10, d dVar, jc.c<? super b> cVar) {
                super(2, cVar);
                this.f49771b = i10;
                this.f49772c = dVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
                return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new b(this.f49771b, this.f49772c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f49770a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.l lVarC = this.f49771b.f49752j.c();
                    a aVar = new a(this.f49772c);
                    this.f49770a = 1;
                    if (lVarC.collect(aVar, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(d dVar, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f49766d = dVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            c cVar2 = I.this.new c(this.f49766d, cVar);
            cVar2.f49764b = obj;
            return cVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49763a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                List listListOf = kotlin.collections.b0.listOf(BuildersKt__Builders_commonKt.launch$default((s) this.f49764b, null, null, new b(I.this, this.f49766d, null), 3, null));
                kotlinx.coroutines.flow.l lVarC = I.this.f49750h.c();
                a aVar = new a(listListOf, I.this, null);
                this.f49763a = 1;
                if (FlowKt.collectLatest(lVarC, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    public I(@NotNull Context context, @NotNull String adm, @NotNull com.moloco.sdk.internal.services.s clickthroughService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 watermark, @NotNull l0 externalLinkHandler, @NotNull m persistentHttpRequest, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(clickthroughService, "clickthroughService");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f49744a = context;
        this.f49745b = watermark;
        this.f49746c = externalLinkHandler;
        this.f49747e = persistentHttpRequest;
        this.f49748f = metricsRecorder;
        s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f49749g = sVarCoroutineScope;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.c cVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.c(sVarCoroutineScope);
        this.f49750h = cVar;
        h hVar = new h(sVarCoroutineScope);
        this.f49751i = hVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.b(clickthroughService, sVarCoroutineScope);
        this.f49752j = bVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g gVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g(sVarCoroutineScope);
        this.f49753k = gVar;
        Set of = s0.setOf((Object[]) new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a[]{cVar, bVar, hVar, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.a(metricsRecorder), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i(externalLinkHandler), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.e(persistentHttpRequest), gVar});
        this.f49754l = of;
        this.f49755m = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a(context, adm, of, bVar, hVar, gVar, metricsRecorder);
        Boolean bool = Boolean.FALSE;
        this.f49757o = StateFlowKt.MutableStateFlow(bool);
        this.f49758p = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.a0
            @Override // oc.a
            public final Object invoke() {
                return I.c(this.f49870a);
            }
        });
        this.f49759q = StateFlowKt.MutableStateFlow(bool);
    }

    public static final kotlinx.coroutines.flow.u c(I i10) {
        return FlowKt.stateIn(FlowKt.flowCombine(i10.f49757o, i10.f49755m.l(), new b(null)), i10.f49749g, SharingStarted.f78811a.getEagerly(), Boolean.FALSE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        this.f49755m.destroy();
        FullscreenWebviewActivity.f50741q.a();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u
    @Nullable
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i getCreativeType() {
        return this.f49756n;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    @NotNull
    public kotlinx.coroutines.flow.u isLoaded() {
        return this.f49755m.isLoaded();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x
    @NotNull
    public kotlinx.coroutines.flow.u k() {
        return this.f49759q;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l
    @NotNull
    public kotlinx.coroutines.flow.u l() {
        return (kotlinx.coroutines.flow.u) this.f49758p.getValue();
    }

    public static final class d implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0 f49774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I f49775b;

        public d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0 d0Var, I i10) {
            this.f49774a = d0Var;
            this.f49775b = i10;
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
        public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalShowError) {
            Intrinsics.checkNotNullParameter(internalShowError, "internalShowError");
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0 d0Var = this.f49774a;
            if (d0Var != null) {
                d0Var.a(internalShowError);
            }
            this.f49775b.destroy();
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
        public void a() {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0 d0Var = this.f49774a;
            if (d0Var != null) {
                d0Var.a();
            }
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w
    public void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.c0 options, @Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0 d0Var) {
        Intrinsics.checkNotNullParameter(options, "options");
        d dVar = new d(d0Var, this);
        this.f49745b.a(this.f49755m.p());
        this.f49755m.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0) dVar);
        FullscreenWebviewActivity.f50741q.a(this.f49744a, this.f49757o, this.f49755m, this.f49759q);
        BuildersKt__Builders_commonKt.launch$default(this.f49749g, null, null, new c(dVar, null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    public void a(long j10, @Nullable m.a aVar) {
        this.f49755m.a(j10, aVar);
    }
}
