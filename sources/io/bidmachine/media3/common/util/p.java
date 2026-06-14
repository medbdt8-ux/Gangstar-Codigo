package io.bidmachine.media3.common.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f58108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f58109b;

    public p() {
        this(32);
    }

    public void add(long j10) {
        int i10 = this.f58108a;
        long[] jArr = this.f58109b;
        if (i10 == jArr.length) {
            this.f58109b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f58109b;
        int i11 = this.f58108a;
        this.f58108a = i11 + 1;
        jArr2[i11] = j10;
    }

    public void addAll(long[] jArr) {
        int length = this.f58108a + jArr.length;
        long[] jArr2 = this.f58109b;
        if (length > jArr2.length) {
            this.f58109b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f58109b, this.f58108a, jArr.length);
        this.f58108a = length;
    }

    public long get(int i10) {
        if (i10 >= 0 && i10 < this.f58108a) {
            return this.f58109b[i10];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i10 + ", size is " + this.f58108a);
    }

    public int size() {
        return this.f58108a;
    }

    public long[] toArray() {
        return Arrays.copyOf(this.f58109b, this.f58108a);
    }

    public p(int i10) {
        this.f58109b = new long[i10];
    }
}
