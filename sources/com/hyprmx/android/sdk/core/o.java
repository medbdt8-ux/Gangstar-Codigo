package com.hyprmx.android.sdk.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f31713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f31714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f31715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f31716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f31717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31718f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(x xVar, jc.c cVar) {
        super(cVar);
        this.f31717e = xVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31716d = obj;
        this.f31718f |= Integer.MIN_VALUE;
        return this.f31717e.a((String) null, this);
    }
}
