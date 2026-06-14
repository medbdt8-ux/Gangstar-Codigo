package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f10980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10982c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t.b f10985g;

    static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        InvalidMarkException(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(@NonNull InputStream inputStream, @NonNull t.b bVar) {
        this(inputStream, bVar, 65536);
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i10 = this.f10983e;
        if (i10 != -1) {
            int i11 = this.f10984f - i10;
            int i12 = this.f10982c;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f10981b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f10985g.get(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f10980a = bArr2;
                    this.f10985g.put(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f10984f - this.f10983e;
                this.f10984f = i13;
                this.f10983e = 0;
                this.f10981b = 0;
                int i14 = inputStream.read(bArr, i13, bArr.length - i13);
                int i15 = this.f10984f;
                if (i14 > 0) {
                    i15 += i14;
                }
                this.f10981b = i15;
                return i14;
            }
        }
        int i16 = inputStream.read(bArr);
        if (i16 > 0) {
            this.f10983e = -1;
            this.f10984f = 0;
            this.f10981b = i16;
        }
        return i16;
    }

    private static IOException d() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f10980a == null || inputStream == null) {
            throw d();
        }
        return (this.f10981b - this.f10984f) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f10980a != null) {
            this.f10985g.put(this.f10980a);
            this.f10980a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public synchronized void fixMarkLimit() {
        this.f10982c = this.f10980a.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        this.f10982c = Math.max(this.f10982c, i10);
        this.f10983e = this.f10984f;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f10980a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw d();
        }
        if (this.f10984f >= this.f10981b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f10980a && (bArr = this.f10980a) == null) {
            throw d();
        }
        int i10 = this.f10981b;
        int i11 = this.f10984f;
        if (i10 - i11 <= 0) {
            return -1;
        }
        this.f10984f = i11 + 1;
        return bArr[i11] & 255;
    }

    public synchronized void release() {
        if (this.f10980a != null) {
            this.f10985g.put(this.f10980a);
            this.f10980a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f10980a == null) {
            throw new IOException("Stream is closed");
        }
        int i10 = this.f10983e;
        if (-1 == i10) {
            throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f10984f + " markLimit: " + this.f10982c);
        }
        this.f10984f = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) throws IOException {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f10980a;
        if (bArr == null) {
            throw d();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw d();
        }
        int i10 = this.f10981b;
        int i11 = this.f10984f;
        if (i10 - i11 >= j10) {
            this.f10984f = (int) (((long) i11) + j10);
            return j10;
        }
        long j11 = ((long) i10) - ((long) i11);
        this.f10984f = i10;
        if (this.f10983e == -1 || j10 > this.f10982c) {
            long jSkip = inputStream.skip(j10 - j11);
            if (jSkip > 0) {
                this.f10983e = -1;
            }
            return j11 + jSkip;
        }
        if (a(inputStream, bArr) == -1) {
            return j11;
        }
        int i12 = this.f10981b;
        int i13 = this.f10984f;
        if (i12 - i13 >= j10 - j11) {
            this.f10984f = (int) ((((long) i13) + j10) - j11);
            return j10;
        }
        long j12 = (j11 + ((long) i12)) - ((long) i13);
        this.f10984f = i12;
        return j12;
    }

    RecyclableBufferedInputStream(InputStream inputStream, t.b bVar, int i10) {
        super(inputStream);
        this.f10983e = -1;
        this.f10985g = bVar;
        this.f10980a = (byte[]) bVar.get(i10, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13;
        byte[] bArr2 = this.f10980a;
        if (bArr2 == null) {
            throw d();
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i14 = this.f10984f;
            int i15 = this.f10981b;
            if (i14 < i15) {
                int i16 = i15 - i14 >= i11 ? i11 : i15 - i14;
                System.arraycopy(bArr2, i14, bArr, i10, i16);
                this.f10984f += i16;
                if (i16 == i11 || inputStream.available() == 0) {
                    return i16;
                }
                i10 += i16;
                i12 = i11 - i16;
            } else {
                i12 = i11;
            }
            while (true) {
                if (this.f10983e == -1 && i12 >= bArr2.length) {
                    i13 = inputStream.read(bArr, i10, i12);
                    if (i13 == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                    if (bArr2 != this.f10980a && (bArr2 = this.f10980a) == null) {
                        throw d();
                    }
                    int i17 = this.f10981b;
                    int i18 = this.f10984f;
                    i13 = i17 - i18 >= i12 ? i12 : i17 - i18;
                    System.arraycopy(bArr2, i18, bArr, i10, i13);
                    this.f10984f += i13;
                }
                i12 -= i13;
                if (i12 == 0) {
                    return i11;
                }
                if (inputStream.available() == 0) {
                    return i11 - i12;
                }
                i10 += i13;
            }
        } else {
            throw d();
        }
    }
}
