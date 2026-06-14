package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f10568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f10569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t.b f10570c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10571e;

    public c(@NonNull OutputStream outputStream, @NonNull t.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void d() throws IOException {
        int i10 = this.f10571e;
        if (i10 > 0) {
            this.f10568a.write(this.f10569b, 0, i10);
            this.f10571e = 0;
        }
    }

    private void h() throws IOException {
        if (this.f10571e == this.f10569b.length) {
            d();
        }
    }

    private void release() {
        byte[] bArr = this.f10569b;
        if (bArr != null) {
            this.f10570c.put(bArr);
            this.f10569b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f10568a.close();
            release();
        } catch (Throwable th) {
            this.f10568a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        d();
        this.f10568a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f10569b;
        int i11 = this.f10571e;
        this.f10571e = i11 + 1;
        bArr[i11] = (byte) i10;
        h();
    }

    c(OutputStream outputStream, t.b bVar, int i10) {
        this.f10568a = outputStream;
        this.f10570c = bVar;
        this.f10569b = (byte[]) bVar.get(i10, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f10571e;
            if (i15 == 0 && i13 >= this.f10569b.length) {
                this.f10568a.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f10569b.length - i15);
            System.arraycopy(bArr, i14, this.f10569b, this.f10571e, iMin);
            this.f10571e += iMin;
            i12 += iMin;
            h();
        } while (i12 < i11);
    }
}
