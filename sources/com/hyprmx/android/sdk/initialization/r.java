package com.hyprmx.android.sdk.initialization;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class r extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f31945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.hyprmx.android.sdk.core.x f31946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f31947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f31948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31949e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, jc.c cVar) {
        super(cVar);
        this.f31948d = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31947c = obj;
        this.f31949e |= Integer.MIN_VALUE;
        return this.f31948d.a(null, this);
    }
}
