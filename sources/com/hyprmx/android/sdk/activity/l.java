package com.hyprmx.android.sdk.activity;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31412b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(HyprMXBaseViewController hyprMXBaseViewController, jc.c cVar) {
        super(2, cVar);
        this.f31412b = hyprMXBaseViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new l(this.f31412b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31411a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            HyprMXBaseViewController hyprMXBaseViewController = this.f31412b;
            if (!hyprMXBaseViewController.f31328w) {
                if (hyprMXBaseViewController.f31318m.y()) {
                    com.hyprmx.android.sdk.presentation.a aVar = this.f31412b.f31309d;
                    this.f31411a = 1;
                    ((com.hyprmx.android.sdk.core.js.c) ((com.hyprmx.android.sdk.presentation.j) aVar).f32202d).a("HYPRPresentationController.adRewarded();");
                    if (kotlin.m.f77947a == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return kotlin.m.f77947a;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f31412b.f31328w = true;
            return kotlin.m.f77947a;
        }
        ResultKt.throwOnFailure(obj);
        HyprMXBaseViewController hyprMXBaseViewController2 = this.f31412b;
        com.hyprmx.android.sdk.presentation.a aVar2 = hyprMXBaseViewController2.f31309d;
        boolean zB = hyprMXBaseViewController2.f31318m.B();
        this.f31411a = 2;
        if (((com.hyprmx.android.sdk.presentation.j) aVar2).a(zB) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.f31412b.f31328w = true;
        return kotlin.m.f77947a;
    }
}
