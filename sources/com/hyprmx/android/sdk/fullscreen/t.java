package com.hyprmx.android.sdk.fullscreen;

import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f31877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f31879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f31880e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(h0 h0Var, String str, String str2, String str3, jc.c cVar) {
        super(2, cVar);
        this.f31877b = h0Var;
        this.f31878c = str;
        this.f31879d = str2;
        this.f31880e = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new t(this.f31877b, this.f31878c, this.f31879d, this.f31880e, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31876a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            i0 i0Var = (i0) this.f31877b.f31840b.get();
            if (i0Var != null) {
                String str = this.f31878c;
                String str2 = this.f31879d;
                String str3 = this.f31880e;
                this.f31876a = 1;
                if (HyprMXBaseViewController.a((HyprMXBaseViewController) i0Var, str, str2, str3) == coroutine_suspended) {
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
