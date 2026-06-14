package com.hyprmx.android.sdk.activity;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31386a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(HyprMXBaseViewController hyprMXBaseViewController, jc.c cVar) {
        super(2, cVar);
        this.f31386a = hyprMXBaseViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new f(this.f31386a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXBaseViewController hyprMXBaseViewController = this.f31386a;
        hyprMXBaseViewController.a(hyprMXBaseViewController.f31306a);
        return kotlin.m.f77947a;
    }
}
