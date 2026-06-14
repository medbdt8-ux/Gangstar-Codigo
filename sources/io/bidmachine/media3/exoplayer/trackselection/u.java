package io.bidmachine.media3.exoplayer.trackselection;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.TrackGroup;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class u extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f60967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f60968j;

    public u(TrackGroup trackGroup, int i10) {
        this(trackGroup, i10, 0);
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ long getLatestBitrateEstimate() {
        return super.getLatestBitrateEstimate();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public int getSelectedIndex() {
        return 0;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    @Nullable
    public Object getSelectionData() {
        return this.f60968j;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public int getSelectionReason() {
        return this.f60967i;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ void onRebuffer() {
        super.onRebuffer();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, a8.e eVar, List list) {
        return super.shouldCancelChunkLoad(j10, eVar, list);
    }

    public u(TrackGroup trackGroup, int i10, int i11) {
        this(trackGroup, i10, i11, 0, null);
    }

    public u(TrackGroup trackGroup, int i10, int i11, int i12, @Nullable Object obj) {
        super(trackGroup, new int[]{i10}, i11);
        this.f60967i = i12;
        this.f60968j = obj;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.c, io.bidmachine.media3.exoplayer.trackselection.t
    public void updateSelectedTrack(long j10, long j11, long j12, List<? extends a8.m> list, a8.n[] nVarArr) {
    }
}
