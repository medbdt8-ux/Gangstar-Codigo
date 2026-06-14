package com.instagram.common.viewpoint.core;

import android.media.MediaCodec;
import android.os.SystemClock;
import android.util.Log;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class B6 {
    public static byte[] A03;
    public boolean A00 = false;
    public final ConcurrentLinkedQueue<B4> A01 = new ConcurrentLinkedQueue<>();
    public final /* synthetic */ B7 A02;

    static {
        A05();
    }

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{-89, -38, -59, -57, -46, -42, -53, -47, -48, -126, -39, -54, -57, -48, -126, -42, -44, -37, -53, -48, -55, -126, -42, -47, -126, -53, -48, -43, -42, -61, -48, -42, -53, -61, -42, -57, -126, -121, -43, -100, -126, -121, -43, -72, -48, -49, -44, -52, -82, -38, -49, -48, -50, -69, -38, -38, -41, -70, -37, -33, -44, -40, -44, -27, -48, -49, -59, -46, -46, -49, -46, -115, -41, -56, -55, -52, -59, -115, -46, -59, -52, -59, -63, -45, -59, -115, -61, -49, -60, -59, -61, -115, -58, -46, -49, -51, -115, -45, -59, -44, -115, -58, -55, -50, -63, -52, -52, -39, -102, -128, -123, -45, -40, -27, -27, -30, -27, -96, -22, -37, -36, -33, -40, -96, -27, -40, -33, -40, -44, -26, -40, -96, -42, -30, -41, -40, -42, -96, -39, -27, -30, -32, -96, -26, -40, -25, -83, -109, -104, -26, -34, -15, -24, -23, -27, -38, -14, -34, -21, -85, -89, -38, -17, -86, -89, -20, -21, -36, -89, -67, -38, -17, -86, -35, -58, -34, -35, -30, -38, -68, -24, -35, -34, -36, -70, -35, -38, -23, -19, -34, -21};
    }

    public B6(B7 b72) {
        this.A02 = b72;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public B0 A02(boolean z10, C2919jQ c2919jQ, EnumC2916jL enumC2916jL, String str) throws Exception {
        Set<B0> set;
        if (this.A02.A0I(z10, c2919jQ) && B7.A0G(str, c2919jQ)) {
            synchronized (this.A02.A04) {
                set = this.A02.A04.get(str);
            }
            if (set != null) {
                synchronized (set) {
                    if (!set.isEmpty()) {
                        B7 b72 = this.A02;
                        b72.A00--;
                        Iterator<B0> it = set.iterator();
                        B0 ret = it.next();
                        it.remove();
                        this.A02.A03().A0A(z10, str, enumC2916jL, ret.hashCode());
                        return ret;
                    }
                }
            }
        }
        try {
            C2914jJ c2914jJA05 = this.A02.A03().A05(z10, str, enumC2916jL);
            B0 b0A03 = A03(z10, str);
            this.A02.A03().A06(c2914jJA05, b0A03.hashCode());
            return b0A03;
        } catch (Exception e10) {
            throw new MediaCodecInitializationException(str, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public B0 A03(boolean z10, String str) throws Exception {
        String strA04 = A04(150, 41, 69);
        if (z10 && B7.A0E(str)) {
            try {
                return (B0) Class.forName(strA04).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Exception e10) {
                Log.w(A04(43, 23, 55), String.format(A04(0, 43, 46), strA04, e10.getMessage()));
            }
        }
        return new C3188o6(MediaCodec.createByCodecName(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A07, reason: merged with bridge method [inline-methods] */
    public void A0B(EnumC2916jL enumC2916jL) {
        String strA04;
        String str;
        B7 b72;
        Set<B0> set;
        for (B4 b42 : this.A01) {
            try {
                try {
                    if (!b42.A05) {
                        A08(b42.A01, enumC2916jL, Boolean.valueOf(b42.A04), b42.A00);
                    } else {
                        try {
                            try {
                                this.A02.A05 = SystemClock.elapsedRealtime();
                                b42.A00.reset();
                                b72 = this.A02;
                            } catch (Throwable th) {
                                this.A02.A05 = -1L;
                                throw th;
                            }
                        } catch (IllegalStateException unused) {
                            A09(b42.A02, b42.A00);
                            b72 = this.A02;
                        }
                        b72.A05 = -1L;
                        if (b42.A03) {
                            synchronized (this.A02.A04) {
                                set = this.A02.A04.get(b42.A02);
                            }
                            if (set != null) {
                                synchronized (set) {
                                    set.add(b42.A00);
                                    this.A02.A00++;
                                }
                            }
                        }
                    }
                    try {
                        synchronized (this.A01) {
                            this.A01.remove(b42);
                        }
                    } catch (Exception e10) {
                        strA04 = A04(43, 23, 55);
                        str = String.format(A04(66, 46, 44), e10.getMessage());
                        Log.w(strA04, str);
                    }
                } catch (Exception e11) {
                    Log.w(A04(43, 23, 55), String.format(A04(112, 38, 63), e11.getMessage()));
                    try {
                        synchronized (this.A01) {
                            this.A01.remove(b42);
                        }
                    } catch (Exception e12) {
                        strA04 = A04(43, 23, 55);
                        str = String.format(A04(66, 46, 44), e12.getMessage());
                        Log.w(strA04, str);
                    }
                }
            } catch (Throwable th2) {
                try {
                } catch (Exception e13) {
                    Log.w(A04(43, 23, 55), String.format(A04(66, 46, 44), e13.getMessage()));
                }
                synchronized (this.A01) {
                    this.A01.remove(b42);
                    throw th2;
                }
            }
        }
    }

    private void A08(C2919jQ c2919jQ, EnumC2916jL enumC2916jL, Boolean bool, B0 b02) {
        try {
            if (!c2919jQ.A0R || (!bool.booleanValue() && !c2919jQ.A0Q)) {
                b02.stop();
            }
        } finally {
            this.A02.A03().A08(enumC2916jL, b02.hashCode());
            b02.AHb();
            this.A02.A03().A07(enumC2916jL, b02.hashCode());
        }
    }

    private void A09(String str, B0 b02) {
        Set<B0> set;
        synchronized (this.A02.A04) {
            set = this.A02.A04.get(str);
        }
        if (set != null) {
            synchronized (set) {
                if (set.remove(b02)) {
                    B7 b72 = this.A02;
                    b72.A00--;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A0A(boolean r24, com.instagram.common.viewpoint.core.C2919jQ r25, final com.instagram.common.viewpoint.core.EnumC2916jL r26, java.lang.String r27, com.instagram.common.viewpoint.core.B0 r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.B6.A0A(boolean, com.facebook.ads.redexgen.X.jQ, com.facebook.ads.redexgen.X.jL, java.lang.String, com.facebook.ads.redexgen.X.B0):void");
    }
}
