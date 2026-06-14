package com.hyprmx.android.sdk.overlay;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f32052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f32053b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(j0 j0Var, String str, jc.c cVar) {
        super(2, cVar);
        this.f32052a = str;
        this.f32053b = j0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new f0(this.f32053b, this.f32052a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f0) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXLog.d("Updating title to (" + this.f32052a + ')');
        j0 j0Var = this.f32053b;
        j0Var.f32077e = false;
        u uVar = j0Var.f32073a;
        if (uVar != null) {
            String title = this.f32052a;
            Intrinsics.checkNotNullParameter(title, "title");
            com.hyprmx.android.databinding.a aVar = ((HyprMXBrowserActivity) uVar).f32024c;
            Intrinsics.checkNotNull(aVar);
            aVar.f31296c.f31301b.setText(title);
        }
        return kotlin.m.f77947a;
    }
}
