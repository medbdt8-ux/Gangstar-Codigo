package com.tapjoy;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f53531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitJSBridge f53532b;

    public t(TJAdUnitJSBridge tJAdUnitJSBridge, String str) {
        this.f53532b = tJAdUnitJSBridge;
        this.f53531a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53532b;
        TJSplitWebView tJSplitWebView = tJAdUnitJSBridge.f52978c;
        if (tJSplitWebView != null) {
            tJAdUnitJSBridge.invokeJSCallback(this.f53531a, tJSplitWebView.getLastUrl());
        } else {
            tJAdUnitJSBridge.invokeJSCallback(this.f53531a, JSONObject.NULL);
        }
    }
}
