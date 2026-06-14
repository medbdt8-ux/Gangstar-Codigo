package io.bidmachine.media3.exoplayer.trackselection;

import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.TrackGroup;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final TrackGroup f60942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f60943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f60944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f60945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Format[] f60946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long[] f60947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f60948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f60949h;

    public c(TrackGroup trackGroup, int... iArr) {
        this(trackGroup, iArr, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(Format format, Format format2) {
        return format2.f57304j - format.f57304j;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public void disable() {
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public void enable() {
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f60942a.equals(cVar.f60942a) && Arrays.equals(this.f60944c, cVar.f60944c);
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public int evaluateQueueSize(long j10, List<? extends a8.m> list) {
        return list.size();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public boolean excludeTrack(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zIsTrackExcluded = isTrackExcluded(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f60943b && !zIsTrackExcluded) {
            zIsTrackExcluded = (i11 == i10 || isTrackExcluded(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zIsTrackExcluded) {
            return false;
        }
        long[] jArr = this.f60947f;
        jArr[i10] = Math.max(jArr[i10], Util.addWithOverflowDefault(jElapsedRealtime, j10, Long.MAX_VALUE));
        return true;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
    public final Format getFormat(int i10) {
        return this.f60946e[i10];
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
    public final int getIndexInTrackGroup(int i10) {
        return this.f60944c[i10];
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ long getLatestBitrateEstimate() {
        return super.getLatestBitrateEstimate();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public final Format getSelectedFormat() {
        return this.f60946e[getSelectedIndex()];
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public abstract /* synthetic */ int getSelectedIndex();

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public final int getSelectedIndexInTrackGroup() {
        return this.f60944c[getSelectedIndex()];
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    @Nullable
    public abstract /* synthetic */ Object getSelectionData();

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public abstract /* synthetic */ int getSelectionReason();

    @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
    public final TrackGroup getTrackGroup() {
        return this.f60942a;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
    public final int getType() {
        return this.f60945d;
    }

    public int hashCode() {
        if (this.f60948g == 0) {
            this.f60948g = (System.identityHashCode(this.f60942a) * 31) + Arrays.hashCode(this.f60944c);
        }
        return this.f60948g;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
    public final int indexOf(Format format) {
        for (int i10 = 0; i10 < this.f60943b; i10++) {
            if (this.f60946e[i10] == format) {
                return i10;
            }
        }
        return -1;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public boolean isTrackExcluded(int i10, long j10) {
        return this.f60947f[i10] > j10;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
    public final int length() {
        return this.f60944c.length;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ void onDiscontinuity() {
        super.onDiscontinuity();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    @CallSuper
    public void onPlayWhenReadyChanged(boolean z10) {
        this.f60949h = z10;
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public void onPlaybackSpeed(float f10) {
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ void onRebuffer() {
        super.onRebuffer();
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public /* bridge */ /* synthetic */ boolean shouldCancelChunkLoad(long j10, a8.e eVar, List list) {
        return super.shouldCancelChunkLoad(j10, eVar, list);
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t
    public abstract /* synthetic */ void updateSelectedTrack(long j10, long j11, long j12, List list, a8.n[] nVarArr);

    public c(TrackGroup trackGroup, int[] iArr, int i10) {
        Assertions.checkState(iArr.length > 0);
        this.f60945d = i10;
        this.f60942a = (TrackGroup) Assertions.checkNotNull(trackGroup);
        int length = iArr.length;
        this.f60943b = length;
        this.f60946e = new Format[length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f60946e[i11] = trackGroup.getFormat(iArr[i11]);
        }
        Arrays.sort(this.f60946e, new Comparator() { // from class: io.bidmachine.media3.exoplayer.trackselection.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.b((Format) obj, (Format) obj2);
            }
        });
        this.f60944c = new int[this.f60943b];
        int i12 = 0;
        while (true) {
            int i13 = this.f60943b;
            if (i12 >= i13) {
                this.f60947f = new long[i13];
                this.f60949h = false;
                return;
            } else {
                this.f60944c[i12] = trackGroup.indexOf(this.f60946e[i12]);
                i12++;
            }
        }
    }

    @Override // io.bidmachine.media3.exoplayer.trackselection.t, io.bidmachine.media3.exoplayer.trackselection.w
    public final int indexOf(int i10) {
        for (int i11 = 0; i11 < this.f60943b; i11++) {
            if (this.f60944c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }
}
