package com.hyprmx.android.sdk.placement;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f32121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f32122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32123c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, jc.c cVar) {
        super(cVar);
        this.f32122b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f32121a = obj;
        this.f32123c |= Integer.MIN_VALUE;
        return this.f32122b.a((String) null, this);
    }
}
