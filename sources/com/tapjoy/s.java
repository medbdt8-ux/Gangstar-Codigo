package com.tapjoy;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f53529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitJSBridge f53530b;

    public s(TJAdUnitJSBridge tJAdUnitJSBridge, String str) {
        this.f53530b = tJAdUnitJSBridge;
        this.f53529a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJAdUnitJSBridge tJAdUnitJSBridge = this.f53530b;
        if (tJAdUnitJSBridge.f52978c == null) {
            String str = this.f53529a;
            if (str != null) {
                tJAdUnitJSBridge.invokeJSCallback(str, Boolean.FALSE);
                return;
            }
            return;
        }
        String str2 = this.f53529a;
        if (str2 != null) {
            tJAdUnitJSBridge.invokeJSCallback(str2, Boolean.TRUE);
        }
        TJAdUnitJSBridge tJAdUnitJSBridge2 = this.f53530b;
        String str3 = tJAdUnitJSBridge2.splitWebViewCallbackID;
        if (str3 != null) {
            tJAdUnitJSBridge2.invokeJSCallback(str3, Boolean.TRUE);
            this.f53530b.splitWebViewCallbackID = null;
        }
        ((ViewGroup) this.f53530b.f52978c.getParent()).removeView(this.f53530b.f52978c);
        this.f53530b.f52978c = null;
    }
}
