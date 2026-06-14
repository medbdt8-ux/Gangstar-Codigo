package com.hyprmx.android.sdk.core;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: loaded from: classes7.dex */
public final class b1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d1 f31650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1 f31652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f31653d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(d1 d1Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f31652c = d1Var;
        this.f31653d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new b1(this.f31652c, this.f31653d, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        d1 d1Var;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31651b;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            HyprMXLog.d("writetoCoreJSFile");
            d1Var = this.f31652c;
            this.f31650a = d1Var;
            this.f31651b = 1;
            obj = BuildersKt.withContext(d1Var.f31690b, new x0(d1Var, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d1Var = this.f31650a;
            ResultKt.throwOnFailure(obj);
        }
        String str = this.f31653d;
        this.f31650a = null;
        this.f31651b = 2;
        obj = BuildersKt.withContext(d1Var.f31690b, new c1((String) obj, str, null), this);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }
}
