package f3;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements com.google.android.exoplayer2.upstream.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f54723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f54724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f54726d;

    public q(com.google.android.exoplayer2.upstream.c cVar, f fVar) {
        this.f54723a = (com.google.android.exoplayer2.upstream.c) Assertions.checkNotNull(cVar);
        this.f54724b = (f) Assertions.checkNotNull(fVar);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void addTransferListener(r rVar) {
        Assertions.checkNotNull(rVar);
        this.f54723a.addTransferListener(rVar);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public void close() throws IOException {
        try {
            this.f54723a.close();
        } finally {
            if (this.f54725c) {
                this.f54725c = false;
                this.f54724b.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public Map<String, List<String>> getResponseHeaders() {
        return this.f54723a.getResponseHeaders();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    @Nullable
    public Uri getUri() {
        return this.f54723a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public long open(DataSpec dataSpec) throws IOException {
        long jOpen = this.f54723a.open(dataSpec);
        this.f54726d = jOpen;
        if (jOpen == 0) {
            return 0L;
        }
        if (dataSpec.f24938h == -1 && jOpen != -1) {
            dataSpec = dataSpec.subrange(0L, jOpen);
        }
        this.f54725c = true;
        this.f54724b.open(dataSpec);
        return this.f54726d;
    }

    @Override // com.google.android.exoplayer2.upstream.c, f3.d
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f54726d == 0) {
            return -1;
        }
        int i12 = this.f54723a.read(bArr, i10, i11);
        if (i12 > 0) {
            this.f54724b.write(bArr, i10, i12);
            long j10 = this.f54726d;
            if (j10 != -1) {
                this.f54726d = j10 - ((long) i12);
            }
        }
        return i12;
    }
}
