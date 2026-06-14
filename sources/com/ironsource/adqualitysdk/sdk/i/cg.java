package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.shadow.okio.Utf8;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementData;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementVideoListener;
import com.tapjoy.TJSplitWebView;
import com.tapjoy.Tapjoy;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class cg extends bg {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1307 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1308 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1309 = 39;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1310 = 993486785;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static short[] f1312 = null;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1313 = -62191566;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] f1311 = {-23, -73, -67, -91, -65, -89, -61, -44, 127, -67, -83, -53, -93, -43, -87, -88, -24, -5, 33, 43, -34, 20, 23, 6, 22, 16, 16, 3, 42, 20, 4, -4, -11, -31, -16, -34, -11, 1, -62, -25, -18, -35, -7, 10, -5, -97, -6, -28, -37, 48, -78, -29, -16, -41, -19, 39, -99, -14, -19, -30, -9, -43, 46, -87, -26, -12, -32, 80, 53, Utf8.REPLACEMENT_BYTE, 75, 64, 115, -31, -45, -61, -31, -71, -21, -65, -66, -24, 43, 21, 39, 15, 31, 40, 59, -5, 40, 31, 25, 49, 42, 20, -16, -11, -33, -15, -39, -23, -14, 5, -67, -6, -28, -5, -36, -27, -10, -53, -13, -29, 1, -39, 11, -33, -34, -18, 94, 72, 90, 66, 82, 91, 110, 46, 91, 82, 76, 100, 51, 92, 76, 106, 66, 116, 72, 71, -14, -68, -90, -67, -98, -89, -72, -115, -75, -89, -90, -57, -77, -96, -48, 95, -76, -81, -92, -71, -105, -16, 107, -88, -74, -23, -21, -1, 6, -51, -7, -4, -21, -5, -11, -11, -24, 15, -49, 2, -15, -24, 68, 87, 81, 81, 79, 96, 101, 52, 78, 82, 126, 38, 97, 80, -28, 65, 43, 61, 37, 53, 62, 81, 12, 67, 50, -23, 117, 95, 113, 89, 105, 114, -123, 69, 114, 105, 99, 123, 74, 119, 102, -23, 78, 56, 74, 50, 66, 75, 94, 30, 75, 66, 60, 84, 35, 80, 51};

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char[] f1305 = {'c', 5261, 10665, 16008, 21500, 26635, 32060, 37444, 42879, 48011, 53498, 58850, 64210, 3899, 9272, 14699, 20046, 25451, 30608, 35975, 41419, 46846, 51973, 57400, 62809, 2662, 7821, 'T', 5288, 10631, 16073, 21478, 26654, 32041, 37440, 42852, 48051, 53431, 58818, 64241, 3852, 9269, 14666, 20057, 57258, 52036, 63072, 57665, 35893, 47042, 41717, 19853, 30902, 25666, 3891, 14891, 9499, 53488, 64506, 59033, 37277, 48302, 43075, 21371, 32288, 26912, 5329, 16366, 10895, 54706, 49481, 60518, 61093, 64101, 51028, 53291, 48387, 34528, 37856, 31915, 18842, 21874, 15964, 2871, 5134, 2858, 8132, 8928, 13761, 22709, 25410, 30325, 39181, 44086, 45250, 56243, 61074, 61859, 1106, 12156, 12819, 17735, 26685, 31940, 34794, 43670, 48621, 49255, 60277, 65046, 300, 5582, 14586, 17283, 10678, 15723, '^', 5940, 31255, 16839, 21726, 48048, 36508, 'c', 5261, 10665, 16008, 21500, 26635, 32060, 37444, 42879, 48011, 53498, 58843, 64234, 3867, 9269, 14682, 19982, 25460, 30605, 36003, 41439, 46756, 52001, 57404, 62801, 2683, 7824, 13184, 18641, 24063, 29195, 47426, 44478, 36997, 34773, 60156, 53546, 50227, 11101, 7793, 42310, 45480, 35980, 39853, 63193, 52526, 55321, 14177, 602, 7854, 30175, 16583, 24567, 43528, 33052, 40057, 60243, 50766, 53924, 10644, 54477, 49201, 64781, 59987, 34672, 48272, 43440, 18138, 29676, 28421, 1081, 12643, 11880, 56208, 61617, 60866, 39639, 47102, 41743, 'T', 5288, 10644, 16074, 21481, 26633, 32041, 37443, 42869, 48028, 53408, 58848, 64241, 3870, 9273, 14673, 20076, 25451, 30615, 36018, 41421, 46820, 51977, 57404, 'T', 5288, 10629, 16066, 21469, 26628, 32037, 37466, 42842, 48033, 53398, 58820, 64241, 3870, 9275, 14683, 'T', 5288, 10631, 16083, 21498, 26648, 32041, 37440, 42867, 48011, 'T', 5288, 10644, 16074, 21481, 26633, 32041, 37443, 42869, 48028, 53408, 35264, 40252, 40977, 46929, 55912, 57751, 62647, 7124, 11990, 12803, 22833, 27735, 29545, 34461, 44476, 'T', 5288, 10629, 16081, 21481, 26648, 32040, 37485, 42853, 48000, 53414, 58835, 64246, 3865, 9253, 14706, 20041, 25457, 30608, 36003, 41414, 46831, 51998, 'T', 5288, 10647, 16086, 21476, 26627, 32056, 37497, 42869, 48016, 53378, 58847, 64253, 3853, 'g', 5255, 10672, 16115, 21498, 26630, 'g', 5255, 10672, 16104, 21481, 26631, 32041, 'g', 5255, 10672, 16106, 21481, 26649, 32056, 37499, 42850, 48030};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f1306 = -7321215430975941406L;

    public cg(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static String m6114(TJPlacementData tJPlacementData) {
        int i10 = f1307 + 31;
        f1308 = i10 % 128;
        int i11 = i10 % 2;
        String httpResponse = tJPlacementData.getHttpResponse();
        if (i11 == 0) {
            int i12 = 70 / 0;
        }
        return httpResponse;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static TJPlacementVideoListener m6115(TJPlacement tJPlacement) {
        f1307 = (f1308 + 33) % 128;
        TJPlacementVideoListener videoListener = tJPlacement.getVideoListener();
        f1307 = (f1308 + 17) % 128;
        return videoListener;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m6117(TJPlacementData tJPlacementData) {
        f1308 = (f1307 + 37) % 128;
        String strM6127 = m6127(tJPlacementData);
        int i10 = f1307 + 27;
        f1308 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM6127;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m6118(TJPlacement tJPlacement) {
        int i10 = f1308 + 99;
        f1307 = i10 % 128;
        int i11 = i10 % 2;
        String strM6130 = m6130(tJPlacement);
        if (i11 != 0) {
            int i12 = 62 / 0;
        }
        return strM6130;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ TJPlacementVideoListener m6121(TJPlacement tJPlacement) {
        f1308 = (f1307 + 61) % 128;
        TJPlacementVideoListener tJPlacementVideoListenerM6115 = m6115(tJPlacement);
        int i10 = f1308 + 33;
        f1307 = i10 % 128;
        if (i10 % 2 == 0) {
            return tJPlacementVideoListenerM6115;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ TJPlacementListener m6125(TJPlacement tJPlacement) {
        f1307 = (f1308 + 101) % 128;
        TJPlacementListener tJPlacementListenerM6116 = m6116(tJPlacement);
        f1307 = (f1308 + 85) % 128;
        return tJPlacementListenerM6116;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m6131(TJPlacementData tJPlacementData) {
        int i10 = f1308 + 105;
        f1307 = i10 % 128;
        int i11 = i10 % 2;
        String strM6114 = m6114(tJPlacementData);
        if (i11 != 0) {
            int i12 = 78 / 0;
        }
        f1308 = (f1307 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return strM6114;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static TJPlacementListener m6116(TJPlacement tJPlacement) {
        f1308 = (f1307 + 51) % 128;
        TJPlacementListener listener = tJPlacement.getListener();
        f1307 = (f1308 + 65) % 128;
        return listener;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6119(TJPlacementData tJPlacementData) {
        f1307 = (f1308 + 17) % 128;
        String placementName = tJPlacementData.getPlacementName();
        int i10 = f1307 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f1308 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 26 / 0;
        }
        return placementName;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m6123(TJPlacementData tJPlacementData) {
        f1307 = (f1308 + 49) % 128;
        String strM6119 = m6119(tJPlacementData);
        f1307 = (f1308 + 77) % 128;
        return strM6119;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m6129(TJPlacement tJPlacement, TJPlacementVideoListener tJPlacementVideoListener) {
        int i10 = f1307 + 87;
        f1308 = i10 % 128;
        int i11 = i10 % 2;
        m6120(tJPlacement, tJPlacementVideoListener);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6130(TJPlacement tJPlacement) {
        int i10 = f1308 + 69;
        f1307 = i10 % 128;
        int i11 = i10 % 2;
        String name = tJPlacement.getName();
        if (i11 != 0) {
            int i12 = 55 / 0;
        }
        int i13 = f1308 + 35;
        f1307 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 62 / 0;
        }
        return name;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m6120(TJPlacement tJPlacement, TJPlacementVideoListener tJPlacementVideoListener) {
        int i10 = f1307 + 19;
        f1308 = i10 % 128;
        int i11 = i10 % 2;
        tJPlacement.setVideoListener(tJPlacementVideoListener);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m6124(TJSplitWebView tJSplitWebView) {
        int i10 = f1307 + 69;
        f1308 = i10 % 128;
        if (i10 % 2 == 0) {
            m6128(tJSplitWebView);
            throw null;
        }
        String strM6128 = m6128(tJSplitWebView);
        int i11 = f1308 + 95;
        f1307 = i11 % 128;
        if (i11 % 2 == 0) {
            return strM6128;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m6122(TextUtils.lastIndexOf("", '0', 0, 0) + 62191732, (short) (13 - ExpandableListView.getPackedPositionGroup(0L)), (-993486682) - Color.alpha(0), (byte) (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.red(0) - 40).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cg.m6123((TJPlacementData) list.get(0));
            }
        });
        map.put(m6126(314 - TextUtils.lastIndexOf("", '0', 0, 0), (char) (Process.myPid() >> 22), (ViewConfiguration.getWindowTouchSlop() >> 8) + 6).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cg.m6117((TJPlacementData) list.get(0));
            }
        });
        map.put(m6122(Process.getGidForName("") + 62191748, (short) ((-82) - (ViewConfiguration.getJumpTapTimeout() >> 16)), (ViewConfiguration.getEdgeSlop() >> 16) - 993486682, (byte) TextUtils.indexOf("", "", 0, 0), View.MeasureSpec.getMode(0) - 40).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cg.m6131((TJPlacementData) list.get(0));
            }
        });
        map.put(m6126((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 320, (char) KeyEvent.normalizeMetaState(0), ExpandableListView.getPackedPositionGroup(0L) + 7).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cg.m6118((TJPlacement) list.get(0));
            }
        });
        map.put(m6122(Color.blue(0) + 62191762, (short) (((byte) KeyEvent.getModifierMetaStateMask()) - 51), (-993486682) - KeyEvent.normalizeMetaState(0), (byte) (ViewConfiguration.getTouchSlop() >> 8), (-40) - ExpandableListView.getPackedPositionType(0L)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cg.m6125((TJPlacement) list.get(0));
            }
        });
        map.put(m6122(62191773 - View.getDefaultSize(0, 0), (short) ((-104) - ExpandableListView.getPackedPositionType(0L)), (-993486683) - Process.getGidForName(""), (byte) (Process.myTid() >> 22), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 41).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cg.m6121((TJPlacement) list.get(0));
            }
        });
        map.put(m6122(62191789 - KeyEvent.normalizeMetaState(0), (short) ((-65) - (ViewConfiguration.getTapTimeout() >> 16)), (-993486671) - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (byte) Color.green(0), (-41) - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cg.m6129((TJPlacement) list.get(0), (TJPlacementVideoListener) list.get(1));
                return null;
            }
        });
        map.put(m6126((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 327, (char) (ViewConfiguration.getPressedStateDuration() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 10).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cg.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cg.m6124((TJSplitWebView) list.get(0));
            }
        });
        f1307 = (f1308 + 13) % 128;
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0059  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r21) {
        /*
            Method dump skipped, instruction units count: 1516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cg.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6127(TJPlacementData tJPlacementData) {
        int i10 = f1308 + 31;
        f1307 = i10 % 128;
        if (i10 % 2 == 0) {
            return tJPlacementData.getUrl();
        }
        tJPlacementData.getUrl();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6128(TJSplitWebView tJSplitWebView) {
        f1308 = (f1307 + 43) % 128;
        String lastUrl = tJSplitWebView.getLastUrl();
        int i10 = f1307 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1308 = i10 % 128;
        if (i10 % 2 != 0) {
            return lastUrl;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6126(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1305[i10 + i12]) ^ (((long) i12) * f1306)) ^ ((long) c10));
                        d.f1647 = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f1307 = (f1308 + 57) % 128;
        String version = Tapjoy.getVersion();
        int i10 = f1308 + 101;
        f1307 = i10 % 128;
        if (i10 % 2 == 0) {
            return version;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6122(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f1309;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f1311;
                    if (bArr != null) {
                        i14 = (byte) (bArr[f1313 + i10] + i13);
                    } else {
                        i14 = (short) (f1312[f1313 + i10] + i13);
                    }
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f1313 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f1310);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f1311;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f1312;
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
}
