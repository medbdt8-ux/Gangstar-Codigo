package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f21273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RunnableC0301a f21274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21275c;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.a$a, reason: collision with other inner class name */
    private final class RunnableC0301a extends BroadcastReceiver implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f21276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f21277b;

        public RunnableC0301a(Handler handler, b bVar) {
            this.f21277b = handler;
            this.f21276a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f21277b.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f21275c) {
                this.f21276a.onAudioBecomingNoisy();
            }
        }
    }

    public interface b {
        void onAudioBecomingNoisy();
    }

    public a(Context context, Handler handler, b bVar) {
        this.f21273a = context.getApplicationContext();
        this.f21274b = new RunnableC0301a(handler, bVar);
    }

    public void setEnabled(boolean z10) {
        if (z10 && !this.f21275c) {
            Util.registerReceiverNotExported(this.f21273a, this.f21274b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f21275c = true;
        } else {
            if (z10 || !this.f21275c) {
                return;
            }
            this.f21273a.unregisterReceiver(this.f21274b);
            this.f21275c = false;
        }
    }
}
