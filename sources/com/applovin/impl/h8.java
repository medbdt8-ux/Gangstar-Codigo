package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
public class h8 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f7528f = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f7530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f7531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f7532d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Timer f7533e;

    class a extends TimerTask {

        /* JADX INFO: renamed from: com.applovin.impl.h8$a$a, reason: collision with other inner class name */
        class C0138a implements AppLovinBroadcastManager.Receiver {
            C0138a() {
            }

            @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
            public void onReceive(Intent intent, Map map) {
                AppLovinBroadcastManager.unregisterReceiver(this);
                h8.this.c();
            }
        }

        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (!h8.this.f7530b.m0().isApplicationPaused() || h8.this.f7529a) {
                h8.this.c();
            } else {
                AppLovinBroadcastManager.registerReceiver(new C0138a(), new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
            }
        }
    }

    private h8(long j10, boolean z10, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        Timer timer = new Timer();
        this.f7533e = timer;
        if (j10 < 0) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Invalid timer length: " + j10);
        }
        if (kVar == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Sdk is null");
        }
        if (runnable == null) {
            throw new IllegalArgumentException("Cannot create wall clock timer. Runnable is null.");
        }
        this.f7529a = z10;
        this.f7530b = kVar;
        this.f7531c = runnable;
        f7528f.add(this);
        timer.schedule(b(), j10);
    }

    public static h8 a(long j10, boolean z10, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return new h8(j10, z10, kVar, runnable);
    }

    private TimerTask b() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Runnable runnable = this.f7531c;
        if (runnable != null) {
            runnable.run();
            a();
        }
    }

    public void a() {
        synchronized (this.f7532d) {
            this.f7533e.cancel();
            this.f7531c = null;
            f7528f.remove(this);
        }
    }
}
