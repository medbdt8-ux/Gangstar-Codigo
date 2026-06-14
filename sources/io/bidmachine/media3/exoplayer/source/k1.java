package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.exoplayer.source.z;

/* JADX INFO: loaded from: classes9.dex */
public abstract class k1 extends f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Void f60641l = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final z f60642k;

    protected k1(z zVar) {
        this.f60642k = zVar;
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public boolean canUpdateMediaItem(MediaItem mediaItem) {
        return this.f60642k.canUpdateMediaItem(mediaItem);
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public y createPeriod(z.b bVar, c8.b bVar2, long j10) {
        return this.f60642k.createPeriod(bVar, bVar2, j10);
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    @Nullable
    public Timeline getInitialTimeline() {
        return this.f60642k.getInitialTimeline();
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public MediaItem getMediaItem() {
        return this.f60642k.getMediaItem();
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a
    protected final void i(p7.i iVar) {
        super.i(iVar);
        prepareSourceInternal();
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public boolean isSingleWindow() {
        return this.f60642k.isSingleWindow();
    }

    protected void prepareSourceInternal() {
        z();
    }

    protected z.b r(z.b bVar) {
        return bVar;
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void releasePeriod(y yVar) {
        this.f60642k.releasePeriod(yVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.media3.exoplayer.source.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final z.b l(Void r12, z.b bVar) {
        return r(bVar);
    }

    protected long t(long j10, z.b bVar) {
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.media3.exoplayer.source.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final long m(Void r12, long j10, z.b bVar) {
        return t(j10, bVar);
    }

    @Override // io.bidmachine.media3.exoplayer.source.f, io.bidmachine.media3.exoplayer.source.a, io.bidmachine.media3.exoplayer.source.z
    public void updateMediaItem(MediaItem mediaItem) {
        this.f60642k.updateMediaItem(mediaItem);
    }

    protected int v(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.media3.exoplayer.source.f
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final int n(Void r12, int i10) {
        return v(i10);
    }

    protected abstract void x(Timeline timeline);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.bidmachine.media3.exoplayer.source.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final void o(Void r12, z zVar, Timeline timeline) {
        x(timeline);
    }

    protected final void z() {
        q(f60641l, this.f60642k);
    }
}
