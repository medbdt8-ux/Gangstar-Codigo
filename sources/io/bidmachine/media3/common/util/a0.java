package io.bidmachine.media3.common.util;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f58047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f58048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f58050d;

    public a0() {
        this(10);
    }

    private void a(long j10, Object obj) {
        int i10 = this.f58049c;
        int i11 = this.f58050d;
        Object[] objArr = this.f58048b;
        int length = (i10 + i11) % objArr.length;
        this.f58047a[length] = j10;
        objArr[length] = obj;
        this.f58050d = i11 + 1;
    }

    private void b(long j10) {
        if (this.f58050d > 0) {
            if (j10 <= this.f58047a[((this.f58049c + r0) - 1) % this.f58048b.length]) {
                clear();
            }
        }
    }

    private void c() {
        int length = this.f58048b.length;
        if (this.f58050d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        Object[] objArrD = d(i10);
        int i11 = this.f58049c;
        int i12 = length - i11;
        System.arraycopy(this.f58047a, i11, jArr, 0, i12);
        System.arraycopy(this.f58048b, this.f58049c, objArrD, 0, i12);
        int i13 = this.f58049c;
        if (i13 > 0) {
            System.arraycopy(this.f58047a, 0, jArr, i12, i13);
            System.arraycopy(this.f58048b, 0, objArrD, i12, this.f58049c);
        }
        this.f58047a = jArr;
        this.f58048b = objArrD;
        this.f58049c = 0;
    }

    private static Object[] d(int i10) {
        return new Object[i10];
    }

    private Object e(long j10, boolean z10) {
        Object objF = null;
        long j11 = Long.MAX_VALUE;
        while (this.f58050d > 0) {
            long j12 = j10 - this.f58047a[this.f58049c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            objF = f();
            j11 = j12;
        }
        return objF;
    }

    private Object f() {
        Assertions.checkState(this.f58050d > 0);
        Object[] objArr = this.f58048b;
        int i10 = this.f58049c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f58049c = (i10 + 1) % objArr.length;
        this.f58050d--;
        return obj;
    }

    public synchronized void add(long j10, Object obj) {
        b(j10);
        c();
        a(j10, obj);
    }

    public synchronized void clear() {
        this.f58049c = 0;
        this.f58050d = 0;
        Arrays.fill(this.f58048b, (Object) null);
    }

    @Nullable
    public synchronized Object poll(long j10) {
        return e(j10, false);
    }

    @Nullable
    public synchronized Object pollFirst() {
        return this.f58050d == 0 ? null : f();
    }

    @Nullable
    public synchronized Object pollFloor(long j10) {
        return e(j10, true);
    }

    public synchronized int size() {
        return this.f58050d;
    }

    public a0(int i10) {
        this.f58047a = new long[i10];
        this.f58048b = d(i10);
    }
}
