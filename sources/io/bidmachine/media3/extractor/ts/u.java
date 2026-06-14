package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f62836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f62837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f62838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f62839e;

    public u(int i10, int i11) {
        this.f62835a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f62838d = bArr;
        bArr[2] = 1;
    }

    public void appendToNalUnit(byte[] bArr, int i10, int i11) {
        if (this.f62836b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f62838d;
            int length = bArr2.length;
            int i13 = this.f62839e;
            if (length < i13 + i12) {
                this.f62838d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f62838d, this.f62839e, i12);
            this.f62839e += i12;
        }
    }

    public boolean endNalUnit(int i10) {
        if (!this.f62836b) {
            return false;
        }
        this.f62839e -= i10;
        this.f62836b = false;
        this.f62837c = true;
        return true;
    }

    public boolean isCompleted() {
        return this.f62837c;
    }

    public void reset() {
        this.f62836b = false;
        this.f62837c = false;
    }

    public void startNalUnit(int i10) {
        Assertions.checkState(!this.f62836b);
        boolean z10 = i10 == this.f62835a;
        this.f62836b = z10;
        if (z10) {
            this.f62839e = 3;
            this.f62837c = false;
        }
    }
}
