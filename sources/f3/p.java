package f3;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements com.google.android.exoplayer2.upstream.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f54719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f54720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f54721c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f54722d = Collections.emptyMap();

    public p(com.google.android.exoplayer2.upstream.c cVar) {
        this.f54719a = (com.google.android.exoplayer2.upstream.c) Assertions.checkNotNull(cVar);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void addTransferListener(r rVar) {
        Assertions.checkNotNull(rVar);
        this.f54719a.addTransferListener(rVar);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void close() throws IOException {
        this.f54719a.close();
    }

    public long getBytesRead() {
        return this.f54720b;
    }

    public Uri getLastOpenedUri() {
        return this.f54721c;
    }

    public Map<String, List<String>> getLastResponseHeaders() {
        return this.f54722d;
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public Map<String, List<String>> getResponseHeaders() {
        return this.f54719a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        return this.f54719a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws IOException {
        this.f54721c = dataSpec.f24931a;
        this.f54722d = Collections.emptyMap();
        long jOpen = this.f54719a.open(dataSpec);
        this.f54721c = (Uri) Assertions.checkNotNull(getUri());
        this.f54722d = getResponseHeaders();
        return jOpen;
    }

    @Override // com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f54719a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f54720b += (long) i12;
        }
        return i12;
    }

    public void resetBytesRead() {
        this.f54720b = 0L;
    }
}
