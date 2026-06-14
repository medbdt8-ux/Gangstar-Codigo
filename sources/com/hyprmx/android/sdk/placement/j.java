package com.hyprmx.android.sdk.placement;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f32132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ oc.l f32133c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, oc.l lVar, jc.c cVar) {
        super(2, cVar);
        this.f32132b = pVar;
        this.f32133c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new j(this.f32132b, this.f32133c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32131a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            p pVar = this.f32132b;
            i iVar = pVar.f32138a;
            String str = pVar.f32140c;
            this.f32131a = 1;
            obj = iVar.loadAd(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f32133c.invoke(obj);
        return kotlin.m.f77947a;
    }
}
