package com.hyprmx.android.sdk.activity;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class x0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f31464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31465b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(HyprMXWebTrafficViewController hyprMXWebTrafficViewController, jc.c cVar, boolean z10) {
        super(2, cVar);
        this.f31464a = z10;
        this.f31465b = hyprMXWebTrafficViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new x0(this.f31465b, cVar, this.f31464a);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXLog.d("Updating back navigation to (" + this.f31464a + ')');
        com.hyprmx.android.sdk.footer.e eVar = this.f31465b.B;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("footerPresenter");
            eVar = null;
        }
        eVar.enableBackwardNavigation(this.f31464a);
        return kotlin.m.f77947a;
    }
}
