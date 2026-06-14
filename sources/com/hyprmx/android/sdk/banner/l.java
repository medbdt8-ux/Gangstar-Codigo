package com.hyprmx.android.sdk.banner;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f31598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f31599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31600c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar, long j10, int i10, jc.c cVar) {
        super(2, cVar);
        this.f31598a = oVar;
        this.f31599b = j10;
        this.f31600c = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new l(this.f31598a, this.f31599b, this.f31600c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        p pVar = (p) this.f31598a.f31607b.get();
        if (pVar != null) {
            long j10 = this.f31599b;
            int i10 = this.f31600c;
            g0 g0Var = ((d0) pVar).f31565a;
            if (g0Var != null) {
                u0 visibilityTracker = g0Var.f31582b.getVisibilityTracker();
                HyprMXBannerView view = g0Var.f31582b;
                k0 vcl = view.get_visibilityChangedListener();
                t0 t0Var = (t0) visibilityTracker;
                t0Var.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(vcl, "vcl");
                if (t0Var.f31620b != null) {
                    HyprMXLog.d("Tracking job already started on view " + view.hashCode());
                } else {
                    HyprMXLog.d("tracking starting on view " + view.hashCode());
                    t0Var.f31620b = BuildersKt__Builders_commonKt.launch$default(t0Var, null, null, new s0(view, t0Var, i10, vcl, j10, null), 3, null);
                }
            }
        }
        return kotlin.m.f77947a;
    }
}
