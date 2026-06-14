package com.hyprmx.android.sdk.initialization;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f31943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31944c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(u uVar, jc.c cVar) {
        super(cVar);
        this.f31943b = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31942a = obj;
        this.f31944c |= Integer.MIN_VALUE;
        return this.f31943b.a((String) null, 0L, this);
    }
}
