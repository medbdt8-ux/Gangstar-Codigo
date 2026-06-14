package com.instagram.common.viewpoint.core;

import android.content.Intent;
import android.os.Build;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.applovin.shadow.okio.Utf8;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2130Rj {
    public static byte[] A04;
    public static String[] A05 = {"MJXAzUwyiLvMzZCrP1QJf8uMs9b", "sHuNTXgsBnW3HGqskl7KH5QkikNWpABj", "q8u9vKEVkpk3dMxroB1EFzM5kwDKfJOq", "eyGwnlQBA4bCraIcft5FxvFgN7f8TC5N", "FmmRYKiwjJl3dX1FB2pV6kIWJpsNLC6h", "flBitaWG3wpDSjkerYNuTkR3r5UhRox3", "xkUQOvOGGj42jMnQjSDdoLzQvdQiYUba", "XqZ9VL6XKZ5Y"};
    public final Intent A00;
    public final C2125Re A01;
    public final C2763gi A02;
    public final VA A03;

    public static String A0K(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 59);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0L() {
        A04 = new byte[]{99, 127, 4, 1, 58, 1, 4, 17, 4, 58, 7, 16, 11, 1, 9, 0, 43, 41, 36, 36, 45, 58, 28, 49, 56, 45, 119, 124, 117, 125, 122, 113, 112, 85, 112, 80, 117, 96, 117, 86, 97, 122, 112, 120, 113, 35, 44, 41, 49, 32, 55, 32, 33, 26, 38, 41, 44, 38, 46, 26, 33, 32, 41, 36, 60, 26, 40, 54, 123, 97, 77, 100, 32, 77, 118, 119, 97, 123, 117, 124, 116, 123, 110, 115, 108, 127, 91, 126, 94, 123, 110, 123, 88, 111, 116, 126, 118, 127, 32, 55, 37, 51, 32, 54, 55, 54, 4, 59, 54, 55, 61, 19, 54, 22, 51, 38, 51, 16, 39, 60, 54, 62, 55, 22, 9, 4, 5, 15, Utf8.REPLACEMENT_BYTE, 20, 9, 13, 5, Utf8.REPLACEMENT_BYTE, 16, 15, 12, 12, 9, 14, 7, Utf8.REPLACEMENT_BYTE, 9, 14, 20, 5, 18, 22, 1, 12};
    }

    static {
        A0L();
    }

    public C2130Rj(C2125Re c2125Re, Intent intent, VA va2, C2763gi c2763gi) {
        this.A01 = c2125Re;
        this.A00 = intent;
        this.A03 = va2;
        this.A02 = c2763gi;
    }

    private AbstractC2928jd A00() {
        int i10 = Build.VERSION.SDK_INT;
        String strA0K = A0K(80, 18, 33);
        if (i10 >= 33) {
            return (AbstractC2928jd) this.A00.getSerializableExtra(strA0K, AbstractC2928jd.class);
        }
        Intent intent = this.A00;
        String[] strArr = A05;
        if (strArr[6].charAt(13) != strArr[2].charAt(13)) {
            throw new RuntimeException();
        }
        A05[1] = "LmjecX6z1NXmevkMdudhCsYVgseeBlBL";
        return (AbstractC2928jd) intent.getSerializableExtra(strA0K);
    }

    private C2922jT A01() {
        int i10 = Build.VERSION.SDK_INT;
        String strA0K = A0K(26, 19, 47);
        if (i10 >= 33) {
            return (C2922jT) this.A00.getSerializableExtra(strA0K, C2922jT.class);
        }
        return (C2922jT) this.A00.getSerializableExtra(strA0K);
    }

    private C16407n A02() {
        int i10 = Build.VERSION.SDK_INT;
        String strA0K = A0K(2, 14, 94);
        if (i10 >= 33) {
            return (C16407n) this.A00.getSerializableExtra(strA0K, C16407n.class);
        }
        return (C16407n) this.A00.getSerializableExtra(strA0K);
    }

    private C16387l A03() {
        int i10 = Build.VERSION.SDK_INT;
        String strA0K = A0K(98, 25, 105);
        if (i10 >= 33) {
            return (C16387l) this.A00.getSerializableExtra(strA0K, C16387l.class);
        }
        return (C16387l) this.A00.getSerializableExtra(strA0K);
    }

    private InterfaceC2305Yi A05() {
        boolean booleanExtra = this.A00.getBooleanExtra(A0K(68, 12, 41), false);
        boolean isV2Design = C2213Up.A2w(this.A02);
        if (isV2Design) {
            String stringExtra = this.A00.getStringExtra(A0K(45, 23, 126));
            C2125Re c2125Re = this.A01;
            C2763gi c2763gi = this.A02;
            VA va2 = this.A03;
            C2809hS c2809hS = new C2809hS(this.A01);
            String stringExtra2 = this.A00.getStringExtra(A0K(16, 10, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE));
            if (stringExtra == null) {
                stringExtra = A0K(0, 2, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
            }
            int i10 = Integer.parseInt(stringExtra);
            String clickDelayMs = A05[5];
            if (clickDelayMs.charAt(3) != 'i') {
                throw new RuntimeException();
            }
            A05[4] = "YY09SF1W0j6b6KfCSgRusx8TJPca7HgC";
            return new ViewOnClickListenerC16246x(c2125Re, c2763gi, va2, c2809hS, stringExtra2, i10);
        }
        return new PZ(this.A01, this.A02, this.A03, new C2809hS(this.A01), booleanExtra);
    }

    private InterfaceC2305Yi A06() {
        C16407n c16407nA02 = A02();
        if (c16407nA02 == null) {
            return null;
        }
        return A08(new AnonymousClass77(this.A01), c16407nA02, c16407nA02.A1G(), new MH());
    }

    private InterfaceC2305Yi A07() {
        C16387l c16387lA03 = A03();
        if (c16387lA03 == null) {
            return null;
        }
        return A08(new AnonymousClass77(this.A01), c16387lA03, c16387lA03.A1G(), new MG());
    }

    private InterfaceC2305Yi A08(InterfaceC2304Yh interfaceC2304Yh, AbstractC2928jd abstractC2928jd, String str, ZU zu) {
        if (abstractC2928jd.A29().A0H().A07() != null) {
            C2035No c2035NoA07 = abstractC2928jd.A29().A0H().A07();
            if (abstractC2928jd.A1n()) {
                return new MW(this.A02, this.A03, interfaceC2304Yh, abstractC2928jd, c2035NoA07, str, zu);
            }
            return new NO(this.A02, this.A03, interfaceC2304Yh, abstractC2928jd, str, zu);
        }
        interfaceC2304Yh.A4j(zu.A81());
        interfaceC2304Yh.A4j(zu.A7w());
        return null;
    }

    private PJ A09(WK wk) {
        AbstractC2928jd abstractC2928jdA02;
        if (wk == WK.A0G) {
            abstractC2928jdA02 = A03();
            String[] strArr = A05;
            if (strArr[6].charAt(13) != strArr[2].charAt(13)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[6] = "BHjTvXd0Vicw2MzqRZQvpavg35ntNS6w";
            strArr2[2] = "NWBwsXtlP0iXXM4o1NBUiSzzY7vvtUxs";
            if (abstractC2928jdA02 == null) {
                return null;
            }
        } else if (wk != WK.A0A || (abstractC2928jdA02 = A02()) == null) {
            return null;
        }
        abstractC2928jdA02.A1L(this.A01.A08());
        if (abstractC2928jdA02.A1a()) {
            return new C4U(this.A02, this.A03, new C2169Sx(this.A02), new C2809hS(this.A01), abstractC2928jdA02);
        }
        return new C4T(this.A02, this.A03, new C2169Sx(this.A02), new C2809hS(this.A01), abstractC2928jdA02);
    }

    private final MT A0A() {
        return new MT(this.A02, this.A01);
    }

    private MI A0B(RelativeLayout relativeLayout) {
        MI mi = new MI(this.A02, new C2808hR(this), this.A03, new C2809hS(this.A01));
        mi.A05(relativeLayout);
        mi.A04(this.A00.getIntExtra(A0K(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 27, 91), 200));
        YB.A0N(relativeLayout, ViewCompat.MEASURED_STATE_MASK);
        return mi;
    }

    private AnonymousClass66 A0C() {
        C16407n c16407nA02 = A02();
        if (c16407nA02 == null) {
            return null;
        }
        return new AnonymousClass66(this.A02, this.A03, new C2809hS(this.A01), c16407nA02, new MH(), 1);
    }

    private AnonymousClass66 A0D() {
        C16387l c16387lA03 = A03();
        if (c16387lA03 == null) {
            return null;
        }
        return new AnonymousClass66(this.A02, this.A03, new C2809hS(this.A01), c16387lA03, new MG(), 0);
    }

    private JD A0E() {
        C2547dC c2547dCA02;
        AbstractC2928jd abstractC2928jdA00 = A00();
        if (abstractC2928jdA00 == null || (c2547dCA02 = AbstractC2548dD.A02(abstractC2928jdA00.A1D())) == null) {
            return null;
        }
        return new JD(this.A02, new C2809hS(this.A01), c2547dCA02, abstractC2928jdA00.A2E());
    }

    private C1845Ge A0F(WK wk) {
        ZU mg;
        InterfaceC2304Yh anonymousClass77;
        C2922jT c2922jTA01 = A01();
        if (c2922jTA01 == null) {
            return null;
        }
        if (wk == WK.A04) {
            mg = new MH();
            anonymousClass77 = new C2809hS(this.A01);
        } else {
            mg = new MG();
            anonymousClass77 = new AnonymousClass77(this.A01);
        }
        return new C1845Ge(this.A02, mg, this.A03, c2922jTA01, new C2169Sx(this.A02), anonymousClass77);
    }

    private C15724x A0G() {
        C16407n c16407nA02 = A02();
        if (c16407nA02 != null) {
            return new C15724x(this.A02, new MH(), this.A03, c16407nA02, new C2169Sx(this.A02), new C2809hS(this.A01));
        }
        if (A05[1].charAt(5) != 'X') {
            throw new RuntimeException();
        }
        A05[3] = "TvLwsmu9uaa0faVP4fF8b7PGg31O8U7I";
        return null;
    }

    private C4V A0H() {
        C16407n c16407nA02 = A02();
        if (c16407nA02 == null) {
            return null;
        }
        return new C4V(this.A02, new MH(), this.A03, c16407nA02, new C2169Sx(this.A02), new C2809hS(this.A01));
    }

    private C4V A0I() {
        C16387l c16387lA03 = A03();
        if (c16387lA03 == null) {
            return null;
        }
        return new C4V(this.A02, new MG(), this.A03, c16387lA03, new C2169Sx(this.A02), new AnonymousClass77(this.A01));
    }

    private GB A0J(WK wk) {
        AbstractC2928jd abstractC2928jdA02;
        AbstractC2928jd abstractC2928jdA022;
        if (wk == WK.A0J) {
            abstractC2928jdA02 = A03();
            if (abstractC2928jdA02 == null || (abstractC2928jdA022 = A03()) == null) {
                return null;
            }
        } else if (wk != WK.A0E || (abstractC2928jdA02 = A02()) == null || (abstractC2928jdA022 = A02()) == null) {
            return null;
        }
        return new GB(this.A02, this.A03, abstractC2928jdA02, abstractC2928jdA022, new AnonymousClass77(this.A01), this.A01, wk);
    }

    public final InterfaceC2305Yi A0M(WK wk, RelativeLayout relativeLayout) {
        if (wk == null) {
            return null;
        }
        switch (C2129Ri.A00[wk.ordinal()]) {
            case 1:
                if (relativeLayout != null) {
                    return A0B(relativeLayout);
                }
                return null;
            case 2:
            case 3:
                return A09(wk);
            case 4:
                return A0I();
            case 5:
                return A07();
            case 6:
                InterfaceC2305Yi interfaceC2305YiA05 = A05();
                if (A05[4].charAt(13) != '3') {
                    A05[1] = "IIJ0HXviRARge0yizoGTY0JUA2Nzjczv";
                    return interfaceC2305YiA05;
                }
                String[] strArr = A05;
                strArr[6] = "UHMFNKnwuKHYyMbevaCPtufG1H9dhH1t";
                strArr[2] = "s6UgSHR7PtydXMVItCKPjBxPhDp7nABU";
                return interfaceC2305YiA05;
            case 7:
                return A0H();
            case 8:
                return A0G();
            case 9:
                return A06();
            case 10:
                return A0E();
            case 11:
                AnonymousClass66 anonymousClass66A0C = A0C();
                if (A05[5].charAt(3) != 'i') {
                    throw new RuntimeException();
                }
                A05[3] = "7AQwH6OZkLua7JLoKEhUfmskdEmJStMK";
                return anonymousClass66A0C;
            case 12:
                return A0D();
            case 13:
            case 14:
                return A0F(wk);
            case 15:
                return A0A();
            case 16:
            case 17:
                return A0J(wk);
            default:
                return null;
        }
    }
}
