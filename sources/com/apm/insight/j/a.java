package com.apm.insight.j;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f6393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6394b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6395c;

    a(Handler handler, long j10) {
        this.f6393a = handler;
        this.f6395c = j10;
    }

    final void a() {
        this.f6393a.post(this);
    }

    final long b() {
        return this.f6395c;
    }

    final void a(long j10) {
        if (j10 > 0) {
            this.f6393a.postDelayed(this, j10);
        } else {
            this.f6393a.post(this);
        }
    }
}
