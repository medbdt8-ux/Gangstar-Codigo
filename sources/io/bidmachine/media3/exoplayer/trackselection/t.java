package io.bidmachine.media3.exoplayer.trackselection;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.Timeline;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface t extends w {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TrackGroup f60964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f60965b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f60966c;

        public a(TrackGroup trackGroup, int... iArr) {
            this(trackGroup, iArr, 0);
        }

        public a(TrackGroup trackGroup, int[] iArr, int i10) {
            if (iArr.length == 0) {
                Log.e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f60964a = trackGroup;
            this.f60965b = iArr;
            this.f60966c = i10;
        }
    }

    public interface b {
        t[] createTrackSelections(a[] aVarArr, io.bidmachine.media3.exoplayer.upstream.b bVar, z.b bVar2, Timeline timeline);
    }

    void disable();

    void enable();

    int evaluateQueueSize(long j10, List<? extends a8.m> list);

    boolean excludeTrack(int i10, long j10);

    @Override // io.bidmachine.media3.exoplayer.trackselection.w
    /* synthetic */ Format getFormat(int i10);

    @Override // io.bidmachine.media3.exoplayer.trackselection.w
    /* synthetic */ int getIndexInTrackGroup(int i10);

    default long getLatestBitrateEstimate() {
        return -2147483647L;
    }

    Format getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    @Nullable
    Object getSelectionData();

    int getSelectionReason();

    @Override // io.bidmachine.media3.exoplayer.trackselection.w
    /* synthetic */ TrackGroup getTrackGroup();

    @Override // io.bidmachine.media3.exoplayer.trackselection.w
    /* synthetic */ int getType();

    @Override // io.bidmachine.media3.exoplayer.trackselection.w
    /* synthetic */ int indexOf(int i10);

    @Override // io.bidmachine.media3.exoplayer.trackselection.w
    /* synthetic */ int indexOf(Format format);

    boolean isTrackExcluded(int i10, long j10);

    @Override // io.bidmachine.media3.exoplayer.trackselection.w
    /* synthetic */ int length();

    default void onDiscontinuity() {
    }

    default void onPlayWhenReadyChanged(boolean z10) {
    }

    void onPlaybackSpeed(float f10);

    default void onRebuffer() {
    }

    default boolean shouldCancelChunkLoad(long j10, a8.e eVar, List<? extends a8.m> list) {
        return false;
    }

    void updateSelectedTrack(long j10, long j11, long j12, List<? extends a8.m> list, a8.n[] nVarArr);
}
