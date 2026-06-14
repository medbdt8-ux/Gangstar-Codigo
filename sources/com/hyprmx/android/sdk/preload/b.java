package com.hyprmx.android.sdk.preload;

import com.hyprmx.android.sdk.utility.b0;
import com.hyprmx.android.sdk.utility.k0;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends SuspendLambda implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f32168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32169c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f32168b = dVar;
        this.f32169c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new b(this.f32168b, this.f32169c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((s) obj, (jc.c) obj2)).invokeSuspend(m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f32167a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            k0 k0Var = this.f32168b.f32172a;
            String str = this.f32169c;
            this.f32167a = 1;
            k0Var.getClass();
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new b0(k0Var, str, null), this);
            if (objWithContext != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                objWithContext = m.f77947a;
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
        return m.f77947a;
    }
}
