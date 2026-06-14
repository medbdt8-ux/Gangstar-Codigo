package com.hyprmx.android.sdk.activity;

import android.view.ViewGroup;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class q0 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HyprMXWebTrafficViewController f31434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup.LayoutParams f31435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f31436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HyprMXWebTrafficViewController f31437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31438e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(HyprMXWebTrafficViewController hyprMXWebTrafficViewController, jc.c cVar) {
        super(cVar);
        this.f31437d = hyprMXWebTrafficViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31436c = obj;
        this.f31438e |= Integer.MIN_VALUE;
        return HyprMXWebTrafficViewController.a(this.f31437d, this);
    }
}
