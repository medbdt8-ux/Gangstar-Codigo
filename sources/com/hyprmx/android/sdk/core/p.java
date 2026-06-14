package com.hyprmx.android.sdk.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f31723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f31725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31726d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(x xVar, jc.c cVar) {
        super(cVar);
        this.f31725c = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31724b = obj;
        this.f31726d |= Integer.MIN_VALUE;
        return this.f31725c.a(this);
    }
}
