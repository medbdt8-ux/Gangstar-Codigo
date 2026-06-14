package com.hyprmx.android.sdk.activity;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31368b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(int i10, HyprMXWebTrafficViewController hyprMXWebTrafficViewController, jc.c cVar) {
        super(2, cVar);
        this.f31367a = hyprMXWebTrafficViewController;
        this.f31368b = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new c1(this.f31368b, this.f31367a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        com.hyprmx.android.sdk.header.f fVar = this.f31367a.D;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTrafficHeaderPresenter");
            fVar = null;
        }
        fVar.f31915b.setPageCount(this.f31368b, com.hyprmx.android.sdk.utility.z.a(fVar.f31914a.f31908l));
        fVar.f31915b.setTitleText(fVar.f31914a.f31898b);
        return kotlin.m.f77947a;
    }
}
