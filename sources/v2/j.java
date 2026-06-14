package v2;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface j {
    @Nullable
    com.google.android.exoplayer2.offline.b getDownload(String str) throws IOException;

    b getDownloads(int... iArr) throws IOException;
}
