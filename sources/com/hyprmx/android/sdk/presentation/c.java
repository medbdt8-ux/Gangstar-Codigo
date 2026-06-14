package com.hyprmx.android.sdk.presentation;

import com.hyprmx.android.sdk.core.HyprMXErrors;
import com.hyprmx.android.sdk.core.x;
import com.hyprmx.android.sdk.placement.HyprMXShowListener;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.t;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f32180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f32181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32182c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j jVar, String str, String str2, jc.c cVar) {
        super(2, cVar);
        this.f32180a = str;
        this.f32181b = jVar;
        this.f32182c = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new c(this.f32181b, this.f32180a, this.f32182c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String str = "adDisplayError with error: " + this.f32180a;
        HyprMXLog.d(str);
        com.hyprmx.android.sdk.placement.p pVarC = ((x) this.f32181b.f32203e).c(this.f32182c);
        Intrinsics.checkNotNull(pVarC, "null cannot be cast to non-null type com.hyprmx.android.sdk.placement.PlacementImpl");
        HyprMXShowListener hyprMXShowListener = pVarC.f32143f;
        if (hyprMXShowListener != null) {
            hyprMXShowListener.onAdDisplayError(pVarC, HyprMXErrors.DISPLAY_ERROR);
        }
        this.f32181b.f32200b.a(t.HYPRErrorAdDisplay, str, 2);
        return kotlin.m.f77947a;
    }
}
