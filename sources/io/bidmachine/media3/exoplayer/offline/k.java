package io.bidmachine.media3.exoplayer.offline;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface k {
    @Nullable
    c getDownload(String str) throws IOException;

    d getDownloads(int... iArr) throws IOException;
}
