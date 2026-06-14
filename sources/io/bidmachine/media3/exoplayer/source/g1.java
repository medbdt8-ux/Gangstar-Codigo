package io.bidmachine.media3.exoplayer.source;

import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;

/* JADX INFO: loaded from: classes9.dex */
public final class g1 extends u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MediaItem f60618f;

    public g1(Timeline timeline, MediaItem mediaItem) {
        super(timeline);
        this.f60618f = mediaItem;
    }

    @Override // io.bidmachine.media3.exoplayer.source.u, io.bidmachine.media3.common.Timeline
    public Timeline.Window getWindow(int i10, Timeline.Window window, long j10) {
        super.getWindow(i10, window, j10);
        MediaItem mediaItem = this.f60618f;
        window.f57667c = mediaItem;
        MediaItem.LocalConfiguration localConfiguration = mediaItem.f57363b;
        window.f57666b = localConfiguration != null ? localConfiguration.f57454i : null;
        return window;
    }
}
