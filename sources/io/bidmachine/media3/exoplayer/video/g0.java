package io.bidmachine.media3.exoplayer.video;

import android.view.Surface;

/* JADX INFO: loaded from: classes9.dex */
interface g0 {
    void clearOutputSurfaceInfo();

    VideoSink getSink(int i10);

    void release();

    void setOutputSurfaceInfo(Surface surface, io.bidmachine.media3.common.util.x xVar);
}
