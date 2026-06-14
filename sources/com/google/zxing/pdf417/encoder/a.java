package com.google.zxing.pdf417.encoder;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f30789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30792d;

    a(int i10, int i11) {
        b[] bVarArr = new b[i10];
        this.f30789a = bVarArr;
        int length = bVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f30789a[i12] = new b(((i11 + 4) * 17) + 1);
        }
        this.f30792d = i11 * 17;
        this.f30791c = i10;
        this.f30790b = -1;
    }

    b a() {
        return this.f30789a[this.f30790b];
    }

    void b() {
        this.f30790b++;
    }

    public byte[][] getMatrix() {
        return getScaledMatrix(1, 1);
    }

    public byte[][] getScaledMatrix(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f30791c * i11, this.f30792d * i10);
        int i12 = this.f30791c * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.f30789a[i13 / i11].b(i10);
        }
        return bArr;
    }
}
