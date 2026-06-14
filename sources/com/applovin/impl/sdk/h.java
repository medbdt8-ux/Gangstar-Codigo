package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.applovin.impl.n7;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.x4;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public class h implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f9177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f9178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f9179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f9180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicLong f9181e = new AtomicLong(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f9182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f9183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f9184h;

    private enum b {
        INELIGIBLE,
        IDLE,
        MONITORING
    }

    private class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (h.this.f9178b.get() != b.MONITORING) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - h.this.f9181e.get();
            if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= h.this.f9182f) {
                h.this.f9180d.postDelayed(this, h.this.f9184h);
                return;
            }
            h.this.f9178b.set(b.INELIGIBLE);
            AppLovinBroadcastManager.unregisterReceiver(h.this);
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            if (stackTrace.length > 0) {
                StackTraceElement stackTraceElement = stackTrace[0];
                str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            } else {
                str = "None";
            }
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - k.n());
            HashMap map = new HashMap(3);
            map.put("top_main_method", str);
            map.put("source", h.this.f9177a.z0() ? "non_first_session" : "first_session");
            map.put("details", "seconds_since_app_launch=" + seconds);
            h.this.f9177a.D().d(com.applovin.impl.d2.F0, map);
        }
    }

    private class d implements Runnable {
        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.f9178b.get() != b.MONITORING) {
                return;
            }
            h.this.f9181e.set(System.currentTimeMillis());
            h.this.f9179c.postDelayed(this, h.this.f9183g);
        }
    }

    public h(k kVar) {
        this.f9177a = kVar;
        this.f9178b = new AtomicReference(!n7.c(kVar) ? b.IDLE : b.INELIGIBLE);
        this.f9179c = new Handler(k.o().getMainLooper());
        HandlerThread handlerThread = new HandlerThread("AppLovinSdk:anr_detector");
        handlerThread.start();
        this.f9180d = new Handler(handlerThread.getLooper());
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            b();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            c();
        }
    }

    private void b() {
        if (androidx.compose.animation.core.a.a(this.f9178b, b.MONITORING, b.IDLE)) {
            this.f9179c.removeCallbacksAndMessages(null);
            this.f9180d.removeCallbacksAndMessages(null);
        }
    }

    private void c() {
        if (!(((Boolean) this.f9177a.a(x4.f9846f6)).booleanValue() && this.f9177a.m0().getCurrentApplicationState() == SessionTracker.e.PAUSED) && androidx.compose.animation.core.a.a(this.f9178b, b.IDLE, b.MONITORING)) {
            this.f9179c.post(new d());
            this.f9180d.postDelayed(new c(), this.f9184h / 2);
        }
    }

    private void d() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f9182f = ((Long) this.f9177a.a(x4.f9819c6)).longValue();
        this.f9183g = ((Long) this.f9177a.a(x4.f9828d6)).longValue();
        this.f9184h = ((Long) this.f9177a.a(x4.f9837e6)).longValue();
        if (((Boolean) this.f9177a.a(x4.f9846f6)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
        }
    }

    public void a() {
        if (this.f9178b.get() == b.INELIGIBLE) {
            return;
        }
        if (!((Boolean) this.f9177a.a(x4.f9810b6)).booleanValue()) {
            b();
        } else {
            d();
            c();
        }
    }
}
