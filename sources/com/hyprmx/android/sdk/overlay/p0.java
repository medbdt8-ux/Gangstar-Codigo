package com.hyprmx.android.sdk.overlay;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class p0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f32100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f32101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32102c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(q0 q0Var, jc.c cVar) {
        super(cVar);
        this.f32101b = q0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f32100a = obj;
        this.f32102c |= Integer.MIN_VALUE;
        return this.f32101b.a(null, 0, 0, null, null, this);
    }
}
