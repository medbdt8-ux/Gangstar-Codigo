package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.AppNode;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class ci extends bg {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1322 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1323 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f1324 = 46787;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f1325 = {21, 'D', 'E', 'I', '`', '[', '_', '`', ']', 'A', '\'', ',', 'I', '`', ' ', 'R', 'R', 'R', 'k', 'n', 'o', 'o', 'n', 'v', 23, 'M', 'n', 'i', 'n', 'v', 'n', 'o', 'o', 'n', 'k', 'R', 'R', 'R', '7', 'K', 'o', 'Q', 'M', 'f', 'g', 'p', 'k', 'l', 'q', 'k', 'K', 'P', 'k', 'b', 'G', 'I', 'h', 'i', 'j', 'q', 'u', 'h', 215, 220, 198, 193, 189, 193, 209, 210, 219, '2', 'R', 'R', 'Z', 'X', 'm', 'r', 'm', 'h', 255, 242, 251, 251, 238, 207, 241, 206, 'G', '}', 130, 148, 144, 150, 149, 150, 154, 151, 155, 136, 128, 151, 149, '|', '2', '|', 143, 139, 142, 138, 137, 138, 132, 136, 'v', 'q', 'w', 'y', 141, 146, 139, 136, 136, 138, ':', 'q', 'i', 'i', 'i', 'd', 'b', 'f', '^', '<', 'v', 'n', 'o', 'o', 'n', 'k', 'R', 'S', 'h', 'i', 'j', 'q', 'e', 168, 223, 230, 225, 232, 239, 240, 168, 231, 233, 221, 243, 238, 227, 240, 227, 238, 221, 187, 223, 230, 225, 232, 239, 208, 168, 227, 239, 168, 230, 219, 232, 236, 223, 238, 232, 227, 168, 237, 222, 219, 'Y', 175, 167, 165, 168, 149, 148, 170, 150, 145, 166, 167, 168, 175, 163, '7', 'j', 'h', 'e', 'h', 'n', 'g', 'R', '[', 'l', 'f', 'W', 176, 176, 168, 172, 174, 158, 158, 174, 182, 176, 173, 172, 175, 175, 168, 174, 166, 158, '+', '_', 'f', 'd', 'j', 'l', 'n', 'b', '[', 'n', 'l', 'i', 'k', 'd', 'd'};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1326 = 7692;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f1327 = 18204;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f1328 = 5853;

    public ci(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m6133(AdPayload.AdUnit adUnit) {
        f1322 = (f1323 + 7) % 128;
        String strM6141 = m6141(adUnit);
        int i10 = f1322 + 97;
        f1323 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 17 / 0;
        }
        return strM6141;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m6137(AdPayload.CacheableReplacement cacheableReplacement) {
        f1323 = (f1322 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        String strM6142 = m6142(cacheableReplacement);
        f1323 = (f1322 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return strM6142;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m6139(Placement placement) {
        f1322 = (f1323 + 97) % 128;
        String strM6134 = m6134(placement);
        f1323 = (f1322 + 89) % 128;
        return strM6134;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ AdPayload.AdUnit m6145(AdPayload adPayload) {
        int i10 = f1322 + 111;
        f1323 = i10 % 128;
        int i11 = i10 % 2;
        AdPayload.AdUnit adUnitM6140 = m6140(adPayload);
        if (i11 == 0) {
            int i12 = 23 / 0;
        }
        int i13 = f1323 + 31;
        f1322 = i13 % 128;
        if (i13 % 2 == 0) {
            return adUnitM6140;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m6135("頩\uf439\uee42씣鸛釗\uddcc杚襫⯢", ((byte) KeyEvent.getModifierMetaStateMask()) + 10).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return ci.m6145((AdPayload) list.get(0));
            }
        });
        map.put(m6135("頩\uf439\uee42씣\u2431ۗ≡⋟", TextUtils.indexOf("", "", 0, 0) + 8).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return ci.m6147((AppNode) list.get(0));
            }
        });
        map.put(m6135("頩\uf439\uef50쨿᜴뺸쟺ႂ䶐泴沒鸣琟㭘㴳硆᜴뺸葞\uf514\uecbb⌊㊉䐲펯峳", View.resolveSize(0, 0) + 26).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return ci.m6137((AdPayload.CacheableReplacement) list.get(0));
            }
        });
        map.put(m6143(new int[]{203, 11, 0, 0}, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000", true).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return ci.m6133((AdPayload.AdUnit) list.get(0));
            }
        });
        map.put(m6135("頩\uf439䨯\ud861贙䉉\uec03氭艢鷮訖炵≡⋟", 14 - KeyEvent.getDeadChar(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return ci.m6139((Placement) list.get(0));
            }
        });
        map.put(m6143(new int[]{Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 19, 66, 14}, "\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001", false).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return ci.m6146((AdPayload.AdUnit) list.get(0));
            }
        });
        map.put(m6143(new int[]{233, 15, 0, 5}, "\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001", false).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ci.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(ci.m6148((Placement) list.get(0)));
            }
        });
        f1322 = (f1323 + 37) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6134(Placement placement) {
        f1323 = (f1322 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        String referenceId = placement.getReferenceId();
        int i10 = f1323 + 63;
        f1322 = i10 % 128;
        if (i10 % 2 == 0) {
            return referenceId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ AdPayload.TemplateSettings m6146(AdPayload.AdUnit adUnit) {
        int i10 = f1322 + 87;
        f1323 = i10 % 128;
        if (i10 % 2 == 0) {
            m6136(adUnit);
            throw null;
        }
        AdPayload.TemplateSettings templateSettingsM6136 = m6136(adUnit);
        int i11 = f1323 + 31;
        f1322 = i11 % 128;
        if (i11 % 2 == 0) {
            return templateSettingsM6136;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final String mo5406() {
        f1323 = (f1322 + 75) % 128;
        try {
            String strM6977 = hs.m6907().m6910().m6977(com.vungle.ads.h.class, m6143(new int[]{0, 14, 0, 9}, "\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000", true).intern());
            int i10 = f1322 + 9;
            f1323 = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 33 / 0;
            }
            return strM6977;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    final String mo5352() {
        f1323 = (f1322 + 37) % 128;
        try {
            String str = mo5406().split(m6135("騔\udec3", 1 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())[0];
            int i10 = f1323 + 89;
            f1322 = i10 % 128;
            if (i10 % 2 == 0) {
                return str;
            }
            throw null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6135(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1327)) ^ ((c11 >>> 5) + f1326)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1328) ^ ((c12 + i12) ^ ((c12 << 4) + f1324))));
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m6147(AppNode appNode) {
        int i10 = f1322 + 21;
        f1323 = i10 % 128;
        int i11 = i10 % 2;
        String strM6138 = m6138(appNode);
        if (i11 == 0) {
            int i12 = 85 / 0;
        }
        int i13 = f1323 + 45;
        f1322 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 57 / 0;
        }
        return strM6138;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ boolean m6148(Placement placement) {
        f1323 = (f1322 + 19) % 128;
        boolean zM6144 = m6144(placement);
        f1323 = (f1322 + 15) % 128;
        return zM6144;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static AdPayload.TemplateSettings m6136(AdPayload.AdUnit adUnit) {
        int i10 = f1323 + 21;
        f1322 = i10 % 128;
        if (i10 % 2 != 0) {
            adUnit.getTemplateSettings();
            throw null;
        }
        AdPayload.TemplateSettings templateSettings = adUnit.getTemplateSettings();
        f1322 = (f1323 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return templateSettings;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0174  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 1116
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ci.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static AdPayload.AdUnit m6140(AdPayload adPayload) {
        int i10 = f1322 + 13;
        f1323 = i10 % 128;
        if (i10 % 2 == 0) {
            adPayload.adUnit();
            throw null;
        }
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        f1323 = (f1322 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return adUnit;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6142(AdPayload.CacheableReplacement cacheableReplacement) {
        f1322 = (f1323 + 59) % 128;
        String url = cacheableReplacement.getUrl();
        f1322 = (f1323 + 99) % 128;
        return url;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6141(AdPayload.AdUnit adUnit) {
        int i10 = f1323 + 109;
        f1322 = i10 % 128;
        if (i10 % 2 == 0) {
            return adUnit.getCampaign();
        }
        adUnit.getCampaign();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean m6144(Placement placement) {
        int i10 = f1323 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1322 = i10 % 128;
        int i11 = i10 % 2;
        boolean zIsRewardedVideo = placement.isRewardedVideo();
        if (i11 != 0) {
            int i12 = 77 / 0;
        }
        f1322 = (f1323 + 29) % 128;
        return zIsRewardedVideo;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6143(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (i.f2431) {
            try {
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = iArr[2];
                int i13 = iArr[3];
                char[] cArr = new char[i11];
                System.arraycopy(f1325, i10, cArr, 0, i11);
                if (bArr != null) {
                    char[] cArr2 = new char[i11];
                    i.f2430 = 0;
                    char c10 = 0;
                    while (true) {
                        int i14 = i.f2430;
                        if (i14 >= i11) {
                            break;
                        }
                        if (bArr[i14] == 1) {
                            cArr2[i14] = (char) (((cArr[i14] << 1) + 1) - c10);
                        } else {
                            cArr2[i14] = (char) ((cArr[i14] << 1) - c10);
                        }
                        c10 = cArr2[i14];
                        i.f2430 = i14 + 1;
                    }
                    cArr = cArr2;
                }
                if (i13 > 0) {
                    char[] cArr3 = new char[i11];
                    System.arraycopy(cArr, 0, cArr3, 0, i11);
                    int i15 = i11 - i13;
                    System.arraycopy(cArr3, 0, cArr, i15, i13);
                    System.arraycopy(cArr3, i13, cArr, 0, i15);
                }
                if (z10) {
                    char[] cArr4 = new char[i11];
                    i.f2430 = 0;
                    while (true) {
                        int i16 = i.f2430;
                        if (i16 >= i11) {
                            break;
                        }
                        cArr4[i16] = cArr[(i11 - i16) - 1];
                        i.f2430 = i16 + 1;
                    }
                    cArr = cArr4;
                }
                if (i12 > 0) {
                    i.f2430 = 0;
                    while (true) {
                        int i17 = i.f2430;
                        if (i17 >= i11) {
                            break;
                        }
                        cArr[i17] = (char) (cArr[i17] - iArr[2]);
                        i.f2430 = i17 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6138(AppNode appNode) {
        int i10 = f1322 + 89;
        f1323 = i10 % 128;
        int i11 = i10 % 2;
        String appId = appNode.getAppId();
        if (i11 == 0) {
            int i12 = 75 / 0;
        }
        return appId;
    }
}
