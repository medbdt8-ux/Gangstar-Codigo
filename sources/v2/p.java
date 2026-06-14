package v2;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface p extends j {
    @Override // v2.j
    @Nullable
    /* synthetic */ com.google.android.exoplayer2.offline.b getDownload(String str) throws IOException;

    @Override // v2.j
    /* synthetic */ b getDownloads(int... iArr) throws IOException;

    void putDownload(com.google.android.exoplayer2.offline.b bVar) throws IOException;

    void removeDownload(String str) throws IOException;

    void setDownloadingStatesToQueued() throws IOException;

    void setStatesToRemoving() throws IOException;

    void setStopReason(int i10) throws IOException;

    void setStopReason(String str, int i10) throws IOException;
}
