package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.shadow.okio.Utf8;
import com.fyber.FairBid;
import com.fyber.fairbid.ads.ImpressionData;
import com.fyber.fairbid.ads.Interstitial;
import com.fyber.fairbid.ads.PlacementType;
import com.fyber.fairbid.ads.Rewarded;
import com.fyber.fairbid.ads.interstitial.InterstitialListener;
import com.fyber.fairbid.ads.rewarded.RewardedListener;
import com.fyber.fairbid.internal.Constants;
import com.fyber.fairbid.mediation.MediationManager;
import com.fyber.fairbid.mediation.adapter.AdapterConfiguration;
import com.fyber.fairbid.mediation.config.MediationConfig;
import com.fyber.fairbid.sdk.placements.Placement;
import com.fyber.fairbid.sdk.placements.PlacementsHandler;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class bn extends bg {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f909 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static short[] f910 = null;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f911 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f912 = -1270491070;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f913 = -985396955;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f914 = 12;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static byte[] f915 = {61, 26, Utf8.REPLACEMENT_BYTE, 62, -21, 100, 62, 21, 68, 42, Utf8.REPLACEMENT_BYTE, 20, 62, 31, 27, 32, 81, 33, 23, 23, 76, 53, 94, -28, -18, 41, 80, -7, 73, -13, 1, 68, -11, -12, 23, -86, -84, 90, -97, 61, 70, -73, 71, 65, 65, -86, 83, 79, 21, 78, 31, 80, 107, -12, 68, 77, Utf8.REPLACEMENT_BYTE, 55, 126, 49, -117, 39, 57, -122, 54, 123, 52, 55, 104, 77, -119, 45, -128, -121, 57, 91, 53, 5, -6, 7, 72, -26, 47, 48, 22, 56, 47, 62, 47, 0, -9, 46, -35, 73, -24, 62, 47, 0, -9, 46, -35, 73, -24, 62, 47, 0, -9, 43, -41, -43, 7, -60, 38, 27, -52, 28, 34, 34, -41, 48, -71, -41, -43, 7, -44, 1, -33, 29, -50, -96, -78, -9, 10, -98, 16, -106, -94, 17, -102, -76, 18, -10, -76, -90, -15, 8, -95, 17, -93, -103, 20, -91, -92, -65, -18, -104, 9, 85, -24, -12, 89, 83, 2, -23, 100, -21, 95, 56, -10, 4, 70, 84, 9, -14, 89, -23, 87, 97, -26, 85, 86, 59, 12, 98, -15, -64, -71, -76, -46, -86, -56, -95, -88, -12, -73, -78, -56, -62, -117, -92, -37, -85, -43, -45, -88, -41, -40, -7, -118, -44, -93, -95, -92, 80, 90, -121, 110, -87, 78, -90, 81, -98, -87, 75, -82, 127, 60, 73, -81, -71, 114, 91, -94, 82, -100, -86, 79, -98, -97, -128, 113, -85, 90, 93, 29, 65, -8, 78, -9, 69, 74, 88, -28, -21, 85, 91, 16, -7, 64, -16, 70, 72, -11, 68, 69, 34, 19, 73, -8, -89, -41, -97, -7, -125, -45, -92, -71, -91, -114, -41, -101, -88, -71, -87, -97, -97, -84, -107, -43, -94, -77, 81, -99, 76, -86, 81, 61, -119, -93, 90, 77, -100, 76, 86, 86, -87, 64, -128, 83, -94, 26, 81, 107, 50, 31, 33, 111, 34, 117, 7, 73, 24, -40, -110, -36, -108, -28, -35, -24, -125, -34, -117, -112, -34, -112, -28, -28, -40, -108, -31, -64, -80, -38, -107, -14, 120, -10, 126, -18, -13, -30, -107, -128, -18, 123, -34, -109, -37, -36, -97, -16, 123, -75, -81, 2, 15, -93, -33, -43, 2, 3, -78, 0, 18, 87, 76, 69, 67, 97, 93, -52, -62, -41, -52, -70, 28, 47, 34, 28, 34, 22, 22, 26, 38, 17, 18, -4, 114, 1, 98, 9, 97, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f916 = -2438078758656707123L;

    public bn(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static String m5583(ImpressionData impressionData) {
        int i10 = f911 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f909 = i10 % 128;
        if (i10 % 2 == 0) {
            impressionData.getAdvertiserDomain();
            throw null;
        }
        String advertiserDomain = impressionData.getAdvertiserDomain();
        int i11 = f909 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f911 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 13 / 0;
        }
        return advertiserDomain;
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private static String m5584(ImpressionData impressionData) {
        int i10 = f909 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f911 = i10 % 128;
        if (i10 % 2 == 0) {
            return impressionData.getCampaignId();
        }
        impressionData.getCampaignId();
        throw null;
    }

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static String m5585(ImpressionData impressionData) {
        int i10 = f911 + 109;
        f909 = i10 % 128;
        int i11 = i10 % 2;
        String creativeId = impressionData.getCreativeId();
        if (i11 == 0) {
            int i12 = 75 / 0;
        }
        int i13 = f909 + 13;
        f911 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 27 / 0;
        }
        return creativeId;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static String m5586(ImpressionData impressionData) {
        int i10 = f909 + 75;
        f911 = i10 % 128;
        int i11 = i10 % 2;
        String renderingSdkVersion = impressionData.getRenderingSdkVersion();
        if (i11 != 0) {
            int i12 = 12 / 0;
        }
        return renderingSdkVersion;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static double m5587(ImpressionData impressionData) {
        f909 = (f911 + 29) % 128;
        double netPayout = impressionData.getNetPayout();
        f911 = (f909 + 87) % 128;
        return netPayout;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static String m5589(ImpressionData impressionData) {
        f909 = (f911 + 63) % 128;
        String demandSource = impressionData.getDemandSource();
        int i10 = f911 + 49;
        f909 = i10 % 128;
        if (i10 % 2 != 0) {
            return demandSource;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static MediationManager m5590() {
        MediationManager companion;
        int i10 = f909 + 39;
        f911 = i10 % 128;
        if (i10 % 2 != 0) {
            companion = MediationManager.Companion.getInstance();
            int i11 = 37 / 0;
        } else {
            companion = MediationManager.Companion.getInstance();
        }
        int i12 = f911 + 37;
        f909 = i12 % 128;
        if (i12 % 2 != 0) {
            return companion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static String m5592(ImpressionData impressionData) {
        int i10 = f911 + 67;
        f909 = i10 % 128;
        if (i10 % 2 != 0) {
            return impressionData.getVariantId();
        }
        impressionData.getVariantId();
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static PlacementType m5593(ImpressionData impressionData) {
        f909 = (f911 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        PlacementType placementType = impressionData.getPlacementType();
        int i10 = f909 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f911 = i10 % 128;
        if (i10 % 2 == 0) {
            return placementType;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    static /* synthetic */ String m5595(ImpressionData impressionData) {
        f911 = (f909 + 95) % 128;
        String strM5584 = m5584(impressionData);
        f909 = (f911 + 97) % 128;
        return strM5584;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ double m5596(ImpressionData impressionData) {
        f909 = (f911 + 59) % 128;
        double dM5587 = m5587(impressionData);
        int i10 = f911 + 1;
        f909 = i10 % 128;
        if (i10 % 2 != 0) {
            return dM5587;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    static /* synthetic */ String m5598(ImpressionData impressionData) {
        int i10 = f911 + 11;
        f909 = i10 % 128;
        if (i10 % 2 == 0) {
            m5585(impressionData);
            throw null;
        }
        String strM5585 = m5585(impressionData);
        int i11 = f909 + 61;
        f911 = i11 % 128;
        if (i11 % 2 == 0) {
            return strM5585;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ String m5599(ImpressionData impressionData) {
        int i10 = f909 + 5;
        f911 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5583(impressionData);
        }
        m5583(impressionData);
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Constants.AdType m5602(Placement placement) {
        int i10 = f909 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f911 = i10 % 128;
        if (i10 % 2 != 0) {
            m5611(placement);
            throw null;
        }
        Constants.AdType adTypeM5611 = m5611(placement);
        int i11 = f909 + 65;
        f911 = i11 % 128;
        if (i11 % 2 == 0) {
            return adTypeM5611;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ PlacementType m5607(Constants.AdType adType) {
        int i10 = f909 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f911 = i10 % 128;
        int i11 = i10 % 2;
        PlacementType placementTypeM5601 = m5601(adType);
        if (i11 != 0) {
            int i12 = 84 / 0;
        }
        int i13 = f911 + 33;
        f909 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 64 / 0;
        }
        return placementTypeM5601;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5613(ImpressionData impressionData) {
        int i10 = f911 + 11;
        f909 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5592(impressionData);
        }
        m5592(impressionData);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ PlacementType m5615(ImpressionData impressionData) {
        int i10 = f909 + 43;
        f911 = i10 % 128;
        if (i10 % 2 != 0) {
            m5593(impressionData);
            throw null;
        }
        PlacementType placementTypeM5593 = m5593(impressionData);
        int i11 = f911 + 3;
        f909 = i11 % 128;
        if (i11 % 2 != 0) {
            return placementTypeM5593;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Constants.AdType m5619(String str) {
        int i10 = f911 + 23;
        f909 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5594(str);
        }
        m5594(str);
        throw null;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static boolean m5588() {
        f909 = (f911 + 91) % 128;
        boolean zAssertStarted = FairBid.assertStarted();
        f911 = (f909 + 15) % 128;
        return zAssertStarted;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static String m5591(ImpressionData impressionData) {
        int i10 = f911 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f909 = i10 % 128;
        if (i10 % 2 == 0) {
            impressionData.getRenderingSdk();
            throw null;
        }
        String renderingSdk = impressionData.getRenderingSdk();
        int i11 = f911 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f909 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 50 / 0;
        }
        return renderingSdk;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010e  */
    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.fyber.fairbid.internal.Constants.AdType m5594(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bn.m5594(java.lang.String):com.fyber.fairbid.internal.Constants$AdType");
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ MediationManager m5597() {
        int i10 = f909 + 87;
        f911 = i10 % 128;
        if (i10 % 2 == 0) {
            return m5590();
        }
        int i11 = 6 / 0;
        return m5590();
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static /* synthetic */ boolean m5600() {
        f911 = (f909 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        boolean zM5588 = m5588();
        int i10 = f911 + 101;
        f909 = i10 % 128;
        if (i10 % 2 != 0) {
            return zM5588;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m5604(ImpressionData impressionData) {
        f911 = (f909 + 3) % 128;
        String strM5586 = m5586(impressionData);
        f911 = (f909 + 59) % 128;
        return strM5586;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ PlacementsHandler m5608(MediationManager mediationManager) {
        int i10 = f909 + 99;
        f911 = i10 % 128;
        if (i10 % 2 != 0) {
            m5612(mediationManager);
            throw null;
        }
        PlacementsHandler placementsHandlerM5612 = m5612(mediationManager);
        f909 = (f911 + 53) % 128;
        return placementsHandlerM5612;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ List m5614(MediationConfig mediationConfig) {
        f909 = (f911 + 79) % 128;
        List<AdapterConfiguration> listM5625 = m5625(mediationConfig);
        f909 = (f911 + 95) % 128;
        return listM5625;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m5617(Placement placement) {
        f911 = (f909 + 3) % 128;
        String strM5623 = m5623(placement);
        f909 = (f911 + 31) % 128;
        return strM5623;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5621(FairBid.AdsConfig adsConfig) {
        f911 = (f909 + 11) % 128;
        String strM5616 = m5616(adsConfig);
        int i10 = f911 + 9;
        f909 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM5616;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m5606(RewardedListener rewardedListener) {
        int i10 = f909 + 87;
        f911 = i10 % 128;
        int i11 = i10 % 2;
        m5626(rewardedListener);
        if (i11 != 0) {
            int i12 = 56 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m5609(FairBid.AdsConfig adsConfig) {
        f909 = (f911 + 77) % 128;
        String strM5603 = m5603(adsConfig);
        int i10 = f911 + 109;
        f909 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM5603;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ void m5618(InterstitialListener interstitialListener) {
        f909 = (f911 + 43) % 128;
        m5605(interstitialListener);
        int i10 = f909 + 37;
        f911 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 4 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5622(ImpressionData impressionData) {
        int i10 = f911 + 95;
        f909 = i10 % 128;
        int i11 = i10 % 2;
        String strM5589 = m5589(impressionData);
        if (i11 == 0) {
            int i12 = 20 / 0;
        }
        return strM5589;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Class mo5351(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bn.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static PlacementType m5601(Constants.AdType adType) {
        f911 = (f909 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        PlacementType placementType = adType.getPlacementType();
        f909 = (f911 + 23) % 128;
        return placementType;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m5610(ImpressionData impressionData) {
        f909 = (f911 + 21) % 128;
        String strM5591 = m5591(impressionData);
        f911 = (f909 + 17) % 128;
        return strM5591;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static List<AdapterConfiguration> m5625(MediationConfig mediationConfig) {
        int i10 = f911 + 67;
        f909 = i10 % 128;
        if (i10 % 2 == 0) {
            mediationConfig.getAdapterConfigurations();
            throw null;
        }
        List<AdapterConfiguration> adapterConfigurations = mediationConfig.getAdapterConfigurations();
        f911 = (f909 + 99) % 128;
        return adapterConfigurations;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5624("䬌䭫眸턩ʐ㫇攡Ћ鱝㩝ᎎ巛\ue510卤䭄檀컝谰ꁱ艃ុꗀ餱\udb5f罦\ude9a컃\uf02b䁚\uf65e➞", 1 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5597();
            }
        });
        map.put(m5620(TextUtils.indexOf((CharSequence) "", '0') + 985397064, (short) (KeyEvent.getDeadChar(0, 0) - 121), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1270491173, (byte) ((-85) - ExpandableListView.getPackedPositionGroup(0L)), 10 - Color.blue(0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.14
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5607((Constants.AdType) list.get(0));
            }
        });
        map.put(m5624("㋽㊚\ue062곛闊䜵㠞夰\ue5a4괓湧à鳦쐤㚰㞾뜏\u1b4f\udd8c\udf69湌㊯\ue4dd虈ښ䧖댨괐㦫愓婝哸탡렾", TextUtils.getOffsetBefore("", 0) + 1).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.11
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5615((ImpressionData) list.get(0));
            }
        });
        map.put(m5620(985397084 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (short) (Color.argb(0, 0, 0, 0) - 86), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1270491172, (byte) (Process.getGidForName("") + 78), (-16777199) - Color.rgb(0, 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.17
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5610((ImpressionData) list.get(0));
            }
        });
        map.put(m5624("㏡㎆کꅿ猁䪑斒Ҽ\ue4b8䯘揃嵬鷺⋯㬔樲똓ﶄ퀨若潐푦\ue970\udbcbށ꼝뺓\uf090㢷蟋埾३퇦廆漜☳訲⦭Ъ绻", 1 - Color.argb(0, 0, 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.19
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5604((ImpressionData) list.get(0));
            }
        });
        map.put(m5620((ViewConfiguration.getJumpTapTimeout() >> 16) + 985397112, (short) ((ViewConfiguration.getPressedStateDuration() >> 16) + 91), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1270491172, (byte) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 79), 17 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.18
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5622((ImpressionData) list.get(0));
            }
        });
        map.put(m5624("顖頱\uee34\uec0e鮜ߠ趠\uec8e伏ꍅ⺲땞㙍쩲癥舀ᶤᔙ鵙櫗쓧㳿ꐅ㏥갻䞄\uf3feᢿ錧潕", 1 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.16
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5613((ImpressionData) list.get(0));
            }
        });
        map.put(m5624("\udd5c\udd3b\uf0c6旸蕮踖䩇⭩ਅ붷Ꝅ犹獇풀ﾓ䗧墮௫ᒯ괰臭∕ⷷ\uf404\ue908奶稟\udf43협熷", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.20
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Double.valueOf(bn.m5596((ImpressionData) list.get(0)));
            }
        });
        map.put(m5620(View.MeasureSpec.getMode(0) + 985397140, (short) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 67), 1270491173 - (ViewConfiguration.getWindowTouchSlop() >> 8), (byte) (24 - TextUtils.getOffsetBefore("", 0)), 14 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.22
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5598((ImpressionData) list.get(0));
            }
        });
        map.put(m5620(985397166 - View.combineMeasuredStates(0, 0), (short) (View.combineMeasuredStates(0, 0) + 4), 1270491173 - TextUtils.getOffsetAfter("", 0), (byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 96), 20 - TextUtils.lastIndexOf("", '0')).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5599((ImpressionData) list.get(0));
            }
        });
        map.put(m5620(TextUtils.lastIndexOf("", '0', 0) + 985397199, (short) (TextUtils.indexOf("", "", 0) + 96), (KeyEvent.getMaxKeyCode() >> 16) + 1270491173, (byte) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 89), (ViewConfiguration.getTouchSlop() >> 8) + 15).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5595((ImpressionData) list.get(0));
            }
        });
        map.put(m5624("\uea6c\uea0b柸馣ቐ牍귷쳑㴨⪉嬤锈", -Process.getGidForName("")).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5621((FairBid.AdsConfig) list.get(0));
            }
        });
        map.put(m5620(Color.argb(0, 0, 0, 0) + 985397224, (short) ((-63) - (ViewConfiguration.getJumpTapTimeout() >> 16)), 1270491172 - MotionEvent.axisFromString(""), (byte) ((-102) - TextUtils.indexOf((CharSequence) "", '0')), (-4) - TextUtils.indexOf("", "", 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5609((FairBid.AdsConfig) list.get(0));
            }
        });
        map.put(m5624("붯뷈\u2002舮喪槀ᔻ琝櫿浢䂐ⷔᎢхᡯ\u1a9b㡝\udb0d\uf371\uf25f\ue10a\uf2ed쨥ꭸ观覼鷞耣", 1 - ExpandableListView.getPackedPositionType(0L)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5614((MediationConfig) list.get(0));
            }
        });
        map.put(m5624("狲犕幎ﵓ⯦ᚽ䬔⨣ꖪጮ㿾珪\udcf7稞朿䒯\uf72fꕃ谱걮⹒貶", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5602((Placement) list.get(0));
            }
        });
        map.put(m5620(Drawable.resolveOpacity(0, 0) + 985397231, (short) (TextUtils.lastIndexOf("", '0', 0, 0) + 87), 1270491172 - Process.getGidForName(""), (byte) (TextUtils.indexOf((CharSequence) "", '0', 0) - 8), 4 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5617((Placement) list.get(0));
            }
        });
        map.put(m5620(985397246 - View.resolveSizeAndState(0, 0, 0), (short) (TextUtils.indexOf("", "", 0) + 4), View.combineMeasuredStates(0, 0) + 1270491173, (byte) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 87), 8 - ExpandableListView.getPackedPositionGroup(0L)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5608((MediationManager) list.get(0));
            }
        });
        map.put(m5620(985397265 - ExpandableListView.getPackedPositionGroup(0L), (short) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 74), (ViewConfiguration.getLongPressTimeout() >> 16) + 1270491173, (byte) ((-100) - (ViewConfiguration.getPressedStateDuration() >> 16)), 1 - TextUtils.indexOf("", "", 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bn.m5619((String) list.get(0));
            }
        });
        map.put(m5620(985397277 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (short) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 74), (ViewConfiguration.getEdgeSlop() >> 16) + 1270491185, (byte) (44 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), 11 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.13
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bn.m5618((InterstitialListener) list.get(0));
                return null;
            }
        });
        map.put(m5620(985397299 - (ViewConfiguration.getJumpTapTimeout() >> 16), (short) (73 - (ViewConfiguration.getTapTimeout() >> 16)), 1270491185 - TextUtils.getOffsetAfter("", 0), (byte) (53 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 6).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.12
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bn.m5606((RewardedListener) list.get(0));
                return null;
            }
        });
        map.put(m5620(985397316 - TextUtils.lastIndexOf("", '0', 0), (short) ((-91) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), 1270491168 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (byte) ((-91) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), 1 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.bn.15
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bn.m5600());
            }
        });
        int i10 = f909 + 77;
        f911 = i10 % 128;
        if (i10 % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5603(FairBid.AdsConfig adsConfig) {
        f911 = (f909 + 97) % 128;
        String str = adsConfig.store;
        int i10 = f911 + 65;
        f909 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 11 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5623(Placement placement) {
        f909 = (f911 + 15) % 128;
        String name = placement.getName();
        int i10 = f911 + 9;
        f909 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 27 / 0;
        }
        return name;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m5605(InterstitialListener interstitialListener) {
        int i10 = f909 + 85;
        f911 = i10 % 128;
        int i11 = i10 % 2;
        Interstitial.setInterstitialListener(interstitialListener);
        if (i11 != 0) {
            int i12 = 69 / 0;
        }
        f911 = (f909 + 37) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m5626(RewardedListener rewardedListener) {
        int i10 = f911 + 51;
        f909 = i10 % 128;
        int i11 = i10 % 2;
        Rewarded.setRewardedListener(rewardedListener);
        if (i11 == 0) {
            throw null;
        }
        f911 = (f909 + 29) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5624(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f916, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f916));
                        h.f2262++;
                    } else {
                        str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5620(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f914;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f915;
                    if (bArr != null) {
                        i14 = (byte) (bArr[f913 + i10] + i13);
                    } else {
                        i14 = (short) (f910[f913 + i10] + i13);
                    }
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f913 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f912);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f915;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f910;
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5616(FairBid.AdsConfig adsConfig) {
        f911 = (f909 + 41) % 128;
        String str = adsConfig.appId;
        f909 = (f911 + 77) % 128;
        return str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f911 = (f909 + 81) % 128;
        try {
            try {
                String str = (String) FairBid.class.getDeclaredField(m5624("ࣥࢶ䫻ጣ㽲\uf8f2疊ᒲ\udf87\u07bf톿䵂ꛄ溁襯", View.getDefaultSize(0, 0) + 1).intern()).get(null);
                int i10 = f909 + 17;
                f911 = i10 % 128;
                if (i10 % 2 == 0) {
                    return str;
                }
                throw null;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return hs.m6907().m6910().m6977(FairBid.class, m5620((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 985397040, (short) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 108), 1270491164 - (Process.myTid() >> 22), (byte) (100 - TextUtils.lastIndexOf("", '0')), 11 - (ViewConfiguration.getTouchSlop() >> 8)).intern());
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static Constants.AdType m5611(Placement placement) {
        int i10 = f911 + 15;
        f909 = i10 % 128;
        if (i10 % 2 != 0) {
            return placement.getAdType();
        }
        placement.getAdType();
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static PlacementsHandler m5612(MediationManager mediationManager) {
        int i10 = f909 + 57;
        f911 = i10 % 128;
        if (i10 % 2 == 0) {
            return mediationManager.getPlacementsHandler();
        }
        mediationManager.getPlacementsHandler();
        throw null;
    }
}
