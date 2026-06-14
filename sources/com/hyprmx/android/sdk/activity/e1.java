package com.hyprmx.android.sdk.activity;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes7.dex */
public final class e1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31385c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(int i10, HyprMXWebTrafficViewController hyprMXWebTrafficViewController, jc.c cVar) {
        super(2, cVar);
        this.f31384b = i10;
        this.f31385c = hyprMXWebTrafficViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        e1 e1Var = new e1(this.f31384b, this.f31385c, cVar);
        e1Var.f31383a = obj;
        return e1Var;
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.s sVar = (kotlinx.coroutines.s) this.f31383a;
        HyprMXLog.d("Starting Countdown Timer (" + this.f31384b + ')');
        Job job = this.f31385c.H;
        if (job == null || job.isCompleted()) {
            HyprMXLog.d("Starting count down timer");
            HyprMXWebTrafficViewController hyprMXWebTrafficViewController = this.f31385c;
            hyprMXWebTrafficViewController.I = this.f31384b;
            hyprMXWebTrafficViewController.H = BuildersKt__Builders_commonKt.launch$default(sVar, null, null, new d1(hyprMXWebTrafficViewController, null), 3, null);
        }
        return kotlin.m.f77947a;
    }
}
