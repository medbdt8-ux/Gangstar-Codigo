package com.hyprmx.android.sdk.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f31727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f31729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar, jc.c cVar) {
        super(cVar);
        this.f31729c = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31728b = obj;
        this.f31730d |= Integer.MIN_VALUE;
        return this.f31729c.b(this);
    }
}
