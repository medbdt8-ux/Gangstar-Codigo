package io.bidmachine.media3.common.util;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f58110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f58111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f58112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f58113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f58114e;

    public q() {
        this(16);
    }

    private void a() {
        long[] jArr = this.f58113d;
        int length = jArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        long[] jArr2 = new long[length];
        int length2 = jArr.length;
        int i10 = this.f58110a;
        int i11 = length2 - i10;
        System.arraycopy(jArr, i10, jArr2, 0, i11);
        System.arraycopy(this.f58113d, 0, jArr2, i11, i10);
        this.f58110a = 0;
        this.f58111b = this.f58112c - 1;
        this.f58113d = jArr2;
        this.f58114e = jArr2.length - 1;
    }

    public void add(long j10) {
        if (this.f58112c == this.f58113d.length) {
            a();
        }
        int i10 = (this.f58111b + 1) & this.f58114e;
        this.f58111b = i10;
        this.f58113d[i10] = j10;
        this.f58112c++;
    }

    public void clear() {
        this.f58110a = 0;
        this.f58111b = -1;
        this.f58112c = 0;
    }

    public long element() {
        if (this.f58112c != 0) {
            return this.f58113d[this.f58110a];
        }
        throw new NoSuchElementException();
    }

    public boolean isEmpty() {
        return this.f58112c == 0;
    }

    public long remove() {
        int i10 = this.f58112c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f58113d;
        int i11 = this.f58110a;
        long j10 = jArr[i11];
        this.f58110a = this.f58114e & (i11 + 1);
        this.f58112c = i10 - 1;
        return j10;
    }

    public int size() {
        return this.f58112c;
    }

    public q(int i10) {
        Assertions.checkArgument(i10 >= 0 && i10 <= 1073741824);
        i10 = i10 == 0 ? 1 : i10;
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f58110a = 0;
        this.f58111b = -1;
        this.f58112c = 0;
        long[] jArr = new long[i10];
        this.f58113d = jArr;
        this.f58114e = jArr.length - 1;
    }
}
