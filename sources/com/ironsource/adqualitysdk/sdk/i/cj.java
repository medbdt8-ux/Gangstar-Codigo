package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk;
import com.yandex.mobile.ads.banner.BannerAdEventListener;
import com.yandex.mobile.ads.banner.BannerAdView;
import com.yandex.mobile.ads.common.AdInfo;
import com.yandex.mobile.ads.common.ImpressionData;
import com.yandex.mobile.ads.common.MobileAds;
import com.yandex.mobile.ads.common.VideoController;
import com.yandex.mobile.ads.common.VideoEventListener;
import com.yandex.mobile.ads.interstitial.InterstitialAd;
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener;
import com.yandex.mobile.ads.rewarded.Reward;
import com.yandex.mobile.ads.rewarded.RewardedAd;
import com.yandex.mobile.ads.rewarded.RewardedAdEventListener;
import com.yandex.mobile.ads.video.playback.model.MediaFile;
import com.yandex.mobile.ads.video.playback.model.VideoAd;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class cj extends bg {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1336 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1337 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int[] f1339 = {1556502616, -482559609, -1751980006, 1772493411, 1788699086, -1192997747, -511545193, 1793685830, 1124931067, -142462616, 1748279255, -618238932, -1310432936, 1521209069, 760192025, -642143102, 1293365306, 872368758};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1338 = 6;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f1340 = {'A', 'd', 'T', 'y', 'p', 'e', 'B', 'a', 'n', 'r', 'V', 'i', 'w', 'c', 'o', 'm', '.', 'x', 'b', 'l', 's', 'I', 't', 'E', 'v', 'L', 'R', 'P', 'k', 'g', 'u', 'f', 'M', 'F', 'U', 'C'};

    public cj(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ String m6152(MediaFile mediaFile) {
        int i10 = f1337 + 35;
        f1336 = i10 % 128;
        if (i10 % 2 == 0) {
            return m6157(mediaFile);
        }
        m6157(mediaFile);
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ int m6155(Reward reward) {
        int i10 = f1337 + 101;
        f1336 = i10 % 128;
        if (i10 % 2 != 0) {
            m6161(reward);
            throw null;
        }
        int iM6161 = m6161(reward);
        int i11 = f1336 + 91;
        f1337 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 76 / 0;
        }
        return iM6161;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ AdInfo m6162(InterstitialAd interstitialAd) {
        int i10 = f1336 + 3;
        f1337 = i10 % 128;
        if (i10 % 2 != 0) {
            return m6149(interstitialAd);
        }
        m6149(interstitialAd);
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m6167(Reward reward) {
        int i10 = f1337 + 47;
        f1336 = i10 % 128;
        int i11 = i10 % 2;
        String strM6171 = m6171(reward);
        if (i11 != 0) {
            int i12 = 47 / 0;
        }
        f1337 = (f1336 + 109) % 128;
        return strM6171;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ AdInfo m6168(RewardedAd rewardedAd) {
        int i10 = f1336 + 55;
        f1337 = i10 % 128;
        if (i10 % 2 == 0) {
            m6156(rewardedAd);
            throw null;
        }
        AdInfo adInfoM6156 = m6156(rewardedAd);
        f1336 = (f1337 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return adInfoM6156;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6151(ImpressionData impressionData) {
        int i10 = f1337 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f1336 = i10 % 128;
        if (i10 % 2 == 0) {
            return impressionData.getRawData();
        }
        impressionData.getRawData();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m6158(VideoAd videoAd) {
        int i10 = f1337 + 101;
        f1336 = i10 % 128;
        if (i10 % 2 == 0) {
            return m6164(videoAd);
        }
        m6164(videoAd);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m6163(AdInfo adInfo) {
        f1336 = (f1337 + 89) % 128;
        String strM6166 = m6166(adInfo);
        int i10 = f1336 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f1337 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 3 / 0;
        }
        return strM6166;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ MediaFile m6169(VideoAd videoAd) {
        f1337 = (f1336 + 95) % 128;
        MediaFile mediaFileM6150 = m6150(videoAd);
        f1336 = (f1337 + 101) % 128;
        return mediaFileM6150;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m6172(new int[]{-1669361220, -2011844484, 1024668854, -1220789991, -1143450971, -1306939354}, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 10).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cj.m6163((AdInfo) list.get(0));
            }
        });
        map.put(m6172(new int[]{546133168, -1491244789, -982665529, 2091713062, -956945456, -400747257}, 10 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.6
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cj.m6170((ImpressionData) list.get(0));
            }
        });
        map.put(m6165("\u0017\u0002\u001c\u0010\u0007\u0005\u0002\u0011\u0012\u001d\u0002\u000b\u0013\u001c\b\u0017\u0017\u0004\u000b\u0002§", 21 - ExpandableListView.getPackedPositionType(0L), (byte) (53 - Color.alpha(0))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.8
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cj.m6159((VideoController) list.get(0), (VideoEventListener) list.get(1));
                return null;
            }
        });
        map.put(m6172(new int[]{-278291888, -50439224, 2062867820, 1889326806, 1682705488, 191379606, -75094798, 1617399433, 418270946, 632751725}, KeyEvent.keyCodeFromString("") + 20).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.9
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cj.m6162((InterstitialAd) list.get(0));
            }
        });
        map.put(m6165("#\u000b\u0014\u001c\u0000\u0011\b\n\u0002\u0001\u0010\u000f \u0006¼", ((Process.getThreadPriority(0) + 20) >> 6) + 15, (byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 72)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.10
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Integer.valueOf(cj.m6155((Reward) list.get(0)));
            }
        });
        map.put(m6172(new int[]{546133168, -1491244789, 1439598467, 1265414994, -1917834858, 1808667799, 2007558785, -1428563012}, 13 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.7
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cj.m6167((Reward) list.get(0));
            }
        });
        map.put(m6165("#\u000b\u0014\u001c\u0000\u0011\b\n\u0002\u0000\u0002\u0001\u0003\u0013\u0007 \u0092", (ViewConfiguration.getTouchSlop() >> 8) + 17, (byte) (35 - View.MeasureSpec.getSize(0))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.15
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cj.m6168((RewardedAd) list.get(0));
            }
        });
        map.put(m6165("\u0017\u0002\u0014\u001c\u0000\u0011\b\n\u0002\u0000\u0002\u0001\u0005\u0013\u001d\u0000\n\u0014\u001d\u0007\u0015\u0017\u0002\u000b\u0003\u000b", 26 - Drawable.resolveOpacity(0, 0), (byte) (ExpandableListView.getPackedPositionChild(0L) + 16)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.11
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cj.m6176((RewardedAd) list.get(0), (RewardedAdEventListener) list.get(1));
                return null;
            }
        });
        map.put(m6165("\u0017\u0002\u0017\u0016\n\u0014\u0003\u000b\u0015\u0017\n\u0017\u0006\b\u0012\u0001\u0005\u0013\u001d\u0000\n\u0014\u001d\u0007\u0015\u0017\u0002\u000b\u0003\u000b", 30 - (ViewConfiguration.getTouchSlop() >> 8), (byte) (65 - (Process.myTid() >> 22))).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.12
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cj.m6175((InterstitialAd) list.get(0), (InterstitialAdEventListener) list.get(1));
                return null;
            }
        });
        map.put(m6165("#\u000b\u0014\"\u0000\u0002\u0006\b#\t\u0017\u0001!\nç", 15 - TextUtils.indexOf("", "", 0), (byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cj.m6152((MediaFile) list.get(0));
            }
        });
        map.put(m6165("#\u000b\u001c\u0010\u0007\u0005\u0002\u0011\u0001\u0002#\u0002\u0005\u0007\t\u001f\u0007\u0017¨", (ViewConfiguration.getFadingEdgeLength() >> 16) + 19, (byte) ((ViewConfiguration.getTapTimeout() >> 16) + 67)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.5
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cj.m6169((VideoAd) list.get(0));
            }
        });
        map.put(m6172(new int[]{-1620601053, -5176192, 208224620, 1484440247, 1493054227, 1419271553, -328738744, -1360544110}, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 13).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cj.m6158((VideoAd) list.get(0));
            }
        });
        map.put(m6165("\u0017\u0002\u0012\n\b\t\u000b\u0002\u0006\u0003\u0005\u0013\u001d\u0000\n\u0014\u001d\u0007\u0015\u0017\u0002\u000b\u0003\u000b", 24 - ExpandableListView.getPackedPositionType(0L), (byte) (KeyEvent.keyCodeFromString("") + 24)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cj.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cj.m6173((BannerAdView) list.get(0), (BannerAdEventListener) list.get(1));
                return null;
            }
        });
        int i10 = f1337 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f1336 = i10 % 128;
        if (i10 % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static AdInfo m6149(InterstitialAd interstitialAd) {
        int i10 = f1337 + 63;
        f1336 = i10 % 128;
        int i11 = i10 % 2;
        AdInfo info = interstitialAd.getInfo();
        if (i11 != 0) {
            int i12 = 45 / 0;
        }
        f1336 = (f1337 + 99) % 128;
        return info;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ void m6159(VideoController videoController, VideoEventListener videoEventListener) {
        int i10 = f1337 + 23;
        f1336 = i10 % 128;
        int i11 = i10 % 2;
        m6174(videoController, videoEventListener);
        if (i11 != 0) {
            int i12 = 31 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m6170(ImpressionData impressionData) {
        f1336 = (f1337 + 83) % 128;
        String strM6151 = m6151(impressionData);
        int i10 = f1337 + 11;
        f1336 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 7 / 0;
        }
        return strM6151;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        int i10 = f1336 + 43;
        f1337 = i10 % 128;
        if (i10 % 2 != 0) {
            return MobileAds.getLibraryVersion();
        }
        MobileAds.getLibraryVersion();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m6154(InterstitialAd interstitialAd, InterstitialAdEventListener interstitialAdEventListener) {
        int i10 = f1336 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f1337 = i10 % 128;
        int i11 = i10 % 2;
        interstitialAd.setAdEventListener(interstitialAdEventListener);
        if (i11 == 0) {
            int i12 = 2 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static AdInfo m6156(RewardedAd rewardedAd) {
        f1336 = (f1337 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        AdInfo info = rewardedAd.getInfo();
        int i10 = f1337 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f1336 = i10 % 128;
        if (i10 % 2 == 0) {
            return info;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m6173(BannerAdView bannerAdView, BannerAdEventListener bannerAdEventListener) {
        f1336 = (f1337 + 85) % 128;
        m6153(bannerAdView, bannerAdEventListener);
        int i10 = f1337 + 45;
        f1336 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0327  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r24) {
        /*
            Method dump skipped, instruction units count: 1226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cj.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static MediaFile m6150(VideoAd videoAd) {
        int i10 = f1336 + 61;
        f1337 = i10 % 128;
        if (i10 % 2 == 0) {
            videoAd.getMediaFile();
            throw null;
        }
        MediaFile mediaFile = videoAd.getMediaFile();
        f1336 = (f1337 + 27) % 128;
        return mediaFile;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m6160(RewardedAd rewardedAd, RewardedAdEventListener rewardedAdEventListener) {
        f1337 = (f1336 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        rewardedAd.setAdEventListener(rewardedAdEventListener);
        f1337 = (f1336 + 111) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m6175(InterstitialAd interstitialAd, InterstitialAdEventListener interstitialAdEventListener) {
        int i10 = f1336 + 59;
        f1337 = i10 % 128;
        int i11 = i10 % 2;
        m6154(interstitialAd, interstitialAdEventListener);
        if (i11 == 0) {
            int i12 = 18 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static void m6153(BannerAdView bannerAdView, BannerAdEventListener bannerAdEventListener) {
        int i10 = f1336 + 29;
        f1337 = i10 % 128;
        int i11 = i10 % 2;
        bannerAdView.setBannerAdEventListener(bannerAdEventListener);
        if (i11 == 0) {
            int i12 = 4 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6157(MediaFile mediaFile) {
        int i10 = f1337 + 41;
        f1336 = i10 % 128;
        if (i10 % 2 != 0) {
            mediaFile.getUrl();
            throw null;
        }
        String url = mediaFile.getUrl();
        f1336 = (f1337 + 19) % 128;
        return url;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m6176(RewardedAd rewardedAd, RewardedAdEventListener rewardedAdEventListener) {
        f1337 = (f1336 + 35) % 128;
        m6160(rewardedAd, rewardedAdEventListener);
        int i10 = f1337 + 25;
        f1336 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 79 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m6174(VideoController videoController, VideoEventListener videoEventListener) {
        int i10 = f1336 + 43;
        f1337 = i10 % 128;
        int i11 = i10 % 2;
        videoController.setVideoEventListener(videoEventListener);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6171(Reward reward) {
        f1337 = (f1336 + 35) % 128;
        String type = reward.getType();
        f1337 = (f1336 + 19) % 128;
        return type;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6172(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f1339.clone();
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6166(AdInfo adInfo) {
        int i10 = f1336 + 25;
        f1337 = i10 % 128;
        int i11 = i10 % 2;
        String adUnitId = adInfo.getAdUnitId();
        if (i11 == 0) {
            int i12 = 74 / 0;
        }
        f1336 = (f1337 + 69) % 128;
        return adUnitId;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int m6161(Reward reward) {
        int i10 = f1337 + 9;
        f1336 = i10 % 128;
        if (i10 % 2 != 0) {
            reward.getAmount();
            throw null;
        }
        int amount = reward.getAmount();
        int i11 = f1337 + 71;
        f1336 = i11 % 128;
        if (i11 % 2 == 0) {
            return amount;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6164(VideoAd videoAd) {
        f1336 = (f1337 + 23) % 128;
        String info = videoAd.getInfo();
        int i10 = f1337 + 19;
        f1336 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 6 / 0;
        }
        return info;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6165(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f1340;
                char c10 = f1338;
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
