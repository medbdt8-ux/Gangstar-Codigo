package io.odeeo.internal.t;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75051a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f75052b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f75053c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f75054d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f75055e = 15;

    public final void a() {
        int[] iArr = this.f75054d;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i10 = this.f75051a;
        int i11 = length2 - i10;
        System.arraycopy(iArr, i10, iArr2, 0, i11);
        System.arraycopy(this.f75054d, 0, iArr2, i11, i10);
        this.f75051a = 0;
        this.f75052b = this.f75053c - 1;
        this.f75054d = iArr2;
        this.f75055e = length - 1;
    }

    public void add(int i10) {
        if (this.f75053c == this.f75054d.length) {
            a();
        }
        int i11 = (this.f75052b + 1) & this.f75055e;
        this.f75052b = i11;
        this.f75054d[i11] = i10;
        this.f75053c++;
    }

    public int capacity() {
        return this.f75054d.length;
    }

    public void clear() {
        this.f75051a = 0;
        this.f75052b = -1;
        this.f75053c = 0;
    }

    public boolean isEmpty() {
        return this.f75053c == 0;
    }

    public int remove() {
        int i10 = this.f75053c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f75054d;
        int i11 = this.f75051a;
        int i12 = iArr[i11];
        this.f75051a = (i11 + 1) & this.f75055e;
        this.f75053c = i10 - 1;
        return i12;
    }

    public int size() {
        return this.f75053c;
    }
}
