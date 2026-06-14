package com.hyprmx.android.sdk.utility;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f32225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32226c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(k0 k0Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f32225b = k0Var;
        this.f32226c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new b0(this.f32225b, this.f32226c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32224a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.f32225b.f32265e.contains(this.f32226c)) {
                HyprMXLog.d("Image " + this.f32226c + " download already in progress");
                return kotlin.m.f77947a;
            }
            k0 k0Var = this.f32225b;
            String str = this.f32226c;
            this.f32224a = 1;
            k0Var.getClass();
            obj = BuildersKt.withContext(Dispatchers.getIO(), new g0(k0Var, str, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            HyprMXLog.d("Image " + this.f32226c + " already cached");
            return kotlin.m.f77947a;
        }
        k0 k0Var2 = this.f32225b;
        String str2 = this.f32226c;
        this.f32224a = 2;
        k0Var2.getClass();
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new a0(k0Var2, str2, null), this);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }
}
