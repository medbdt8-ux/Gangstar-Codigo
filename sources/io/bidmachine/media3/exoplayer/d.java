package io.bidmachine.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;

/* JADX INFO: loaded from: classes9.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f58975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.l f58976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f58977d;

    /* JADX INFO: Access modifiers changed from: private */
    final class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f58978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.l f58979b;

        public a(io.bidmachine.media3.common.util.l lVar, b bVar) {
            this.f58979b = lVar;
            this.f58978a = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (d.this.f58977d) {
                this.f58978a.onAudioBecomingNoisy();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f58979b.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f58962a.b();
                    }
                });
            }
        }
    }

    public interface b {
        void onAudioBecomingNoisy();
    }

    public d(Context context, Looper looper, Looper looper2, b bVar, io.bidmachine.media3.common.util.f fVar) {
        this.f58974a = context.getApplicationContext();
        this.f58976c = fVar.createHandler(looper, null);
        this.f58975b = new a(fVar.createHandler(looper2, null), bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f58974a.registerReceiver(this.f58975b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f58974a.unregisterReceiver(this.f58975b);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public void setEnabled(boolean z10) {
        if (z10 == this.f58977d) {
            return;
        }
        if (z10) {
            this.f58976c.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58595a.d();
                }
            });
            this.f58977d = true;
        } else {
            this.f58976c.post(new Runnable() { // from class: io.bidmachine.media3.exoplayer.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58953a.e();
                }
            });
            this.f58977d = false;
        }
    }
}
