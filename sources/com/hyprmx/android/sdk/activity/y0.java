package com.hyprmx.android.sdk.activity;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class y0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f31470c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(HyprMXWebTrafficViewController hyprMXWebTrafficViewController, jc.c cVar, boolean z10) {
        super(2, cVar);
        this.f31469b = hyprMXWebTrafficViewController;
        this.f31470c = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new y0(this.f31469b, cVar, this.f31470c);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31468a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            HyprMXWebTrafficViewController hyprMXWebTrafficViewController = this.f31469b;
            boolean z10 = this.f31470c;
            this.f31468a = 1;
            if (super/*com.hyprmx.android.sdk.activity.HyprMXBaseViewController*/.a(z10, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.f31470c) {
            com.hyprmx.android.sdk.header.f fVar = this.f31469b.D;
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
        }
        return kotlin.m.f77947a;
    }
}
