package com.hyprmx.android.sdk.initialization;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class s extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f31951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31952c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar, jc.c cVar) {
        super(cVar);
        this.f31951b = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31950a = obj;
        this.f31952c |= Integer.MIN_VALUE;
        return this.f31951b.a(0L, null, null, this);
    }
}
