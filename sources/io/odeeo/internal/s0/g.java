package io.odeeo.internal.s0;

/* JADX INFO: loaded from: classes10.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f74879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f74880b;

    public g() {
        this(d.f74864a);
    }

    public synchronized void block() throws InterruptedException {
        while (!this.f74880b) {
            wait();
        }
    }

    public synchronized void blockUninterruptible() {
        boolean z10 = false;
        while (!this.f74880b) {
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
        z10 = this.f74880b;
        this.f74880b = false;
        return z10;
    }

    public synchronized boolean isOpen() {
        return this.f74880b;
    }

    public synchronized boolean open() {
        if (this.f74880b) {
            return false;
        }
        this.f74880b = true;
        notifyAll();
        return true;
    }

    public g(d dVar) {
        this.f74879a = dVar;
    }

    public synchronized boolean block(long j10) throws InterruptedException {
        if (j10 <= 0) {
            return this.f74880b;
        }
        long jElapsedRealtime = this.f74879a.elapsedRealtime();
        long j11 = j10 + jElapsedRealtime;
        if (j11 < jElapsedRealtime) {
            block();
        } else {
            while (!this.f74880b && jElapsedRealtime < j11) {
                wait(j11 - jElapsedRealtime);
                jElapsedRealtime = this.f74879a.elapsedRealtime();
            }
        }
        return this.f74880b;
    }
}
