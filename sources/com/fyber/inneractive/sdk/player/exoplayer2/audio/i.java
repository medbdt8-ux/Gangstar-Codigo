package com.fyber.inneractive.sdk.player.exoplayer2.audio;

import com.fyber.inneractive.sdk.player.exoplayer2.audio.AudioRendererEventListener;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16534b;

    public i(AudioRendererEventListener.EventDispatcher eventDispatcher, int i10) {
        this.f16534b = eventDispatcher;
        this.f16533a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16534b.listener.onAudioSessionId(this.f16533a);
    }
}
