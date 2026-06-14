package com.hyprmx.android.sdk.overlay;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f32111a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(j0 j0Var, jc.c cVar) {
        super(2, cVar);
        this.f32111a = j0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new w(this.f32111a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        j0 j0Var = this.f32111a;
        j0Var.f32074b.c();
        m0 m0Var = j0Var.f32079g;
        if (m0Var != null) {
            l0 l0Var = m0Var.f32089a.f32097e;
            if (l0Var != null) {
                l0Var.c();
            }
            m0Var.f32089a.f32096d = false;
        }
        u uVar = j0Var.f32073a;
        if (uVar != null) {
            ((HyprMXBrowserActivity) uVar).f32022a.hyprMXBrowserClosed();
        }
        BuildersKt__Builders_commonKt.launch$default(j0Var, null, null, new z(j0Var, null), 3, null);
        return kotlin.m.f77947a;
    }
}
