package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;
import com.facebook.ads.BuildConfig;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.settings.AdSdkVersion;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class bo extends bg {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f938 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f939 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f942 = 165;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f943 = true;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f945 = true;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f941 = {230, 265, 262, 277, 281, 266, 279, 234, 276, 241, 270, 280, 275, 264, 274, 211, 267, 263, 272, 251, 284, 233, 273, 286, 232, 238, 247, 282, 243, 283, 235, 231, 245, 268, 249, 252, 237, 269, 242, 240};

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f940 = 7;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f944 = {'A', 'd', 'V', 'i', 'e', 'w', 'P', 'l', 'a', 'c', 'm', 'n', 't', 'T', 'y', 'p', 'I', 'r', 's', 'R', 'o', '.', 'f', 'b', 'k', 'u', 'N', 'v', 'L', 'B', 'M', 'g', 'K', 'D', '^', '\\', '[', ']', '+', '*', 'E', 'C', 'F', 'G', 'H', 'J', 'O', 'Q', 'S'};

    class a extends WeakHashMap<View, WeakReference<Object>> implements hf<WeakHashMap<View, WeakReference<Object>>> {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f955 = 0;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static boolean f956 = true;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f957 = 1;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static boolean f958 = true;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static int f959 = 194;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char[] f960 = {272, 291, 310, 299, 312, 295, 259, 294, 281, 301, 266, 309, 298, 271, 306, 240, 311};

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private ch f961;

        public a(WeakHashMap<View, WeakReference<Object>> weakHashMap, ch chVar) {
            super(weakHashMap);
            this.f961 = chVar;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m5647(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
            Object bytes = str2;
            if (str2 != null) {
                bytes = str2.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (m.f2969) {
                try {
                    char[] cArr2 = f960;
                    int i11 = f959;
                    if (f956) {
                        int length = bArr.length;
                        m.f2968 = length;
                        char[] cArr3 = new char[length];
                        m.f2970 = 0;
                        while (m.f2970 < m.f2968) {
                            int i12 = m.f2970;
                            int i13 = m.f2968 - 1;
                            int i14 = m.f2970;
                            cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                            m.f2970 = i14 + 1;
                        }
                        return new String(cArr3);
                    }
                    if (f958) {
                        int length2 = cArr.length;
                        m.f2968 = length2;
                        char[] cArr4 = new char[length2];
                        m.f2970 = 0;
                        while (m.f2970 < m.f2968) {
                            int i15 = m.f2970;
                            int i16 = m.f2968 - 1;
                            int i17 = m.f2970;
                            cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                            m.f2970 = i17 + 1;
                        }
                        return new String(cArr4);
                    }
                    int length3 = iArr.length;
                    m.f2968 = length3;
                    char[] cArr5 = new char[length3];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i18 = m.f2970;
                        int i19 = m.f2968 - 1;
                        int i20 = m.f2970;
                        cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                        m.f2970 = i20 + 1;
                    }
                    return new String(cArr5);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private WeakHashMap<View, WeakReference<Object>> m5648() {
            int i10 = f957 + 57;
            f955 = i10 % 128;
            if (i10 % 2 == 0) {
                return this;
            }
            throw null;
        }

        @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
        public /* synthetic */ Object put(Object obj, Object obj2) {
            int i10 = f957 + 75;
            f955 = i10 % 128;
            View view = (View) obj;
            WeakReference<Object> weakReference = (WeakReference) obj2;
            if (i10 % 2 == 0) {
                return m5649(view, weakReference);
            }
            m5649(view, weakReference);
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.hf
        /* JADX INFO: renamed from: ﾒ */
        public final /* synthetic */ WeakHashMap<View, WeakReference<Object>> mo5358() {
            f955 = (f957 + 59) % 128;
            WeakHashMap<View, WeakReference<Object>> weakHashMapM5648 = m5648();
            int i10 = f957 + 99;
            f955 = i10 % 128;
            if (i10 % 2 == 0) {
                return weakHashMapM5648;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private WeakReference<Object> m5649(View view, WeakReference<Object> weakReference) {
            f957 = (f955 + 85) % 128;
            bo.this.m5409(this, this.f961, m5647(null, (-16777089) - Color.rgb(0, 0, 0), null, "\u0083\u0091\u008f\u0090\u008f\u0082\u008e\u008d\u008c\u0082\u008b\u008a\u0082\u0086\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), view, weakReference);
            WeakReference<Object> weakReference2 = (WeakReference) super.put(view, weakReference);
            f957 = (f955 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            return weakReference2;
        }
    }

    public bo(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static String m5627() {
        int scrollBarFadeDuration;
        byte capsMode;
        int i10 = f939 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f938 = i10 % 128;
        if (i10 % 2 != 0) {
            scrollBarFadeDuration = 90 >> (ViewConfiguration.getScrollBarFadeDuration() - 90);
            capsMode = (byte) (10 / TextUtils.getCapsMode("", 1, 1));
        } else {
            scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 34;
            capsMode = (byte) (TextUtils.getCapsMode("", 0, 0) + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        }
        String strIntern = m5641("\u001d\u000f\u000b\u0002\u001b\u0010\u0011\u001b\u0012\u0005\u0001\f\u000f\u0003\u0005\u0002\u0003\u0004\u0002\u0005\u0013)\b\u0004$\r\u000f\u0003\u001d\t\u0018\u001f\u0016\u0012", scrollBarFadeDuration, capsMode).intern();
        int i11 = f939 + 69;
        f938 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 58 / 0;
        }
        return strIntern;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static DynamicLoader m5628() {
        int i10 = f938 + 13;
        f939 = i10 % 128;
        if (i10 % 2 == 0) {
            DynamicLoaderFactory.getDynamicLoader();
            throw null;
        }
        DynamicLoader dynamicLoader = DynamicLoaderFactory.getDynamicLoader();
        int i11 = f939 + 67;
        f938 = i11 % 128;
        if (i11 % 2 == 0) {
            return dynamicLoader;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    static /* synthetic */ DynamicLoader m5629() {
        f938 = (f939 + 59) % 128;
        DynamicLoader dynamicLoaderM5628 = m5628();
        int i10 = f938 + 67;
        f939 = i10 % 128;
        if (i10 % 2 != 0) {
            return dynamicLoaderM5628;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static String m5630() {
        f938 = (f939 + 83) % 128;
        String strIntern = m5641("\u0018\u0006\u0005\u0006\u0007\u0014\u0012\u0001", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 8, (byte) (View.combineMeasuredStates(0, 0) + 40)).intern();
        int i10 = f938 + 45;
        f939 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 53 / 0;
        }
        return strIntern;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ String m5631() {
        int i10 = f939 + 105;
        f938 = i10 % 128;
        if (i10 % 2 != 0) {
            m5630();
            throw null;
        }
        String strM5630 = m5630();
        f938 = (f939 + 35) % 128;
        return strM5630;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ String m5632() {
        int i10 = f939 + 87;
        f938 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5627();
        }
        m5627();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m5633(Ad ad2) {
        int i10 = f939 + 53;
        f938 = i10 % 128;
        int i11 = i10 % 2;
        String strM5639 = m5639(ad2);
        if (i11 != 0) {
            int i12 = 21 / 0;
        }
        return strM5639;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m5637(AdView adView, AdListener adListener) {
        f938 = (f939 + 55) % 128;
        m5643(adView, adListener);
        f939 = (f938 + 1) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ AdPlacementType m5638(AdAdapter adAdapter) {
        f939 = (f938 + 65) % 128;
        AdPlacementType adPlacementTypeM5642 = m5642(adAdapter);
        f938 = (f939 + 35) % 128;
        return adPlacementTypeM5642;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5644(InterstitialAd interstitialAd, InterstitialAdListener interstitialAdListener) {
        int i10 = f938 + 69;
        f939 = i10 % 128;
        int i11 = i10 % 2;
        m5646(interstitialAd, interstitialAdListener);
        if (i11 == 0) {
            throw null;
        }
        f938 = (f939 + 105) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ WeakHashMap m5645(bo boVar, WeakHashMap weakHashMap, ch chVar) {
        int i10 = f939 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f938 = i10 % 128;
        if (i10 % 2 != 0) {
            boVar.m5636((WeakHashMap<View, WeakReference<Object>>) weakHashMap, chVar);
            throw null;
        }
        WeakHashMap<View, WeakReference<Object>> weakHashMapM5636 = boVar.m5636((WeakHashMap<View, WeakReference<Object>>) weakHashMap, chVar);
        f938 = (f939 + 103) % 128;
        return weakHashMapM5636;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m5634(AdView adView) {
        f938 = (f939 + 33) % 128;
        String strM5640 = m5640(adView);
        f938 = (f939 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return strM5640;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m5646(InterstitialAd interstitialAd, InterstitialAdListener interstitialAdListener) {
        f939 = (f938 + 19) % 128;
        interstitialAd.setAdListener(interstitialAdListener);
        f939 = (f938 + 101) % 128;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0325  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r20) {
        /*
            Method dump skipped, instruction units count: 1034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bo.mo5351(java.lang.String):java.lang.Class");
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5635(null, ((Process.getThreadPriority(0) + 20) >> 6) + 127, null, "\u0095\u0086\u008b\u0094\u0082\u0081\u008f\u0089\u0087\u009f\u0082\u009a\u0085\u008d\u0086\u008f\u0086\u008e\u0083\u0097¡\u0085\u0086¢").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bo.m5634((AdView) list.get(0));
            }
        });
        map.put(m5635(null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), null, "\u0082\u0081\u008f\u0089\u0087\u009f\u0082\u009a\u0085\u008d\u0086\u008f\u0086\u008e\u0083\u0097¡\u0085\u0086¢").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bo.m5633((Ad) list.get(0));
            }
        });
        map.put(m5635(null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), null, "\u0087\u0086\u008d\u0086\u0085\u008c\u008b\u008a\u0082\u0081\u0085\u0086\u008c").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bo.m5637((AdView) list.get(0), (AdListener) list.get(1));
                return null;
            }
        });
        map.put(m5641(" \u0003\u0007\u0005\u0016\u0004\u0004\u0005\f\n\u0005\u0019\u0005\u000b\u0006\u0013\u0018\u001f\u0002\u0007\n\u0005\u0018\u0006\u0007\u0013\u0003\u0004\u0005\u0006\u0007\u0014\u0012\u0001'\u000b ", TextUtils.lastIndexOf("", '0', 0, 0) + 38, (byte) (38 - TextUtils.indexOf((CharSequence) "", '0', 0))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bo.m5631();
            }
        });
        map.put(m5635(null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), null, "\u0098\u0086¨\u0084\u009c\u0093\u0087\u0083§\u0082\u0087\u0083\u0099\u0082\u008d\u0088\u0098\u0085\u008b\u009e\u008b\u0085\u008e\u0081\u0093\u0087\u0089\u0095\u0085\u0086\u009d\u0086\u008e\u008d\u0086\u008b\u0082\u009c\u0081\u0085\u0086¢").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bo.m5632();
            }
        });
        map.put(m5635(null, TextUtils.indexOf((CharSequence) "", '0') + 128, null, "\u0087\u0086\u008d\u0086\u0085\u008c\u008b\u008a\u0082\u0081\u0097\u0083\u0085\u008b\u0085\u008c\u0087\u0086\u0085\u008d\u009a\u0085\u0086\u008c").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bo.m5644((InterstitialAd) list.get(0), (InterstitialAdListener) list.get(1));
                return null;
            }
        });
        map.put(m5641(" \u0003\u0013(\u0012\u0007\t\u000b\u0002\n\"\u000e\u000f\b\u0003\u0012", 17 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (byte) (110 - View.resolveSize(0, 0))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bo.m5629();
            }
        });
        map.put(m5641(" \u0003\r\u0005\b\t\u000b\u0002\u000b\u0003\f\r\u0007\u0014\u0012\u0001", 16 - KeyEvent.normalizeMetaState(0), (byte) (70 - (ViewConfiguration.getScrollDefaultDelay() >> 16))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bo.m5638((AdAdapter) list.get(0));
            }
        });
        map.put(m5635(null, 126 - ExpandableListView.getPackedPositionChild(0L), null, "\u0084\u0083§¦\u008c\u0083¥\u0093\u0083\u0086¤\u0082\u0081\u0086\u009e\u008b\u0085\u0083\u009d £\u0086\u0085\u0083\u0086\u0087\u008e").intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bo.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bo.m5645(bo.this, (WeakHashMap) list.get(0), chVar);
            }
        });
        f938 = (f939 + 41) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private WeakHashMap<View, WeakReference<Object>> m5636(WeakHashMap<View, WeakReference<Object>> weakHashMap, ch chVar) {
        a aVar = new a(weakHashMap, chVar);
        int i10 = f939 + 67;
        f938 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 73 / 0;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5635(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.f2969) {
            try {
                char[] cArr2 = f941;
                int i11 = f942;
                if (f943) {
                    int length = bArr.length;
                    m.f2968 = length;
                    char[] cArr3 = new char[length];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i12 = m.f2970;
                        int i13 = m.f2968 - 1;
                        int i14 = m.f2970;
                        cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                        m.f2970 = i14 + 1;
                    }
                    return new String(cArr3);
                }
                if (f945) {
                    int length2 = cArr.length;
                    m.f2968 = length2;
                    char[] cArr4 = new char[length2];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i15 = m.f2970;
                        int i16 = m.f2968 - 1;
                        int i17 = m.f2970;
                        cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                        m.f2970 = i17 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                m.f2968 = length3;
                char[] cArr5 = new char[length3];
                m.f2970 = 0;
                while (m.f2970 < m.f2968) {
                    int i18 = m.f2970;
                    int i19 = m.f2968 - 1;
                    int i20 = m.f2970;
                    cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                    m.f2970 = i20 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m5643(AdView adView, AdListener adListener) {
        int i10 = f938 + 17;
        f939 = i10 % 128;
        int i11 = i10 % 2;
        adView.setAdListener(adListener);
        if (i11 == 0) {
            int i12 = 67 / 0;
        }
        f939 = (f938 + 103) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static AdPlacementType m5642(AdAdapter adAdapter) {
        int i10 = f939 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f938 = i10 % 128;
        if (i10 % 2 == 0) {
            return adAdapter.getPlacementType();
        }
        adAdapter.getPlacementType();
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f938 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f939 = i10 % 128;
        try {
            try {
                try {
                    if (i10 % 2 != 0) {
                        String str = (String) hs.m6907().m6909().m6887(AdSdkVersion.class, String.class).get(null);
                        int i11 = f939 + 47;
                        f938 = i11 % 128;
                        if (i11 % 2 != 0) {
                            int i12 = 6 / 0;
                        }
                        return str;
                    }
                    throw null;
                } catch (Throwable unused) {
                    return (String) hs.m6907().m6909().m6887(AdSdkVersion.class, String.class).get(null);
                }
            } catch (Throwable unused2) {
                return null;
            }
        } catch (Throwable unused3) {
            return hs.m6907().m6910().m6977(BuildConfig.class, m5641("\u001c)\b+$\u0000\u0017##\u0018K", TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 12, (byte) (34 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)))).intern());
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5640(AdView adView) {
        f939 = (f938 + 67) % 128;
        String placementId = adView.getPlacementId();
        int i10 = f938 + 79;
        f939 = i10 % 128;
        if (i10 % 2 != 0) {
            return placementId;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5639(Ad ad2) {
        int i10 = f939 + 15;
        f938 = i10 % 128;
        if (i10 % 2 != 0) {
            ad2.getPlacementId();
            throw null;
        }
        String placementId = ad2.getPlacementId();
        int i11 = f939 + 97;
        f938 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 80 / 0;
        }
        return placementId;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5641(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f944;
                char c10 = f940;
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
