package p7;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.datasource.DataSpec;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.datasource.a f81578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataSpec f81579b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f81583g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f81581e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f81582f = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f81580c = new byte[1];

    public d(io.bidmachine.media3.datasource.a aVar, DataSpec dataSpec) {
        this.f81578a = aVar;
        this.f81579b = dataSpec;
    }

    private void d() throws IOException {
        if (this.f81581e) {
            return;
        }
        this.f81578a.open(this.f81579b);
        this.f81581e = true;
    }

    public long bytesRead() {
        return this.f81583g;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f81582f) {
            return;
        }
        this.f81578a.close();
        this.f81582f = true;
    }

    public void open() throws IOException {
        d();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f81580c) == -1) {
            return -1;
        }
        return this.f81580c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        Assertions.checkState(!this.f81582f);
        d();
        int i12 = this.f81578a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f81583g += (long) i12;
        return i12;
    }
}
