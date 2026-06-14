package com.hyprmx.android.sdk.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f31732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31733c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(x xVar, jc.c cVar) {
        super(cVar);
        this.f31732b = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31731a = obj;
        this.f31733c |= Integer.MIN_VALUE;
        return this.f31732b.b(null, this);
    }
}
