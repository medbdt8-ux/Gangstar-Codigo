package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.k;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class c implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c f51880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f51881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f51882c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0 f51883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f51884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f51885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f51886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a.AbstractC0733a.f f51887i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f51888j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l f51889k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e f51890l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f51891m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k f51892n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final m f51893o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final u f51894p;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.CompanionControllerImpl$1", f = "CompanionControllerImpl.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f51895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51896b;

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return c.this.new a(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f51896b;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar2 = c.this;
                a0 a0VarE = cVar2.f51880a.e();
                Context context = c.this.f51881b;
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar = c.this.f51882c;
                l0 l0Var = c.this.f51883e;
                int iF = c.this.f51880a.f();
                int iD = c.this.f51880a.d();
                final c cVar3 = c.this;
                oc.a aVar2 = new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.d
                    @Override // oc.a
                    public final Object invoke() {
                        return c.a.a(cVar3);
                    }
                };
                final c cVar4 = c.this;
                oc.l lVar = new oc.l() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g
                    @Override // oc.l
                    public final Object invoke(Object obj2) {
                        return c.a.a(cVar4, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) obj2);
                    }
                };
                boolean z10 = c.this.f51884f;
                this.f51895a = cVar2;
                this.f51896b = 1;
                Object objA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l.a(a0VarE, context, aVar, l0Var, iF, iD, aVar2, lVar, z10, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cVar = cVar2;
                obj = objA;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (c) this.f51895a;
                ResultKt.throwOnFailure(obj);
            }
            cVar.a((k) obj);
            return kotlin.m.f77947a;
        }

        public static final kotlin.m a(c cVar) {
            cVar.f51888j.a(cVar.f51887i);
            cVar.a(b.a.f51876a);
            return kotlin.m.f77947a;
        }

        public static final kotlin.m a(c cVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar2) {
            cVar.a(cVar2);
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.CompanionControllerImpl$onEvent$1", f = "CompanionControllerImpl.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51898a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.b f51900c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.b bVar, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f51900c = bVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return c.this.new b(this.f51900c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f51898a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                l lVar = c.this.f51889k;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.b bVar = this.f51900c;
                this.f51898a = 1;
                if (lVar.emit(bVar, this) == coroutine_suspended) {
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

    public /* synthetic */ c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c cVar, int i10, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, l0 l0Var, boolean z10, kotlin.jvm.internal.l lVar) {
        this(cVar, i10, context, aVar, l0Var, z10);
    }

    public static Object i(c cVar) {
        return Reflection.property0(new PropertyReference0Impl(cVar.f51886h, h.class, "goNextAction", "getGoNextAction()Lkotlinx/coroutines/flow/StateFlow;", 0));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b
    public boolean I() {
        return this.f51891m;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j
    @NotNull
    public u J() {
        return this.f51894p;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f51885g, null, 1, null);
        k kVar = this.f51892n;
        if (kVar != null) {
            kVar.destroy();
        }
        a((k) null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.h, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d
    @NotNull
    public u l() {
        return this.f51886h.l();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.h
    public void reset() {
        this.f51886h.reset();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j
    public void y() {
        a(b.C0703b.f51877a);
    }

    public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c companion, int i10, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, l0 externalLinkHandler, boolean z10) {
        Intrinsics.checkNotNullParameter(companion, "companion");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        this.f51880a = companion;
        this.f51881b = context;
        this.f51882c = customUserEventBuilderService;
        this.f51883e = externalLinkHandler;
        this.f51884f = z10;
        s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f51885g = sVarCoroutineScope;
        this.f51886h = f.a(i10, sVarCoroutineScope);
        this.f51887i = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.c.f51062a.a(Offset.Companion.m1611getZeroF1C5BW0());
        this.f51888j = new i(customUserEventBuilderService, companion.b(), companion.c(), null, null, 24, null);
        l lVarMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.f51889k = lVarMutableSharedFlow$default;
        this.f51890l = lVarMutableSharedFlow$default;
        this.f51891m = companion.a() != null;
        k kVar = this.f51892n;
        m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(kVar != null ? kVar.k() : null);
        this.f51893o = mVarMutableStateFlow;
        this.f51894p = mVarMutableStateFlow;
        BuildersKt__Builders_commonKt.launch$default(sVarCoroutineScope, null, null, new a(null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j
    public void b() {
        this.f51888j.a();
        a(b.c.f51878a);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a
    @NotNull
    public kotlinx.coroutines.flow.e a() {
        return this.f51890l;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b
    public void b(@NotNull a.AbstractC0733a.f position) {
        Intrinsics.checkNotNullParameter(position, "position");
        String strA = this.f51880a.a();
        if (strA != null) {
            this.f51888j.a(position);
            this.f51883e.a(strA);
            a(b.a.f51876a);
        }
    }

    public final Job a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.b bVar) {
        return BuildersKt__Builders_commonKt.launch$default(this.f51885g, null, null, new b(bVar, null), 3, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j
    public void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c error) {
        Intrinsics.checkNotNullParameter(error, "error");
        a(new b.d(error));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c button) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.f51888j.a(button);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h0
    public void a(@NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.f51888j.a(buttonType);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.a, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j
    public void a(@NotNull a.AbstractC0733a.f position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.f51887i = position;
    }

    public final void a(k kVar) {
        this.f51892n = kVar;
        this.f51893o.setValue(kVar != null ? kVar.k() : null);
    }
}
