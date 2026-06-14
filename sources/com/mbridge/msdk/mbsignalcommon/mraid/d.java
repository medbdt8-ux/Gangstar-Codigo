package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static double f43639f = -1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f43640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AudioManager f43641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f43642c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f43643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f43644e;

    private static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<d> f43645a;

        public a(d dVar) {
            this.f43645a = new WeakReference<>(dVar);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            d dVar;
            b bVarB;
            if (!"android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) || intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) != 3 || (dVar = this.f43645a.get()) == null || (bVarB = dVar.b()) == null) {
                return;
            }
            double dA = dVar.a();
            if (dA >= 0.0d) {
                bVarB.a(dA);
            }
        }
    }

    public interface b {
        void a(double d10);
    }

    public d(Context context) {
        this.f43640a = context;
        this.f43641b = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public double a() {
        AudioManager audioManager = this.f43641b;
        int streamMaxVolume = audioManager != null ? audioManager.getStreamMaxVolume(3) : -1;
        AudioManager audioManager2 = this.f43641b;
        double streamVolume = (((double) (audioManager2 != null ? audioManager2.getStreamVolume(3) : -1)) * 100.0d) / ((double) streamMaxVolume);
        f43639f = streamVolume;
        return streamVolume;
    }

    public b b() {
        return this.f43643d;
    }

    public void c() {
        if (this.f43640a != null) {
            this.f43644e = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            this.f43640a.registerReceiver(this.f43644e, intentFilter);
            this.f43642c = true;
        }
    }

    public void d() {
        Context context;
        if (!this.f43642c || (context = this.f43640a) == null) {
            return;
        }
        try {
            context.unregisterReceiver(this.f43644e);
            this.f43643d = null;
            this.f43642c = false;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void a(b bVar) {
        this.f43643d = bVar;
    }
}
