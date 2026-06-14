package io.bidmachine.media3.exoplayer.offline;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public interface z extends k {
    @Override // io.bidmachine.media3.exoplayer.offline.k
    @Nullable
    /* synthetic */ c getDownload(String str) throws IOException;

    @Override // io.bidmachine.media3.exoplayer.offline.k
    /* synthetic */ d getDownloads(int... iArr) throws IOException;

    void putDownload(c cVar) throws IOException;

    void removeDownload(String str) throws IOException;

    void setDownloadingStatesToQueued() throws IOException;

    void setStatesToRemoving() throws IOException;

    void setStopReason(int i10) throws IOException;

    void setStopReason(String str, int i10) throws IOException;
}
