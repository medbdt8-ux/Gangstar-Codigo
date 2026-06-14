package com.instagram.common.viewpoint.core;

import androidx.media3.exoplayer.RendererCapabilities;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract /* synthetic */ class AbstractC16357i {
    public static int A00(int i10) {
        return A06(i10, 0, 0);
    }

    public static int A01(int i10) {
        return i10 & 24;
    }

    public static int A02(int i10) {
        return i10 & RendererCapabilities.MODE_SUPPORT_MASK;
    }

    public static int A03(int i10) {
        return i10 & 7;
    }

    public static int A04(int i10) {
        return i10 & 64;
    }

    public static int A05(int i10) {
        return i10 & 32;
    }

    public static int A06(int i10, int i11, int i12) {
        return A07(i10, i11, i12, 0, 128);
    }

    public static int A07(int i10, int i11, int i12, int i13, int i14) {
        return i10 | i11 | i12 | i13 | i14;
    }
}
