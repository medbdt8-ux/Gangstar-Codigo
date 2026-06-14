package com.hyprmx.android.sdk.activity;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31360c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(HyprMXBaseViewController hyprMXBaseViewController, String str, jc.c cVar) {
        super(2, cVar);
        this.f31359b = hyprMXBaseViewController;
        this.f31360c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new b0(this.f31359b, this.f31360c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31358a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            com.hyprmx.android.sdk.overlay.k0 k0Var = this.f31359b.f31317l;
            String str = this.f31360c;
            this.f31358a = 1;
            if (k0Var.a(str, this) == coroutine_suspended) {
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
