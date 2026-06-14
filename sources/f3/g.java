package f3;

import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.c f54690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataSpec f54691b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f54695g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f54693e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f54694f = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f54692c = new byte[1];

    public g(com.google.android.exoplayer2.upstream.c cVar, DataSpec dataSpec) {
        this.f54690a = cVar;
        this.f54691b = dataSpec;
    }

    private void d() throws IOException {
        if (this.f54693e) {
            return;
        }
        this.f54690a.open(this.f54691b);
        this.f54693e = true;
    }

    public long bytesRead() {
        return this.f54695g;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f54694f) {
            return;
        }
        this.f54690a.close();
        this.f54694f = true;
    }

    public void open() throws IOException {
        d();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f54692c) == -1) {
            return -1;
        }
        return this.f54692c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        Assertions.checkState(!this.f54694f);
        d();
        int i12 = this.f54690a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f54695g += (long) i12;
        return i12;
    }
}
