package com.iab.omid.library.jungroup.internal;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f33379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f33381c;

    public h(i iVar, WebView webView, String str) {
        this.f33381c = iVar;
        this.f33379a = webView;
        this.f33380b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f33381c;
        WebView webView = this.f33379a;
        String str = this.f33380b;
        iVar.getClass();
        i.a(webView, str);
    }
}
