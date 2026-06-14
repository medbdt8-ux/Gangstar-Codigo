package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import com.applovin.impl.n7;
import com.applovin.impl.x4;
import com.ironsource.C3411b4;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public class SessionTracker {
    public static final String ACTION_APPLICATION_PAUSED = "com.applovin.application_paused";
    public static final String ACTION_APPLICATION_RESUMED = "com.applovin.application_resumed";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final k f9018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9019b = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f9020c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f9021d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicInteger f9022e = new AtomicInteger();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicLong f9023f = new AtomicLong();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicLong f9024g = new AtomicLong();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicLong f9025h = new AtomicLong();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Date f9026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Date f9027j;

    class a extends com.applovin.impl.b {
        a() {
        }

        @Override // com.applovin.impl.b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            SessionTracker.this.b();
        }
    }

    class b implements ComponentCallbacks2 {
        b() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            SessionTracker.this.f9022e.set(i10);
            if (i10 == 20) {
                SessionTracker.this.a();
            }
        }
    }

    class c extends BroadcastReceiver {
        c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.USER_PRESENT".equals(action)) {
                if (n7.h()) {
                    SessionTracker.this.b();
                }
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                SessionTracker.this.a();
            }
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9031a;

        static {
            int[] iArr = new int[e.values().length];
            f9031a = iArr;
            try {
                iArr[e.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9031a[e.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9031a[e.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum e {
        STARTED(C3411b4.i.f36649d0),
        PAUSED(C3411b4.i.f36651e0),
        RESUMED("resumed");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9036a;

        e(String str) {
            this.f9036a = str;
        }

        public String b() {
            return this.f9036a;
        }
    }

    SessionTracker(k kVar) {
        this.f9018a = kVar;
        Application application = (Application) k.o();
        application.registerActivityLifecycleCallbacks(new a());
        application.registerComponentCallbacks(new b());
        IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        application.registerReceiver(new c(), intentFilter);
    }

    private void d() {
        this.f9018a.O();
        if (o.a()) {
            this.f9018a.O().a("SessionTracker", "Application Resumed");
        }
        this.f9024g.set(System.currentTimeMillis());
        this.f9025h.addAndGet(this.f9024g.get() - this.f9023f.get());
        boolean zBooleanValue = ((Boolean) this.f9018a.a(x4.f9970u3)).booleanValue();
        long jLongValue = ((Long) this.f9018a.a(x4.f9978v3)).longValue();
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_RESUMED), null);
        if (this.f9020c.getAndSet(false)) {
            return;
        }
        long millis = TimeUnit.MINUTES.toMillis(jLongValue);
        if (this.f9027j == null || System.currentTimeMillis() - this.f9027j.getTime() >= millis) {
            this.f9018a.F().trackEvent("resumed");
            if (zBooleanValue) {
                this.f9027j = new Date();
            }
        }
        if (zBooleanValue) {
            return;
        }
        this.f9027j = new Date();
    }

    public long getAppEnteredBackgroundTimeMillis() {
        return this.f9023f.get();
    }

    public long getAppEnteredForegroundTimeMillis() {
        return this.f9024g.get();
    }

    public e getCurrentApplicationState() {
        return this.f9021d.get() ? e.PAUSED : this.f9023f.get() != 0 ? e.RESUMED : e.STARTED;
    }

    public long getCurrentApplicationStateDurationMillis() {
        long jN;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i10 = d.f9031a[getCurrentApplicationState().ordinal()];
        if (i10 == 1) {
            jN = k.n();
        } else if (i10 == 2) {
            jN = this.f9023f.get();
        } else {
            if (i10 != 3) {
                return -1L;
            }
            jN = this.f9024g.get();
        }
        return jCurrentTimeMillis - jN;
    }

    public int getLastTrimMemoryLevel() {
        return this.f9022e.get();
    }

    public String getSessionId() {
        return this.f9019b;
    }

    public long getTotalBackgroundDurationMillis() {
        return getCurrentApplicationState() == e.PAUSED ? this.f9025h.get() + getCurrentApplicationStateDurationMillis() : this.f9025h.get();
    }

    public boolean isApplicationPaused() {
        return this.f9021d.get();
    }

    public void pauseForClick() {
        this.f9020c.set(true);
    }

    public void resumeForClick() {
        this.f9020c.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.f9021d.compareAndSet(false, true)) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f9021d.compareAndSet(true, false)) {
            d();
        }
    }

    private void c() {
        this.f9018a.O();
        if (o.a()) {
            this.f9018a.O().a("SessionTracker", "Application Paused");
        }
        this.f9023f.set(System.currentTimeMillis());
        AppLovinBroadcastManager.sendBroadcastSync(new Intent(ACTION_APPLICATION_PAUSED), null);
        if (this.f9020c.get()) {
            return;
        }
        boolean zBooleanValue = ((Boolean) this.f9018a.a(x4.f9970u3)).booleanValue();
        long millis = TimeUnit.MINUTES.toMillis(((Long) this.f9018a.a(x4.f9986w3)).longValue());
        if (this.f9026i == null || System.currentTimeMillis() - this.f9026i.getTime() >= millis) {
            this.f9018a.F().trackEvent(C3411b4.i.f36651e0);
            if (zBooleanValue) {
                this.f9026i = new Date();
            }
        }
        if (zBooleanValue) {
            return;
        }
        this.f9026i = new Date();
    }
}
