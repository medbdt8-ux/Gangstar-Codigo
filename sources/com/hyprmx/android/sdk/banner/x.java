package com.hyprmx.android.sdk.banner;

import com.hyprmx.android.sdk.core.HyprMXErrors;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class x extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f31625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f31626b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(d0 d0Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f31625a = str;
        this.f31626b = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new x(this.f31626b, this.f31625a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HyprMXErrors error;
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            error = HyprMXErrors.valueOf(this.f31625a);
        } catch (IllegalArgumentException unused) {
            error = HyprMXErrors.UNKNOWN;
        }
        g0 g0Var = this.f31626b.f31565a;
        if (g0Var != null) {
            Intrinsics.checkNotNullParameter(error, "error");
            HyprMXLog.e("Placement failed to load with error " + error);
            oc.l lVar = g0Var.f31582b.result;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            g0Var.f31582b.result = null;
        }
        return kotlin.m.f77947a;
    }
}
