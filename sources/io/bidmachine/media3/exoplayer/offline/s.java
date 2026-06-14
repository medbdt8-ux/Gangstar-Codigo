package io.bidmachine.media3.exoplayer.offline;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface s {

    public interface a {
        void onProgress(long j10, long j11, float f10);
    }

    void cancel();

    void download(@Nullable a aVar) throws InterruptedException, IOException;

    void remove();
}
