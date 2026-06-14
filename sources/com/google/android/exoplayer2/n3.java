package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f23315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f23316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AudioManager f23317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f23318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f23319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f23321h;

    public interface b {
        void onStreamTypeChanged(int i10);

        void onStreamVolumeChanged(int i10, boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = n3.this.f23315b;
            final n3 n3Var = n3.this;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.o3
                @Override // java.lang.Runnable
                public final void run() {
                    n3.b(n3Var);
                }
            });
        }
    }

    public n3(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f23314a = applicationContext;
        this.f23315b = handler;
        this.f23316c = bVar;
        AudioManager audioManager = (AudioManager) Assertions.checkStateNotNull((AudioManager) applicationContext.getSystemService("audio"));
        this.f23317d = audioManager;
        this.f23319f = 3;
        this.f23320g = d(audioManager, 3);
        this.f23321h = c(audioManager, this.f23319f);
        c cVar = new c();
        try {
            Util.registerReceiverNotExported(applicationContext, cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f23318e = cVar;
        } catch (RuntimeException e10) {
            Log.w("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(n3 n3Var) {
        n3Var.e();
    }

    private static boolean c(AudioManager audioManager, int i10) {
        return Util.f25287a >= 23 ? audioManager.isStreamMute(i10) : d(audioManager, i10) == 0;
    }

    private static int d(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            Log.w("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int iD = d(this.f23317d, this.f23319f);
        boolean zC = c(this.f23317d, this.f23319f);
        if (this.f23320g == iD && this.f23321h == zC) {
            return;
        }
        this.f23320g = iD;
        this.f23321h = zC;
        this.f23316c.onStreamVolumeChanged(iD, zC);
    }

    public void decreaseVolume() {
        if (this.f23320g <= getMinVolume()) {
            return;
        }
        this.f23317d.adjustStreamVolume(this.f23319f, -1, 1);
        e();
    }

    public int getMaxVolume() {
        return this.f23317d.getStreamMaxVolume(this.f23319f);
    }

    public int getMinVolume() {
        if (Util.f25287a >= 28) {
            return this.f23317d.getStreamMinVolume(this.f23319f);
        }
        return 0;
    }

    public int getVolume() {
        return this.f23320g;
    }

    public void increaseVolume() {
        if (this.f23320g >= getMaxVolume()) {
            return;
        }
        this.f23317d.adjustStreamVolume(this.f23319f, 1, 1);
        e();
    }

    public boolean isMuted() {
        return this.f23321h;
    }

    public void release() {
        c cVar = this.f23318e;
        if (cVar != null) {
            try {
                this.f23314a.unregisterReceiver(cVar);
            } catch (RuntimeException e10) {
                Log.w("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            this.f23318e = null;
        }
    }

    public void setMuted(boolean z10) {
        if (Util.f25287a >= 23) {
            this.f23317d.adjustStreamVolume(this.f23319f, z10 ? -100 : 100, 1);
        } else {
            this.f23317d.setStreamMute(this.f23319f, z10);
        }
        e();
    }

    public void setStreamType(int i10) {
        if (this.f23319f == i10) {
            return;
        }
        this.f23319f = i10;
        e();
        this.f23316c.onStreamTypeChanged(i10);
    }

    public void setVolume(int i10) {
        if (i10 < getMinVolume() || i10 > getMaxVolume()) {
            return;
        }
        this.f23317d.setStreamVolume(this.f23319f, i10, 1);
        e();
    }
}
