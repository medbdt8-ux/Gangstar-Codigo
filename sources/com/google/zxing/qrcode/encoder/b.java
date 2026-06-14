package com.google.zxing.qrcode.encoder;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[][] f30882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f30883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30884c;

    public b(int i10, int i11) {
        this.f30882a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.f30883b = i10;
        this.f30884c = i11;
    }

    public void clear(byte b10) {
        for (byte[] bArr : this.f30882a) {
            Arrays.fill(bArr, b10);
        }
    }

    public byte get(int i10, int i11) {
        return this.f30882a[i11][i10];
    }

    public byte[][] getArray() {
        return this.f30882a;
    }

    public int getHeight() {
        return this.f30884c;
    }

    public int getWidth() {
        return this.f30883b;
    }

    public void set(int i10, int i11, byte b10) {
        this.f30882a[i11][i10] = b10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f30883b * 2 * this.f30884c) + 2);
        for (int i10 = 0; i10 < this.f30884c; i10++) {
            byte[] bArr = this.f30882a[i10];
            for (int i11 = 0; i11 < this.f30883b; i11++) {
                byte b10 = bArr[i11];
                if (b10 == 0) {
                    sb2.append(" 0");
                } else if (b10 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }

    public void set(int i10, int i11, int i12) {
        this.f30882a[i11][i10] = (byte) i12;
    }

    public void set(int i10, int i11, boolean z10) {
        this.f30882a[i11][i10] = z10 ? (byte) 1 : (byte) 0;
    }
}
