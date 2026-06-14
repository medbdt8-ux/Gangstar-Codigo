package com.instagram.common.viewpoint.core;

import android.content.Intent;
import android.text.TextUtils;
import com.applovin.shadow.okio.Utf8;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2041Nu {
    public static byte[] A05;
    public static String[] A06 = {"SwW", "nKJOmWTx3LjNZvOp7YbBROgXIyGkfXUh", "cNvS8LZQYgXEdOP85dYAvAy4C3J", "ICxq6EmLG0dgZi7UJ5PBV2wBsvrmCfpb", "tKedy3gZYTLe", "bmz0vq", "hvIAQTYE0cdtFIL2", "tj9oqRvQS19ndgZTuA"};
    public C2169Sx A00;
    public EnumC2424bD A01 = EnumC2424bD.A05;
    public ArrayList<C2547dC> A02 = new ArrayList<>();
    public final NQ A03;
    public final InterfaceC2040Nt A04;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A05 = new byte[]{-35, 23, 35, 28, 27, -66, -29, -23, -38, -25, -29, -42, -31, -107, -70, -25, -25, -28, -25, -107, -89, -91, -91, -85, -107, -20, -34, -23, -35, -28, -22, -23, -107, -42, -107, -21, -42, -31, -34, -39, -107, -74, -39, -66, -29, -37, -28, -93, 21, 24, 19, 24, 21, 40, 21, 19, 22, 41, 34, 24, 32, 25, -29, -14, -21, -36, -31, -38, -30, -25, -40, -23, -38, -21, -38, -26, -20, 18, 23, 16, 24, 29, 20, 19, -16, 19, -13, 16, 35, 16, -15, 36, 29, 19, 27, 20, Utf8.REPLACEMENT_BYTE, 68, 74, 59, 72, 73, 74, Utf8.REPLACEMENT_BYTE, 74, Utf8.REPLACEMENT_BYTE, 55, 66};
    }

    static {
        A06();
    }

    public C2041Nu(C2763gi c2763gi, O8 o82, InterfaceC2040Nt interfaceC2040Nt, String str) {
        JSONObject dataObject = o82.A03();
        this.A03 = A01(c2763gi, o82, str, dataObject);
        this.A04 = interfaceC2040Nt;
    }

    private AdError A00(C2763gi c2763gi, AbstractC2928jd abstractC2928jd) {
        if (abstractC2928jd == null || abstractC2928jd.A2G().isEmpty()) {
            c2763gi.A08().ABC(A04(62, 3, 33), AbstractC2175Td.A0Z, new C2176Te(A04(5, 43, 20)));
            return AdError.internalError(2006);
        }
        return null;
    }

    public static NQ A01(C2763gi c2763gi, O8 o82, String str, JSONObject jSONObject) {
        NQ nqA00 = null;
        if (jSONObject.has(A04(65, 12, 24))) {
            try {
                nqA00 = C2922jT.A01(jSONObject, c2763gi, true);
                nqA00.A1Q(true);
                nqA00.A1N(A04(96, 12, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
            } catch (JSONException unused) {
            }
        }
        if (nqA00 == null) {
            nqA00 = C16407n.A00(jSONObject, c2763gi);
        }
        nqA00.A1M(str);
        C2195Tx c2195TxA01 = o82.A01();
        if (c2195TxA01 != null) {
            nqA00.A1I(c2195TxA01.A06());
        }
        return nqA00;
    }

    private C2169Sx A03(C2763gi c2763gi) {
        return this.A00 != null ? this.A00 : new C2169Sx(c2763gi);
    }

    private void A08(C2763gi c2763gi, C16407n c16407n) {
        C2035No playableData = c16407n.A29().A0H().A07();
        A0B(playableData != null ? playableData.A0H() : EnumC2424bD.A05);
        C2908jC c2908jC = new C2908jC(this);
        C2169Sx c2169Sx = new C2169Sx(c2763gi);
        boolean z10 = C2213Up.A2H(c2763gi) && SN.A0A(c16407n.A1H());
        if (z10) {
            SN unifiedAssetsLoader = new SN(c2169Sx, c16407n.A1H(), c16407n.A10(), c16407n.A1D(), z10, new C2907jB(this));
            c2169Sx.A0e(new VI(c16407n.A2E(), c2763gi.A0A()));
            unifiedAssetsLoader.A0B();
            return;
        }
        O5.A02(c2763gi, c16407n, true, c2908jC);
    }

    private void A09(C2763gi c2763gi, EnumSet<CacheFlag> enumSet, AbstractC2928jd abstractC2928jd, int i10, InterfaceC2040Nt interfaceC2040Nt) {
        boolean isDSL = abstractC2928jd.A1g();
        C2169Sx c2169SxA03 = A03(c2763gi);
        c2169SxA03.A0e(new VI(abstractC2928jd.A2E(), c2763gi.A0A()));
        boolean z10 = C2213Up.A2H(c2763gi) && SN.A0A(abstractC2928jd.A1H());
        if (z10) {
            new SN(c2169SxA03, abstractC2928jd.A1H(), abstractC2928jd.A10(), abstractC2928jd.A1D(), z10, new C2911jF(this, c2763gi, isDSL, abstractC2928jd, interfaceC2040Nt)).A0B();
            return;
        }
        String strA04 = A04(96, 12, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        if (isDSL) {
            C2165St c2165St = new C2165St(abstractC2928jd.A0x(), abstractC2928jd.A1D(), strA04);
            c2165St.A04 = true;
            c2165St.A03 = A04(0, 5, 78);
            c2169SxA03.A0Y(c2165St);
        }
        c2169SxA03.A0d(new C2167Sv(abstractC2928jd.A2C().A01(), C2600e4.A04, C2600e4.A04, abstractC2928jd.A1D(), A04(96, 12, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)));
        boolean isUnifiedAssetsLoaderEnabled = enumSet.contains(CacheFlag.VIDEO);
        int i11 = 0;
        boolean zA30 = C2213Up.A30(c2763gi, C2690fX.A03());
        for (NR nr : abstractC2928jd.A2G()) {
            C2167Sv c2167Sv = new C2167Sv(nr.A0H().A08(), O1.A00(nr.A0H()), O1.A01(nr.A0H()), abstractC2928jd.A1D(), A04(96, 12, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
            if (i11 == 0) {
                c2169SxA03.A0c(c2167Sv);
            } else {
                c2169SxA03.A0d(c2167Sv);
            }
            Iterator<String> it = nr.A0K().A02().iterator();
            while (it.hasNext()) {
                c2169SxA03.A0d(new C2167Sv(it.next(), -1, -1, abstractC2928jd.A1D(), A04(96, 12, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)));
            }
            if (isUnifiedAssetsLoaderEnabled && !TextUtils.isEmpty(nr.A0H().A09())) {
                C2165St c2165St2 = new C2165St(nr.A0H().A09(), abstractC2928jd.A1D(), A04(96, 12, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), nr.A0H().A06());
                c2165St2.A04 = false;
                if (i11 == 0) {
                    if (isDSL && !zA30) {
                        c2169SxA03.A0Y(c2165St2);
                    } else {
                        c2169SxA03.A0b(c2165St2);
                    }
                } else if (isDSL && !zA30) {
                    c2169SxA03.A0Z(c2165St2);
                } else {
                    c2169SxA03.A0a(c2165St2);
                }
            }
            i11++;
        }
        if (abstractC2928jd.A1W() && !TextUtils.isEmpty(abstractC2928jd.A11())) {
            c2169SxA03.A0d(new C2167Sv(abstractC2928jd.A11(), C2077Pe.A0A, C2077Pe.A0A, abstractC2928jd.A1D(), A04(96, 12, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)));
        }
        O0.A00(abstractC2928jd, c2169SxA03, strA04);
        c2169SxA03.A0X(new C2909jD(this, c2763gi, isDSL, abstractC2928jd, interfaceC2040Nt), new C2162Sq(abstractC2928jd.A1D(), strA04, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A(C2763gi c2763gi, EnumSet<CacheFlag> enumSet, C2922jT c2922jT, AbstractC2928jd abstractC2928jd, int i10, InterfaceC2040Nt interfaceC2040Nt) {
        A09(c2763gi, enumSet, abstractC2928jd, i10, new C2913jH(this, c2763gi, abstractC2928jd, c2922jT, i10, interfaceC2040Nt, enumSet));
    }

    private void A0B(EnumC2424bD enumC2424bD) {
        this.A01 = enumC2424bD;
    }

    private boolean A0C(C2763gi c2763gi, AbstractC2928jd abstractC2928jd) {
        AdError adErrorA00 = A00(c2763gi, abstractC2928jd);
        if (adErrorA00 != null) {
            this.A04.ACo(adErrorA00);
            return true;
        }
        return false;
    }

    public final NQ A0D() {
        return this.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        return com.instagram.common.viewpoint.core.WK.A0C;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.instagram.common.viewpoint.core.WK A0E() {
        /*
            r5 = this;
            com.facebook.ads.redexgen.X.NQ r0 = r5.A03
            boolean r0 = r0.A1b()
            if (r0 == 0) goto Lb
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A04
            return r0
        Lb:
            com.facebook.ads.redexgen.X.NQ r4 = r5.A03
            com.facebook.ads.redexgen.X.jd r4 = (com.instagram.common.viewpoint.core.AbstractC2928jd) r4
            boolean r0 = r4.A1g()
            if (r0 == 0) goto L18
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A06
            return r0
        L18:
            java.util.List r0 = r4.A2G()
            int r1 = r0.size()
            r0 = 1
            if (r1 <= r0) goto L26
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0A
            return r0
        L26:
            com.facebook.ads.redexgen.X.NR r0 = r4.A29()
            com.facebook.ads.redexgen.X.NU r0 = r0.A0H()
            com.facebook.ads.redexgen.X.No r3 = r0.A07()
            java.lang.String[] r1 = com.instagram.common.viewpoint.core.C2041Nu.A06
            r0 = 4
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 14
            if (r1 == r0) goto L9f
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C2041Nu.A06
            java.lang.String r1 = "HO5lN2vl3hawZ3xdOTbB4PXxItmZOFKM"
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "QabHGQsenJFHZf5mHftqzVXi6FXcwsQx"
            r0 = 3
            r2[r0] = r1
            if (r3 == 0) goto L7a
            boolean r0 = r4.A1n()
            if (r0 != 0) goto L71
            boolean r3 = r4.A1u()
            java.lang.String[] r1 = com.instagram.common.viewpoint.core.C2041Nu.A06
            r0 = 0
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 2
            if (r1 == r0) goto L74
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C2041Nu.A06
            java.lang.String r1 = "iV2CDA2M2IfUZLXvhnmiNr1pV0Sur2CQ"
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "GDT4frbvCKvkZrCQcOaJTMqN9T6RIdn0"
            r0 = 3
            r2[r0] = r1
            if (r3 == 0) goto L77
        L71:
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0E
            return r0
        L74:
            if (r3 == 0) goto L77
            goto L71
        L77:
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0C
            return r0
        L7a:
            boolean r3 = r5.A0L(r4)
            java.lang.String[] r1 = com.instagram.common.viewpoint.core.C2041Nu.A06
            r0 = 0
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 2
            if (r1 == r0) goto L99
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C2041Nu.A06
            java.lang.String r1 = "iDu"
            r0 = 0
            r2[r0] = r1
            if (r3 == 0) goto L96
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0D
            return r0
        L96:
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0B
            return r0
        L99:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L9f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.C2041Nu.A0E():com.facebook.ads.redexgen.X.WK");
    }

    public final EnumC2424bD A0F() {
        return this.A01;
    }

    public final String A0G() {
        if (this.A03.A1b()) {
            return ((C2922jT) this.A03).A2A();
        }
        return ((AbstractC2928jd) this.A03).A2E();
    }

    public final void A0H() {
        this.A04.AKX();
    }

    public final void A0I(Intent intent, RewardData rewardData, String str) {
        this.A03.A1K(rewardData);
        this.A03.A1O(str);
        if (A0D().A1b()) {
            intent.putExtra(A04(77, 19, 78), this.A03);
        }
        intent.putExtra(A04(48, 14, 83), this.A03);
    }

    public final void A0J(C2763gi c2763gi, EnumSet<CacheFlag> enumSet) {
        if (A0E() == WK.A04) {
            C2922jT c2922jT = (C2922jT) this.A03;
            AbstractC2928jd abstractC2928jdA26 = c2922jT.A26();
            if (A0C(c2763gi, abstractC2928jdA26) || abstractC2928jdA26 == null) {
                return;
            }
            this.A04.AHY();
            A0A(c2763gi, enumSet, c2922jT, abstractC2928jdA26, 0, this.A04);
            return;
        }
        AbstractC2928jd abstractC2928jd = (AbstractC2928jd) this.A03;
        if (A06[5].length() == 0) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[1] = "h3j4XQE4N9RDZ4AU6tvjsFYKX3e30HKG";
        strArr[3] = "lDhcJ7lgFtqhZjTb781X3zaoWDc2BWUc";
        if (A0C(c2763gi, abstractC2928jd)) {
            return;
        }
        this.A04.AHY();
        if (A0E() == WK.A0C) {
            C16407n c16407n = (C16407n) this.A03;
            String[] strArr2 = A06;
            if (strArr2[2].length() != strArr2[6].length()) {
                A06[7] = "0uVLF1bkkTEn2WeYm46QMmOd1A6";
                A08(c2763gi, c16407n);
                return;
            } else {
                A08(c2763gi, c16407n);
                return;
            }
        }
        A09(c2763gi, enumSet, (C16407n) this.A03, -1, this.A04);
    }

    public final boolean A0K() {
        return this.A03.A1U();
    }

    public final boolean A0L(AbstractC2928jd abstractC2928jd) {
        return !TextUtils.isEmpty(abstractC2928jd.A29().A0H().A09());
    }
}
