package com.hyprmx.android.sdk.activity;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class f1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31390c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(HyprMXWebTrafficViewController hyprMXWebTrafficViewController, String str, jc.c cVar) {
        super(2, cVar);
        this.f31389b = hyprMXWebTrafficViewController;
        this.f31390c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new f1(this.f31389b, this.f31390c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31388a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            HyprMXWebTrafficViewController hyprMXWebTrafficViewController = this.f31389b;
            String str = this.f31390c;
            this.f31388a = 1;
            if (super/*com.hyprmx.android.sdk.activity.HyprMXBaseViewController*/.a(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f31389b.f31350z = true;
        return kotlin.m.f77947a;
    }
}
