package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.shadow.okio.Utf8;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.sdk.publisher.SABannerAd;
import tv.superawesome.sdk.publisher.SAInterface;
import tv.superawesome.sdk.publisher.SAVersion;
import tv.superawesome.sdk.publisher.SAVideoAd;

/* JADX INFO: loaded from: classes7.dex */
public final class ce extends bg {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1260 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1262 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static short[] f1264 = null;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1265 = -1676931217;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1266 = -1274778089;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1267 = 83;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static byte[] f1268 = {-71, 109, -75, -34, 123, -36, 119, -75, -82, -92, -75, -85, -63, 83, 61, 79, 55, 71, 80, 99, 32, 83, 50, 94, 59, 98, 39, 80, 71, 65, 89, 83, -67, 57, -21, 33, 14, 11, 33, 11, 23, 23, 35, 7, 28, 59, 30, 4, -37, 22, -56, -2, -21, -24, -2, -24, -12, -12, 0, -28, -7, 24, -5, -31, 24, -81, 0, -16, -24, -3, -16, -3, -32, -8, 53, -74, -6, -28, 56, -68, -21, -15, -17, 1, -31, 9, -30, 0, -24, -18, -11, 56, -85, -11, -68, 23, 29, 5, 31, 7, 35, 52, -28, 28, 19, 13, 37, 39, 0, -39, -102, -96, -120, -94, -118, -90, -73, 103, -97, -106, -112, -88, -86, -125, -70, 94, -110, -118, -97, -110, -97, -126, -102, -41, 88, -100, -122, -38, 94, -115, -109, -111, -93, -125, -85, -124, -94, -118, -112, -105, -38, 77, -105, -22, 34, 40, 16, 42, 18, 46, Utf8.REPLACEMENT_BYTE, -20, 42, 9, 53, 18, 57, -2, 39, 30, 24, 48, 69, -39, 42, 9, 53, 18, 57, -2, 39, 30, 24, 16, 101, -39, 42, 26, 18, 39, 26, 39, 10, 34, 95, -32, 36, 14, 98, -26, 21, 27, 25, 43, 11, 51, 12, 42, 18, 24, 31, 98, -43, 31, -64, -45, -39, -63, -37, -61, -33, -16, -85, -15, -85, -51, -52, -44, -63, -37, -30, -38, -68, -26, -36, -30, -54, -28, -52, -24, -7, -76, -6, -76, -42, -43, -35, -54, -28, -21, -29, -59, -4, -95, -42, -43, -35, -54, -28, -53, 22, -109, -28, -44, -52, -31, -44, -31, -60, -36, 25, -102, -34, -56, 28, -96, -49, -43, -45, -27, -59, -19, -58, -28, -52, -46, -39, 28, -113, -39, -74, 105, 83, 106, 75, 84, 101, 109, 69, -67, -56, -87, -80, -72, -34, -106, -92, -62, -86, -56, -79, -88, -28, -73, -93, -74, 4, 0, 5, -22, 12, 30, 0, -21, -76, 122, 125, 99, -91, 120, 98, -70, -13, -16, 29, -49, 15, -29, -27, -1, -21, 15, -25, -9, -65, -117, 117, -121, 111, 127, -120, -101, 102, -95, 80, -120, 127, 121, -111, 96, -115, 124, -66, -77, -99, -81, -105, -89, -80, -61, -128, -77, -99, -90, -77, -59, 116, -75, -104};

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static long f1263 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1261 = 0;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f1259 = 5368;

    public ce(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ SAInterface m6067() {
        int i10 = f1262 + 25;
        f1260 = i10 % 128;
        if (i10 % 2 != 0) {
            return m6068();
        }
        m6068();
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static SAInterface m6068() {
        int i10 = f1262 + 81;
        f1260 = i10 % 128;
        if (i10 % 2 != 0) {
            return SAVideoAd.getListener();
        }
        int i11 = 88 / 0;
        return SAVideoAd.getListener();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static JSONObject m6069(SAAd sAAd) {
        int i10 = f1262 + 69;
        f1260 = i10 % 128;
        int i11 = i10 % 2;
        JSONObject jSONObjectWriteToJson = sAAd.writeToJson();
        if (i11 == 0) {
            int i12 = 28 / 0;
        }
        int i13 = f1262 + 71;
        f1260 = i13 % 128;
        if (i13 % 2 != 0) {
            return jSONObjectWriteToJson;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m6070(SABannerAd sABannerAd, SAInterface sAInterface) {
        int i10 = f1260 + 7;
        f1262 = i10 % 128;
        int i11 = i10 % 2;
        sABannerAd.setListener(sAInterface);
        if (i11 != 0) {
            throw null;
        }
        f1260 = (f1262 + 49) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m6073(SAAd sAAd) {
        int i10 = f1262 + 97;
        f1260 = i10 % 128;
        int i11 = i10 % 2;
        JSONObject jSONObjectM6069 = m6069(sAAd);
        if (i11 == 0) {
            int i12 = 8 / 0;
        }
        f1262 = (f1260 + 105) % 128;
        return jSONObjectM6069;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m6074(SABannerAd sABannerAd, SAInterface sAInterface) {
        int i10 = f1262 + 57;
        f1260 = i10 % 128;
        int i11 = i10 % 2;
        m6070(sABannerAd, sAInterface);
        if (i11 == 0) {
            int i12 = 18 / 0;
        }
        int i13 = f1260 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1262 = i13 % 128;
        if (i13 % 2 != 0) {
            throw null;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f1262 + 61;
        f1260 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                return SAVersion.getSDKVersionNumber();
            }
            SAVersion.getSDKVersionNumber();
            throw null;
        } catch (Throwable unused) {
            return hs.m6907().m6910().m6977(SAVersion.class, m6071(Color.alpha(0) + 1274778089, (short) (ImageFormat.getBitsPerPixel(0) + 84), TextUtils.indexOf((CharSequence) "", '0', 0) + 1676931312, (byte) ExpandableListView.getPackedPositionGroup(0L), (-84) - (ViewConfiguration.getTapTimeout() >> 16)).intern());
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m6071(1274778419 - ((byte) KeyEvent.getModifierMetaStateMask()), (short) (13 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 1676931313 - TextUtils.lastIndexOf("", '0', 0, 0), (byte) Color.red(0), (-84) - TextUtils.getOffsetAfter("", 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return ce.m6073((SAAd) list.get(0));
            }
        });
        map.put(m6071((ViewConfiguration.getJumpTapTimeout() >> 16) + 1274778433, (short) ((-126) - (ViewConfiguration.getScrollBarSize() >> 8)), AndroidCharacter.getMirror('0') + 61640, (byte) (AndroidCharacter.getMirror('0') - '0'), (ViewConfiguration.getLongPressTimeout() >> 16) - 84).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return ce.m6067();
            }
        });
        map.put(m6071(1274778452 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (short) (90 - (ViewConfiguration.getTouchSlop() >> 8)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1676931332, (byte) ((-1) - ExpandableListView.getPackedPositionChild(0L)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 85).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.ce.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                ce.m6074((SABannerAd) list.get(0), (SAInterface) list.get(1));
                return null;
            }
        });
        int i10 = f1262 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1260 = i10 % 128;
        if (i10 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0474  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 1980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ce.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6071(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f1267;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f1268;
                    if (bArr != null) {
                        i14 = (byte) (bArr[f1266 + i10] + i13);
                    } else {
                        i14 = (short) (f1264[f1266 + i10] + i13);
                    }
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f1266 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f1265);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f1268;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f1264;
                            int i17 = o.f2975;
                            o.f2975 = i17 - 1;
                            o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                        }
                        sb2.append(o.f2976);
                        o.f2978 = o.f2976;
                        o.f2974++;
                    }
                }
                string = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6072(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1263) ^ ((long) f1261)) ^ ((long) f1259));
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
