package io.bidmachine.media3.common.util;

/* JADX INFO: loaded from: classes9.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f58069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f58070b;

    public g() {
        this(f.f58065a);
    }

    public synchronized void block() throws InterruptedException {
        while (!this.f58070b) {
            wait();
        }
    }

    public synchronized void blockUninterruptible() {
        boolean z10 = false;
        while (!this.f58070b) {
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
        z10 = this.f58070b;
        this.f58070b = false;
        return z10;
    }

    public synchronized boolean isOpen() {
        return this.f58070b;
    }

    public synchronized boolean open() {
        if (this.f58070b) {
            return false;
        }
        this.f58070b = true;
        notifyAll();
        return true;
    }

    public g(f fVar) {
        this.f58069a = fVar;
    }

    public synchronized boolean block(long j10) throws InterruptedException {
        if (j10 <= 0) {
            return this.f58070b;
        }
        long jElapsedRealtime = this.f58069a.elapsedRealtime();
        long j11 = j10 + jElapsedRealtime;
        if (j11 < jElapsedRealtime) {
            block();
        } else {
            while (!this.f58070b && jElapsedRealtime < j11) {
                wait(j11 - jElapsedRealtime);
                jElapsedRealtime = this.f58069a.elapsedRealtime();
            }
        }
        return this.f58070b;
    }
}
