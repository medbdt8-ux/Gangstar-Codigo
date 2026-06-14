package com.hyprmx.android.sdk.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class z0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d1 f31776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1 f31778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(d1 d1Var, jc.c cVar) {
        super(cVar);
        this.f31778c = d1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31777b = obj;
        this.f31779d |= Integer.MIN_VALUE;
        return this.f31778c.a(this);
    }
}
