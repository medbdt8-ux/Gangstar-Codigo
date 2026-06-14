package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class i extends BroadcastReceiver implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f9196h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Float f9197i = Float.valueOf(15.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f9198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f9200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f9201d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f9202e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9204g;

    public interface a {
        void a(int i10);
    }

    i(k kVar) {
        this.f9200c = kVar;
        Context contextO = k.o();
        this.f9199b = contextO;
        this.f9198a = (AudioManager) contextO.getSystemService("audio");
    }

    public static boolean a(int i10) {
        return i10 == 0 || i10 == 1;
    }

    private void d() {
        this.f9200c.O();
        if (o.a()) {
            this.f9200c.O().a("AudioSessionManager", "Observing ringer mode...");
        }
        this.f9204g = f9196h;
        this.f9199b.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    private void e() {
        this.f9200c.O();
        if (o.a()) {
            this.f9200c.O().a("AudioSessionManager", "Stopping observation of mute switch state...");
        }
        this.f9199b.unregisterReceiver(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public int c() {
        return this.f9198a.getRingerMode();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            b(this.f9198a.getRingerMode());
        }
    }

    private Float a() {
        if (this.f9198a == null) {
            return f9197i;
        }
        try {
            return Float.valueOf(r0.getStreamMaxVolume(3));
        } catch (Throwable th) {
            this.f9200c.O();
            if (o.a()) {
                this.f9200c.O().a("AudioSessionManager", "Unable to collect the maximum device volume", th);
            }
            return f9197i;
        }
    }

    public Float b() {
        if (this.f9198a == null) {
            return null;
        }
        try {
            return Float.valueOf(r0.getStreamVolume(3) / a().floatValue());
        } catch (Throwable th) {
            this.f9200c.O();
            if (o.a()) {
                this.f9200c.O().a("AudioSessionManager", "Unable to collect device volume", th);
            }
            return null;
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f9203f = true;
            this.f9204g = this.f9198a.getRingerMode();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.f9203f = false;
            if (this.f9204g != this.f9198a.getRingerMode()) {
                this.f9204g = f9196h;
                b(this.f9198a.getRingerMode());
            }
        }
    }

    public void b(a aVar) {
        synchronized (this.f9202e) {
            try {
                if (this.f9201d.contains(aVar)) {
                    this.f9201d.remove(aVar);
                    if (this.f9201d.isEmpty()) {
                        e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(a aVar) {
        synchronized (this.f9202e) {
            try {
                if (this.f9201d.contains(aVar)) {
                    return;
                }
                this.f9201d.add(aVar);
                if (this.f9201d.size() == 1) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b(final int i10) {
        if (this.f9203f) {
            return;
        }
        this.f9200c.O();
        if (o.a()) {
            this.f9200c.O().a("AudioSessionManager", "Ringer mode is " + i10);
        }
        synchronized (this.f9202e) {
            try {
                for (final a aVar : this.f9201d) {
                    AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.h0
                        @Override // java.lang.Runnable
                        public final void run() {
                            aVar.a(i10);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
