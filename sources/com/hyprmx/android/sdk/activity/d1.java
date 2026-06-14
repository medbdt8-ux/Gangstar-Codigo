package com.hyprmx.android.sdk.activity;

import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class d1 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31379c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(HyprMXWebTrafficViewController hyprMXWebTrafficViewController, jc.c cVar) {
        super(2, cVar);
        this.f31379c = hyprMXWebTrafficViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        d1 d1Var = new d1(this.f31379c, cVar);
        d1Var.f31378b = obj;
        return d1Var;
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:14:0x0036). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r5.f31377a
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r1 = r5.f31378b
            kotlinx.coroutines.s r1 = (kotlinx.coroutines.s) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L36
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1b:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.f31378b
            kotlinx.coroutines.s r6 = (kotlinx.coroutines.s) r6
            r1 = r6
        L23:
            com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController r6 = r5.f31379c
            int r6 = r6.I
            if (r6 <= 0) goto L61
            r5.f31378b = r1
            r5.f31377a = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
            if (r6 != r0) goto L36
            return r0
        L36:
            boolean r6 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
            if (r6 != 0) goto L3f
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        L3f:
            com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController r6 = r5.f31379c
            int r3 = r6.I
            int r3 = r3 + (-1)
            r6.I = r3
            if (r3 > 0) goto L56
            java.lang.String r6 = "CountDownTimer fired!"
            com.hyprmx.android.sdk.utility.HyprMXLog.d(r6)
            com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController r6 = r5.f31379c
            com.hyprmx.android.sdk.fullscreen.k0 r6 = r6.f31318m
            r6.t()
            goto L23
        L56:
            java.lang.String r6 = "updateTimerView"
            com.hyprmx.android.sdk.utility.HyprMXLog.d(r6)
            com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController r6 = r5.f31379c
            com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.a(r6)
            goto L23
        L61:
            kotlin.m r6 = kotlin.m.f77947a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hyprmx.android.sdk.activity.d1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
