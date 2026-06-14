package io.odeeo.internal.p;

import androidx.annotation.Nullable;
import io.odeeo.internal.i.x;
import io.odeeo.internal.s0.p;

/* JADX INFO: loaded from: classes10.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f73763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f73764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x.a f73765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final byte[] f73767e;

    public l(boolean z10, @Nullable String str, int i10, byte[] bArr, int i11, int i12, @Nullable byte[] bArr2) {
        io.odeeo.internal.s0.a.checkArgument((bArr2 == null) ^ (i10 == 0));
        this.f73763a = z10;
        this.f73764b = str;
        this.f73766d = i10;
        this.f73767e = bArr2;
        this.f73765c = new x.a(a(str), bArr, i11, i12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int a(@Nullable String str) {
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
                p.w("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
