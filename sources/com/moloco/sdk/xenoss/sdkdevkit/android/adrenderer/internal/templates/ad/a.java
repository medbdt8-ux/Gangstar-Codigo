package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.g;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f50491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.b f50492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f50493c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f50494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MetricsRecorder f50495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f50496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f50497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a f50498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b f50499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.a f50500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f50501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m f50502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f50503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a f50504o;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a$a, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.WebviewAd$isAdDisplaying$2$1", f = "WebviewAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0657a extends SuspendLambda implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f50506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f50507c;

        public C0657a(jc.c<? super C0657a> cVar) {
            super(3, cVar);
        }

        public final Object a(boolean z10, boolean z11, jc.c<? super Boolean> cVar) {
            C0657a c0657a = new C0657a(cVar);
            c0657a.f50506b = z10;
            c0657a.f50507c = z11;
            return c0657a.invokeSuspend(kotlin.m.f77947a);
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (jc.c) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f50505a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.f50506b && this.f50507c);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.WebviewAd$show$1", f = "WebviewAd.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50510a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d0 f50512c;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a$c$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.WebviewAd$show$1$error$1", f = "WebviewAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0658a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f50513a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f50514b;

            public C0658a(jc.c<? super C0658a> cVar) {
                super(2, cVar);
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(l lVar, jc.c<? super Boolean> cVar) {
                return ((C0658a) create(lVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                C0658a c0658a = new C0658a(cVar);
                c0658a.f50514b = obj;
                return c0658a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f50513a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((l) this.f50514b) != null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(d0 d0Var, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f50512c = d0Var;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return a.this.new c(this.f50512c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50510a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a.this.f50502m.setValue(Boxing.boxBoolean(true));
                u unrecoverableError = a.this.p().getUnrecoverableError();
                C0658a c0658a = new C0658a(null);
                this.f50510a = 1;
                obj = FlowKt.first(unrecoverableError, c0658a, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            l lVar = (l) obj;
            if (lVar != null) {
                this.f50512c.a(lVar);
            }
            return kotlin.m.f77947a;
        }
    }

    public a(@NotNull Context context, @NotNull final String adm, @NotNull Set<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a> eventHandlers, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.b clickthroughEventHandler, @NotNull h contentLoadedHandler, @NotNull g playListItemDisplayingEventHandler, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(eventHandlers, "eventHandlers");
        Intrinsics.checkNotNullParameter(clickthroughEventHandler, "clickthroughEventHandler");
        Intrinsics.checkNotNullParameter(contentLoadedHandler, "contentLoadedHandler");
        Intrinsics.checkNotNullParameter(playListItemDisplayingEventHandler, "playListItemDisplayingEventHandler");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f50491a = eventHandlers;
        this.f50492b = clickthroughEventHandler;
        this.f50493c = contentLoadedHandler;
        this.f50494e = playListItemDisplayingEventHandler;
        this.f50495f = metricsRecorder;
        this.f50496g = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        d dVar = new d(eventHandlers, metricsRecorder);
        this.f50497h = dVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b(context, contentLoadedHandler, playListItemDisplayingEventHandler, metricsRecorder, null, 16, null);
        bVar.addJavascriptInterface(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a(dVar), "AndroidTemplateBridge");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b bVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b(context, bVar, clickthroughEventHandler);
        this.f50498i = bVar2;
        bVar2.b();
        this.f50499j = bVar;
        this.f50500k = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.b(bVar);
        this.f50501l = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.b
            @Override // oc.a
            public final Object invoke() {
                return a.a(adm, this);
            }
        });
        this.f50502m = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.f50503n = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.c
            @Override // oc.a
            public final Object invoke() {
                return a.b(this.f50517a);
            }
        });
        this.f50504o = k();
    }

    public static final u b(a aVar) {
        return FlowKt.stateIn(FlowKt.flowCombine(aVar.f50502m, aVar.f50499j.a(), new C0657a(null)), aVar.f50496g, SharingStarted.f78811a.getEagerly(), Boolean.FALSE);
    }

    public static Object c(a aVar) {
        return Reflection.property0(new PropertyReference0Impl(aVar.f50504o, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a.class, "isLoaded", "isLoaded()Lkotlinx/coroutines/flow/StateFlow;", 0));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        this.f50502m.setValue(Boolean.FALSE);
        this.f50498i.remove();
        this.f50499j.destroy();
        CoroutineScopeKt.cancel$default(this.f50496g, null, 1, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    @NotNull
    public u isLoaded() {
        return this.f50504o.isLoaded();
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a k() {
        return (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a) this.f50501l.getValue();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l
    @NotNull
    public u l() {
        return (u) this.f50503n.getValue();
    }

    @NotNull
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a n() {
        return this.f50498i;
    }

    @NotNull
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b p() {
        return this.f50499j;
    }

    @NotNull
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.a s() {
        return this.f50500k;
    }

    @NotNull
    public final u x() {
        return this.f50499j.getOrientation$moloco_sdk_release();
    }

    public static final class b implements m.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ m.a f50509b;

        public b(m.a aVar) {
            this.f50509b = aVar;
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m.a
        public void a() {
            a.this.p().a(a.this.n());
            m.a aVar = this.f50509b;
            if (aVar != null) {
                aVar.a();
            }
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m.a
        public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a timeoutError) {
            Intrinsics.checkNotNullParameter(timeoutError, "timeoutError");
            m.a aVar = this.f50509b;
            if (aVar != null) {
                aVar.a(timeoutError);
            }
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m.a
        public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalError) {
            Intrinsics.checkNotNullParameter(internalError, "internalError");
            m.a aVar = this.f50509b;
            if (aVar != null) {
                aVar.a(internalError);
            }
        }
    }

    public final void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f50498i = aVar;
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a a(String str, a aVar) {
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.a(str, aVar.f50496g, aVar.f50499j);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0
    public void a(@NotNull d0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BuildersKt__Builders_commonKt.launch$default(this.f50496g, null, null, new c(listener, null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    public void a(long j10, @Nullable m.a aVar) {
        k().a(j10, new b(aVar));
    }
}
