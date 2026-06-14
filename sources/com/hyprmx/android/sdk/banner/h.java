package com.hyprmx.android.sdk.banner;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f31584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31585c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f31584b = oVar;
        this.f31585c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new h(this.f31584b, this.f31585c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HyprMXBannerListener listener;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31583a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            p pVar = (p) this.f31584b.f31607b.get();
            if (pVar != null) {
                String str = this.f31585c;
                this.f31583a = 1;
                d0 d0Var = (d0) pVar;
                g0 g0Var = d0Var.f31565a;
                if (g0Var != null && (listener = g0Var.f31582b.getListener()) != null) {
                    listener.onAdClicked(g0Var.f31582b);
                }
                g0 g0Var2 = d0Var.f31565a;
                if (g0Var2 != null) {
                    g0Var2.openOutsideApplication(str);
                }
                if (kotlin.m.f77947a == coroutine_suspended) {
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
