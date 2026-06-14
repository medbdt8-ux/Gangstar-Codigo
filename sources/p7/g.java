package p7;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements io.bidmachine.media3.datasource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f81587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f81588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f81589c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f81590d = Collections.emptyMap();

    public g(io.bidmachine.media3.datasource.a aVar) {
        this.f81587a = (io.bidmachine.media3.datasource.a) Assertions.checkNotNull(aVar);
    }

    @Override // io.bidmachine.media3.datasource.a
    public void addTransferListener(i iVar) {
        Assertions.checkNotNull(iVar);
        this.f81587a.addTransferListener(iVar);
    }

    @Override // io.bidmachine.media3.datasource.a
    public void close() throws IOException {
        this.f81587a.close();
    }

    public long getBytesRead() {
        return this.f81588b;
    }

    public Uri getLastOpenedUri() {
        return this.f81589c;
    }

    public Map<String, List<String>> getLastResponseHeaders() {
        return this.f81590d;
    }

    @Override // io.bidmachine.media3.datasource.a
    public Map<String, List<String>> getResponseHeaders() {
        return this.f81587a.getResponseHeaders();
    }

    @Override // io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        return this.f81587a.getUri();
    }

    @Override // io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws IOException {
        this.f81589c = dataSpec.f58256a;
        this.f81590d = Collections.emptyMap();
        try {
            return this.f81587a.open(dataSpec);
        } finally {
            Uri uri = getUri();
            if (uri != null) {
                this.f81589c = uri;
            }
            this.f81590d = getResponseHeaders();
        }
    }

    @Override // io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f81587a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f81588b += (long) i12;
        }
        return i12;
    }

    public void resetBytesRead() {
        this.f81588b = 0L;
    }
}
