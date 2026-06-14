package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f53226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f53227b;

    public i(k kVar, boolean z10) {
        this.f53227b = kVar;
        this.f53226a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJAdUnitActivity tJAdUnitActivity = this.f53227b.f53497a.f52957b;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.setCloseButtonVisibility(this.f53226a);
        } else {
            TapjoyLog.d("Cannot setCloseButtonVisible -- TJAdUnitActivity is null");
        }
    }
}
