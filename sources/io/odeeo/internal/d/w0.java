package io.odeeo.internal.d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f71337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f71338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f71339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioManager f71340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public c f71341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f71342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f71343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f71344h;

    public interface b {
        void onStreamTypeChanged(int i10);

        void onStreamVolumeChanged(int i10, boolean z10);
    }

    public final class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = w0.this.f71338b;
            final w0 w0Var = w0.this;
            handler.post(new Runnable() { // from class: za.q1
                @Override // java.lang.Runnable
                public final void run() {
                    w0Var.a();
                }
            });
        }
    }

    public w0(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f71337a = applicationContext;
        this.f71338b = handler;
        this.f71339c = bVar;
        AudioManager audioManager = (AudioManager) io.odeeo.internal.s0.a.checkStateNotNull((AudioManager) applicationContext.getSystemService("audio"));
        this.f71340d = audioManager;
        this.f71342f = 3;
        this.f71343g = b(audioManager, 3);
        this.f71344h = a(audioManager, this.f71342f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f71341e = cVar;
        } catch (RuntimeException e10) {
            io.odeeo.internal.s0.p.w("StreamVolumeManager", "Error registering stream volume receiver", e10);
        }
    }

    public void decreaseVolume() {
        if (this.f71343g <= getMinVolume()) {
            return;
        }
        this.f71340d.adjustStreamVolume(this.f71342f, -1, 1);
        a();
    }

    public int getMaxVolume() {
        return this.f71340d.getStreamMaxVolume(this.f71342f);
    }

    public int getMinVolume() {
        if (io.odeeo.internal.s0.g0.f74881a >= 28) {
            return this.f71340d.getStreamMinVolume(this.f71342f);
        }
        return 0;
    }

    public int getVolume() {
        return this.f71343g;
    }

    public void increaseVolume() {
        if (this.f71343g >= getMaxVolume()) {
            return;
        }
        this.f71340d.adjustStreamVolume(this.f71342f, 1, 1);
        a();
    }

    public boolean isMuted() {
        return this.f71344h;
    }

    public void release() {
        c cVar = this.f71341e;
        if (cVar != null) {
            try {
                this.f71337a.unregisterReceiver(cVar);
            } catch (RuntimeException e10) {
                io.odeeo.internal.s0.p.w("StreamVolumeManager", "Error unregistering stream volume receiver", e10);
            }
            this.f71341e = null;
        }
    }

    public void setMuted(boolean z10) {
        if (io.odeeo.internal.s0.g0.f74881a >= 23) {
            this.f71340d.adjustStreamVolume(this.f71342f, z10 ? -100 : 100, 1);
        } else {
            this.f71340d.setStreamMute(this.f71342f, z10);
        }
        a();
    }

    public void setStreamType(int i10) {
        if (this.f71342f == i10) {
            return;
        }
        this.f71342f = i10;
        a();
        this.f71339c.onStreamTypeChanged(i10);
    }

    public void setVolume(int i10) {
        if (i10 < getMinVolume() || i10 > getMaxVolume()) {
            return;
        }
        this.f71340d.setStreamVolume(this.f71342f, i10, 1);
        a();
    }

    public static int b(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            io.odeeo.internal.s0.p.w("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    public final void a() {
        int iB = b(this.f71340d, this.f71342f);
        boolean zA = a(this.f71340d, this.f71342f);
        if (this.f71343g == iB && this.f71344h == zA) {
            return;
        }
        this.f71343g = iB;
        this.f71344h = zA;
        this.f71339c.onStreamVolumeChanged(iB, zA);
    }

    public static boolean a(AudioManager audioManager, int i10) {
        if (io.odeeo.internal.s0.g0.f74881a >= 23) {
            return audioManager.isStreamMute(i10);
        }
        return b(audioManager, i10) == 0;
    }
}
