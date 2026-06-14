package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f25376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f25377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f25379d;

    public x() {
        this(10);
    }

    private void a(long j10, Object obj) {
        int i10 = this.f25378c;
        int i11 = this.f25379d;
        Object[] objArr = this.f25377b;
        int length = (i10 + i11) % objArr.length;
        this.f25376a[length] = j10;
        objArr[length] = obj;
        this.f25379d = i11 + 1;
    }

    private void b(long j10) {
        if (this.f25379d > 0) {
            if (j10 <= this.f25376a[((this.f25378c + r0) - 1) % this.f25377b.length]) {
                clear();
            }
        }
    }

    private void c() {
        int length = this.f25377b.length;
        if (this.f25379d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        Object[] objArrD = d(i10);
        int i11 = this.f25378c;
        int i12 = length - i11;
        System.arraycopy(this.f25376a, i11, jArr, 0, i12);
        System.arraycopy(this.f25377b, this.f25378c, objArrD, 0, i12);
        int i13 = this.f25378c;
        if (i13 > 0) {
            System.arraycopy(this.f25376a, 0, jArr, i12, i13);
            System.arraycopy(this.f25377b, 0, objArrD, i12, this.f25378c);
        }
        this.f25376a = jArr;
        this.f25377b = objArrD;
        this.f25378c = 0;
    }

    private static Object[] d(int i10) {
        return new Object[i10];
    }

    private Object e(long j10, boolean z10) {
        Object objF = null;
        long j11 = Long.MAX_VALUE;
        while (this.f25379d > 0) {
            long j12 = j10 - this.f25376a[this.f25378c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            objF = f();
            j11 = j12;
        }
        return objF;
    }

    private Object f() {
        Assertions.checkState(this.f25379d > 0);
        Object[] objArr = this.f25377b;
        int i10 = this.f25378c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f25378c = (i10 + 1) % objArr.length;
        this.f25379d--;
        return obj;
    }

    public synchronized void add(long j10, Object obj) {
        b(j10);
        c();
        a(j10, obj);
    }

    public synchronized void clear() {
        this.f25378c = 0;
        this.f25379d = 0;
        Arrays.fill(this.f25377b, (Object) null);
    }

    @Nullable
    public synchronized Object poll(long j10) {
        return e(j10, false);
    }

    @Nullable
    public synchronized Object pollFirst() {
        return this.f25379d == 0 ? null : f();
    }

    @Nullable
    public synchronized Object pollFloor(long j10) {
        return e(j10, true);
    }

    public synchronized int size() {
        return this.f25379d;
    }

    public x(int i10) {
        this.f25376a = new long[i10];
        this.f25377b = d(i10);
    }
}
