package io.bidmachine.media3.exoplayer.video;

import android.media.MediaFormat;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;

/* JADX INFO: loaded from: classes9.dex */
public interface s {
    void onVideoFrameAboutToBeRendered(long j10, long j11, Format format, @Nullable MediaFormat mediaFormat);
}
