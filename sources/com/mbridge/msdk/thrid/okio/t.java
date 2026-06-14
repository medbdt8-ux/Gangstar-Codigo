package com.mbridge.msdk.thrid.okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f45640d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f45641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f45642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f45643c;

    static class a extends t {
        a() {
        }

        @Override // com.mbridge.msdk.thrid.okio.t
        public t a(long j10) {
            return this;
        }

        @Override // com.mbridge.msdk.thrid.okio.t
        public void e() throws IOException {
        }

        @Override // com.mbridge.msdk.thrid.okio.t
        public t a(long j10, TimeUnit timeUnit) {
            return this;
        }
    }

    public t a(long j10, TimeUnit timeUnit) {
        if (j10 >= 0) {
            if (timeUnit == null) {
                throw new IllegalArgumentException("unit == null");
            }
            this.f45643c = timeUnit.toNanos(j10);
            return this;
        }
        throw new IllegalArgumentException("timeout < 0: " + j10);
    }

    public t b() {
        this.f45643c = 0L;
        return this;
    }

    public long c() {
        if (this.f45641a) {
            return this.f45642b;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean d() {
        return this.f45641a;
    }

    public void e() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f45641a && this.f45642b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long f() {
        return this.f45643c;
    }

    public t a(long j10) {
        this.f45641a = true;
        this.f45642b = j10;
        return this;
    }

    public t a() {
        this.f45641a = false;
        return this;
    }
}
