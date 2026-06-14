package com.hyprmx.android.sdk.placement;

import com.hyprmx.android.sdk.utility.HyprMXLog;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f32124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f32125b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, h hVar, jc.c cVar) {
        super(2, cVar);
        this.f32124a = str;
        this.f32125b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new f(this.f32124a, this.f32125b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        HyprMXLog.d("onAdCleared - " + this.f32124a);
        Intrinsics.checkNotNull(this.f32125b.a(this.f32124a), "null cannot be cast to non-null type com.hyprmx.android.sdk.placement.PlacementImpl");
        return kotlin.m.f77947a;
    }
}
