package coil.decode;

import java.io.IOException;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class f extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f5471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5472b = 1073741824;

    public f(@NotNull InputStream inputStream) {
        this.f5471a = inputStream;
    }

    private final int a(int i10) {
        if (i10 == -1) {
            this.f5472b = 0;
        }
        return i10;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f5472b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5471a.close();
    }

    @Override // java.io.InputStream
    public int read() {
        return a(this.f5471a.read());
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        return this.f5471a.skip(j10);
    }

    @Override // java.io.InputStream
    public int read(@NotNull byte[] bArr) {
        return a(this.f5471a.read(bArr));
    }

    @Override // java.io.InputStream
    public int read(@NotNull byte[] bArr, int i10, int i11) {
        return a(this.f5471a.read(bArr, i10, i11));
    }
}
