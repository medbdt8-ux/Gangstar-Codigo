package com.hyprmx.android.sdk.presentation;

import android.content.Intent;
import com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends SuspendLambda implements oc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f32191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32192b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, String str, jc.c cVar) {
        super(2, cVar);
        this.f32191a = jVar;
        this.f32192b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new g(this.f32191a, this.f32192b, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.s) obj, (jc.c) obj2)).invokeSuspend(kotlin.m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Intent intent = new Intent(this.f32191a.f32201c, (Class<?>) HyprMXNoOffersActivity.class);
        intent.setFlags(268435456);
        j jVar = this.f32191a;
        com.hyprmx.android.sdk.activity.a.f31353c = jVar.f32199a.a(jVar, com.hyprmx.android.sdk.api.data.r.a(this.f32192b));
        this.f32191a.f32201c.startActivity(intent);
        return kotlin.m.f77947a;
    }
}
