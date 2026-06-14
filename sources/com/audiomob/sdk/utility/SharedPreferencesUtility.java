package com.audiomob.sdk.utility;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.shadow.okhttp3.HttpUrl;
import com.audiomob.sdk.data.responses.AdCache;
import com.audiomob.sdk.data.responses.FrequencyCapConfig;
import com.audiomob.sdk.data.responses.Header;
import com.audiomob.sdk.data.responses.SessionAdUnitConfig;
import com.audiomob.sdk.data.responses.SessionConfiguration;
import com.audiomob.sdk.interfaces.utility.ISharedPreferencesUtility;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SharedPreferencesUtility implements ISharedPreferencesUtility {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final Gson gson = new Gson();

    @NotNull
    private final String AD_CACHE_KEY;

    @NotNull
    private final String AD_REPORT_URL_KEY;

    @NotNull
    private final String AD_UNITS_KEY;

    @NotNull
    private final String CLOSE_AD_BUTTON_LABEL_KEY;

    @NotNull
    private final String DEFAULT_AD_CACHE;

    @NotNull
    private final String DEFAULT_AD_REPORT_URL;

    @NotNull
    private final String DEFAULT_AD_UNITS;

    @NotNull
    private final String DEFAULT_CLOSE_AD_BUTTON_LABEL;

    @NotNull
    private final String DEFAULT_ERROR_URL;

    @NotNull
    private final String DEFAULT_FREQUENCY_CAP;

    @NotNull
    private final String DEFAULT_HEADERS;

    @NotNull
    private final String DEFAULT_NON_TRACKING_URL;
    private final int DEFAULT_NULLABLE_INT;

    @NotNull
    private final String DEFAULT_NULLABLE_STRING;
    private final int DEFAULT_OPEN_MEASUREMENT_IMPRESSION_DELAY;

    @NotNull
    private final String DEFAULT_RAISE_VOLUME_BUTTON_LABEL;

    @NotNull
    private final String DEFAULT_RAISE_VOLUME_NOTICE_LABEL;

    @NotNull
    private final String DEFAULT_REPORT_AD_BUTTON_LABEL;
    private final int DEFAULT_REQUEST_TIMEOUT;

    @NotNull
    private final String DEFAULT_TRACKING_URL;

    @NotNull
    private final String DEFAULT_UNMUTE_NOTICE_LABEL;

    @NotNull
    private final String ERROR_URL_KEY;

    @NotNull
    private final String FREQUENCY_CAP_KEY;

    @NotNull
    private final String HEADERS_KEY;

    @NotNull
    private final String NON_TRACKING_URL_KEY;

    @NotNull
    private final String OPEN_MEASUREMENT_IMPRESSION_DELAY;

    @NotNull
    private final String RAISE_VOLUME_BUTTON_LABEL_KEY;

    @NotNull
    private final String RAISE_VOLUME_NOTICE_LABEL_KEY;

    @NotNull
    private final String REPORT_AD_BUTTON_LABEL_KEY;

    @NotNull
    private final String REQUEST_TIMEOUT_KEY;

    @NotNull
    private final String TRACKING_URL_KEY;

    @NotNull
    private final String UNMUTE_NOTICE_LABEL_KEY;

    @NotNull
    private String audiomobPreferencesKey;

    @Nullable
    private volatile List<SessionAdUnitConfig> cachedAdUnits;

    @Nullable
    private volatile FrequencyCapConfig cachedFrequencyCap;

    @NotNull
    private final Context context;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    public SharedPreferencesUtility(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.audiomobPreferencesKey = "AUDIOMOB_PREFERENCES";
        this.TRACKING_URL_KEY = "tracking_url";
        this.NON_TRACKING_URL_KEY = "non_tracking_url";
        this.ERROR_URL_KEY = "error_url";
        this.AD_REPORT_URL_KEY = "ad_report_url";
        this.HEADERS_KEY = "headers";
        this.RAISE_VOLUME_NOTICE_LABEL_KEY = "raise_volume_notice_label";
        this.UNMUTE_NOTICE_LABEL_KEY = "unmute_notice_label";
        this.RAISE_VOLUME_BUTTON_LABEL_KEY = "raise_volume_button_label";
        this.CLOSE_AD_BUTTON_LABEL_KEY = "close_ad_button_label";
        this.REPORT_AD_BUTTON_LABEL_KEY = "report_ad_button";
        this.REQUEST_TIMEOUT_KEY = "request_timeout";
        this.AD_CACHE_KEY = "ad_cache";
        this.OPEN_MEASUREMENT_IMPRESSION_DELAY = "open_measurement_impression_delay";
        this.AD_UNITS_KEY = "ad_units";
        this.FREQUENCY_CAP_KEY = "frequency_cap";
        this.DEFAULT_NULLABLE_STRING = "null string";
        this.DEFAULT_NULLABLE_INT = -197;
        this.DEFAULT_TRACKING_URL = "https://ad-nh.amtrck.net/v2/aaf/requests";
        this.DEFAULT_NON_TRACKING_URL = "https://ad-nh.ammnlth.net/v2/aaf/requests";
        this.DEFAULT_ERROR_URL = "https://error.ammnlth.net/v2/errors";
        this.DEFAULT_AD_REPORT_URL = "https://ad-report.audiomob.com/?id={{AD_ID}}";
        this.DEFAULT_HEADERS = JsonUtils.EMPTY_JSON;
        this.DEFAULT_RAISE_VOLUME_NOTICE_LABEL = "Raise volume to earn your reward";
        this.DEFAULT_UNMUTE_NOTICE_LABEL = "Unmute phone to earn your reward";
        this.DEFAULT_RAISE_VOLUME_BUTTON_LABEL = "Turn Up Volume";
        this.DEFAULT_CLOSE_AD_BUTTON_LABEL = "Stop Ad";
        this.DEFAULT_REPORT_AD_BUTTON_LABEL = "Report Ad";
        this.DEFAULT_REQUEST_TIMEOUT = 7000;
        this.DEFAULT_OPEN_MEASUREMENT_IMPRESSION_DELAY = 400;
        this.DEFAULT_AD_CACHE = "null";
        this.DEFAULT_AD_UNITS = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        this.DEFAULT_FREQUENCY_CAP = "{\"duration\": 1200000}";
    }

    private final SharedPreferences getPreferenceInstance() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences(this.audiomobPreferencesKey, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Nullable
    public final AdCache getAdCache() {
        try {
            String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.AD_CACHE_KEY, this.DEFAULT_AD_CACHE);
            if (sharedPreferencesNullableString == null) {
                return null;
            }
            return (AdCache) gson.fromJson(sharedPreferencesNullableString, AdCache.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final String getAdReportURL() {
        String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.AD_REPORT_URL_KEY, this.DEFAULT_AD_REPORT_URL);
        return sharedPreferencesNullableString == null ? this.DEFAULT_AD_REPORT_URL : sharedPreferencesNullableString;
    }

    @NotNull
    public final List<SessionAdUnitConfig> getAdUnits() {
        List<SessionAdUnitConfig> list = this.cachedAdUnits;
        if (list != null) {
            return list;
        }
        try {
            Object objFromJson = gson.fromJson(getSharedPreferencesNullableString(this.AD_UNITS_KEY, this.DEFAULT_AD_UNITS), new TypeToken<List<? extends SessionAdUnitConfig>>() { // from class: com.audiomob.sdk.utility.SharedPreferencesUtility$getAdUnits$result$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            List<SessionAdUnitConfig> list2 = (List) objFromJson;
            this.cachedAdUnits = list2;
            return list2;
        } catch (Exception unused) {
            return b0.emptyList();
        }
    }

    @NotNull
    public final String getCloseAdButtonLabel() {
        String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.CLOSE_AD_BUTTON_LABEL_KEY, this.DEFAULT_CLOSE_AD_BUTTON_LABEL);
        return sharedPreferencesNullableString == null ? this.DEFAULT_CLOSE_AD_BUTTON_LABEL : sharedPreferencesNullableString;
    }

    @NotNull
    public final String getErrorURL() {
        String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.ERROR_URL_KEY, this.DEFAULT_ERROR_URL);
        return sharedPreferencesNullableString == null ? this.DEFAULT_ERROR_URL : sharedPreferencesNullableString;
    }

    @NotNull
    public final FrequencyCapConfig getFrequencyCap() {
        FrequencyCapConfig frequencyCapConfig = this.cachedFrequencyCap;
        if (frequencyCapConfig != null) {
            return frequencyCapConfig;
        }
        try {
            FrequencyCapConfig frequencyCapConfig2 = (FrequencyCapConfig) gson.fromJson(getSharedPreferencesNullableString(this.FREQUENCY_CAP_KEY, this.DEFAULT_FREQUENCY_CAP), FrequencyCapConfig.class);
            this.cachedFrequencyCap = frequencyCapConfig2;
            Intrinsics.checkNotNull(frequencyCapConfig2);
            return frequencyCapConfig2;
        } catch (Exception unused) {
            return new FrequencyCapConfig(0);
        }
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        try {
            List listEmptyList = (List) gson.fromJson(getSharedPreferencesNullableString(this.HEADERS_KEY, this.DEFAULT_HEADERS), new TypeToken<List<? extends Header>>() { // from class: com.audiomob.sdk.utility.SharedPreferencesUtility$getHeaders$headersList$1
            }.getType());
            if (listEmptyList == null) {
                listEmptyList = b0.emptyList();
            }
            List<Header> list = listEmptyList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(list, 10)), 16));
            for (Header header : list) {
                Pair pair = TuplesKt.to(header.getKey(), header.getValue());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        } catch (Exception unused) {
            return o0.emptyMap();
        }
    }

    @NotNull
    public final String getNonTrackingURL() {
        String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.NON_TRACKING_URL_KEY, this.DEFAULT_NON_TRACKING_URL);
        return sharedPreferencesNullableString == null ? this.DEFAULT_NON_TRACKING_URL : sharedPreferencesNullableString;
    }

    public final int getOmImpressionDelay() {
        Integer sharedPreferencesNullableInt = getSharedPreferencesNullableInt(this.OPEN_MEASUREMENT_IMPRESSION_DELAY, this.DEFAULT_OPEN_MEASUREMENT_IMPRESSION_DELAY);
        return sharedPreferencesNullableInt != null ? sharedPreferencesNullableInt.intValue() : this.DEFAULT_OPEN_MEASUREMENT_IMPRESSION_DELAY;
    }

    @NotNull
    public final String getRaiseVolumeButtonLabel() {
        String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.RAISE_VOLUME_BUTTON_LABEL_KEY, this.DEFAULT_RAISE_VOLUME_BUTTON_LABEL);
        return sharedPreferencesNullableString == null ? this.DEFAULT_RAISE_VOLUME_BUTTON_LABEL : sharedPreferencesNullableString;
    }

    @NotNull
    public final String getRaiseVolumeNoticeLabel() {
        String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.RAISE_VOLUME_NOTICE_LABEL_KEY, this.DEFAULT_RAISE_VOLUME_NOTICE_LABEL);
        return sharedPreferencesNullableString == null ? this.DEFAULT_RAISE_VOLUME_NOTICE_LABEL : sharedPreferencesNullableString;
    }

    @NotNull
    public final String getReportAdButtonLabel() {
        String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.REPORT_AD_BUTTON_LABEL_KEY, this.DEFAULT_REPORT_AD_BUTTON_LABEL);
        return sharedPreferencesNullableString == null ? this.DEFAULT_REPORT_AD_BUTTON_LABEL : sharedPreferencesNullableString;
    }

    public final int getRequestTimeout() {
        Integer sharedPreferencesNullableInt = getSharedPreferencesNullableInt(this.REQUEST_TIMEOUT_KEY, this.DEFAULT_REQUEST_TIMEOUT);
        return sharedPreferencesNullableInt != null ? sharedPreferencesNullableInt.intValue() : this.DEFAULT_REQUEST_TIMEOUT;
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISharedPreferencesUtility
    @Nullable
    public Integer getSharedPreferencesNullableInt(@NotNull String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            int i11 = getPreferenceInstance().getInt(key, i10);
            if (i11 == this.DEFAULT_NULLABLE_INT) {
                return null;
            }
            return Integer.valueOf(i11);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISharedPreferencesUtility
    @Nullable
    public String getSharedPreferencesNullableString(@NotNull String key, @NotNull String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        try {
            String string = getPreferenceInstance().getString(key, defaultValue);
            if (Intrinsics.areEqual(string, this.DEFAULT_NULLABLE_STRING)) {
                return null;
            }
            return string;
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final String getTrackingURL() {
        String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.TRACKING_URL_KEY, this.DEFAULT_TRACKING_URL);
        return sharedPreferencesNullableString == null ? this.DEFAULT_TRACKING_URL : sharedPreferencesNullableString;
    }

    @NotNull
    public final String getUnmuteNoticeLabel() {
        String sharedPreferencesNullableString = getSharedPreferencesNullableString(this.UNMUTE_NOTICE_LABEL_KEY, this.DEFAULT_UNMUTE_NOTICE_LABEL);
        return sharedPreferencesNullableString == null ? this.DEFAULT_UNMUTE_NOTICE_LABEL : sharedPreferencesNullableString;
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISharedPreferencesUtility
    public void revertToDefaultConfigurationForCriticalValues() {
        this.cachedFrequencyCap = null;
        setSharedPreferencesString(this.FREQUENCY_CAP_KEY, this.DEFAULT_FREQUENCY_CAP);
        setSharedPreferencesString(this.AD_CACHE_KEY, this.DEFAULT_AD_CACHE);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = getAdUnits().iterator();
        while (it.hasNext()) {
            arrayList.add(SessionAdUnitConfig.copy$default((SessionAdUnitConfig) it.next(), null, true, false, null, 9, null));
        }
        setSharedPreferencesString(this.AD_UNITS_KEY, gson.toJson(arrayList));
        this.cachedAdUnits = null;
    }

    public final void setSessionConfiguration(@NotNull SessionConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.cachedAdUnits = config.getAdUnits();
        this.cachedFrequencyCap = config.getFrequencyCap();
        SharedPreferences.Editor editor = getPreferenceInstance().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putString(this.TRACKING_URL_KEY, config.getEndpoints().getAdTrackingEnabled());
        editor.putString(this.NON_TRACKING_URL_KEY, config.getEndpoints().getAdTrackingDisabled());
        editor.putString(this.ERROR_URL_KEY, config.getEndpoints().getError());
        editor.putString(this.AD_REPORT_URL_KEY, config.getEndpoints().getAdReport());
        String str = this.HEADERS_KEY;
        Gson gson2 = gson;
        editor.putString(str, gson2.toJson(config.getHeaders()));
        editor.putString(this.RAISE_VOLUME_NOTICE_LABEL_KEY, config.getLabels().getRaiseVolumeNotice());
        editor.putString(this.UNMUTE_NOTICE_LABEL_KEY, config.getLabels().getUnmuteNotice());
        editor.putString(this.RAISE_VOLUME_BUTTON_LABEL_KEY, config.getLabels().getRaiseVolumeButton());
        editor.putString(this.CLOSE_AD_BUTTON_LABEL_KEY, config.getLabels().getCloseAdButton());
        editor.putString(this.REPORT_AD_BUTTON_LABEL_KEY, config.getLabels().getReportAdButton());
        editor.putInt(this.REQUEST_TIMEOUT_KEY, config.getRequestTimeout());
        editor.putString(this.AD_CACHE_KEY, config.getAdCache() != null ? gson2.toJson(config.getAdCache()) : null);
        editor.putInt(this.OPEN_MEASUREMENT_IMPRESSION_DELAY, config.getOmImpressionDelay());
        editor.putString(this.AD_UNITS_KEY, gson2.toJson(config.getAdUnits()));
        editor.putString(this.FREQUENCY_CAP_KEY, gson2.toJson(config.getFrequencyCap()));
        editor.apply();
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISharedPreferencesUtility
    public void setSharedPreferencesInt(@NotNull String key, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editor = getPreferenceInstance().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putInt(key, num != null ? num.intValue() : this.DEFAULT_NULLABLE_INT);
        editor.apply();
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISharedPreferencesUtility
    public void setSharedPreferencesString(@NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editor = getPreferenceInstance().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        if (str == null) {
            str = this.DEFAULT_NULLABLE_STRING;
        }
        editor.putString(key, str);
        editor.apply();
    }
}
