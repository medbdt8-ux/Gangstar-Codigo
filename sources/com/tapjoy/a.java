package com.tapjoy;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f53197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJActivity f53198b;

    public a(TJActivity tJActivity, boolean z10) {
        this.f53198b = tJActivity;
        this.f53197a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f53197a) {
            this.f53198b.f52955d.setVisibility(0);
        } else {
            this.f53198b.f52955d.setVisibility(4);
        }
    }
}
