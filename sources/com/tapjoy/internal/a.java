package com.tapjoy.internal;

import android.app.Application;
import com.tapjoy.TapjoyLog;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f53238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f53239b;

    public a(c cVar, CountDownLatch countDownLatch) {
        this.f53239b = cVar;
        this.f53238a = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f53239b.f53269a = (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
        } catch (Exception e10) {
            TapjoyLog.w(e10.getMessage());
        } finally {
            this.f53238a.countDown();
        }
    }
}
