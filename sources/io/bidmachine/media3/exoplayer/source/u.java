package io.bidmachine.media3.exoplayer.source;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Timeline;

/* JADX INFO: loaded from: classes9.dex */
public abstract class u extends Timeline {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Timeline f60763e;

    public u(Timeline timeline) {
        this.f60763e = timeline;
    }

    @Override // io.bidmachine.media3.common.Timeline
    public final boolean equals(@Nullable Object obj) {
        return super.equals(obj);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getFirstWindowIndex(boolean z10) {
        return this.f60763e.getFirstWindowIndex(z10);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getIndexOfPeriod(Object obj) {
        return this.f60763e.getIndexOfPeriod(obj);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getLastWindowIndex(boolean z10) {
        return this.f60763e.getLastWindowIndex(z10);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getNextWindowIndex(int i10, int i11, boolean z10) {
        return this.f60763e.getNextWindowIndex(i10, i11, z10);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public Timeline.Period getPeriod(int i10, Timeline.Period period, boolean z10) {
        return this.f60763e.getPeriod(i10, period, z10);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public final Timeline.Period getPeriodByUid(Object obj, Timeline.Period period) {
        return super.getPeriodByUid(obj, period);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getPeriodCount() {
        return this.f60763e.getPeriodCount();
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getPreviousWindowIndex(int i10, int i11, boolean z10) {
        return this.f60763e.getPreviousWindowIndex(i10, i11, z10);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public Object getUidOfPeriod(int i10) {
        return this.f60763e.getUidOfPeriod(i10);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public Timeline.Window getWindow(int i10, Timeline.Window window, long j10) {
        return this.f60763e.getWindow(i10, window, j10);
    }

    @Override // io.bidmachine.media3.common.Timeline
    public int getWindowCount() {
        return this.f60763e.getWindowCount();
    }

    @Override // io.bidmachine.media3.common.Timeline
    public final int hashCode() {
        return super.hashCode();
    }
}
