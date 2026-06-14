package io.odeeo.internal.s0;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class d0<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f74865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V[] f74866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74868d;

    public d0() {
        this(10);
    }

    @Nullable
    public final V a(long j10, boolean z10) {
        V vB = null;
        long j11 = Long.MAX_VALUE;
        while (this.f74868d > 0) {
            long j12 = j10 - this.f74865a[this.f74867c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            vB = b();
            j11 = j12;
        }
        return vB;
    }

    public synchronized void add(long j10, V v10) {
        a(j10);
        a();
        a(j10, v10);
    }

    @Nullable
    public final V b() {
        a.checkState(this.f74868d > 0);
        V[] vArr = this.f74866b;
        int i10 = this.f74867c;
        V v10 = vArr[i10];
        vArr[i10] = null;
        this.f74867c = (i10 + 1) % vArr.length;
        this.f74868d--;
        return v10;
    }

    public synchronized void clear() {
        this.f74867c = 0;
        this.f74868d = 0;
        Arrays.fill(this.f74866b, (Object) null);
    }

    @Nullable
    public synchronized V poll(long j10) {
        return a(j10, false);
    }

    @Nullable
    public synchronized V pollFirst() {
        return this.f74868d == 0 ? null : b();
    }

    @Nullable
    public synchronized V pollFloor(long j10) {
        return a(j10, true);
    }

    public synchronized int size() {
        return this.f74868d;
    }

    public d0(int i10) {
        this.f74865a = new long[i10];
        this.f74866b = (V[]) a(i10);
    }

    public final void a(long j10) {
        if (this.f74868d > 0) {
            if (j10 <= this.f74865a[((this.f74867c + r0) - 1) % this.f74866b.length]) {
                clear();
            }
        }
    }

    public final void a() {
        int length = this.f74866b.length;
        if (this.f74868d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        V[] vArr = (V[]) a(i10);
        int i11 = this.f74867c;
        int i12 = length - i11;
        System.arraycopy(this.f74865a, i11, jArr, 0, i12);
        System.arraycopy(this.f74866b, this.f74867c, vArr, 0, i12);
        int i13 = this.f74867c;
        if (i13 > 0) {
            System.arraycopy(this.f74865a, 0, jArr, i12, i13);
            System.arraycopy(this.f74866b, 0, vArr, i12, this.f74867c);
        }
        this.f74865a = jArr;
        this.f74866b = vArr;
        this.f74867c = 0;
    }

    public final void a(long j10, V v10) {
        int i10 = this.f74867c;
        int i11 = this.f74868d;
        V[] vArr = this.f74866b;
        int length = (i10 + i11) % vArr.length;
        this.f74865a[length] = j10;
        vArr[length] = v10;
        this.f74868d = i11 + 1;
    }

    public static <V> V[] a(int i10) {
        return (V[]) new Object[i10];
    }
}
