package com.hyprmx.android.sdk.activity;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31401a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(HyprMXBaseViewController hyprMXBaseViewController, jc.c cVar) {
        super(2, cVar);
        this.f31401a = hyprMXBaseViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new j(this.f31401a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXLog.d("endOMSession");
        com.hyprmx.android.sdk.om.a aVar = this.f31401a.f31311f;
        if (aVar != null) {
            com.hyprmx.android.sdk.om.c cVar = aVar.f32015c;
            if (cVar != null) {
                com.iab.omid.library.jungroup.adsession.b bVar = cVar.f32021c;
                if (bVar != null) {
                    bVar.a();
                }
                cVar.f32021c = null;
            }
            aVar.f32015c = null;
        }
        return kotlin.m.f77947a;
    }
}
