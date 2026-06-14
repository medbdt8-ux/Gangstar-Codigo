package com.hyprmx.android.sdk.activity;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31448c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(HyprMXWebTrafficViewController hyprMXWebTrafficViewController, String str, jc.c cVar) {
        super(2, cVar);
        this.f31447b = hyprMXWebTrafficViewController;
        this.f31448c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new t0(this.f31447b, this.f31448c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31446a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f31447b.f31323r.f32304a.stopLoading();
            com.hyprmx.android.sdk.header.f fVar = this.f31447b.D;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webTrafficHeaderPresenter");
                fVar = null;
            }
            fVar.f31915b.hideCountDown();
            fVar.f31915b.hideFinishButton();
            fVar.f31915b.hideNextButton();
            fVar.f31915b.setTitleText("");
            fVar.f31915b.hidePageCount();
            fVar.f31915b.hideProgressSpinner();
            fVar.f31915b.showCloseButton(com.hyprmx.android.sdk.utility.z.a(fVar.f31914a.f31911o));
            HyprMXWebTrafficViewController hyprMXWebTrafficViewController = this.f31447b;
            this.f31446a = 1;
            if (HyprMXWebTrafficViewController.a(hyprMXWebTrafficViewController, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f31447b.f31323r.b(this.f31448c, null);
        return kotlin.m.f77947a;
    }
}
