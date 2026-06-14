package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class ExceptionPassthroughInputStream extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue f11256c = Util.createQueue(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f11257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f11258b;

    ExceptionPassthroughInputStream() {
    }

    @NonNull
    public static ExceptionPassthroughInputStream obtain(@NonNull InputStream inputStream) {
        ExceptionPassthroughInputStream exceptionPassthroughInputStream;
        Queue queue = f11256c;
        synchronized (queue) {
            exceptionPassthroughInputStream = (ExceptionPassthroughInputStream) queue.poll();
        }
        if (exceptionPassthroughInputStream == null) {
            exceptionPassthroughInputStream = new ExceptionPassthroughInputStream();
        }
        exceptionPassthroughInputStream.a(inputStream);
        return exceptionPassthroughInputStream;
    }

    void a(InputStream inputStream) {
        this.f11257a = inputStream;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f11257a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11257a.close();
    }

    @Nullable
    public IOException getException() {
        return this.f11258b;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f11257a.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f11257a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f11257a.read();
        } catch (IOException e10) {
            this.f11258b = e10;
            throw e10;
        }
    }

    public void release() {
        this.f11258b = null;
        this.f11257a = null;
        Queue queue = f11256c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f11257a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return this.f11257a.skip(j10);
        } catch (IOException e10) {
            this.f11258b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f11257a.read(bArr);
        } catch (IOException e10) {
            this.f11258b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.f11257a.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.f11258b = e10;
            throw e10;
        }
    }
}
