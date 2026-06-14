package com.hyprmx.android.sdk.banner;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class v extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f31621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31622b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d0 d0Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f31621a = d0Var;
        this.f31622b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new v(this.f31621a, this.f31622b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HyprMXBannerListener listener;
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        g0 g0Var = this.f31621a.f31565a;
        if (g0Var != null && (listener = g0Var.f31582b.getListener()) != null) {
            listener.onAdClicked(g0Var.f31582b);
        }
        g0 g0Var2 = this.f31621a.f31565a;
        if (g0Var2 != null) {
            g0Var2.createCalendarEvent(this.f31622b);
        }
        return kotlin.m.f77947a;
    }
}
