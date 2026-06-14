package com.hyprmx.android.sdk.bidding;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f31630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31631c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, jc.c cVar) {
        super(cVar);
        this.f31630b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31629a = obj;
        this.f31631c |= Integer.MIN_VALUE;
        return this.f31630b.a(null, null, this);
    }
}
