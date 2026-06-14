package com.fyber.inneractive.sdk.activities;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InneractiveBaseActivity f15076a;

    public b(InneractiveBaseActivity inneractiveBaseActivity) {
        this.f15076a = inneractiveBaseActivity;
    }

    public final void onBackInvoked() {
        this.f15076a.onBackPressed();
    }
}
