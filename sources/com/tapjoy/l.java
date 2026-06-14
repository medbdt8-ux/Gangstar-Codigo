package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitActivity f53499a;

    public l(TJAdUnitActivity tJAdUnitActivity) {
        this.f53499a = tJAdUnitActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f53499a.f52972f.getCloseRequested()) {
            TapjoyLog.d("Did not receive callback from content. Closing ad.");
            this.f53499a.finish();
        }
    }
}
