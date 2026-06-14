package com.hyprmx.android.sdk.activity;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HyprMXBaseViewController f31391a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(HyprMXBaseViewController hyprMXBaseViewController, jc.c cVar) {
        super(2, cVar);
        this.f31391a = hyprMXBaseViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new g(this.f31391a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXBaseViewController hyprMXBaseViewController = this.f31391a;
        hyprMXBaseViewController.f31318m.c();
        hyprMXBaseViewController.f31324s = true;
        com.hyprmx.android.sdk.om.a aVar = hyprMXBaseViewController.f31311f;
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
        hyprMXBaseViewController.f31306a.finish();
        return kotlin.m.f77947a;
    }
}
