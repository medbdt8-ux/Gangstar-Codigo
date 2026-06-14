package com.hyprmx.android.sdk.preferences;

import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.m;
import kotlinx.coroutines.s;
import oc.p;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends SuspendLambda implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f32158a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, jc.c cVar) {
        super(2, cVar);
        this.f32158a = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c create(Object obj, jc.c cVar) {
        return new c(this.f32158a, cVar);
    }

    @Override // oc.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((s) obj, (jc.c) obj2)).invokeSuspend(m.f77947a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.f32158a.a().registerOnSharedPreferenceChangeListener(this.f32158a);
        return m.f77947a;
    }
}
