package com.instagram.common.viewpoint.core;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1703Ao implements SharedViewpointManager {
    public static boolean A07;
    public static byte[] A08;
    public InterfaceC3379rY A00;
    public InterfaceC3367rI A01;
    public C3355r5 A02;
    public final InterfaceC3368rJ A04;
    public final ViewpointQeConfig A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC3367rI A03 = new C1704Ap(this);

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{-28};
    }

    static {
        A04();
        A07 = false;
    }

    public C1703Ao(ViewpointQeConfig viewpointQeConfig, InterfaceC3379rY interfaceC3379rY, InterfaceC3368rJ interfaceC3368rJ) {
        this.A05 = viewpointQeConfig;
        this.A00 = interfaceC3379rY;
        this.A04 = interfaceC3368rJ;
    }

    public static C1703Ao A01() {
        return new C1703Ao(new ViewpointQeConfig(), new C1706Ar(), null);
    }

    private void A05(AbstractC3370rL abstractC3370rL, InterfaceC3375rQ interfaceC3375rQ, InterfaceC1701Al interfaceC1701Al, ViewpointAutoOcclusion viewpointAutoOcclusion) {
        this.A02 = C3355r5.A01(this.A05, abstractC3370rL, interfaceC3375rQ, interfaceC1701Al, viewpointAutoOcclusion);
        if (0 != 0) {
            this.A02.A04(null);
        }
        this.A02.A05(this.A03);
    }

    private void A06(DspViewableNode dspViewableNode, C3376rU c3376rU) {
        C3355r5 c3355r5 = this.A02;
        if (c3355r5 != null && dspViewableNode != null) {
            if (this.A05.A00 && c3376rU != null) {
                c3355r5.A07(dspViewableNode, c3376rU);
            } else {
                c3355r5.A06(dspViewableNode);
            }
        }
    }

    private void A07(DspViewableNode dspViewableNode, C3376rU c3376rU, C3372rN c3372rN) {
        C3355r5 c3355r5 = this.A02;
        if (c3355r5 != null && dspViewableNode != null && c3372rN != null) {
            if (this.A05.A00 && c3376rU != null) {
                c3372rN.A02 = dspViewableNode.hashCode() + A02(0, 1, 27) + c3372rN.A08 + c3376rU;
                c3355r5.A08(dspViewableNode, c3376rU, c3372rN);
            } else {
                c3355r5.A09(dspViewableNode, c3372rN);
            }
        }
    }

    public final void A08(View view) {
        A06(view != null ? ViewpointViewNode.A00(view) : null, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.rN != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public final void A09(View view, C3372rN<?, ?> c3372rN) {
        A07(view != null ? ViewpointViewNode.A00(view) : null, null, c3372rN);
    }

    public final void A0A(AbstractC3370rL abstractC3370rL, View view) {
        if (abstractC3370rL != null && view != null) {
            A05(abstractC3370rL, new C1705Aq(view, this.A00), new C14951u(null), null);
        }
    }
}
