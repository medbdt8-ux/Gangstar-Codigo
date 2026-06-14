package io.bidmachine.media3.common;

import com.ironsource.C3411b4;
import io.bidmachine.media3.common.util.Util;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes9.dex */
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f57620a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue f57621b = new PriorityQueue(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f57622c = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i10, int i11) {
            super("Priority too low [priority=" + i10 + ", highest=" + i11 + C3411b4.j.f36702e);
        }
    }

    public void add(int i10) {
        synchronized (this.f57620a) {
            this.f57621b.add(Integer.valueOf(i10));
            this.f57622c = Math.max(this.f57622c, i10);
        }
    }

    public void proceed(int i10) throws InterruptedException {
        synchronized (this.f57620a) {
            while (this.f57622c != i10) {
                try {
                    this.f57620a.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean proceedNonBlocking(int i10) {
        boolean z10;
        synchronized (this.f57620a) {
            z10 = this.f57622c == i10;
        }
        return z10;
    }

    public void proceedOrThrow(int i10) throws PriorityTooLowException {
        synchronized (this.f57620a) {
            try {
                if (this.f57622c != i10) {
                    throw new PriorityTooLowException(i10, this.f57622c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void remove(int i10) {
        synchronized (this.f57620a) {
            this.f57621b.remove(Integer.valueOf(i10));
            this.f57622c = this.f57621b.isEmpty() ? Integer.MIN_VALUE : ((Integer) Util.castNonNull((Integer) this.f57621b.peek())).intValue();
            this.f57620a.notifyAll();
        }
    }
}
