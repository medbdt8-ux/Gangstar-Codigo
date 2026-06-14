package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f17518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17519e;

    public r(int i10) {
        this.f17515a = i10;
        byte[] bArr = new byte[Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE];
        this.f17518d = bArr;
        bArr[2] = 1;
    }

    public final void a(byte[] bArr, int i10, int i11) {
        if (this.f17516b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f17518d;
            int length = bArr2.length;
            int i13 = this.f17519e + i12;
            if (length < i13) {
                this.f17518d = Arrays.copyOf(bArr2, i13 * 2);
            }
            System.arraycopy(bArr, i10, this.f17518d, this.f17519e, i12);
            this.f17519e += i12;
        }
    }

    public final void b(int i10) {
        if (this.f17516b) {
            throw new IllegalStateException();
        }
        boolean z10 = i10 == this.f17515a;
        this.f17516b = z10;
        if (z10) {
            this.f17519e = 3;
            this.f17517c = false;
        }
    }

    public final boolean a(int i10) {
        if (!this.f17516b) {
            return false;
        }
        this.f17519e -= i10;
        this.f17516b = false;
        this.f17517c = true;
        return true;
    }
}
