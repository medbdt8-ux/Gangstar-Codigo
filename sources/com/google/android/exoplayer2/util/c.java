package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f25311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25312b;

    public c() {
        this(b.f25307a);
    }

    public synchronized void block() throws InterruptedException {
        while (!this.f25312b) {
            wait();
        }
    }

    public synchronized void blockUninterruptible() {
        boolean z10 = false;
        while (!this.f25312b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean close() {
        boolean z10;
        z10 = this.f25312b;
        this.f25312b = false;
        return z10;
    }

    public synchronized boolean isOpen() {
        return this.f25312b;
    }

    public synchronized boolean open() {
        if (this.f25312b) {
            return false;
        }
        this.f25312b = true;
        notifyAll();
        return true;
    }

    public c(b bVar) {
        this.f25311a = bVar;
    }

    public synchronized boolean block(long j10) throws InterruptedException {
        if (j10 <= 0) {
            return this.f25312b;
        }
        long jElapsedRealtime = this.f25311a.elapsedRealtime();
        long j11 = j10 + jElapsedRealtime;
        if (j11 < jElapsedRealtime) {
            block();
        } else {
            while (!this.f25312b && jElapsedRealtime < j11) {
                wait(j11 - jElapsedRealtime);
                jElapsedRealtime = this.f25311a.elapsedRealtime();
            }
        }
        return this.f25312b;
    }
}
