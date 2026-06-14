package com.iab.omid.library.jungroup.publisher;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView f33399a;

    public e(f fVar) {
        this.f33399a = fVar.f33400f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33399a.destroy();
    }
}
