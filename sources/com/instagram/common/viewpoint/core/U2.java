package com.instagram.common.viewpoint.core;

import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.dynamicloading.FlashPreferences;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.Thread;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class U2 {
    public static boolean A00;
    public static boolean A01;
    public static byte[] A02;
    public static String[] A03 = {"i0FOsf0o9fpBvAlaEaGgnCYFRbNnwBKJ", "ZsBa2nEfyhltTo", "ZG6g5nWnUhxh", "6zjosiDwJWE47kuMvKAUCDrCWUeR8P3q", "Gh89HIHHDqfPtiuASbXLVil627eRz", "Lsbp3nhJR34oAmuvtJAouWbaxC4Ny9OM", "s0Y", "C"};
    public static final AtomicBoolean A04;
    public static final AtomicBoolean A05;
    public static final AtomicBoolean A06;

    public static String A02(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 33);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A02 = new byte[]{-89, -39, -39, -89, -39, -88, -40, -84, -54, -58, -59, -7, -24, -19, -23, -14, -25, -23, -46, -23, -8, -5, -13, -10, -17, -88, -103, -96, 117, -66, -61, -66, -55, -66, -74, -63, -66, -49, -74, -55, -66, -60, -61, 117, -56, -55, -74, -57, -55, -70, -71, -84, -67, -60, 121, -48, -70, -52, 121, -70, -59, -53, -66, -70, -67, -46, 121, -62, -57, -62, -51, -62, -70, -59, -62, -45, -66, -67, 122, 121, -84, -60, -62, -55, -55, -62, -57, -64, -121, -90, -68, -62, 109, -79, -68, -69, 116, -63, 109, -80, -82, -71, -71, 109, -114, -62, -79, -74, -78, -69, -80, -78, -101, -78, -63, -60, -68, -65, -72, -114, -79, -64, 123, -74, -69, -74, -63, -74, -82, -71, -74, -57, -78, 117, 118, 123, 109, -96, -68, -70, -78, 109, -77, -62, -69, -80, -63, -74, -68, -69, -82, -71, -74, -63, -58, 109, -70, -82, -58, 109, -69, -68, -63, 109, -60, -68, -65, -72, 109, -67, -65, -68, -67, -78, -65, -71, -58, 123, -120, -105, -112, -58, -52, -63, -45, -56, 0, 6, -5, 13, 2, -7, -3, 9, 8, 0, 3, 1, -42, -44, -35, -44, -31, -40, -46, -3, 2, -3, 8, -3, -11, 0, -3, 14, -7, -51, -46, -51, -40, -51, -59, -48, -51, -34, -55, -116, -115, -124, -46, -45, -40, -124, -57, -59, -48, -48, -55, -56, -110, 1, -10, 8, 9, -12, 7, -6, 8, 10, 1, 9};
    }

    static {
        A03();
        A06 = new AtomicBoolean();
        A04 = new AtomicBoolean();
        A05 = new AtomicBoolean();
    }

    public static C2607eB A00() {
        return new C2607eB();
    }

    public static C2606eA A01(C2759ge c2759ge) {
        return new C2606eA(c2759ge);
    }

    public static void A04(AudienceNetworkAds.InitListener initListener, AudienceNetworkAds.InitResult initResult) {
        Y4.A01.execute(new C2608eC(initListener, initResult));
    }

    public static void A06(C2759ge c2759ge) {
        if (AbstractC2215Ur.A0P(c2759ge) && !A05.getAndSet(true)) {
            try {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = new TT(Thread.getDefaultUncaughtExceptionHandler(), c2759ge, new C2541d6());
                Thread.setDefaultUncaughtExceptionHandler(defaultUncaughtExceptionHandler);
            } catch (Exception e10) {
                c2759ge.A08().ABC(A02(198, 7, 78), AbstractC2175Td.A1X, new C2176Te(e10));
            }
        }
    }

    public static void A07(C2759ge c2759ge) {
        A0H(c2759ge, null, null, 3);
    }

    public static void A08(C2759ge c2759ge) {
        A0H(c2759ge, null, null, 3);
    }

    public static void A09(C2759ge c2759ge) {
        if (C2213Up.A2O(c2759ge)) {
            A0F(c2759ge, 0);
        }
        if (C2213Up.A2X(c2759ge)) {
            A0B(c2759ge);
        }
    }

    public static void A0A(C2759ge c2759ge) {
        if (C2213Up.A2P(c2759ge)) {
            String[] strArr = A03;
            if (strArr[1].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[1] = "XjvPwbQrSqkAxC";
            strArr2[6] = "skO";
            A0G(c2759ge, null, 3);
        }
    }

    public static void A0B(C2759ge c2759ge) {
        YG.A06.execute(new C2609eD(c2759ge));
    }

    public static void A0C(C2759ge c2759ge) {
        OP.A02(c2759ge);
        TX.A0C(c2759ge, new C2511cc(c2759ge), new C2659f2(), BuildConfigApi.isDebug());
        c2759ge.A0A();
        A0D(c2759ge);
    }

    public static void A0D(C2759ge c2759ge) {
        if (ProcessUtils.isRemoteRenderingProcess()) {
            return;
        }
        SharedPreferences sharedPreferences = FlashPreferences.getSharedPreferences(c2759ge);
        String string = sharedPreferences.getString(A02(186, 12, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), null);
        String string2 = sharedPreferences.getString(A02(239, 11, 116), null);
        if (string != null && string2 != null) {
            InterfaceC2174Tc interfaceC2174TcA08 = c2759ge.A08();
            C2176Te c2176Te = new C2176Te(string2);
            String flashConfig = A02(181, 5, 63);
            interfaceC2174TcA08.ABz(flashConfig, 3701, c2176Te);
        }
    }

    public static void A0F(C2759ge c2759ge, int i10) {
        T7.A01(c2759ge);
        if (A04.getAndSet(true)) {
            return;
        }
        if (AdInternalSettings.isDebugBuild() || AdInternalSettings.isDebuggerOn()) {
            AbstractC2246Vy.A02();
        }
        A06(c2759ge);
        AbstractC2253Wf.A00(C2213Up.A0q(c2759ge), BuildConfigApi.isDebug(), A00(), A01(c2759ge));
        C2154Si.A03(C2213Up.A04(c2759ge));
        if (!ProcessUtils.isRemoteRenderingProcess()) {
            C2732gD.A09(new C2597e1(c2759ge));
        }
        if (i10 == 3) {
            Log.e(A02(8, 17, 99), A02(89, 89, 44));
            c2759ge.A08().ABz(A02(178, 3, 6), AbstractC2175Td.A0R, new C2176Te(A02(215, 24, 67)));
        }
        ActivityUtils.A04(c2759ge, AudienceNetworkActivity.class);
        YG.A05(c2759ge);
        VL.A05(c2759ge);
        N8.A01(c2759ge);
        if (C2213Up.A16(c2759ge)) {
            RX.A00(c2759ge);
        }
        if (C2213Up.A1z(c2759ge)) {
            ZR.A02().A90(c2759ge);
        }
    }

    public static void A0G(C2759ge c2759ge, AudienceNetworkAds.InitListener initListener, int i10) {
        T7.A01(c2759ge);
        boolean z10 = false;
        synchronized (U2.class) {
            boolean execute = A00;
            if (!execute) {
                if (i10 != 1 && i10 != 2) {
                    if (i10 == 3) {
                        boolean execute2 = A01;
                        if (!execute2) {
                            A01 = true;
                            z10 = true;
                        }
                    }
                } else {
                    A00 = true;
                    z10 = true;
                }
            }
        }
        if (z10) {
            A0F(c2759ge, i10);
            YG.A08.execute(new C2634ed(c2759ge, initListener));
        } else {
            if (i10 != 1) {
                return;
            }
            String strA02 = A02(51, 38, 56);
            if (initListener != null) {
                A04(initListener, new U1(true, strA02));
            } else {
                Log.w(A02(8, 17, 99), strA02);
            }
        }
    }

    public static void A0H(C2759ge c2759ge, MultithreadedBundleWrapper multithreadedBundleWrapper, AudienceNetworkAds.InitListener initListener, int i10) {
        AbstractC2246Vy.A05(A02(205, 10, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE), A02(25, 26, 52), A02(0, 8, 82));
        C2732gD.A06();
        A0G(c2759ge, initListener, i10);
    }

    public static synchronized boolean A0I() {
        return A00;
    }
}
