package com.hyprmx.android.sdk.overlay;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f32047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f32048b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(boolean z10, j0 j0Var, jc.c cVar) {
        super(2, cVar);
        this.f32047a = z10;
        this.f32048b = j0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new e0(this.f32047a, this.f32048b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXLog.d("Updating forward navigation to (" + this.f32047a + ')');
        j0 j0Var = this.f32048b;
        j0Var.f32077e = false;
        u uVar = j0Var.f32073a;
        if (uVar != null) {
            boolean z10 = this.f32047a;
            com.hyprmx.android.databinding.a aVar = ((HyprMXBrowserActivity) uVar).f32024c;
            Intrinsics.checkNotNull(aVar);
            aVar.f31295b.f31299c.setEnabled(z10);
        }
        return kotlin.m.f77947a;
    }
}
