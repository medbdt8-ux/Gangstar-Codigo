package io.bidmachine.media3.extractor.mp4;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.extractor.k;

/* JADX INFO: loaded from: classes9.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f62066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f62067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k.a f62068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f62069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f62070e;

    public n(boolean z10, @Nullable String str, int i10, byte[] bArr, int i11, int i12, @Nullable byte[] bArr2) {
        Assertions.checkArgument((bArr2 == null) ^ (i10 == 0));
        this.f62066a = z10;
        this.f62067b = str;
        this.f62069d = i10;
        this.f62070e = bArr2;
        this.f62068c = new k.a(a(str), bArr, i11, i12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int a(String str) {
        if (str == null) {
            return 1;
        }
        byte b10 = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals("cbc1")) {
                    b10 = 0;
                }
                break;
            case 3046671:
                if (str.equals("cbcs")) {
                    b10 = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b10 = 2;
                }
                break;
            case 3049895:
                if (str.equals("cens")) {
                    b10 = 3;
                }
                break;
        }
        switch (b10) {
            case 0:
            case 1:
                return 2;
            default:
                Log.w("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
