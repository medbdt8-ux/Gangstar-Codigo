package p7;

import android.net.Uri;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements io.bidmachine.media3.datasource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f81591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f81592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f81593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f81594d;

    public h(io.bidmachine.media3.datasource.a aVar, c cVar) {
        this.f81591a = (io.bidmachine.media3.datasource.a) Assertions.checkNotNull(aVar);
        this.f81592b = (c) Assertions.checkNotNull(cVar);
    }

    @Override // io.bidmachine.media3.datasource.a
    public void addTransferListener(i iVar) {
        Assertions.checkNotNull(iVar);
        this.f81591a.addTransferListener(iVar);
    }

    @Override // io.bidmachine.media3.datasource.a
    public void close() throws IOException {
        try {
            this.f81591a.close();
        } finally {
            if (this.f81593c) {
                this.f81593c = false;
                this.f81592b.close();
            }
        }
    }

    @Override // io.bidmachine.media3.datasource.a
    public Map<String, List<String>> getResponseHeaders() {
        return this.f81591a.getResponseHeaders();
    }

    @Override // io.bidmachine.media3.datasource.a
    @Nullable
    public Uri getUri() {
        return this.f81591a.getUri();
    }

    @Override // io.bidmachine.media3.datasource.a
    public long open(DataSpec dataSpec) throws IOException {
        long jOpen = this.f81591a.open(dataSpec);
        this.f81594d = jOpen;
        if (jOpen == 0) {
            return 0L;
        }
        if (dataSpec.f58263h == -1 && jOpen != -1) {
            dataSpec = dataSpec.subrange(0L, jOpen);
        }
        this.f81593c = true;
        this.f81592b.open(dataSpec);
        return this.f81594d;
    }

    @Override // io.bidmachine.media3.datasource.a, io.bidmachine.media3.common.f
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f81594d == 0) {
            return -1;
        }
        int i12 = this.f81591a.read(bArr, i10, i11);
        if (i12 > 0) {
            this.f81592b.write(bArr, i10, i12);
            long j10 = this.f81594d;
            if (j10 != -1) {
                this.f81594d = j10 - ((long) i12);
            }
        }
        return i12;
    }
}
