package io.odeeo.internal.s0;

import com.ironsource.C3411b4;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes10.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f74995a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PriorityQueue<Integer> f74996b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74997c = Integer.MIN_VALUE;

    public static class a extends IOException {
        public a(int i10, int i11) {
            super("Priority too low [priority=" + i10 + ", highest=" + i11 + C3411b4.j.f36702e);
        }
    }

    public void add(int i10) {
        synchronized (this.f74995a) {
            this.f74996b.add(Integer.valueOf(i10));
            this.f74997c = Math.max(this.f74997c, i10);
        }
    }

    public void proceed(int i10) throws InterruptedException {
        synchronized (this.f74995a) {
            while (this.f74997c != i10) {
                try {
                    this.f74995a.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean proceedNonBlocking(int i10) {
        boolean z10;
        synchronized (this.f74995a) {
            z10 = this.f74997c == i10;
        }
        return z10;
    }

    public void proceedOrThrow(int i10) throws a {
        synchronized (this.f74995a) {
            try {
                if (this.f74997c != i10) {
                    throw new a(i10, this.f74997c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void remove(int i10) {
        synchronized (this.f74995a) {
            this.f74996b.remove(Integer.valueOf(i10));
            this.f74997c = this.f74996b.isEmpty() ? Integer.MIN_VALUE : ((Integer) g0.castNonNull(this.f74996b.peek())).intValue();
            this.f74995a.notifyAll();
        }
    }
}
