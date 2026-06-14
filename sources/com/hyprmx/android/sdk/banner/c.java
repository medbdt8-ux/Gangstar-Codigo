package com.hyprmx.android.sdk.banner;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f31560a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(o oVar, jc.c cVar) {
        super(2, cVar);
        this.f31560a = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new c(this.f31560a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        g0 g0Var;
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        p pVar = (p) this.f31560a.f31607b.get();
        if (pVar != null && (g0Var = ((d0) pVar).f31565a) != null) {
            HyprMXLog.d("finishOMSession ");
            com.hyprmx.android.sdk.om.b bVar = g0Var.f31582b.omSession;
            if (bVar != null) {
                com.iab.omid.library.jungroup.adsession.l lVar = bVar.f32017b;
                if (lVar != null) {
                    lVar.a();
                }
                bVar.f32017b = null;
            }
            g0Var.f31582b.omSession = null;
        }
        return kotlin.m.f77947a;
    }
}
