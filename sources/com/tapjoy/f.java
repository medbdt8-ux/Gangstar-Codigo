package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJTaskHandler f53212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f53213b;

    public f(k kVar, TJTaskHandler tJTaskHandler) {
        this.f53213b = kVar;
        this.f53212a = tJTaskHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            TJWebView tJWebView = this.f53213b.f53497a.f52960e;
            if (tJWebView == null || tJWebView.getSettings() == null) {
                this.f53212a.onComplete(Float.valueOf(1.0f));
            } else {
                this.f53212a.onComplete(Float.valueOf(this.f53213b.f53497a.f52960e.getSettings().getTextZoom() / 100.0f));
            }
        } catch (Exception e10) {
            TapjoyLog.d("Error getting text zoom: " + e10.getMessage());
            this.f53212a.onComplete(Float.valueOf(1.0f));
        }
    }
}
