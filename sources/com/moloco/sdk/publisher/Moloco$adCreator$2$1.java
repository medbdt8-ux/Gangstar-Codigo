package com.moloco.sdk.publisher;

import com.moloco.sdk.internal.publisher.v;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.publisher.Moloco$adCreator$2$1", f = "Moloco.kt", i = {}, l = {513}, m = "invokeSuspend", n = {}, s = {})
public final class Moloco$adCreator$2$1 extends SuspendLambda implements oc.l {
    int label;

    public Moloco$adCreator$2$1(jc.c<? super Moloco$adCreator$2$1> cVar) {
        super(1, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(jc.c<?> cVar) {
        return new Moloco$adCreator$2$1(cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            v initializationHandler = Moloco.INSTANCE.getInitializationHandler();
            this.label = 1;
            obj = initializationHandler.a(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // oc.l
    public final Object invoke(jc.c<? super com.moloco.sdk.internal.g> cVar) {
        return ((Moloco$adCreator$2$1) create(cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}
