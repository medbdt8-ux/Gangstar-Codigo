package com.hyprmx.android.sdk.fullscreen;

import com.hyprmx.android.sdk.activity.HyprMXBaseViewController;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f31829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31830c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(h0 h0Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f31829b = h0Var;
        this.f31830c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new f0(this.f31829b, this.f31830c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31828a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            i0 i0Var = (i0) this.f31829b.f31840b.get();
            if (i0Var != null) {
                String str = this.f31830c;
                this.f31828a = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new com.hyprmx.android.sdk.activity.b0((HyprMXBaseViewController) i0Var, str, null), this);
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
