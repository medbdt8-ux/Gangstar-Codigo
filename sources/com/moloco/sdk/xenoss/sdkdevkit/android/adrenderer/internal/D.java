package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class D implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f49685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a f49686c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.flow.m f49688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f49689g;

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.StaticAdLoad$load$1", f = "StaticAdLoad.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49690a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f49692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ m.a f49693d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10, m.a aVar, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f49692c = j10;
            this.f49693d = aVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return D.this.new a(this.f49692c, this.f49693d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f49690a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar = D.this.f49686c;
                String str = D.this.f49684a;
                long j10 = this.f49692c;
                this.f49690a = 1;
                obj = aVar.a(str, j10, this);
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
            if (l0Var instanceof l0.b) {
                D.this.f49688f.setValue(Boxing.boxBoolean(true));
                m.a aVar2 = this.f49693d;
                if (aVar2 != null) {
                    aVar2.a();
                }
            } else {
                if (!(l0Var instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                m.a aVar3 = this.f49693d;
                if (aVar3 != null) {
                    aVar3.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c) ((l0.a) l0Var).a());
                }
            }
            return kotlin.m.f77947a;
        }
    }

    public D(@NotNull String adm, @NotNull s scope, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a staticWebView) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(staticWebView, "staticWebView");
        this.f49684a = adm;
        this.f49685b = scope;
        this.f49686c = staticWebView;
        this.f49687e = "StaticAdLoad";
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.f49688f = mVarMutableStateFlow;
        this.f49689g = mVarMutableStateFlow;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    @NotNull
    public kotlinx.coroutines.flow.u isLoaded() {
        return this.f49689g;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m
    public void a(long j10, @Nullable m.a aVar) {
        BuildersKt__Builders_commonKt.launch$default(this.f49685b, null, null, new a(j10, aVar, null), 3, null);
    }
}
