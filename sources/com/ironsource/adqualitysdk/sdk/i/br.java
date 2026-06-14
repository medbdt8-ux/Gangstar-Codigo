package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.work.WorkInfo;
import com.applovin.shadow.okio.Utf8;
import com.five_corp.ad.CreativeType;
import com.five_corp.ad.FiveAd;
import com.five_corp.ad.FiveAdConfig;
import com.five_corp.ad.FiveAdCustomLayout;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdListener;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.FiveAdViewEventListener;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class br extends bg {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f994 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f996 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f997 = 254671373;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f998 = 1472771912;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f999 = 76;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static short[] f1000;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static byte[] f1001 = {-6, -77, -58, -28, -6, -49, -44, -55, -48, -3, -80, -12, -83, -64, -34, -12, -101, -94, -110, -76, -79, 123, -102, -105, -99, -102, -50, 123, -65, 120, -117, -87, -65, 70, 51, 48, 70, 48, 60, 60, 72, 44, 65, 96, 32, 94, 23, 42, 72, 94, 96, 74, 92, 68, 84, 93, 112, 59, 86, 69, 118, 59, 118, 47, 66, 96, 118, 67, 73, 49, 75, 51, 79, 96, 27, 97, -8, -2, -26, 0, -24, 4, 21, -48, 22, 6, -67, -10, 38, -79, -15, -10, -1, -9, -19, -30, 0, -10, 43, -76, -15, -1, -64, -86, -68, -92, -76, -67, -48, -117, -71, -68, -94, -28, -116, -66, -85, -88, -66, -88, -76, -76, -64, -92, -71, -40, -104, -42, -113, -94, -64, -42, -113, 121, -117, 115, -125, -116, -97, 90, -120, -117, 113, -77, 99, 116, -109, 108, -108, -107, 101, -116, -125, 125, -107, 116, -91, 94, 113, -113, -91, 70, 75, 64, 71, 116, 39, 107, 28, 70, 69, 116, 42, 99, 33, 72, 119, 21, 87, 70, -102, 84, -124, -126, -104, 109, -127, -127, 122, 115, -116, 112, -123, -92, 100, -94, 91, 110, -116, -94, 81, -114, 125, 5, 7, 53, -1, -1, 29, 5, 35, 12, 3, Utf8.REPLACEMENT_BYTE, -18, 18, 18, 11, 4, 29, 1, 22, 53, -11, 51, -20, -1, 29, 51, -30, 31, 14, -5, -33, -3, -26, -6, -35, -1, -1, -38, 17, -54, -16, -16, -23, -30, -5, -33, -12, 19, -45, 17, -54, -35, -5, 17, -64, -3, -20, 83, 79, 99, 77, 89, 77, 89, 106, 67, 119, 48, 67, 97, 119, 38, 99, 82, 95, 73, 91, 67, 83, 92, 111, 58, 85, 68, 117, 42, 97, 68, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int[] f995 = {720882266, -1416870603, -1425046455, 1231524284, 1273029799, -203038938, -1793209744, -1184030495, -1761341783, -140480542, 1393988058, -1714034617, -33552292, -1721199414, -1669486875, -1091957586, 1093468038, -1092358794};

    public br(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static String m5697(FiveAdInterface fiveAdInterface) {
        f996 = (f994 + 49) % 128;
        String slotId = fiveAdInterface.getSlotId();
        int i10 = f994 + 97;
        f996 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 3 / 0;
        }
        return slotId;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static String m5698(FiveAdInterface fiveAdInterface) {
        f994 = (f996 + 59) % 128;
        String fiveAdTag = fiveAdInterface.getFiveAdTag();
        f994 = (f996 + 9) % 128;
        return fiveAdTag;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ FiveAd m5699() {
        int i10 = f994 + 23;
        f996 = i10 % 128;
        if (i10 % 2 == 0) {
            m5703();
            throw null;
        }
        FiveAd fiveAdM5703 = m5703();
        f996 = (f994 + 15) % 128;
        return fiveAdM5703;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static FiveAdListener m5701(FiveAdInterface fiveAdInterface) {
        f994 = (f996 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        FiveAdListener listener = fiveAdInterface.getListener();
        f996 = (f994 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return listener;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static CreativeType m5702(FiveAdInterface fiveAdInterface) {
        f996 = (f994 + 79) % 128;
        CreativeType creativeType = fiveAdInterface.getCreativeType();
        int i10 = f996 + 109;
        f994 = i10 % 128;
        if (i10 % 2 == 0) {
            return creativeType;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m5704(FiveAdCustomLayout fiveAdCustomLayout) {
        int i10 = f996 + 49;
        f994 = i10 % 128;
        if (i10 % 2 != 0) {
            m5718(fiveAdCustomLayout);
            throw null;
        }
        String strM5718 = m5718(fiveAdCustomLayout);
        f996 = (f994 + 13) % 128;
        return strM5718;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ FiveAdListener m5706(FiveAdInterface fiveAdInterface) {
        f996 = (f994 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        FiveAdListener fiveAdListenerM5701 = m5701(fiveAdInterface);
        int i10 = f994 + 9;
        f996 = i10 % 128;
        if (i10 % 2 != 0) {
            return fiveAdListenerM5701;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5709(FiveAdInterface fiveAdInterface) {
        int i10 = f994 + 41;
        f996 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5698(fiveAdInterface);
        }
        m5698(fiveAdInterface);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m5712(FiveAdInterface fiveAdInterface) {
        f996 = (f994 + 99) % 128;
        String strM5700 = m5700(fiveAdInterface);
        f996 = (f994 + 49) % 128;
        return strM5700;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ CreativeType m5716(FiveAdInterface fiveAdInterface) {
        int i10 = f994 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f996 = i10 % 128;
        if (i10 % 2 == 0) {
            m5702(fiveAdInterface);
            throw null;
        }
        CreativeType creativeTypeM5702 = m5702(fiveAdInterface);
        int i11 = f996 + 33;
        f994 = i11 % 128;
        if (i11 % 2 == 0) {
            return creativeTypeM5702;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static String m5700(FiveAdInterface fiveAdInterface) {
        int i10 = f996 + 91;
        f994 = i10 % 128;
        int i11 = i10 % 2;
        String adParameter = fiveAdInterface.getAdParameter();
        if (i11 != 0) {
            int i12 = 52 / 0;
        }
        int i13 = f996 + 85;
        f994 = i13 % 128;
        if (i13 % 2 == 0) {
            return adParameter;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static FiveAd m5703() {
        f996 = (f994 + 47) % 128;
        FiveAd singleton = FiveAd.getSingleton();
        f996 = (f994 + 41) % 128;
        return singleton;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m5705(FiveAdInterface fiveAdInterface) {
        f996 = (f994 + 73) % 128;
        String strM5697 = m5697(fiveAdInterface);
        int i10 = f996 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f994 = i10 % 128;
        if (i10 % 2 == 0) {
            return strM5697;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m5708(FiveAdInterface fiveAdInterface, FiveAdViewEventListener fiveAdViewEventListener) {
        int i10 = f994 + 31;
        f996 = i10 % 128;
        int i11 = i10 % 2;
        m5720(fiveAdInterface, fiveAdViewEventListener);
        if (i11 == 0) {
            int i12 = 29 / 0;
        }
        int i13 = f994 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f996 = i13 % 128;
        if (i13 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5715(FiveAdInterface fiveAdInterface, FiveAdLoadListener fiveAdLoadListener) {
        f996 = (f994 + 51) % 128;
        m5710(fiveAdInterface, fiveAdLoadListener);
        int i10 = f994 + 27;
        f996 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5717(FiveAdConfig fiveAdConfig) {
        int i10 = f994 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f996 = i10 % 128;
        int i11 = i10 % 2;
        String strM5707 = m5707(fiveAdConfig);
        if (i11 == 0) {
            int i12 = 98 / 0;
        }
        int i13 = f996 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f994 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 35 / 0;
        }
        return strM5707;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f996 = (f994 + 105) % 128;
        String sdkSemanticVersion = FiveAd.getSdkSemanticVersion();
        f994 = (f996 + 83) % 128;
        return sdkSemanticVersion;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5707(FiveAdConfig fiveAdConfig) {
        f994 = (f996 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        String str = fiveAdConfig.appId;
        f996 = (f994 + 29) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m5719(FiveAdInterface fiveAdInterface, FiveAdListener fiveAdListener) {
        int i10 = f994 + 75;
        f996 = i10 % 128;
        int i11 = i10 % 2;
        m5714(fiveAdInterface, fiveAdListener);
        if (i11 == 0) {
            throw null;
        }
        int i12 = f994 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f996 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00d3  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r22) {
        /*
            Method dump skipped, instruction units count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.br.mo5351(java.lang.String):java.lang.Class");
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5711((-254671212) - (ViewConfiguration.getEdgeSlop() >> 16), (short) (TextUtils.getOffsetAfter("", 0) - 72), Color.alpha(0) - 1472771809, (byte) View.MeasureSpec.getMode(0), (-55) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return br.m5717((FiveAdConfig) list.get(0));
            }
        });
        map.put(m5711((-254671193) - TextUtils.getCapsMode("", 0, 0), (short) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT), (-1472771809) - (ViewConfiguration.getPressedStateDuration() >> 16), (byte) TextUtils.indexOf("", "", 0, 0), TextUtils.getTrimmedLength("") - 52).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return br.m5705((FiveAdInterface) list.get(0));
            }
        });
        map.put(m5713(new int[]{1975908541, -469418724, -619268784, 1618548073, 638286416, -150618631, 1096091467, 1244528762, 1142363547, -368093769, 706546046, -1554523241}, TextUtils.getOffsetAfter("", 0) + 21).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return br.m5709((FiveAdInterface) list.get(0));
            }
        });
        map.put(m5711((-254671170) - (KeyEvent.getMaxKeyCode() >> 16), (short) ((-16) - KeyEvent.keyCodeFromString("")), ((Process.getThreadPriority(0) + 20) >> 6) - 1472771809, (byte) TextUtils.indexOf("", ""), (-45) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return br.m5716((FiveAdInterface) list.get(0));
            }
        });
        map.put(m5711((ViewConfiguration.getScrollBarFadeDuration() >> 16) - 254671141, (short) ('B' - AndroidCharacter.getMirror('0')), ExpandableListView.getPackedPositionChild(0L) - 1472771808, (byte) TextUtils.getTrimmedLength(""), ((Process.getThreadPriority(0) + 20) >> 6) - 47).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return br.m5712((FiveAdInterface) list.get(0));
            }
        });
        map.put(m5713(new int[]{1975908541, -469418724, -619268784, 1618548073, 638286416, -150618631, 1096091467, 1244528762, 1513761701, 1947500446, -2110967104, -202865917, 1782911949, -2045409909}, 26 - TextUtils.getCapsMode("", 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return br.m5706((FiveAdInterface) list.get(0));
            }
        });
        map.put(m5713(new int[]{1542804737, 1219270746, -619268784, 1618548073, 638286416, -150618631, 1096091467, 1244528762, 1513761701, 1947500446, -2110967104, -202865917, 1782911949, -2045409909}, (ViewConfiguration.getJumpTapTimeout() >> 16) + 26).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                br.m5719((FiveAdInterface) list.get(0), (FiveAdListener) list.get(1));
                return null;
            }
        });
        map.put(m5711(TextUtils.getOffsetAfter("", 0) - 254671113, (short) ((-84) - TextUtils.indexOf("", "", 0, 0)), TextUtils.indexOf((CharSequence) "", '0', 0) - 1472771808, (byte) TextUtils.getOffsetAfter("", 0), (-58) - (ViewConfiguration.getTapTimeout() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return br.m5699();
            }
        });
        map.put(m5713(new int[]{1975908541, -469418724, -619268784, 1618548073, -475471965, -718993013, -338521532, -730000583, -270289619, -522982910, 978598071, -743940250, -1020550635, -611156158, -1879294972, -251288936, 1553680995, 498123090}, ExpandableListView.getPackedPositionChild(0L) + 36).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.15
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return br.m5704((FiveAdCustomLayout) list.get(0));
            }
        });
        map.put(m5711(KeyEvent.keyCodeFromString("") - 254671096, (short) (Color.rgb(0, 0, 0) + 16777134), (-1472771798) - TextUtils.lastIndexOf("", '0'), (byte) (Process.myTid() >> 22), (ViewConfiguration.getLongPressTimeout() >> 16) - 61).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                br.m5715((FiveAdInterface) list.get(0), (FiveAdLoadListener) list.get(1));
                return null;
            }
        });
        map.put(m5713(new int[]{2073349605, -553382035, 223331183, 1974430698, 129765128, -1957445328, -31270150, -9214183, 2132990143, 1931226178}, (ViewConfiguration.getTouchSlop() >> 8) + 20).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.br.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                br.m5708((FiveAdInterface) list.get(0), (FiveAdViewEventListener) list.get(1));
                return null;
            }
        });
        f994 = (f996 + 53) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5718(FiveAdCustomLayout fiveAdCustomLayout) {
        f994 = (f996 + 89) % 128;
        String advertiserName = fiveAdCustomLayout.getAdvertiserName();
        f994 = (f996 + 9) % 128;
        return advertiserName;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m5720(FiveAdInterface fiveAdInterface, FiveAdViewEventListener fiveAdViewEventListener) {
        int i10 = f996 + 47;
        f994 = i10 % 128;
        int i11 = i10 % 2;
        fiveAdInterface.setViewEventListener(fiveAdViewEventListener);
        if (i11 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m5714(FiveAdInterface fiveAdInterface, FiveAdListener fiveAdListener) {
        f994 = (f996 + 67) % 128;
        fiveAdInterface.setListener(fiveAdListener);
        int i10 = f994 + 109;
        f996 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 86 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5711(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f999;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f1001;
                    if (bArr != null) {
                        i14 = (byte) (bArr[f997 + i10] + i13);
                    } else {
                        i14 = (short) (f1000[f997 + i10] + i13);
                    }
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f997 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f998);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f1001;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f1000;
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
    private static void m5710(FiveAdInterface fiveAdInterface, FiveAdLoadListener fiveAdLoadListener) {
        int i10 = f994 + 37;
        f996 = i10 % 128;
        int i11 = i10 % 2;
        fiveAdInterface.setLoadListener(fiveAdLoadListener);
        if (i11 == 0) {
            throw null;
        }
        int i12 = f994 + 63;
        f996 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5713(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f995.clone();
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
}
