package com.hyprmx.android.sdk.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class t extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f31737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31738c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x xVar, jc.c cVar) {
        super(cVar);
        this.f31737b = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31736a = obj;
        this.f31738c |= Integer.MIN_VALUE;
        return this.f31737b.c(this);
    }
}
