package com.hyprmx.android.sdk.core;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f31711b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(x xVar, jc.c cVar) {
        super(2, cVar);
        this.f31711b = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new n(this.f31711b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31710a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            x xVar = this.f31711b;
            String strG = xVar.f31753a.g();
            this.f31710a = 1;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new u(xVar, strG, null), this);
            if (objWithContext != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                objWithContext = kotlin.m.f77947a;
            }
            if (objWithContext == coroutine_suspended) {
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
