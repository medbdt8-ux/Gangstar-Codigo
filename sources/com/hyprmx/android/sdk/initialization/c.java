package com.hyprmx.android.sdk.initialization;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f31924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31925b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f31924a = dVar;
        this.f31925b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new c(this.f31924a, this.f31925b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        g gVar = this.f31924a.f31930e;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("initializationDelegator");
            gVar = null;
        }
        String sharingEndpoint = this.f31925b;
        com.hyprmx.android.sdk.core.x xVar = (com.hyprmx.android.sdk.core.x) gVar;
        xVar.getClass();
        Intrinsics.checkNotNullParameter(sharingEndpoint, "sharingEndpoint");
        BuildersKt__Builders_commonKt.launch$default(xVar, null, null, new com.hyprmx.android.sdk.core.s(xVar, sharingEndpoint, null), 3, null);
        return kotlin.m.f77947a;
    }
}
