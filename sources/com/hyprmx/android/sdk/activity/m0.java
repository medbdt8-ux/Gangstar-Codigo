package com.hyprmx.android.sdk.activity;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes7.dex */
public final class m0 implements ViewTreeObserver.OnWindowAttachListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f31421a;

    public m0(n0 n0Var) {
        this.f31421a = n0Var;
    }

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowAttached() {
    }

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowDetached() {
        this.f31421a.f31424a = null;
    }
}
