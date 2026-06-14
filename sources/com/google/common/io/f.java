package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class f extends Reader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f27821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27823c;

    public f(CharSequence charSequence) {
        this.f27821a = (CharSequence) Preconditions.checkNotNull(charSequence);
    }

    private void d() throws IOException {
        if (this.f27821a == null) {
            throw new IOException("reader closed");
        }
    }

    private boolean h() {
        return k() > 0;
    }

    private int k() {
        Objects.requireNonNull(this.f27821a);
        return this.f27821a.length() - this.f27822b;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f27821a = null;
    }

    @Override // java.io.Reader
    public synchronized void mark(int i10) throws IOException {
        Preconditions.checkArgument(i10 >= 0, "readAheadLimit (%s) may not be negative", i10);
        d();
        this.f27823c = this.f27822b;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public synchronized int read(CharBuffer charBuffer) throws IOException {
        Preconditions.checkNotNull(charBuffer);
        d();
        Objects.requireNonNull(this.f27821a);
        if (!h()) {
            return -1;
        }
        int iMin = Math.min(charBuffer.remaining(), k());
        for (int i10 = 0; i10 < iMin; i10++) {
            CharSequence charSequence = this.f27821a;
            int i11 = this.f27822b;
            this.f27822b = i11 + 1;
            charBuffer.put(charSequence.charAt(i11));
        }
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized boolean ready() throws IOException {
        d();
        return true;
    }

    @Override // java.io.Reader
    public synchronized void reset() throws IOException {
        d();
        this.f27822b = this.f27823c;
    }

    @Override // java.io.Reader
    public synchronized long skip(long j10) throws IOException {
        int iMin;
        Preconditions.checkArgument(j10 >= 0, "n (%s) may not be negative", j10);
        d();
        iMin = (int) Math.min(k(), j10);
        this.f27822b += iMin;
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized int read() throws IOException {
        int iCharAt;
        d();
        Objects.requireNonNull(this.f27821a);
        if (h()) {
            CharSequence charSequence = this.f27821a;
            int i10 = this.f27822b;
            this.f27822b = i10 + 1;
            iCharAt = charSequence.charAt(i10);
        } else {
            iCharAt = -1;
        }
        return iCharAt;
    }

    @Override // java.io.Reader
    public synchronized int read(char[] cArr, int i10, int i11) throws IOException {
        Preconditions.checkPositionIndexes(i10, i10 + i11, cArr.length);
        d();
        Objects.requireNonNull(this.f27821a);
        if (!h()) {
            return -1;
        }
        int iMin = Math.min(i11, k());
        for (int i12 = 0; i12 < iMin; i12++) {
            CharSequence charSequence = this.f27821a;
            int i13 = this.f27822b;
            this.f27822b = i13 + 1;
            cArr[i10 + i12] = charSequence.charAt(i13);
        }
        return iMin;
    }
}
