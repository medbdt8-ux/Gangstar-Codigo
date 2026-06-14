package com.fyber.inneractive.sdk.player.exoplayer2.audio;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioTrack f16535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f16536b;

    public j(r rVar, AudioTrack audioTrack) {
        this.f16536b = rVar;
        this.f16535a = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            this.f16535a.flush();
            this.f16535a.release();
        } finally {
            this.f16536b.f16560e.open();
        }
    }
}
