package io.odeeo.internal.r0;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public final class k extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f74634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f74635b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f74639f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f74637d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f74638e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f74636c = new byte[1];

    public k(i iVar, m mVar) {
        this.f74634a = iVar;
        this.f74635b = mVar;
    }

    public final void a() throws IOException {
        if (this.f74637d) {
            return;
        }
        this.f74634a.open(this.f74635b);
        this.f74637d = true;
    }

    public long bytesRead() {
        return this.f74639f;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f74638e) {
            return;
        }
        this.f74634a.close();
        this.f74638e = true;
    }

    public void open() throws IOException {
        a();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f74636c) == -1) {
            return -1;
        }
        return this.f74636c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        io.odeeo.internal.s0.a.checkState(!this.f74638e);
        a();
        int i12 = this.f74634a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f74639f += (long) i12;
        return i12;
    }
}
