package com.fyber.inneractive.sdk.player.exoplayer2.video;

import com.fyber.inneractive.sdk.player.exoplayer2.video.VideoRendererEventListener;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f18170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f18171e;

    public m(VideoRendererEventListener.EventDispatcher eventDispatcher, int i10, int i11, int i12, float f10) {
        this.f18171e = eventDispatcher;
        this.f18167a = i10;
        this.f18168b = i11;
        this.f18169c = i12;
        this.f18170d = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18171e.listener.onVideoSizeChanged(this.f18167a, this.f18168b, this.f18169c, this.f18170d);
    }
}
