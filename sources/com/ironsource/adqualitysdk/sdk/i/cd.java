package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.qq.e.ads.LiteAbstractAD;
import com.qq.e.ads.interstitial2.UnifiedInterstitialAD;
import com.qq.e.ads.rewardvideo.RewardVideoAD;
import com.qq.e.comm.managers.GDTAdSdk;
import com.qq.e.comm.managers.IGDTAdManager;
import com.qq.e.comm.managers.status.APPStatus;
import com.qq.e.comm.managers.status.SDKStatus;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class cd extends bg {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f1244 = 31409;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f1245 = 33165;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1246 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1247 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f1248 = 30971;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1249 = -2023420847;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1250 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f1251 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f1252 = 7528;

    public cd(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static IGDTAdManager m6053() {
        f1247 = (f1246 + 29) % 128;
        IGDTAdManager gDTAdManger = GDTAdSdk.getGDTAdManger();
        int i10 = f1247 + 59;
        f1246 = i10 % 128;
        if (i10 % 2 != 0) {
            return gDTAdManger;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ IGDTAdManager m6054() {
        int i10 = f1246 + 27;
        f1247 = i10 % 128;
        if (i10 % 2 == 0) {
            return m6053();
        }
        m6053();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Map m6057(RewardVideoAD rewardVideoAD) {
        int i10 = f1247 + 3;
        f1246 = i10 % 128;
        if (i10 % 2 == 0) {
            m6060(rewardVideoAD);
            throw null;
        }
        Map<String, String> mapM6060 = m6060(rewardVideoAD);
        int i11 = f1246 + 83;
        f1247 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 10 / 0;
        }
        return mapM6060;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ Map m6059(UnifiedInterstitialAD unifiedInterstitialAD) {
        int i10 = f1246 + 17;
        f1247 = i10 % 128;
        if (i10 % 2 != 0) {
            m6064(unifiedInterstitialAD);
            throw null;
        }
        Map mapM6064 = m6064(unifiedInterstitialAD);
        int i11 = f1247 + 51;
        f1246 = i11 % 128;
        if (i11 % 2 != 0) {
            return mapM6064;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ int m6061(RewardVideoAD rewardVideoAD) {
        int i10 = f1246 + 37;
        f1247 = i10 % 128;
        if (i10 % 2 != 0) {
            m6065(rewardVideoAD);
            throw null;
        }
        int iM6065 = m6065(rewardVideoAD);
        f1246 = (f1247 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return iM6065;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m6066(APPStatus aPPStatus) {
        int i10 = f1247 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f1246 = i10 % 128;
        if (i10 % 2 != 0) {
            return m6055(aPPStatus);
        }
        m6055(aPPStatus);
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m6063("\uea83ꋷ黰䄙\ueb2f苧ﳚ齟覵\ue802쨆Ꮩ◵抭", (char) (ExpandableListView.getPackedPositionChild(0L) + 34917), "\u0000\u0000\u0000\u0000", ViewConfiguration.getMaximumDrawingCacheSize() >> 24, "昌틈摉\ue188").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cd.m6054();
            }
        });
        map.put(m6058("읛⽴ᓤ囚潒焍笔墋", 8 - KeyEvent.keyCodeFromString("")).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cd.m6066((APPStatus) list.get(0));
            }
        });
        map.put(m6058("읛⽴蒋蘶⧺ᖩ蚜\ue5b2腍룔拄ᓛ", 13 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cd.m6062((LiteAbstractAD) list.get(0));
            }
        });
        map.put(m6058("읛⽴囂ᵥ˧縖Ϛ싑鴞Ꮩ⎷꼲匐당츝钄", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 15).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Integer.valueOf(cd.m6061((RewardVideoAD) list.get(0)));
            }
        });
        map.put(m6058("읛⽴囂ᵥ˧縖Ϛ싑䅢ᮃ傪㊒⧺ᖩ䇇\uf43c", View.resolveSize(0, 0) + 15).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cd.m6057((RewardVideoAD) list.get(0));
            }
        });
        map.put(m6058("읛⽴\ue4d2꼐櫜狴왻꼙嵔쓣槓鄷ᅾﱚࢿ\uefcd⧺ᖩ", TextUtils.indexOf("", "") + 18).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cd.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cd.m6059((UnifiedInterstitialAD) list.get(0));
            }
        });
        f1247 = (f1246 + 21) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6055(APPStatus aPPStatus) {
        int i10 = f1246 + 63;
        f1247 = i10 % 128;
        int i11 = i10 % 2;
        String appid = aPPStatus.getAPPID();
        if (i11 != 0) {
            int i12 = 23 / 0;
        }
        f1247 = (f1246 + 83) % 128;
        return appid;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Map<String, String> m6060(RewardVideoAD rewardVideoAD) {
        int i10 = f1247 + 67;
        f1246 = i10 % 128;
        if (i10 % 2 != 0) {
            return rewardVideoAD.getExts();
        }
        rewardVideoAD.getExts();
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ Map m6062(LiteAbstractAD liteAbstractAD) {
        f1247 = (f1246 + 33) % 128;
        Map<String, Object> mapM6056 = m6056(liteAbstractAD);
        f1247 = (f1246 + 7) % 128;
        return mapM6056;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int m6065(RewardVideoAD rewardVideoAD) {
        f1247 = (f1246 + 105) % 128;
        int rewardAdType = rewardVideoAD.getRewardAdType();
        f1247 = (f1246 + 3) % 128;
        return rewardAdType;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Map<String, Object> m6056(LiteAbstractAD liteAbstractAD) {
        int i10 = f1246 + 15;
        f1247 = i10 % 128;
        int i11 = i10 % 2;
        Map<String, Object> extraInfo = liteAbstractAD.getExtraInfo();
        if (i11 != 0) {
            int i12 = 9 / 0;
        }
        int i13 = f1246 + 85;
        f1247 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 6 / 0;
        }
        return extraInfo;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6058(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1245)) ^ ((c11 >>> 5) + f1244)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1248) ^ ((c12 + i12) ^ ((c12 << 4) + f1252))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f1246 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1247 = i10 % 128;
        if (i10 % 2 == 0) {
            return SDKStatus.getIntegrationSDKVersion();
        }
        SDKStatus.getIntegrationSDKVersion();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x029b A[PHI: r5
      0x029b: PHI (r5v6 char) = (r5v0 char), (r5v7 char) binds: [B:70:0x02e8, B:61:0x0299] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 1182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cd.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Map m6064(UnifiedInterstitialAD unifiedInterstitialAD) {
        f1247 = (f1246 + 97) % 128;
        Map ext = unifiedInterstitialAD.getExt();
        f1246 = (f1247 + 47) % 128;
        return ext;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6063(String str, char c10, String str2, int i10, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.f2655) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr2.clone();
                cArr4[0] = (char) (c10 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i10));
                int length = cArr3.length;
                char[] cArr6 = new char[length];
                j.f2657 = 0;
                while (true) {
                    int i11 = j.f2657;
                    if (i11 < length) {
                        int i12 = (i11 + 2) % 4;
                        int i13 = (i11 + 3) % 4;
                        int i14 = cArr4[i11 % 4] * 32718;
                        char c11 = cArr5[i12];
                        char c12 = (char) ((i14 + c11) % 65535);
                        j.f2656 = c12;
                        cArr5[i13] = (char) (((cArr4[i13] * 32718) + c11) / 65535);
                        cArr4[i13] = c12;
                        int i15 = j.f2657;
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1251) ^ ((long) f1249)) ^ ((long) f1250));
                        j.f2657 = i15 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }
}
