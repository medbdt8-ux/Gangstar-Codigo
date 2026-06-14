package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.N;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class N implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 f49827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i f49828c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f49829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K f49830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f49831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f49832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f49833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f49834j;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastFullscreenAdImpl$show$1", f = "VastFullscreenAd.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49835a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f49837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g0 f49838d;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.N$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0634a extends FunctionReferenceImpl implements oc.a {
            public C0634a(Object obj) {
                super(0, obj, N.class, "onClose", "onClose()V", 0);
            }

            public final void a() {
                ((N) this.receiver).s();
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return kotlin.m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g0 g0Var, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f49837c = f0Var;
            this.f49838d = g0Var;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return N.this.new a(this.f49837c, this.f49838d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49835a;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.moloco.sdk.internal.l0 l0VarA = N.this.f49830f.a();
                    if (l0VarA instanceof l0.a) {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((l0.a) l0VarA).a();
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var = this.f49837c;
                        if (f0Var != null) {
                            f0Var.a(cVar);
                        }
                        return kotlin.m.f77947a;
                    }
                    if (!(l0VarA instanceof l0.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a) ((l0.b) l0VarA).a();
                    if (!aVar.j().j().exists()) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastFullscreenAdImpl", "VAST ad media file does not exist", null, false, 12, null);
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var2 = this.f49837c;
                        if (f0Var2 != null) {
                            f0Var2.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l.f50048e);
                        }
                        return kotlin.m.f77947a;
                    }
                    VastActivity.a aVar2 = VastActivity.f51094r;
                    Context context = N.this.f49826a;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g0 g0Var = this.f49838d;
                    C0634a c0634a = new C0634a(N.this);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 h0Var = N.this.f49827b;
                    final N n10 = N.this;
                    final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var3 = this.f49837c;
                    oc.l lVar = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.c0
                        @Override // oc.l
                        public final Object invoke(Object obj2) {
                            return N.a.a(n10, f0Var3, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) obj2);
                        }
                    };
                    this.f49835a = 1;
                    if (aVar2.a(aVar, context, g0Var, c0634a, h0Var, lVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                N.this.f49831g.setValue(Boxing.boxBoolean(false));
                return kotlin.m.f77947a;
            } catch (Throwable th) {
                N.this.f49831g.setValue(Boxing.boxBoolean(false));
                throw th;
            }
        }

        public static final kotlin.m a(N n10, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar) {
            n10.a(bVar, f0Var);
            return kotlin.m.f77947a;
        }
    }

    public N(@NotNull Context context, @NotNull com.moloco.sdk.internal.ortb.model.c bid, @NotNull d loadVast, @NotNull k0 decLoader, boolean z10, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 watermark) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(loadVast, "loadVast");
        Intrinsics.checkNotNullParameter(decLoader, "decLoader");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        this.f49826a = context;
        this.f49827b = watermark;
        this.f49828c = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i.f49669a;
        s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f49829e = sVarCoroutineScope;
        this.f49830f = new K(bid, sVarCoroutineScope, loadVast, decLoader, z10);
        Boolean bool = Boolean.FALSE;
        m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this.f49831g = mVarMutableStateFlow;
        this.f49832h = mVarMutableStateFlow;
        m mVarMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this.f49833i = mVarMutableStateFlow2;
        this.f49834j = mVarMutableStateFlow2;
    }

    public static Object f(N n10) {
        return Reflection.property0(new PropertyReference0Impl(n10.f49830f, K.class, "isLoaded", "isLoaded()Lkotlinx/coroutines/flow/StateFlow;", 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        this.f49833i.setValue(Boolean.TRUE);
        this.f49831g.setValue(Boolean.FALSE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f49829e, null, 1, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u
    @NotNull
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i getCreativeType() {
        return this.f49828c;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    @NotNull
    public kotlinx.coroutines.flow.u isLoaded() {
        return this.f49830f.isLoaded();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.x
    @NotNull
    public kotlinx.coroutines.flow.u k() {
        return this.f49834j;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l
    @NotNull
    public kotlinx.coroutines.flow.u l() {
        return this.f49832h;
    }

    public final void p() {
        this.f49831g.setValue(Boolean.TRUE);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    public void a(long j10, @Nullable m.a aVar) {
        this.f49830f.a(j10, aVar);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w
    public void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g0 options, @Nullable com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var) {
        Intrinsics.checkNotNullParameter(options, "options");
        BuildersKt__Builders_commonKt.launch$default(this.f49829e, null, null, new a(f0Var, options, null), 3, null);
    }

    public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b bVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0 f0Var) {
        if (Intrinsics.areEqual(bVar, b.g.f51792a)) {
            p();
            return;
        }
        if (Intrinsics.areEqual(bVar, b.C0696b.f51787a)) {
            p();
            return;
        }
        if (Intrinsics.areEqual(bVar, b.d.f51789a)) {
            p();
            return;
        }
        if (Intrinsics.areEqual(bVar, b.i.f51794a)) {
            if (f0Var != null) {
                f0Var.a(true);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(bVar, b.c.f51788a)) {
            if (f0Var != null) {
                f0Var.a(false);
            }
        } else if (Intrinsics.areEqual(bVar, b.a.f51786a)) {
            if (f0Var != null) {
                f0Var.a();
            }
        } else if (bVar instanceof b.f) {
            if (f0Var != null) {
                f0Var.a(((b.f) bVar).a());
            }
        } else if (!Intrinsics.areEqual(bVar, b.h.f51793a) && !Intrinsics.areEqual(bVar, b.e.f51790a)) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
