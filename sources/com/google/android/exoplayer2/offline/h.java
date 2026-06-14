package com.google.android.exoplayer2.offline;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface h {

    public interface a {
        void onProgress(long j10, long j11, float f10);
    }

    void cancel();

    void download(@Nullable a aVar) throws InterruptedException, IOException;

    void remove();
}
