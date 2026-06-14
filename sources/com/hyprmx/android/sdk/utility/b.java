package com.hyprmx.android.sdk.utility;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.webview.i f32221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32223c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(com.hyprmx.android.sdk.webview.i iVar, String str, String str2, jc.c cVar) {
        super(2, cVar);
        this.f32221a = iVar;
        this.f32222b = str;
        this.f32223c = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new b(this.f32221a, this.f32222b, this.f32223c, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        ((com.hyprmx.android.sdk.webview.d) this.f32221a).a("window.dispatchEvent(new CustomEvent('" + this.f32222b + "', { detail: '" + this.f32223c + "' }));");
        return kotlin.m.f77947a;
    }
}
