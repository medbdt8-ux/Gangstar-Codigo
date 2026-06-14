package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f22812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22813e;

    public t(int i10, int i11) {
        this.f22809a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f22812d = bArr;
        bArr[2] = 1;
    }

    public void appendToNalUnit(byte[] bArr, int i10, int i11) {
        if (this.f22810b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f22812d;
            int length = bArr2.length;
            int i13 = this.f22813e;
            if (length < i13 + i12) {
                this.f22812d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f22812d, this.f22813e, i12);
            this.f22813e += i12;
        }
    }

    public boolean endNalUnit(int i10) {
        if (!this.f22810b) {
            return false;
        }
        this.f22813e -= i10;
        this.f22810b = false;
        this.f22811c = true;
        return true;
    }

    public boolean isCompleted() {
        return this.f22811c;
    }

    public void reset() {
        this.f22810b = false;
        this.f22811c = false;
    }

    public void startNalUnit(int i10) {
        Assertions.checkState(!this.f22810b);
        boolean z10 = i10 == this.f22809a;
        this.f22810b = z10;
        if (z10) {
            this.f22813e = 3;
            this.f22811c = false;
        }
    }
}
