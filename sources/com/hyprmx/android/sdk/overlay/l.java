package com.hyprmx.android.sdk.overlay;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f32084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32085c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar, int i10, jc.c cVar) {
        super(2, cVar);
        this.f32084b = oVar;
        this.f32085c = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new l(this.f32084b, this.f32085c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32083a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            p pVar = (p) this.f32084b.f32099b.get();
            if (pVar != null) {
                int i11 = this.f32085c;
                this.f32083a = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new g0((j0) pVar, i11, null), this);
                if (objWithContext != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                    objWithContext = kotlin.m.f77947a;
                }
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
