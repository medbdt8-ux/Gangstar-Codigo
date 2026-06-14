package com.hyprmx.android.sdk.core;

import android.webkit.URLUtil;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class s extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f31734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31735b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f31734a = xVar;
        this.f31735b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new s(this.f31734a, this.f31735b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        com.hyprmx.android.sdk.analytics.c cVarF = this.f31734a.f31753a.f();
        String completionEndpoint = this.f31735b;
        com.hyprmx.android.sdk.analytics.b bVar = (com.hyprmx.android.sdk.analytics.b) cVarF;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(completionEndpoint, "sharingEndpoint");
        Intrinsics.checkNotNullParameter(completionEndpoint, "<this>");
        if (!URLUtil.isValidUrl(completionEndpoint)) {
            Intrinsics.checkNotNullParameter(completionEndpoint, "completionEndpoint");
            bVar.f31476a.a(com.hyprmx.android.sdk.utility.t.HYPRErrorInvalidEndpoint, "Invalid Endpoint: ".concat(completionEndpoint), 4);
        }
        return kotlin.m.f77947a;
    }
}
