package io.odeeo.internal.d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f70888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f70889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f70890c;

    public final class a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC0948b f70891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f70892b;

        public a(Handler handler, InterfaceC0948b interfaceC0948b) {
            this.f70892b = handler;
            this.f70891a = interfaceC0948b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f70892b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f70890c) {
                this.f70891a.onAudioBecomingNoisy();
            }
        }
    }

    /* JADX INFO: renamed from: io.odeeo.internal.d.b$b, reason: collision with other inner class name */
    public interface InterfaceC0948b {
        void onAudioBecomingNoisy();
    }

    public b(Context context, Handler handler, InterfaceC0948b interfaceC0948b) {
        this.f70888a = context.getApplicationContext();
        this.f70889b = new a(handler, interfaceC0948b);
    }

    public void setEnabled(boolean z10) {
        if (z10 && !this.f70890c) {
            this.f70888a.registerReceiver(this.f70889b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f70890c = true;
        } else {
            if (z10 || !this.f70890c) {
                return;
            }
            this.f70888a.unregisterReceiver(this.f70889b);
            this.f70890c = false;
        }
    }
}
