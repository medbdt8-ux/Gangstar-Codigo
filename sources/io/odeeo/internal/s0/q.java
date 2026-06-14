package io.odeeo.internal.s0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f74938b;

    public q() {
        this(32);
    }

    public void add(long j10) {
        int i10 = this.f74937a;
        long[] jArr = this.f74938b;
        if (i10 == jArr.length) {
            this.f74938b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f74938b;
        int i11 = this.f74937a;
        this.f74937a = i11 + 1;
        jArr2[i11] = j10;
    }

    public long get(int i10) {
        if (i10 >= 0 && i10 < this.f74937a) {
            return this.f74938b[i10];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i10 + ", size is " + this.f74937a);
    }

    public int size() {
        return this.f74937a;
    }

    public long[] toArray() {
        return Arrays.copyOf(this.f74938b, this.f74937a);
    }

    public q(int i10) {
        this.f74938b = new long[i10];
    }
}
