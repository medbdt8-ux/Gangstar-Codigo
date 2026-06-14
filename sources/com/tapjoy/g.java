package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f53215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f53216b;

    public g(k kVar, float f10) {
        this.f53216b = kVar;
        this.f53215a = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJWebView tJWebView = this.f53216b.f53497a.f52960e;
        if (tJWebView == null || tJWebView.getSettings() == null) {
            return;
        }
        this.f53216b.f53497a.f52960e.getSettings().setTextZoom((int) (this.f53215a * 100.0f));
    }
}
