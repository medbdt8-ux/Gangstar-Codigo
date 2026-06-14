package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.extractor.ts.TsExtractor;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.b0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.u;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public class e implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f50278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public oc.a f50279c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public oc.l f50280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l0 f50281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f50282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f50283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f50284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.s f50285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.c f50286k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t f50287l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u f50288m;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$loadAndReadyMraid$2", f = "MraidBaseAd.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_AC4}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50289a;

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return e.this.new a(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.c cVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50289a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                x xVarH = e.this.H();
                String str = e.this.f50277a;
                this.f50289a = 1;
                obj = xVarH.a(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.moloco.sdk.internal.l0 l0Var = (com.moloco.sdk.internal.l0) obj;
            boolean z10 = l0Var instanceof l0.a;
            if (z10) {
                return l0Var;
            }
            x xVarH2 = e.this.H();
            e eVar = e.this;
            xVarH2.a(false, false, false, false, true);
            xVarH2.a(eVar.f50278b);
            xVarH2.a(((Boolean) eVar.f50288m.l().getValue()).booleanValue());
            xVarH2.a(((u.a) eVar.f50288m.k().getValue()).a());
            eVar.b(t.f50361c);
            eVar.U();
            eVar.V();
            eVar.W();
            xVarH2.j();
            e eVar2 = e.this;
            if (l0Var instanceof l0.b) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, eVar2.f50284i, "Mraid Html data successfully loaded", null, false, 12, null);
                cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.c) ((l0.b) l0Var).a();
            } else {
                if (!z10) {
                    throw new NoWhenBranchMatchedException();
                }
                MolocoLogger.error$default(MolocoLogger.INSTANCE, eVar2.f50284i, "Mraid Html data load failed.", null, false, 12, null);
                cVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.c(null, 1, null);
            }
            eVar2.f50286k = cVar;
            return l0Var;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToErrors$1", f = "MraidBaseAd.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50291a;

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f50293a;

            static {
                int[] iArr = new int[r.values().length];
                try {
                    iArr[r.f50356c.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[r.f50355b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f50293a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e$b$b, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToErrors$1$error$1", f = "MraidBaseAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0647b extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f50294a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f50295b;

            public C0647b(jc.c<? super C0647b> cVar) {
                super(2, cVar);
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d dVar, jc.c<? super Boolean> cVar) {
                return ((C0647b) create(dVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                C0647b c0647b = new C0647b(cVar);
                c0647b.f50295b = obj;
                return c0647b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f50294a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) this.f50295b) != null);
            }
        }

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return e.this.new b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f50291a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.u uVarW = e.this.H().w();
                C0647b c0647b = new C0647b(null);
                this.f50291a = 1;
                obj = FlowKt.first(uVarW, c0647b, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d dVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) obj;
            if (dVar != null) {
                e eVar = e.this;
                int i11 = a.f50293a[eVar.f50278b.ordinal()];
                if (i11 == 1) {
                    eVar.R().invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.e.b(dVar));
                } else {
                    if (i11 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    eVar.R().invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.e.a(dVar));
                }
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToMraidJsCommands$1", f = "MraidBaseAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50297b;

        public c(jc.c<? super c> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b0 b0Var, jc.c<? super kotlin.m> cVar) {
            return ((c) create(b0Var, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            c cVar2 = e.this.new c(cVar);
            cVar2.f50297b = obj;
            return cVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f50296a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            b0 b0Var = (b0) this.f50297b;
            if (Intrinsics.areEqual(b0Var, b0.a.f50255c)) {
                e.this.S();
            } else if (b0Var instanceof b0.d) {
                e.this.a((b0.d) b0Var);
            } else if (!(b0Var instanceof b0.f)) {
                if (b0Var instanceof b0.c) {
                    e.this.a((b0.c) b0Var);
                } else {
                    e.this.H().a(b0Var, "unsupported command: " + b0Var.a());
                }
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToVisualMetricsChanges$1", f = "MraidBaseAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f50300b;

        public d(jc.c<? super d> cVar) {
            super(2, cVar);
        }

        public final Object a(boolean z10, jc.c<? super kotlin.m> cVar) {
            return ((d) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            d dVar = e.this.new d(cVar);
            dVar.f50300b = ((Boolean) obj).booleanValue();
            return dVar;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f50299a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            e.this.H().a(this.f50300b);
            return kotlin.m.f77947a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e$e, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidBaseAd$startListeningToVisualMetricsChanges$2", f = "MraidBaseAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C0648e extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50303b;

        public C0648e(jc.c<? super C0648e> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(u.a aVar, jc.c<? super kotlin.m> cVar) {
            return ((C0648e) create(aVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C0648e c0648e = e.this.new C0648e(cVar);
            c0648e.f50303b = obj;
            return c0648e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f50302a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            e.this.H().a(((u.a) this.f50303b).a());
            return kotlin.m.f77947a;
        }
    }

    public e(@NotNull Context context, @NotNull String adm, @NotNull r mraidPlacementType, @NotNull oc.a onClick, @NotNull oc.l onError, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 externalLinkHandler, boolean z10, @NotNull x mraidBridge) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(mraidPlacementType, "mraidPlacementType");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(mraidBridge, "mraidBridge");
        this.f50277a = adm;
        this.f50278b = mraidPlacementType;
        this.f50279c = onClick;
        this.f50280e = onError;
        this.f50281f = externalLinkHandler;
        this.f50282g = z10;
        this.f50283h = mraidBridge;
        this.f50284i = "MraidBaseAd";
        kotlinx.coroutines.s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f50285j = sVarCoroutineScope;
        this.f50288m = new u(mraidBridge.c(), context, sVarCoroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m Y() {
        return kotlin.m.f77947a;
    }

    @NotNull
    public final x H() {
        return this.f50283h;
    }

    @NotNull
    public final oc.a I() {
        return this.f50279c;
    }

    @NotNull
    public final oc.l R() {
        return this.f50280e;
    }

    public final void S() {
        if (((Boolean) this.f50288m.l().getValue()).booleanValue()) {
            s();
        } else {
            this.f50283h.a(b0.a.f50255c, "Can't close ad when mraid container is not visible to the user");
        }
    }

    public void T() {
    }

    public final void U() {
        BuildersKt__Builders_commonKt.launch$default(this.f50285j, null, null, new b(null), 3, null);
    }

    public final void V() {
        FlowKt.launchIn(FlowKt.onEach(this.f50283h.v(), new c(null)), this.f50285j);
    }

    public final void W() {
        FlowKt.launchIn(FlowKt.onEach(this.f50288m.l(), new d(null)), this.f50285j);
        FlowKt.launchIn(FlowKt.onEach(this.f50288m.k(), new C0648e(null)), this.f50285j);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f50285j, null, 1, null);
        this.f50283h.destroy();
        this.f50288m.destroy();
    }

    public void s() {
        if (this.f50287l == t.f50363f) {
            b(t.f50361c);
        }
    }

    public final void b(t tVar) {
        this.f50287l = tVar;
        if (tVar != null) {
            this.f50283h.a(tVar);
        }
    }

    @Nullable
    public final Object b(@NotNull jc.c<? super com.moloco.sdk.internal.l0> cVar) {
        return BuildersKt__Builders_commonKt.async$default(this.f50285j, null, null, new a(null), 3, null).await(cVar);
    }

    public final void a(@NotNull oc.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f50279c = aVar;
    }

    public static final kotlin.m a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return kotlin.m.f77947a;
    }

    public final void a(@NotNull oc.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.f50280e = lVar;
    }

    public final void a(b0.d dVar) {
        if (((Boolean) this.f50288m.l().getValue()).booleanValue()) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var = this.f50281f;
            String string = dVar.b().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            l0Var.a(string);
            this.f50279c.invoke();
            return;
        }
        this.f50283h.a(dVar, "Can't open links when mraid container is not visible to the user");
    }

    public /* synthetic */ e(Context context, String str, r rVar, oc.a aVar, oc.l lVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, boolean z10, x xVar, int i10, kotlin.jvm.internal.l lVar2) {
        this(context, str, rVar, (i10 & 8) != 0 ? new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.o
            @Override // oc.a
            public final Object invoke() {
                return e.Y();
            }
        } : aVar, (i10 & 16) != 0 ? new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.s
            @Override // oc.l
            public final Object invoke(Object obj) {
                return e.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d) obj);
            }
        } : lVar, l0Var, (i10 & 64) != 0 ? false : z10, xVar);
    }

    public final void a(b0.c cVar) {
        if (this.f50282g) {
            this.f50283h.a(cVar, "expand() is force blocked for the current ad");
            return;
        }
        if (!((Boolean) this.f50288m.l().getValue()).booleanValue()) {
            this.f50283h.a(cVar, "Can't expand() when mraid container is not visible to the user");
            return;
        }
        if (this.f50287l != t.f50361c) {
            this.f50283h.a(cVar, "In order to expand() mraid ad, container must be in Default view state");
            return;
        }
        if (this.f50278b == r.f50356c) {
            this.f50283h.a(cVar, "expand() is not supported for interstitials");
        } else if (cVar.b() != null) {
            this.f50283h.a(cVar, "Two-part expand is not supported yet");
        } else {
            T();
            b(t.f50363f);
        }
    }
}
