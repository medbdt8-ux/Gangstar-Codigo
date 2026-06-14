package com.hyprmx.android.sdk.banner;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f31593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31594c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f31593b = oVar;
        this.f31594c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new j(this.f31593b, this.f31594c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31592a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            p pVar = (p) this.f31593b.f31607b.get();
            if (pVar != null) {
                String str = this.f31594c;
                this.f31592a = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new b0((d0) pVar, str, null), this);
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
