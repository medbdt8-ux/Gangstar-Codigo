package com.hyprmx.android.sdk.utility;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements ViewTreeObserver.OnWindowAttachListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f32256a;

    public j(k kVar) {
        this.f32256a = kVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowAttached() {
    }

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowDetached() {
        this.f32256a.f32260a = null;
    }
}
