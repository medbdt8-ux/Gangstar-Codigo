package com.hyprmx.android.sdk.overlay;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f32042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f32043b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(boolean z10, j0 j0Var, jc.c cVar) {
        super(2, cVar);
        this.f32042a = z10;
        this.f32043b = j0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new d0(this.f32042a, this.f32043b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXLog.d("Updating back navigation to (" + this.f32042a + ')');
        j0 j0Var = this.f32043b;
        j0Var.f32077e = false;
        u uVar = j0Var.f32073a;
        if (uVar != null) {
            boolean z10 = this.f32042a;
            com.hyprmx.android.databinding.a aVar = ((HyprMXBrowserActivity) uVar).f32024c;
            Intrinsics.checkNotNull(aVar);
            aVar.f31295b.f31298b.setEnabled(z10);
        }
        return kotlin.m.f77947a;
    }
}
