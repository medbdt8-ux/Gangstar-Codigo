package e8;

import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f54621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f54623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54624d;

    public q(byte[] bArr) {
        this.f54621a = bArr;
        this.f54622b = bArr.length;
    }

    private void a() {
        int i10;
        int i11 = this.f54623c;
        Assertions.checkState(i11 >= 0 && (i11 < (i10 = this.f54622b) || (i11 == i10 && this.f54624d == 0)));
    }

    public int bitsLeft() {
        return ((this.f54622b - this.f54623c) * 8) - this.f54624d;
    }

    public int getPosition() {
        return (this.f54623c * 8) + this.f54624d;
    }

    public boolean readBit() {
        boolean z10 = (((this.f54621a[this.f54623c] & 255) >> this.f54624d) & 1) == 1;
        skipBits(1);
        return z10;
    }

    public int readBits(int i10) {
        int i11 = this.f54623c;
        int iMin = Math.min(i10, 8 - this.f54624d);
        int i12 = i11 + 1;
        int i13 = ((this.f54621a[i11] & 255) >> this.f54624d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.f54621a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        skipBits(i10);
        return i14;
    }

    public void reset() {
        this.f54623c = 0;
        this.f54624d = 0;
    }

    public void setPosition(int i10) {
        int i11 = i10 / 8;
        this.f54623c = i11;
        this.f54624d = i10 - (i11 * 8);
        a();
    }

    public void skipBits(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f54623c + i11;
        this.f54623c = i12;
        int i13 = this.f54624d + (i10 - (i11 * 8));
        this.f54624d = i13;
        if (i13 > 7) {
            this.f54623c = i12 + 1;
            this.f54624d = i13 - 8;
        }
        a();
    }
}
