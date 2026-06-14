package com.hyprmx.android.sdk.presentation;

import com.hyprmx.android.sdk.core.x;
import com.hyprmx.android.sdk.placement.HyprMXShowListener;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f32183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32184b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f32183a = jVar;
        this.f32184b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new d(this.f32183a, this.f32184b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        com.hyprmx.android.sdk.placement.p pVarC = ((x) this.f32183a.f32203e).c(this.f32184b);
        Intrinsics.checkNotNull(pVarC, "null cannot be cast to non-null type com.hyprmx.android.sdk.placement.PlacementImpl");
        HyprMXShowListener hyprMXShowListener = pVarC.f32143f;
        if (hyprMXShowListener != null) {
            hyprMXShowListener.onAdClosed(pVarC, true);
        }
        pVarC.f32143f = null;
        return kotlin.m.f77947a;
    }
}
