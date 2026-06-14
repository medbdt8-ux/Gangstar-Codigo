package io.odeeo.internal.i;

/* JADX INFO: loaded from: classes10.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f72584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f72585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f72586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f72587d;

    public z(byte[] bArr) {
        this.f72584a = bArr;
        this.f72585b = bArr.length;
    }

    public final void a() {
        int i10;
        int i11 = this.f72586c;
        io.odeeo.internal.s0.a.checkState(i11 >= 0 && (i11 < (i10 = this.f72585b) || (i11 == i10 && this.f72587d == 0)));
    }

    public int bitsLeft() {
        return ((this.f72585b - this.f72586c) * 8) - this.f72587d;
    }

    public int getPosition() {
        return (this.f72586c * 8) + this.f72587d;
    }

    public boolean readBit() {
        boolean z10 = (((this.f72584a[this.f72586c] & 255) >> this.f72587d) & 1) == 1;
        skipBits(1);
        return z10;
    }

    public int readBits(int i10) {
        int i11 = this.f72586c;
        int iMin = Math.min(i10, 8 - this.f72587d);
        int i12 = i11 + 1;
        int i13 = ((this.f72584a[i11] & 255) >> this.f72587d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.f72584a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        skipBits(i10);
        return i14;
    }

    public void reset() {
        this.f72586c = 0;
        this.f72587d = 0;
    }

    public void setPosition(int i10) {
        int i11 = i10 / 8;
        this.f72586c = i11;
        this.f72587d = i10 - (i11 * 8);
        a();
    }

    public void skipBits(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f72586c + i11;
        this.f72586c = i12;
        int i13 = this.f72587d + (i10 - (i11 * 8));
        this.f72587d = i13;
        if (i13 > 7) {
            this.f72586c = i12 + 1;
            this.f72587d = i13 - 8;
        }
        a();
    }
}
