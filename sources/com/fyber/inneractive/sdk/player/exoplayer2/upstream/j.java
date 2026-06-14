package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f17962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f17963b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17967f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17965d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17966e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f17964c = new byte[1];

    public j(h hVar, k kVar) {
        this.f17962a = hVar;
        this.f17963b = kVar;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f17966e) {
            return;
        }
        this.f17962a.close();
        this.f17966e = true;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f17964c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return this.f17964c[0] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        if (!this.f17966e) {
            if (!this.f17965d) {
                this.f17962a.a(this.f17963b);
                this.f17965d = true;
            }
            int i12 = this.f17962a.read(bArr, i10, i11);
            if (i12 == -1) {
                return -1;
            }
            this.f17967f += (long) i12;
            return i12;
        }
        throw new IllegalStateException();
    }
}
