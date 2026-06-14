package com.instagram.common.viewpoint.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2076Pd implements InterfaceC2401aq {
    public static byte[] A01;
    public final /* synthetic */ ViewOnClickListenerC16246x A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-36, -38, -52, -39, -58, -55, -36, -51, -51, -52, -39, -52, -53, -58, -54, -45, -48, -54, -46, -58, -48, -56, -55, -58, -43, -56, -35, -48, -50, -56, -37, -48, -42, -43};
    }

    public C2076Pd(ViewOnClickListenerC16246x viewOnClickListenerC16246x) {
        this.A00 = viewOnClickListenerC16246x;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2401aq
    public final void AF7(String str) {
        this.A00.A0C.setProgress(100);
        ((PZ) this.A00).A05 = false;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2401aq
    public final void AF9(String str) {
        ((PZ) this.A00).A05 = true;
        this.A00.A0F.setUrl(str);
        if (this.A00.A00 > 1) {
            this.A00.A0I(A00(0, 34, 31));
        }
        ViewOnClickListenerC16246x.A02(this.A00);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2401aq
    public final void AFY(int i10) {
        if (((PZ) this.A00).A05) {
            this.A00.A0C.setProgress(i10);
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2401aq
    public final void AFb(String str) {
        this.A00.A0F.setTitle(str);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2401aq
    public final void AFe() {
        this.A00.A0B.ADJ(14);
    }
}
