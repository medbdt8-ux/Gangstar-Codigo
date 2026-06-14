package io.odeeo.internal.r;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f74538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f74539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f74540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74541e;

    public r(int i10, int i11) {
        this.f74537a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f74540d = bArr;
        bArr[2] = 1;
    }

    public void appendToNalUnit(byte[] bArr, int i10, int i11) {
        if (this.f74538b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f74540d;
            int length = bArr2.length;
            int i13 = this.f74541e + i12;
            if (length < i13) {
                this.f74540d = Arrays.copyOf(bArr2, i13 * 2);
            }
            System.arraycopy(bArr, i10, this.f74540d, this.f74541e, i12);
            this.f74541e += i12;
        }
    }

    public boolean endNalUnit(int i10) {
        if (!this.f74538b) {
            return false;
        }
        this.f74541e -= i10;
        this.f74538b = false;
        this.f74539c = true;
        return true;
    }

    public boolean isCompleted() {
        return this.f74539c;
    }

    public void reset() {
        this.f74538b = false;
        this.f74539c = false;
    }

    public void startNalUnit(int i10) {
        io.odeeo.internal.s0.a.checkState(!this.f74538b);
        boolean z10 = i10 == this.f74537a;
        this.f74538b = z10;
        if (z10) {
            this.f74541e = 3;
            this.f74539c = false;
        }
    }
}
