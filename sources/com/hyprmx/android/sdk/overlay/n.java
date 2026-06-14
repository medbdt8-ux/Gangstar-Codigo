package com.hyprmx.android.sdk.overlay;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f32091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32092c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f32091b = oVar;
        this.f32092c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new n(this.f32091b, this.f32092c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32090a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (((p) this.f32091b.f32099b.get()) != null) {
                String str = this.f32092c;
                this.f32090a = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new i0(str, null), this);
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
