package com.hyprmx.android.sdk.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class w extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f31746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f31748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31749d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, jc.c cVar) {
        super(cVar);
        this.f31748c = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31747b = obj;
        this.f31749d |= Integer.MIN_VALUE;
        return this.f31748c.a((String) null, 0L, this);
    }
}
