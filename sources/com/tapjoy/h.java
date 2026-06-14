package com.tapjoy;

import android.graphics.Color;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f53218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJTaskHandler f53219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f53220c;

    public h(k kVar, String str, TJTaskHandler tJTaskHandler) {
        this.f53220c = kVar;
        this.f53218a = str;
        this.f53219b = tJTaskHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            TapjoyLog.d("setBackgroundColor: " + this.f53218a);
            this.f53220c.f53497a.f52959d.setBackgroundColor(Color.parseColor(this.f53218a));
            this.f53219b.onComplete(Boolean.TRUE);
        } catch (Exception unused) {
            TapjoyLog.d("Error setting background color. backgroundView: " + this.f53220c.f53497a.f52959d + ", hexColor: " + this.f53218a);
            this.f53219b.onComplete(Boolean.FALSE);
        }
    }
}
