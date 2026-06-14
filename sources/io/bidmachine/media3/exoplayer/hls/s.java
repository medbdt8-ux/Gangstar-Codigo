package io.bidmachine.media3.exoplayer.hls;

import android.util.SparseArray;
import io.bidmachine.media3.common.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes9.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f59844a = new SparseArray();

    public TimestampAdjuster getAdjuster(int i10) {
        TimestampAdjuster timestampAdjuster = (TimestampAdjuster) this.f59844a.get(i10);
        if (timestampAdjuster != null) {
            return timestampAdjuster;
        }
        TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(androidx.media3.common.util.TimestampAdjuster.MODE_SHARED);
        this.f59844a.put(i10, timestampAdjuster2);
        return timestampAdjuster2;
    }

    public void reset() {
        this.f59844a.clear();
    }
}
