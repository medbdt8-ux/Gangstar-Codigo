package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.g7;
import com.applovin.impl.r3;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class f implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g7 f9141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9142b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f9143c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f9145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WeakReference f9146f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f9147g;

    public interface a {
        void onAdRefresh();
    }

    public f(k kVar, a aVar) {
        this.f9146f = new WeakReference(aVar);
        this.f9145e = kVar;
    }

    private void e() {
        if (((Boolean) this.f9145e.a(r3.D7)).booleanValue()) {
            k();
        }
    }

    private void f() {
        if (((Boolean) this.f9145e.a(r3.D7)).booleanValue()) {
            synchronized (this.f9142b) {
                try {
                    if (this.f9144d) {
                        this.f9145e.O();
                        if (o.a()) {
                            this.f9145e.O().a("AdRefreshManager", "Fullscreen ad dismissed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                        }
                    } else if (this.f9145e.m0().isApplicationPaused()) {
                        this.f9145e.O();
                        if (o.a()) {
                            this.f9145e.O().a("AdRefreshManager", "Waiting for the application to enter foreground to resume the timer.");
                        }
                    } else {
                        g7 g7Var = this.f9141a;
                        if (g7Var != null) {
                            g7Var.e();
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        l();
        a aVar = (a) this.f9146f.get();
        if (aVar != null) {
            aVar.onAdRefresh();
        }
    }

    private void k() {
        synchronized (this.f9142b) {
            try {
                g7 g7Var = this.f9141a;
                if (g7Var != null) {
                    g7Var.d();
                } else {
                    this.f9145e.O();
                    if (o.a()) {
                        this.f9145e.O().a("AdRefreshManager", "An ad load is in progress. Will pause refresh once the ad finishes loading.");
                    }
                    this.f9143c.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        synchronized (this.f9142b) {
            try {
                this.f9141a = null;
                if (!((Boolean) this.f9145e.a(r3.E7)).booleanValue()) {
                    AppLovinBroadcastManager.unregisterReceiver(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void n() {
        synchronized (this.f9142b) {
            try {
                g7 g7Var = this.f9141a;
                if (g7Var != null) {
                    g7Var.e();
                } else {
                    this.f9143c.set(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long b() {
        long jC;
        synchronized (this.f9142b) {
            try {
                g7 g7Var = this.f9141a;
                jC = g7Var != null ? g7Var.c() : -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jC;
    }

    public void c() {
        if (((Boolean) this.f9145e.a(r3.C7)).booleanValue()) {
            k();
        }
    }

    public void d() {
        boolean z10;
        a aVar;
        if (((Boolean) this.f9145e.a(r3.C7)).booleanValue()) {
            synchronized (this.f9142b) {
                try {
                    if (this.f9144d) {
                        this.f9145e.O();
                        if (o.a()) {
                            this.f9145e.O().a("AdRefreshManager", "Application resumed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                        }
                        return;
                    }
                    if (this.f9145e.H().d()) {
                        this.f9145e.O();
                        if (o.a()) {
                            this.f9145e.O().a("AdRefreshManager", "Waiting for the full screen ad to be dismissed to resume the timer.");
                        }
                        return;
                    }
                    if (this.f9141a != null) {
                        long jB = this.f9147g - b();
                        long jLongValue = ((Long) this.f9145e.a(r3.B7)).longValue();
                        if (jLongValue < 0 || jB <= jLongValue) {
                            this.f9141a.e();
                            z10 = false;
                        } else {
                            a();
                            z10 = true;
                        }
                    } else {
                        z10 = false;
                    }
                    if (!z10 || (aVar = (a) this.f9146f.get()) == null) {
                        return;
                    }
                    aVar.onAdRefresh();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean g() {
        return this.f9144d;
    }

    public boolean h() {
        boolean z10;
        synchronized (this.f9142b) {
            z10 = this.f9141a != null;
        }
        return z10;
    }

    public void j() {
        synchronized (this.f9142b) {
            k();
            this.f9144d = true;
        }
    }

    public void m() {
        synchronized (this.f9142b) {
            n();
            this.f9144d = false;
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            c();
            return;
        }
        if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            d();
        } else if ("com.applovin.fullscreen_ad_displayed".equals(action)) {
            e();
        } else if ("com.applovin.fullscreen_ad_hidden".equals(action)) {
            f();
        }
    }

    public void a(long j10) {
        synchronized (this.f9142b) {
            try {
                a();
                this.f9147g = j10;
                this.f9141a = g7.a(j10, this.f9145e, new Runnable() { // from class: com.applovin.impl.sdk.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f9173a.i();
                    }
                });
                if (!((Boolean) this.f9145e.a(r3.E7)).booleanValue()) {
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_displayed"));
                    AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_hidden"));
                }
                if (((Boolean) this.f9145e.a(r3.D7)).booleanValue() && (this.f9145e.H().d() || this.f9145e.m0().isApplicationPaused())) {
                    this.f9141a.d();
                }
                if (this.f9143c.compareAndSet(true, false) && ((Boolean) this.f9145e.a(r3.F7)).booleanValue()) {
                    this.f9145e.O();
                    if (o.a()) {
                        this.f9145e.O().a("AdRefreshManager", "Pausing refresh for a previous request.");
                    }
                    this.f9141a.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a() {
        synchronized (this.f9142b) {
            try {
                g7 g7Var = this.f9141a;
                if (g7Var != null) {
                    g7Var.a();
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
