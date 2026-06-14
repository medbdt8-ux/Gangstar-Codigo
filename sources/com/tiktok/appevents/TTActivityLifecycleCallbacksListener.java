package com.tiktok.appevents;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.iap.TTInAppPurchaseWrapper;
import com.tiktok.util.TTUtil;

/* JADX INFO: loaded from: classes8.dex */
class TTActivityLifecycleCallbacksListener extends TTLifeCycleCallbacksAdapter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f53584e = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TTAppEventLogger f53585a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f53587c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f53586b = System.currentTimeMillis();

    public TTActivityLifecycleCallbacksListener(TTAppEventLogger tTAppEventLogger) {
        this.f53585a = tTAppEventLogger;
    }

    private void a(long j10) {
        try {
            this.f53585a.monitorMetric(TJAdUnitConstants.String.BACKGROUND, TTUtil.getMetaWithTS(Long.valueOf(j10)).put("latency", System.currentTimeMillis() - j10), null);
        } catch (Exception unused) {
        }
    }

    private void b(long j10) {
        try {
            this.f53585a.monitorMetric("foreground", TTUtil.getMetaWithTS(Long.valueOf(j10)).put("latency", System.currentTimeMillis() - j10), null);
        } catch (Exception unused) {
        }
    }

    public static boolean isBackground() {
        return f53584e;
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter, androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        this.f53585a.H();
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter, androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        b(this.f53586b);
        this.f53587c = System.currentTimeMillis();
        this.f53585a.H();
        f53584e = true;
        if (TikTokBusinessSdk.enableAutoIapTrack()) {
            TTInAppPurchaseWrapper.startBillingClient();
        }
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter, androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        if (f53584e) {
            a(this.f53587c);
            this.f53586b = System.currentTimeMillis();
            this.f53585a.fetchGlobalConfig(0);
            this.f53585a.F();
            this.f53585a.f53612j.c();
        }
        f53584e = false;
    }

    @Override // com.tiktok.appevents.TTLifeCycleCallbacksAdapter, androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        this.f53585a.D();
        this.f53585a.E();
    }
}
