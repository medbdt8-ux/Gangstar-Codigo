package com.google.android.exoplayer2.mediacodec;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23114a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23115b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23116c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f23117d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23118e;

    public k() {
        this.f23118e = r0.length - 1;
    }

    private void a() {
        int[] iArr = this.f23117d;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i10 = this.f23114a;
        int i11 = length2 - i10;
        System.arraycopy(iArr, i10, iArr2, 0, i11);
        System.arraycopy(this.f23117d, 0, iArr2, i11, i10);
        this.f23114a = 0;
        this.f23115b = this.f23116c - 1;
        this.f23117d = iArr2;
        this.f23118e = iArr2.length - 1;
    }

    public void add(int i10) {
        if (this.f23116c == this.f23117d.length) {
            a();
        }
        int i11 = (this.f23115b + 1) & this.f23118e;
        this.f23115b = i11;
        this.f23117d[i11] = i10;
        this.f23116c++;
    }

    public int capacity() {
        return this.f23117d.length;
    }

    public void clear() {
        this.f23114a = 0;
        this.f23115b = -1;
        this.f23116c = 0;
    }

    public boolean isEmpty() {
        return this.f23116c == 0;
    }

    public int remove() {
        int i10 = this.f23116c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f23117d;
        int i11 = this.f23114a;
        int i12 = iArr[i11];
        this.f23114a = (i11 + 1) & this.f23118e;
        this.f23116c = i10 - 1;
        return i12;
    }

    public int size() {
        return this.f23116c;
    }
}
