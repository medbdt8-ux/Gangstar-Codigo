package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import oc.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class e implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c {
    public int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f f52386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f52387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f52388c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f52389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l0 f52390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f52391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.l f52392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e f52393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f52394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f52395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u f52396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f52397m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final u f52398n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f52399o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f52400p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f52401q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.b f52402r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s f52403s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f52404t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final u f52405u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f52406v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final u f52407w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final j f52408x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final l f52409y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f52410z;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$1", f = "LinearControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f52412b;

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        public final Object a(boolean z10, jc.c<? super kotlin.m> cVar) {
            return ((a) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            a aVar = e.this.new a(cVar);
            aVar.f52412b = ((Boolean) obj).booleanValue();
            return aVar;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f52411a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.f52412b) {
                e.this.f52408x.d(Boxing.boxInt(e.this.Q()), e.this.f52394j);
            } else {
                e.this.f52408x.c(Boxing.boxInt(e.this.Q()), e.this.f52394j);
            }
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$onEvent$1", f = "LinearControllerImpl.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52414a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f52416c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f52416c = dVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return e.this.new b(this.f52416c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f52414a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.l lVar = e.this.f52392h;
                d dVar = this.f52416c;
                this.f52414a = 1;
                if (lVar.emit(dVar, this) == coroutine_suspended) {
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

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$vastPrivacyIcon$1", f = "LinearControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f52418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f52419c;

        public c(jc.c<? super c> cVar) {
            super(3, cVar);
        }

        public final Object a(boolean z10, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j jVar, jc.c<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j> cVar) {
            c cVar2 = new c(cVar);
            cVar2.f52418b = z10;
            cVar2.f52419c = jVar;
            return cVar2.invokeSuspend(kotlin.m.f77947a);
        }

        @Override // oc.q
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a(((Boolean) obj).booleanValue(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j) obj2, (jc.c) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f52417a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = this.f52418b;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j jVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.j) this.f52419c;
            if (z10) {
                return jVar;
            }
            return null;
        }
    }

    public e(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f linear, int i10, boolean z10, @Nullable Boolean bool, int i11, boolean z11, boolean z12, @NotNull Context context, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @NotNull l0 externalLinkHandler) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(linear, "linear");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        this.f52386a = linear;
        this.f52387b = z11;
        this.f52388c = z12;
        this.f52389e = customUserEventBuilderService;
        this.f52390f = externalLinkHandler;
        s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f52391g = sVarCoroutineScope;
        kotlinx.coroutines.flow.l lVarMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f52392h = lVarMutableSharedFlow$default;
        this.f52393i = lVarMutableSharedFlow$default;
        this.f52394j = linear.l();
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(z10));
        this.f52395k = mVarMutableStateFlow;
        this.f52396l = mVarMutableStateFlow;
        kotlinx.coroutines.flow.m mVarMutableStateFlow2 = StateFlowKt.MutableStateFlow(new r(Long.valueOf(i10)));
        this.f52397m = mVarMutableStateFlow2;
        this.f52398n = FlowKt.asStateFlow(mVarMutableStateFlow2);
        this.f52399o = a.g.f49607a.b().h();
        if (K()) {
            absolutePath = linear.l();
        } else {
            absolutePath = linear.j().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        }
        this.f52400p = absolutePath;
        this.f52401q = linear.h() != null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e eVarI = linear.i();
        List<String> listB = eVarI != null ? eVarI.b() : null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e eVarI2 = linear.i();
        this.f52402r = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.b(listB, eVarI2 != null ? eVarI2.g() : null, null, 4, null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e eVarI3 = linear.i();
        a0 a0VarF = eVarI3 != null ? eVarI3.f() : null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e eVarI4 = linear.i();
        Integer numValueOf = eVarI4 != null ? Integer.valueOf(eVarI4.h()) : null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e eVarI5 = linear.i();
        Integer numValueOf2 = eVarI5 != null ? Integer.valueOf(eVarI5.d()) : null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e eVarI6 = linear.i();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p.a(a0VarF, numValueOf, numValueOf2, eVarI6 != null ? eVarI6.a() : null, sVarCoroutineScope, context, customUserEventBuilderService, externalLinkHandler, new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.g
            @Override // oc.a
            public final Object invoke() {
                return e.e(this.f52421a);
            }
        }, new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.k
            @Override // oc.a
            public final Object invoke() {
                return e.f(this.f52451a);
            }
        });
        this.f52403s = sVarA;
        Boolean bool2 = Boolean.FALSE;
        kotlinx.coroutines.flow.m mVarMutableStateFlow3 = StateFlowKt.MutableStateFlow(bool2);
        this.f52404t = mVarMutableStateFlow3;
        this.f52405u = FlowKt.stateIn(FlowKt.combine(mVarMutableStateFlow3, sVarA.N(), new c(null)), sVarCoroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.f78811a, 0L, 0L, 3, null), null);
        kotlinx.coroutines.flow.m mVarMutableStateFlow4 = StateFlowKt.MutableStateFlow(bool2);
        this.f52406v = mVarMutableStateFlow4;
        this.f52407w = mVarMutableStateFlow4;
        this.f52408x = j.f52434p.a(linear.n(), customUserEventBuilderService);
        FlowKt.launchIn(FlowKt.onEach(isPlaying(), new a(null)), sVarCoroutineScope);
        this.f52409y = i.a(bool, i11, linear.m());
    }

    public static final kotlin.m e(e eVar) {
        eVar.f52402r.a(Integer.valueOf(eVar.Q()), eVar.f52394j);
        return kotlin.m.f77947a;
    }

    public static final kotlin.m f(e eVar) {
        eVar.f52402r.b(Integer.valueOf(eVar.Q()), eVar.f52394j);
        return kotlin.m.f77947a;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    public void D() {
        this.f52409y.s();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    public void E() {
        this.f52409y.pause();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    @NotNull
    public String F() {
        return this.f52400p;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b
    public boolean I() {
        return this.f52401q;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    public boolean K() {
        return this.f52399o;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s
    @NotNull
    public u N() {
        return this.f52405u;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    @NotNull
    public u P() {
        return this.f52398n;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c
    public int Q() {
        return this.A;
    }

    public final void R() {
        this.f52404t.setValue(Boolean.FALSE);
    }

    public final void S() {
        if (this.f52388c) {
            a(false, f.a());
        }
    }

    public final void T() {
        if (this.f52387b) {
            a(false, f.a());
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    public void d(boolean z10) {
        this.f52406v.setValue(Boolean.valueOf(z10));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f52391g, null, 1, null);
        this.f52403s.destroy();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    public void h() {
        this.f52410z = true;
        this.f52408x.f(Integer.valueOf(Q()), this.f52394j);
        a(d.e.f52385a);
        T();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s
    public void i() {
        this.f52403s.i();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c
    @NotNull
    public u isPlaying() {
        return this.f52407w;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d
    @NotNull
    public u l() {
        return this.f52409y.l();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    @NotNull
    public u q() {
        return this.f52396l;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c
    public void r() {
        if (!((Boolean) isPlaying().getValue()).booleanValue() && ((Number) ((r) this.f52397m.getValue()).a()).longValue() == 0 && Q() == 0) {
            return;
        }
        this.f52397m.setValue(new r(0L));
        this.f52408x.e(Integer.valueOf(Q()), this.f52394j);
        this.f52410z = false;
        this.A = 0;
        this.f52409y.H();
        R();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s
    public void u() {
        this.f52403s.u();
    }

    public static Object d(e eVar) {
        return Reflection.property0(new PropertyReference0Impl(eVar.f52409y, l.class, "goNextAction", "getGoNextAction()Lkotlinx/coroutines/flow/StateFlow;", 0));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c
    @NotNull
    public kotlinx.coroutines.flow.e a() {
        return this.f52393i;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b
    public void b(@NotNull a.AbstractC0733a.f position) {
        Intrinsics.checkNotNullParameter(position, "position");
        a(true, position);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    public void c(boolean z10) {
        this.f52395k.setValue(Boolean.valueOf(z10));
        j jVar = this.f52408x;
        if (z10) {
            jVar.b(Integer.valueOf(Q()), this.f52394j);
        } else {
            jVar.g(Integer.valueOf(Q()), this.f52394j);
        }
    }

    public final Job a(d dVar) {
        return BuildersKt__Builders_commonKt.launch$default(this.f52391g, null, null, new b(dVar, null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    public void b() {
        a(d.c.f52383a);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.f52408x.a(button);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r9, int r10) {
        /*
            r8 = this;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f r0 = r8.f52386a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e r0 = r0.i()
            if (r0 != 0) goto L9
            return
        L9:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t r1 = r0.e()
            java.lang.Long r0 = r0.c()
            boolean r2 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t.a
            r3 = 0
            if (r2 == 0) goto L20
            int r2 = r10 / 100
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t$a r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t.a) r1
            int r1 = r1.a()
            int r2 = r2 * r1
            goto L2d
        L20:
            boolean r2 = r1 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t.b
            if (r2 == 0) goto L2c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t$b r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.t.b) r1
            long r1 = r1.a()
            int r2 = (int) r1
            goto L2d
        L2c:
            r2 = r3
        L2d:
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            r1.<init>(r3, r10)
            int r10 = kotlin.ranges.m.coerceIn(r2, r1)
            kotlinx.coroutines.flow.m r1 = r8.f52404t
            if (r0 != 0) goto L3d
            if (r9 < r10) goto L4d
            goto L4c
        L3d:
            long r4 = (long) r10
            long r6 = r0.longValue()
            long r6 = r6 + r4
            long r9 = (long) r9
            int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r0 > 0) goto L4d
            int r9 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r9 > 0) goto L4d
        L4c:
            r3 = 1
        L4d:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r3)
            r1.setValue(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.e.b(int, int):void");
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.f52408x.a(buttonType);
    }

    public final void a(boolean z10, a.AbstractC0733a.f fVar) {
        String strH = this.f52386a.h();
        if (strH != null) {
            if (z10) {
                this.f52408x.a(fVar, Integer.valueOf(Q()), this.f52394j);
            }
            this.f52390f.a(strH);
            a(d.a.f52381a);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    public void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l error) {
        Intrinsics.checkNotNullParameter(error, "error");
        a(new d.C0721d(error));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.c, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.m
    public void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i progress) {
        Pair pair;
        Intrinsics.checkNotNullParameter(progress, "progress");
        boolean z10 = progress instanceof i.a;
        if (z10) {
            int iA = (int) ((i.a) progress).a();
            pair = TuplesKt.to(Integer.valueOf(iA), Integer.valueOf(iA));
        } else if (progress instanceof i.c) {
            i.c cVar = (i.c) progress;
            pair = TuplesKt.to(Integer.valueOf((int) cVar.c()), Integer.valueOf((int) cVar.d()));
        } else if (progress instanceof i.d) {
            pair = TuplesKt.to(0, Integer.valueOf((int) ((i.d) progress).b()));
        } else {
            if (!Intrinsics.areEqual(progress, i.b.f52342a)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        this.A = iIntValue;
        if (!this.f52410z && !(progress instanceof i.d)) {
            this.f52408x.a(this.f52394j, iIntValue, iIntValue2);
        }
        if (z10) {
            if (!this.f52410z) {
                a(d.b.f52382a);
                S();
            }
            this.f52410z = false;
        }
        this.f52409y.a(iIntValue, iIntValue2);
        b(iIntValue, iIntValue2);
    }
}
