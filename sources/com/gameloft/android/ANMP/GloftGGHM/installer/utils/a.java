package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f20210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f20211b;

    public a(InputStream inputStream) {
        super(inputStream);
        this.f20210a = 0L;
        this.f20211b = 0L;
    }

    public synchronized long getPosition() {
        return this.f20210a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        if (this.f20210a + 1 > this.f20211b) {
            return -2;
        }
        int i10 = super.read();
        if (i10 >= 0) {
            this.f20210a++;
        }
        return i10;
    }

    public synchronized void resetPos() {
        this.f20210a = 0L;
    }

    public synchronized void setMax(long j10) {
        this.f20211b = j10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) throws IOException {
        long jSkip;
        jSkip = super.skip(j10);
        if (jSkip > 0) {
            this.f20210a += jSkip;
        }
        return jSkip;
    }

    public synchronized void skipToMax() {
        try {
            long j10 = this.f20211b - this.f20210a;
            if (j10 > 0) {
                skip(j10);
            }
        } catch (Exception unused) {
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) throws IOException {
        long j10 = this.f20210a;
        long j11 = ((long) i11) + j10;
        long j12 = this.f20211b;
        if (j11 > j12 && (i11 = (int) (j12 - j10)) <= 0) {
            return -2;
        }
        int i12 = super.read(bArr, i10, i11);
        if (i12 > 0) {
            this.f20210a += (long) i12;
        }
        return i12;
    }
}
