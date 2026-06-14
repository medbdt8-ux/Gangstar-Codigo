package l2;

import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f79719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f79720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f79721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79722d;

    public p(byte[] bArr) {
        this.f79719a = bArr;
        this.f79720b = bArr.length;
    }

    private void a() {
        int i10;
        int i11 = this.f79721c;
        Assertions.checkState(i11 >= 0 && (i11 < (i10 = this.f79720b) || (i11 == i10 && this.f79722d == 0)));
    }

    public int bitsLeft() {
        return ((this.f79720b - this.f79721c) * 8) - this.f79722d;
    }

    public int getPosition() {
        return (this.f79721c * 8) + this.f79722d;
    }

    public boolean readBit() {
        boolean z10 = (((this.f79719a[this.f79721c] & 255) >> this.f79722d) & 1) == 1;
        skipBits(1);
        return z10;
    }

    public int readBits(int i10) {
        int i11 = this.f79721c;
        int iMin = Math.min(i10, 8 - this.f79722d);
        int i12 = i11 + 1;
        int i13 = ((this.f79719a[i11] & 255) >> this.f79722d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.f79719a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        skipBits(i10);
        return i14;
    }

    public void reset() {
        this.f79721c = 0;
        this.f79722d = 0;
    }

    public void setPosition(int i10) {
        int i11 = i10 / 8;
        this.f79721c = i11;
        this.f79722d = i10 - (i11 * 8);
        a();
    }

    public void skipBits(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f79721c + i11;
        this.f79721c = i12;
        int i13 = this.f79722d + (i10 - (i11 * 8));
        this.f79722d = i13;
        if (i13 > 7) {
            this.f79721c = i12 + 1;
            this.f79722d = i13 - 8;
        }
        a();
    }
}
