package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.os.Looper;
import com.kpadplayer.general.utils.ConstantDef;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3355r5 {
    public static C3355r5 A03;
    public static InterfaceC3378rX A04;
    public static byte[] A05;
    public static String[] A06 = {"5DKKU3xZINN65fryyoBt5QQPLIMTkohn", "LFzimA69beWaSFXyztzupLxdNfHOQ", "XSuolM5aqTyza3oApgyv2R2QmsMDCJc3", "zWK24MgLV", ConstantDef.SDK_CONTENT_VERSION, "qJClZMWv8", "0fmkfxUqb1vnRdlz6H0UDHtVT1WIbpOa", "oRXxD"};
    public final ViewpointQeConfig A00;
    public final ViewpointRegistry A01;
    public final C3365rF A02;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b10 = bArrCopyOfRange[i13];
            if (A06[4].length() == 19) {
                throw new RuntimeException();
            }
            A06[6] = "At1Zr1oMV19x7NxsOWFoG9shzyjt72Ks";
            bArrCopyOfRange[i13] = (byte) ((b10 - i12) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{-89, -74, -87, -91, -72, -87};
    }

    static {
        A03();
        A03 = null;
        A04 = null;
    }

    public C3355r5(ViewpointQeConfig viewpointQeConfig, AbstractC3370rL abstractC3370rL, C3365rF c3365rF, ViewpointRegistry viewpointRegistry) {
        this.A00 = viewpointQeConfig;
        this.A01 = viewpointRegistry;
        this.A02 = c3365rF;
        abstractC3370rL.A03(new C1700Aj(c3365rF));
    }

    public static ScanDelayController A00(int i10) {
        if (0 == 0) {
            return null;
        }
        throw new NullPointerException(A02(0, 6, 61));
    }

    public static C3355r5 A01(ViewpointQeConfig viewpointQeConfig, AbstractC3370rL abstractC3370rL, InterfaceC3375rQ interfaceC3375rQ, InterfaceC1701Al interfaceC1701Al, ViewpointAutoOcclusion viewpointAutoOcclusion) {
        C3355r5 c3355r5 = A03;
        if (c3355r5 != null) {
            return c3355r5;
        }
        ViewpointRegistry viewpointRegistry = new ViewpointRegistry(viewpointQeConfig);
        CK ck = CK.A00;
        Handler handler = new Handler(Looper.getMainLooper());
        A00(100);
        return new C3355r5(viewpointQeConfig, abstractC3370rL, new C3365rF(viewpointQeConfig, interfaceC3375rQ, ck, interfaceC1701Al, viewpointRegistry, viewpointAutoOcclusion, handler, null), viewpointRegistry);
    }

    public final void A04(InterfaceC3369rK interfaceC3369rK) {
        this.A02.A0H(interfaceC3369rK);
    }

    public final void A05(InterfaceC3367rI interfaceC3367rI) {
        this.A02.A0I(interfaceC3367rI);
    }

    public final void A06(DspViewableNode dspViewableNode) {
        A07(dspViewableNode, null);
    }

    public final void A07(DspViewableNode dspViewableNode, C3376rU c3376rU) {
        if (this.A00.A00 && c3376rU != null) {
            this.A01.A06(dspViewableNode, c3376rU);
        } else {
            this.A01.A05(dspViewableNode);
        }
    }

    public final void A08(DspViewableNode dspViewableNode, C3376rU c3376rU, C3372rN c3372rN) {
        if (this.A00.A00 && c3376rU != null) {
            this.A01.A07(dspViewableNode, c3376rU, c3372rN);
        } else {
            this.A01.A08(dspViewableNode, c3372rN);
        }
    }

    public final void A09(DspViewableNode dspViewableNode, C3372rN c3372rN) {
        A08(dspViewableNode, null, c3372rN);
    }
}
