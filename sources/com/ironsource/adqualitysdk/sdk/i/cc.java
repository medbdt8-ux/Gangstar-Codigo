package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.warren.VungleApiClient;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.persistence.Repository;
import io.bidmachine.protobuf.ErrorReason;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class cc extends bg {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1232 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1233 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1234 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1235 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f1236 = 1008023331162892476L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f1237 = -7600208864456954284L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f1238;

    public cc(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static Class m6039() {
        int i10 = f1233;
        f1232 = (i10 + 69) % 128;
        f1232 = (i10 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return VungleApiClient.class;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static String m6040() {
        Class clsM6039 = m6039();
        hs.m6907().m6909();
        try {
            Iterator<Field> it = hs.m6907().m6909().m6889(clsM6039, hq.m6881().m6874(String.class).m6873(8).m6876(16).m6875()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next().get(null);
                if (str.startsWith(m6049("긂醞텄ᄎ僄邊큯က反鎙퍍ጏ", AndroidCharacter.getMirror('0') + 16271).intern()) || str.startsWith(m6049("긂鉢횼\u1afa弴荾잂௳䰣끦\uf4ae", ((Process.getThreadPriority(0) + 20) >> 6) + 15427).intern())) {
                    String str2 = str.split(m6049("깯", 46091 - Color.red(0)).intern())[0];
                    f1232 = (f1233 + 67) % 128;
                    return str2;
                }
            }
        } catch (Exception unused) {
        }
        int i10 = f1232 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1233 = i10 % 128;
        if (i10 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Map m6042(Advertisement advertisement) {
        int i10 = f1233 + 27;
        f1232 = i10 % 128;
        if (i10 % 2 != 0) {
            return m6041(advertisement);
        }
        m6041(advertisement);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m6047(Advertisement advertisement) {
        f1233 = (f1232 + 109) % 128;
        String strM6043 = m6043(advertisement);
        int i10 = f1232 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1233 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 94 / 0;
        }
        return strM6043;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Placement m6051(Repository repository, String str) {
        f1233 = (f1232 + 53) % 128;
        Placement placementM6046 = m6046(repository, str);
        f1232 = (f1233 + 79) % 128;
        return placementM6046;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final String mo5406() {
        if (this.f1238 == null) {
            f1232 = (f1233 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
            String strM6040 = m6040();
            this.f1238 = strM6040;
            m5404(strM6040);
            f1233 = (f1232 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        }
        return this.f1238;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f1233 + 73;
        f1232 = i10 % 128;
        if (i10 % 2 == 0) {
            mo5406();
            throw null;
        }
        String strMo5406 = mo5406();
        if (strMo5406 == null) {
            return null;
        }
        String str = strMo5406.split(m6048("憃", (char) (19932 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), "⢼ͅ㟡\u0dfd", TextUtils.lastIndexOf("", '0', 0, 0) + 1761134995, "鉙\uf8c9\udc68ᡍ").intern())[1];
        int i11 = f1232 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1233 = i11 % 128;
        if (i11 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ boolean m6050(Placement placement) {
        int i10 = f1233 + 105;
        f1232 = i10 % 128;
        int i11 = i10 % 2;
        boolean zM6044 = m6044(placement);
        if (i11 == 0) {
            int i12 = 5 / 0;
        }
        return zM6044;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m6052(Advertisement advertisement) {
        f1232 = (f1233 + 25) % 128;
        String strM6045 = m6045(advertisement);
        int i10 = f1232 + 69;
        f1233 = i10 % 128;
        if (i10 % 2 == 0) {
            return strM6045;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m6049("긳ꘂ빆뚝軴蛊鼅靔\uefa1\ue7faￄ\uf411", TextUtils.indexOf("", "", 0, 0) + 2099).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cc.m6051((Repository) list.get(0), (String) list.get(1));
            }
        });
        map.put(m6048("ᖈ뎹祌肅砉璉桸꾔玪辥ᓏ쟡䮥ꙃ", (char) (42944 - TextUtils.getCapsMode("", 0, 0)), "⢼ͅ㟡\u0dfd", ViewConfiguration.getScrollBarSize() >> 8, "釱\u0bc3샕쎧").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(cc.m6050((Placement) list.get(0)));
            }
        });
        map.put(m6049("긳\uf418ᩲꁮ요泔닃\ud939罷蕀⮺燞韜", View.resolveSizeAndState(0, 0, 0) + 23081).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cc.m6052((Advertisement) list.get(0));
            }
        });
        map.put(m6048("葠\ue9d8榭翓䇁᧹궄\ue57a苪䘨ﱅ", (char) View.MeasureSpec.makeMeasureSpec(0, 0), "⢼ͅ㟡\u0dfd", KeyEvent.normalizeMetaState(0) + 343612716, "Ⳇ笝瘔ṷ").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cc.m6047((Advertisement) list.get(0));
            }
        });
        map.put(m6049("긳ᓌ\udbda黧䗏࣒쿔닓秓㳐\ue3d2ꛪ淪탡韧嫒Ƕ쓵语", (KeyEvent.getMaxKeyCode() >> 16) + 47869).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cc.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cc.m6042((Advertisement) list.get(0));
            }
        });
        f1233 = (f1232 + 19) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean m6044(Placement placement) {
        int i10 = f1233 + 7;
        f1232 = i10 % 128;
        if (i10 % 2 != 0) {
            return placement.isIncentivized();
        }
        placement.isIncentivized();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6043(Advertisement advertisement) {
        int i10 = f1233 + 71;
        f1232 = i10 % 128;
        int i11 = i10 % 2;
        String campaign = advertisement.getCampaign();
        if (i11 == 0) {
            int i12 = 38 / 0;
        }
        return campaign;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0261, code lost:
    
        if (r19.equals(m6049("긂㰴訐᠌\ue66c瑘쉽傢㺞貿\u1aef\ue8d6盟씄匑ℛ轭ᵇ\ueb47禯잉", 37396 - android.view.MotionEvent.axisFromString("")).intern()) != false) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0222 A[PHI: r5
      0x0222: PHI (r5v30 byte) = (r5v1 byte), (r5v2 byte), (r5v3 byte), (r5v5 byte), (r5v0 byte), (r5v31 byte) binds: [B:112:0x04c8, B:109:0x049a, B:106:0x0478, B:103:0x045a, B:45:0x021e, B:4:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0022  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 1550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Placement m6046(Repository repository, String str) {
        f1233 = (f1232 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        Placement placement = (Placement) repository.load(str, Placement.class).get();
        int i10 = f1232 + 55;
        f1233 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 25 / 0;
        }
        return placement;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6048(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1236) ^ ((long) f1234)) ^ ((long) f1235));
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

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static Map<String, String> m6041(Advertisement advertisement) {
        f1232 = (f1233 + 105) % 128;
        Map<String, String> downloadableUrls = advertisement.getDownloadableUrls();
        f1233 = (f1232 + 21) % 128;
        return downloadableUrls;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6049(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.f2026) {
            try {
                f.f2028 = i10;
                char[] cArr2 = new char[cArr.length];
                f.f2027 = 0;
                while (true) {
                    int i11 = f.f2027;
                    if (i11 < cArr.length) {
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f1237);
                        f.f2027++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6045(Advertisement advertisement) {
        f1232 = (f1233 + 97) % 128;
        String adMarketId = advertisement.getAdMarketId();
        int i10 = f1232 + 49;
        f1233 = i10 % 128;
        if (i10 % 2 == 0) {
            return adMarketId;
        }
        throw null;
    }
}
