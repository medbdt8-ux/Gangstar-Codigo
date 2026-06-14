package com.ironsource;

import android.webkit.JavascriptInterface;

/* JADX INFO: renamed from: com.ironsource.j8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3550j8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C3601m8 f37443a;

    C3550j8(C3601m8 c3601m8) {
        this.f37443a = c3601m8;
    }

    @JavascriptInterface
    public void receiveMessageFromExternal(String str) {
        this.f37443a.handleMessageFromAd(str);
    }
}
