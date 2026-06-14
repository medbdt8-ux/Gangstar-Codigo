package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.ogury.ad.OguryInterstitialAd;
import com.ogury.ad.OguryInterstitialAdListener;
import com.ogury.ad.OguryRewardedAd;
import com.ogury.ad.OguryRewardedAdListener;
import com.ogury.sdk.Ogury;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bx extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1110 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1113;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int[] f1114 = {924446066, 2090414043, -576036311, -841303547, -1730484034, -1160450042, -2039919381, -1482365280, -1023408899, -2002389723, -388588812, 1677466584, -2022637589, -661302449, 428013286, -1125149040, 193254569, -884055698};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1112 = 5;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f1111 = {'O', 'g', 'u', 'r', 'y', 'I', 'n', 't', 'e', 's', 'i', 'a', 'l', 'A', 'd', 'L', 'R', 'w', 'P', 'Q', 'S', 'T', 'U', 'V', 'W'};

    public bx(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m5864(OguryRewardedAd oguryRewardedAd, OguryRewardedAdListener oguryRewardedAdListener) {
        f1110 = (f1113 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        oguryRewardedAd.setListener(oguryRewardedAdListener);
        f1110 = (f1113 + 33) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m5865(OguryInterstitialAd oguryInterstitialAd, OguryInterstitialAdListener oguryInterstitialAdListener) {
        int i10 = f1110 + 25;
        f1113 = i10 % 128;
        int i11 = i10 % 2;
        m5867(oguryInterstitialAd, oguryInterstitialAdListener);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5868(OguryRewardedAd oguryRewardedAd, OguryRewardedAdListener oguryRewardedAdListener) {
        f1113 = (f1110 + 17) % 128;
        m5864(oguryRewardedAd, oguryRewardedAdListener);
        int i10 = f1110 + 19;
        f1113 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012c  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bx.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5863(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f1114.clone();
                e.f1913 = 0;
                while (true) {
                    int i11 = e.f1913;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        e.f1915 = (c10 << 16) + c11;
                        e.f1912 = (c12 << 16) + c13;
                        e.m6722(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = e.f1915 ^ iArr2[i13];
                            e.f1915 = i14;
                            e.f1912 = e.m6723(i14) ^ e.f1912;
                            int i15 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i15;
                        }
                        int i16 = e.f1915;
                        e.f1915 = e.f1912;
                        e.f1912 = i16;
                        e.f1912 = i16 ^ iArr2[16];
                        e.f1915 ^= iArr2[17];
                        int i17 = e.f1913;
                        int i18 = e.f1915;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = e.f1912;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        e.m6722(iArr2);
                        int i20 = e.f1913;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        e.f1913 = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5866("\u0005\t\b\u0006\u0007\b\r\b\u0005\b\f\u0005\u000b\f\r\u000e\n\u0013\u000e\u0005\b\t\u0007\t\u0096", 25 - (ViewConfiguration.getWindowTouchSlop() >> 8), (byte) (35 - Process.getGidForName(""))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bx.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bx.m5865((OguryInterstitialAd) list.get(0), (OguryInterstitialAdListener) list.get(1));
                return null;
            }
        });
        map.put(m5863(new int[]{1014265452, 1857960028, -1980818312, -393094638, -136120739, -979297023, 116060063, 1895115052, 1696490967, -344591675, -807075563, 923097216}, TextUtils.lastIndexOf("", '0', 0, 0) + 22).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bx.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bx.m5868((OguryRewardedAd) list.get(0), (OguryRewardedAdListener) list.get(1));
                return null;
            }
        });
        int i10 = f1110 + 89;
        f1113 = i10 % 128;
        if (i10 % 2 == 0) {
            return map;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        String sdkVersion;
        int i10 = f1110 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f1113 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                sdkVersion = Ogury.getSdkVersion();
                int i11 = 56 / 0;
            } else {
                sdkVersion = Ogury.getSdkVersion();
            }
            return sdkVersion;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static void m5867(OguryInterstitialAd oguryInterstitialAd, OguryInterstitialAdListener oguryInterstitialAdListener) {
        int i10 = f1110 + 57;
        f1113 = i10 % 128;
        int i11 = i10 % 2;
        oguryInterstitialAd.setListener(oguryInterstitialAdListener);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5866(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f1111;
                char c10 = f1112;
                char[] cArr3 = new char[i10];
                if (i10 % 2 != 0) {
                    i10--;
                    cArr3[i10] = (char) (cArr[i10] - b10);
                }
                if (i10 > 1) {
                    g.f2130 = 0;
                    while (true) {
                        int i11 = g.f2130;
                        if (i11 >= i10) {
                            break;
                        }
                        g.f2127 = cArr[i11];
                        g.f2128 = cArr[g.f2130 + 1];
                        if (g.f2127 == g.f2128) {
                            cArr3[g.f2130] = (char) (g.f2127 - b10);
                            cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                        } else {
                            g.f2129 = g.f2127 / c10;
                            g.f2125 = g.f2127 % c10;
                            g.f2131 = g.f2128 / c10;
                            g.f2126 = g.f2128 % c10;
                            if (g.f2125 == g.f2126) {
                                g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                int i12 = (g.f2129 * c10) + g.f2125;
                                int i13 = (g.f2131 * c10) + g.f2126;
                                int i14 = g.f2130;
                                cArr3[i14] = cArr2[i12];
                                cArr3[i14 + 1] = cArr2[i13];
                            } else if (g.f2129 == g.f2131) {
                                g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                int i15 = (g.f2129 * c10) + g.f2125;
                                int i16 = (g.f2131 * c10) + g.f2126;
                                int i17 = g.f2130;
                                cArr3[i17] = cArr2[i15];
                                cArr3[i17 + 1] = cArr2[i16];
                            } else {
                                int i18 = (g.f2129 * c10) + g.f2126;
                                int i19 = (g.f2131 * c10) + g.f2125;
                                int i20 = g.f2130;
                                cArr3[i20] = cArr2[i18];
                                cArr3[i20 + 1] = cArr2[i19];
                            }
                        }
                        g.f2130 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
