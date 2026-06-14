package com.hyprmx.android.sdk.activity;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31423b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(HyprMXBaseViewController hyprMXBaseViewController, jc.c cVar) {
        super(2, cVar);
        this.f31423b = hyprMXBaseViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new n(this.f31423b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.f31422a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f31423b.f31318m.destroy();
            this.f31422a = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        HyprMXBaseViewController hyprMXBaseViewController = this.f31423b;
        if (hyprMXBaseViewController.f31323r.getParent() != null) {
            hyprMXBaseViewController.D().removeView(hyprMXBaseViewController.f31323r);
        }
        hyprMXBaseViewController.f31323r.a();
        JobKt__JobKt.cancelChildren$default(this.f31423b.f31316k, (CancellationException) null, 1, (Object) null);
        return kotlin.m.f77947a;
    }
}
