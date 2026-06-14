package com.google.android.exoplayer2.util;

import com.ironsource.C3411b4;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes5.dex */
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f25275a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue f25276b = new PriorityQueue(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25277c = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i10, int i11) {
            super("Priority too low [priority=" + i10 + ", highest=" + i11 + C3411b4.j.f36702e);
        }
    }

    public void add(int i10) {
        synchronized (this.f25275a) {
            this.f25276b.add(Integer.valueOf(i10));
            this.f25277c = Math.max(this.f25277c, i10);
        }
    }

    public void proceed(int i10) throws InterruptedException {
        synchronized (this.f25275a) {
            while (this.f25277c != i10) {
                try {
                    this.f25275a.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean proceedNonBlocking(int i10) {
        boolean z10;
        synchronized (this.f25275a) {
            z10 = this.f25277c == i10;
        }
        return z10;
    }

    public void proceedOrThrow(int i10) throws PriorityTooLowException {
        synchronized (this.f25275a) {
            try {
                if (this.f25277c != i10) {
                    throw new PriorityTooLowException(i10, this.f25277c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void remove(int i10) {
        synchronized (this.f25275a) {
            this.f25276b.remove(Integer.valueOf(i10));
            this.f25277c = this.f25276b.isEmpty() ? Integer.MIN_VALUE : ((Integer) Util.castNonNull((Integer) this.f25276b.peek())).intValue();
            this.f25275a.notifyAll();
        }
    }
}
