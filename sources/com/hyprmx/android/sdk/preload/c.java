package com.hyprmx.android.sdk.preload;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends SuspendLambda implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f32170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32171b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f32170a = dVar;
        this.f32171b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new c(this.f32170a, this.f32171b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((s) obj, (jc.c) obj2)).invokeSuspend(m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        com.hyprmx.android.sdk.webview.d dVar = new com.hyprmx.android.sdk.webview.d(this.f32170a.f32173b, null, null, 30);
        dVar.a(this.f32171b, (String) null);
        this.f32170a.f32174c.put(this.f32171b, dVar);
        return m.f77947a;
    }
}
