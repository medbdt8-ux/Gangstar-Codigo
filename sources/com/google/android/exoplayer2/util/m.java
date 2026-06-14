package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f25342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f25343b;

    public m() {
        this(32);
    }

    public void add(long j10) {
        int i10 = this.f25342a;
        long[] jArr = this.f25343b;
        if (i10 == jArr.length) {
            this.f25343b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f25343b;
        int i11 = this.f25342a;
        this.f25342a = i11 + 1;
        jArr2[i11] = j10;
    }

    public long get(int i10) {
        if (i10 >= 0 && i10 < this.f25342a) {
            return this.f25343b[i10];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i10 + ", size is " + this.f25342a);
    }

    public int size() {
        return this.f25342a;
    }

    public long[] toArray() {
        return Arrays.copyOf(this.f25343b, this.f25342a);
    }

    public m(int i10) {
        this.f25343b = new long[i10];
    }
}
