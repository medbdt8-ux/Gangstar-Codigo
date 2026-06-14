package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class ExceptionCatchingInputStream extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue f11253c = Util.createQueue(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f11254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f11255b;

    ExceptionCatchingInputStream() {
    }

    @NonNull
    public static ExceptionCatchingInputStream obtain(@NonNull InputStream inputStream) {
        ExceptionCatchingInputStream exceptionCatchingInputStream;
        Queue queue = f11253c;
        synchronized (queue) {
            exceptionCatchingInputStream = (ExceptionCatchingInputStream) queue.poll();
        }
        if (exceptionCatchingInputStream == null) {
            exceptionCatchingInputStream = new ExceptionCatchingInputStream();
        }
        exceptionCatchingInputStream.a(inputStream);
        return exceptionCatchingInputStream;
    }

    void a(InputStream inputStream) {
        this.f11254a = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f11254a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11254a.close();
    }

    @Nullable
    public IOException getException() {
        return this.f11255b;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f11254a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f11254a.markSupported();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f11254a.read(bArr);
        } catch (IOException e10) {
            this.f11255b = e10;
            return -1;
        }
    }

    public void release() {
        this.f11255b = null;
        this.f11254a = null;
        Queue queue = f11253c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f11254a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        try {
            return this.f11254a.skip(j10);
        } catch (IOException e10) {
            this.f11255b = e10;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        try {
            return this.f11254a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f11255b = e10;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f11254a.read();
        } catch (IOException e10) {
            this.f11255b = e10;
            return -1;
        }
    }
}
