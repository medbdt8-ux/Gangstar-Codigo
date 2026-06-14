package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;

/* JADX INFO: loaded from: classes7.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f39272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39273b = false;

    r(s sVar) {
        this.f39272a = sVar;
    }

    @JavascriptInterface
    public String getTokenForMessaging() {
        if (this.f39273b) {
            return "";
        }
        this.f39273b = true;
        return this.f39272a.b();
    }
}
