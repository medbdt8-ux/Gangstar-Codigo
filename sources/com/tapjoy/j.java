package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f53494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f53495b;

    public j(k kVar, boolean z10) {
        this.f53495b = kVar;
        this.f53494a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TJAdUnitActivity tJAdUnitActivity = this.f53495b.f53497a.f52957b;
        if (tJAdUnitActivity != null) {
            tJAdUnitActivity.setCloseButtonClickable(this.f53494a);
        } else {
            TapjoyLog.d("Cannot setCloseButtonClickable -- TJAdUnitActivity is null");
        }
    }
}
