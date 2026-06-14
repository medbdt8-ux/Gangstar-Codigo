package com.hyprmx.android.sdk.initialization;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.hyprmx.android.sdk.core.x f31937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.hyprmx.android.sdk.core.x f31938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f31939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f31940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31941e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u uVar, jc.c cVar) {
        super(cVar);
        this.f31940d = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31939c = obj;
        this.f31941e |= Integer.MIN_VALUE;
        return this.f31940d.a((com.hyprmx.android.sdk.core.x) null, (String) null, this);
    }
}
