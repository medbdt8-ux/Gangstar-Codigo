package io.odeeo.internal.i1;

import com.facebook.internal.AnalyticsEvents;
import com.google.gson.annotations.SerializedName;
import com.tapjoy.TJAdUnitConstants;
import io.odeeo.sdk.advertisement.data.AdRequestRetry;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f72602a = new a(null);

    @SerializedName("ad_request_retries")
    @NotNull
    private final List<AdRequestRetry> adRequestRetries;

    @SerializedName(TJAdUnitConstants.String.BUNDLE)
    @NotNull
    private final String bundle;

    @SerializedName("cache_interval")
    private final int cacheInterval;

    @SerializedName("country")
    @NotNull
    private final String country;

    @SerializedName("default_icon_size")
    private final int defaultIconSize;

    @SerializedName("display_cache_interval")
    private final int displayCacheInterval;

    @SerializedName("gc_api")
    @NotNull
    private final String gcApi;

    @SerializedName("pause_interval")
    private final int pauseInterval;

    @SerializedName("reward_endlevel_popup")
    @NotNull
    private final String rewardEndlevelPopup;

    @SerializedName("reward_endlevel_time")
    private final int rewardEndlevelTime;

    @SerializedName("reward_inlevel_popup")
    @NotNull
    private final String rewardInlevelPopup;

    @SerializedName("reward_inlevel_time")
    private final int rewardInlevelTime;

    @SerializedName("reward_min_volume_level")
    private final int rewardMinVolumeLevel;

    @SerializedName("reward_popup_timeout")
    private final int rewardPopupTimeout;

    @SerializedName("SDK_requests_retries_TTL")
    private final int sdkRequestRetriesTTL;

    @SerializedName("session_timeout")
    private final int sessionTimeout;

    @SerializedName("tracking_event_api")
    @NotNull
    private final String trackingEventApi;

    @SerializedName("tracking_session_event_api")
    @NotNull
    private final String trackingSessionEventApi;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    public b() {
        this(0, 0, 0, 0, 0, 0, null, null, 0, 0, null, null, null, null, null, null, 0, 0, 262143, null);
    }

    public final int a(String str, int i10) {
        Object next;
        Iterator<T> it = this.adRequestRetries.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((AdRequestRetry) next).getName(), str)) {
                break;
            }
        }
        AdRequestRetry adRequestRetry = (AdRequestRetry) next;
        return adRequestRetry == null ? i10 : adRequestRetry.getRetries();
    }

    public final int b(String str, int i10) {
        Object next;
        Iterator<T> it = this.adRequestRetries.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((AdRequestRetry) next).getName(), str)) {
                break;
            }
        }
        AdRequestRetry adRequestRetry = (AdRequestRetry) next;
        return adRequestRetry == null ? i10 : adRequestRetry.getDelay();
    }

    public final int component1() {
        return this.cacheInterval;
    }

    public final int component10() {
        return this.sessionTimeout;
    }

    @NotNull
    public final List<AdRequestRetry> component11() {
        return this.adRequestRetries;
    }

    @NotNull
    public final String component12() {
        return this.bundle;
    }

    @NotNull
    public final String component13() {
        return this.country;
    }

    @NotNull
    public final String component14() {
        return this.trackingSessionEventApi;
    }

    @NotNull
    public final String component15() {
        return this.trackingEventApi;
    }

    @NotNull
    public final String component16() {
        return this.gcApi;
    }

    public final int component17() {
        return this.sdkRequestRetriesTTL;
    }

    public final int component18() {
        return this.defaultIconSize;
    }

    public final int component2() {
        return this.displayCacheInterval;
    }

    public final int component3() {
        return this.pauseInterval;
    }

    public final int component4() {
        return this.rewardEndlevelTime;
    }

    public final int component5() {
        return this.rewardInlevelTime;
    }

    public final int component6() {
        return this.rewardPopupTimeout;
    }

    @NotNull
    public final String component7() {
        return this.rewardInlevelPopup;
    }

    @NotNull
    public final String component8() {
        return this.rewardEndlevelPopup;
    }

    public final int component9() {
        return this.rewardMinVolumeLevel;
    }

    @NotNull
    public final b copy(int i10, int i11, int i12, int i13, int i14, int i15, @NotNull String rewardInlevelPopup, @NotNull String rewardEndlevelPopup, int i16, int i17, @NotNull List<AdRequestRetry> adRequestRetries, @NotNull String bundle, @NotNull String country, @NotNull String trackingSessionEventApi, @NotNull String trackingEventApi, @NotNull String gcApi, int i18, int i19) {
        Intrinsics.checkNotNullParameter(rewardInlevelPopup, "rewardInlevelPopup");
        Intrinsics.checkNotNullParameter(rewardEndlevelPopup, "rewardEndlevelPopup");
        Intrinsics.checkNotNullParameter(adRequestRetries, "adRequestRetries");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(trackingSessionEventApi, "trackingSessionEventApi");
        Intrinsics.checkNotNullParameter(trackingEventApi, "trackingEventApi");
        Intrinsics.checkNotNullParameter(gcApi, "gcApi");
        return new b(i10, i11, i12, i13, i14, i15, rewardInlevelPopup, rewardEndlevelPopup, i16, i17, adRequestRetries, bundle, country, trackingSessionEventApi, trackingEventApi, gcApi, i18, i19);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.cacheInterval == bVar.cacheInterval && this.displayCacheInterval == bVar.displayCacheInterval && this.pauseInterval == bVar.pauseInterval && this.rewardEndlevelTime == bVar.rewardEndlevelTime && this.rewardInlevelTime == bVar.rewardInlevelTime && this.rewardPopupTimeout == bVar.rewardPopupTimeout && Intrinsics.areEqual(this.rewardInlevelPopup, bVar.rewardInlevelPopup) && Intrinsics.areEqual(this.rewardEndlevelPopup, bVar.rewardEndlevelPopup) && this.rewardMinVolumeLevel == bVar.rewardMinVolumeLevel && this.sessionTimeout == bVar.sessionTimeout && Intrinsics.areEqual(this.adRequestRetries, bVar.adRequestRetries) && Intrinsics.areEqual(this.bundle, bVar.bundle) && Intrinsics.areEqual(this.country, bVar.country) && Intrinsics.areEqual(this.trackingSessionEventApi, bVar.trackingSessionEventApi) && Intrinsics.areEqual(this.trackingEventApi, bVar.trackingEventApi) && Intrinsics.areEqual(this.gcApi, bVar.gcApi) && this.sdkRequestRetriesTTL == bVar.sdkRequestRetriesTTL && this.defaultIconSize == bVar.defaultIconSize;
    }

    public final int getAdPauseIntervalMs() {
        return this.pauseInterval * 1000;
    }

    @NotNull
    public final List<AdRequestRetry> getAdRequestRetries() {
        return this.adRequestRetries;
    }

    @NotNull
    public final String getBundle() {
        return this.bundle;
    }

    public final int getCacheInterval() {
        return this.cacheInterval;
    }

    public final int getCachedIntervalMs() {
        return this.cacheInterval * 1000;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    public final int getDefaultIconSize() {
        return this.defaultIconSize;
    }

    public final int getDisplayCacheInterval() {
        return this.displayCacheInterval;
    }

    public final int getDisplayCachedIntervalMs() {
        return this.displayCacheInterval * 1000;
    }

    @NotNull
    public final String getGcApi() {
        return this.gcApi;
    }

    public final int getIntermediateRetryAmount() {
        return a("INTERMEDIATE_RETRY", 1);
    }

    public final int getIntermediateRetryDelay() {
        return b("INTERMEDIATE_RETRY", 10);
    }

    public final int getLongRetryDelay() {
        return b("LONG_RETRY", 30);
    }

    public final int getPauseInterval() {
        return this.pauseInterval;
    }

    public final int getRewardEndLevelTimeMs() {
        return this.rewardEndlevelTime * 1000;
    }

    @NotNull
    public final String getRewardEndlevelPopup() {
        return this.rewardEndlevelPopup;
    }

    public final int getRewardEndlevelTime() {
        return this.rewardEndlevelTime;
    }

    public final int getRewardInLevelTimeMs() {
        return this.rewardInlevelTime * 1000;
    }

    @NotNull
    public final String getRewardInlevelPopup() {
        return this.rewardInlevelPopup;
    }

    public final int getRewardInlevelTime() {
        return this.rewardInlevelTime;
    }

    public final int getRewardMinVolumeLevel() {
        return this.rewardMinVolumeLevel;
    }

    public final int getRewardPopupTimeout() {
        return this.rewardPopupTimeout;
    }

    public final int getRewardPopupTimeoutMs() {
        return this.rewardPopupTimeout * 1000;
    }

    public final int getSdkRequestRetriesTTL() {
        return this.sdkRequestRetriesTTL;
    }

    public final int getSessionTimeout() {
        return this.sessionTimeout;
    }

    public final int getShortRetryAmount() {
        return a("SHORT_RETRY", 1);
    }

    public final int getShortRetryDelay() {
        return b("SHORT_RETRY", 5);
    }

    @NotNull
    public final String getTrackingEventApi() {
        return this.trackingEventApi;
    }

    @NotNull
    public final String getTrackingSessionEventApi() {
        return this.trackingSessionEventApi;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((Integer.hashCode(this.cacheInterval) * 31) + Integer.hashCode(this.displayCacheInterval)) * 31) + Integer.hashCode(this.pauseInterval)) * 31) + Integer.hashCode(this.rewardEndlevelTime)) * 31) + Integer.hashCode(this.rewardInlevelTime)) * 31) + Integer.hashCode(this.rewardPopupTimeout)) * 31) + this.rewardInlevelPopup.hashCode()) * 31) + this.rewardEndlevelPopup.hashCode()) * 31) + Integer.hashCode(this.rewardMinVolumeLevel)) * 31) + Integer.hashCode(this.sessionTimeout)) * 31) + this.adRequestRetries.hashCode()) * 31) + this.bundle.hashCode()) * 31) + this.country.hashCode()) * 31) + this.trackingSessionEventApi.hashCode()) * 31) + this.trackingEventApi.hashCode()) * 31) + this.gcApi.hashCode()) * 31) + Integer.hashCode(this.sdkRequestRetriesTTL)) * 31) + Integer.hashCode(this.defaultIconSize);
    }

    @NotNull
    public String toString() {
        return "GlobalConfig(cacheInterval=" + this.cacheInterval + ", displayCacheInterval=" + this.displayCacheInterval + ", pauseInterval=" + this.pauseInterval + ", rewardEndlevelTime=" + this.rewardEndlevelTime + ", rewardInlevelTime=" + this.rewardInlevelTime + ", rewardPopupTimeout=" + this.rewardPopupTimeout + ", rewardInlevelPopup=" + this.rewardInlevelPopup + ", rewardEndlevelPopup=" + this.rewardEndlevelPopup + ", rewardMinVolumeLevel=" + this.rewardMinVolumeLevel + ", sessionTimeout=" + this.sessionTimeout + ", adRequestRetries=" + this.adRequestRetries + ", bundle=" + this.bundle + ", country=" + this.country + ", trackingSessionEventApi=" + this.trackingSessionEventApi + ", trackingEventApi=" + this.trackingEventApi + ", gcApi=" + this.gcApi + ", sdkRequestRetriesTTL=" + this.sdkRequestRetriesTTL + ", defaultIconSize=" + this.defaultIconSize + ')';
    }

    public b(int i10, int i11, int i12, int i13, int i14, int i15, @NotNull String rewardInlevelPopup, @NotNull String rewardEndlevelPopup, int i16, int i17, @NotNull List<AdRequestRetry> adRequestRetries, @NotNull String bundle, @NotNull String country, @NotNull String trackingSessionEventApi, @NotNull String trackingEventApi, @NotNull String gcApi, int i18, int i19) {
        Intrinsics.checkNotNullParameter(rewardInlevelPopup, "rewardInlevelPopup");
        Intrinsics.checkNotNullParameter(rewardEndlevelPopup, "rewardEndlevelPopup");
        Intrinsics.checkNotNullParameter(adRequestRetries, "adRequestRetries");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(trackingSessionEventApi, "trackingSessionEventApi");
        Intrinsics.checkNotNullParameter(trackingEventApi, "trackingEventApi");
        Intrinsics.checkNotNullParameter(gcApi, "gcApi");
        this.cacheInterval = i10;
        this.displayCacheInterval = i11;
        this.pauseInterval = i12;
        this.rewardEndlevelTime = i13;
        this.rewardInlevelTime = i14;
        this.rewardPopupTimeout = i15;
        this.rewardInlevelPopup = rewardInlevelPopup;
        this.rewardEndlevelPopup = rewardEndlevelPopup;
        this.rewardMinVolumeLevel = i16;
        this.sessionTimeout = i17;
        this.adRequestRetries = adRequestRetries;
        this.bundle = bundle;
        this.country = country;
        this.trackingSessionEventApi = trackingSessionEventApi;
        this.trackingEventApi = trackingEventApi;
        this.gcApi = gcApi;
        this.sdkRequestRetriesTTL = i18;
        this.defaultIconSize = i19;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ b(int i10, int i11, int i12, int i13, int i14, int i15, String str, String str2, int i16, int i17, List list, String str3, String str4, String str5, String str6, String str7, int i18, int i19, int i20, l lVar) {
        int i21;
        int i22;
        List listListOf;
        int i23 = (i20 & 1) != 0 ? 3600 : i10;
        int i24 = (i20 & 2) != 0 ? 300 : i11;
        int i25 = (i20 & 4) == 0 ? i12 : 300;
        int i26 = (i20 & 8) != 0 ? 0 : i13;
        int i27 = (i20 & 16) != 0 ? 10 : i14;
        int i28 = (i20 & 32) != 0 ? 30 : i15;
        String str8 = (i20 & 64) != 0 ? "https://d870umh9ykbyh.cloudfront.net/a4994afa588bd2bf73bef9b9dc9f25f833620489f84764e824ecca4af5f1916f.png" : str;
        String str9 = (i20 & 128) != 0 ? "https://d870umh9ykbyh.cloudfront.net/fbdef80de9baa9471cd2abb7952b63fdb48585c8472b2e5dcf08d8deefdb03e8.png" : str2;
        int i29 = (i20 & 256) != 0 ? 20 : i16;
        int i30 = (i20 & 512) != 0 ? 1800 : i17;
        if ((i20 & 1024) != 0) {
            i21 = i30;
            i22 = 30;
            listListOf = b0.listOf((Object[]) new AdRequestRetry[]{new AdRequestRetry(5, "SHORT_RETRY", 1), new AdRequestRetry(10, "INTERMEDIATE_RETRY", 1), new AdRequestRetry(30, "LONG_RETRY", -1)});
        } else {
            i21 = i30;
            i22 = 30;
            listListOf = list;
        }
        this(i23, i24, i25, i26, i27, i28, str8, str9, i29, i21, listListOf, (i20 & 2048) != 0 ? "" : str3, (i20 & 4096) != 0 ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN : str4, (i20 & 8192) != 0 ? "https://us-east-1.ingaa.xyz/v3/session" : str5, (i20 & 16384) != 0 ? "https://us-east-1.ingaa.xyz/v3/t" : str6, (i20 & 32768) != 0 ? "https://us-east-1.ingaa.xyz/v1/gc" : str7, (i20 & 65536) == 0 ? i18 : i22, (i20 & 131072) != 0 ? 70 : i19);
    }
}
