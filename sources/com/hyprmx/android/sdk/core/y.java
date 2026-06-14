package com.hyprmx.android.sdk.core;

import android.content.Context;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class y extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f31762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f31763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f31764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f31765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f31766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(c0 c0Var, jc.c cVar) {
        super(cVar);
        this.f31766e = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31765d = obj;
        this.f31767f |= Integer.MIN_VALUE;
        return this.f31766e.a(null, null, this);
    }
}
