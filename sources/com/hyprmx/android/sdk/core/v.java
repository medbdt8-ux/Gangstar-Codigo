package com.hyprmx.android.sdk.core;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class v extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f31742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.placement.p f31743c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar, com.hyprmx.android.sdk.placement.p pVar, jc.c cVar) {
        super(2, cVar);
        this.f31742b = xVar;
        this.f31743c = pVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new v(this.f31742b, this.f31743c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31741a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            com.hyprmx.android.sdk.presentation.n nVar = this.f31742b.f31756d;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presentationController");
                nVar = null;
            }
            com.hyprmx.android.sdk.placement.p pVar = this.f31743c;
            this.f31741a = 1;
            com.hyprmx.android.sdk.presentation.j jVar = (com.hyprmx.android.sdk.presentation.j) nVar;
            jVar.getClass();
            String str = pVar.f32140c;
            ((com.hyprmx.android.sdk.core.js.c) jVar.f32202d).a("HYPRPresentationController.showFullscreenAd('" + str + "');");
            if (kotlin.m.f77947a == coroutine_suspended) {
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
