package com.hyprmx.android.sdk.activity;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31356a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(HyprMXWebTrafficViewController hyprMXWebTrafficViewController, jc.c cVar) {
        super(2, cVar);
        this.f31356a = hyprMXWebTrafficViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new a1(this.f31356a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        com.hyprmx.android.sdk.header.f fVar = this.f31356a.D;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficHeaderPresenter");
            fVar = null;
        }
        fVar.f31915b.hideCloseButton();
        fVar.f31915b.hideCountDown();
        fVar.f31915b.hideNextButton();
        fVar.f31915b.hideProgressSpinner();
        com.hyprmx.android.sdk.header.e eVar = fVar.f31915b;
        com.hyprmx.android.sdk.header.b bVar = fVar.f31914a;
        String str = bVar.f31900d;
        int iA = com.hyprmx.android.sdk.utility.z.a(bVar.f31907k);
        int iA2 = com.hyprmx.android.sdk.utility.z.a(fVar.f31914a.f31912p);
        com.hyprmx.android.sdk.header.b bVar2 = fVar.f31914a;
        eVar.showFinishButton(str, iA, iA2, bVar2.f31903g, bVar2.f31902f);
        return kotlin.m.f77947a;
    }
}
