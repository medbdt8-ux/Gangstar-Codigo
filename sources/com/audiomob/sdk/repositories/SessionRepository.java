package com.audiomob.sdk.repositories;

import com.audiomob.sdk.data.responses.AdCache;
import com.audiomob.sdk.data.responses.FrequencyCapConfig;
import com.audiomob.sdk.data.responses.SessionAdUnitConfig;
import com.audiomob.sdk.data.responses.SessionConfiguration;
import com.audiomob.sdk.utility.ApplicationUtility;
import com.audiomob.sdk.utility.SharedPreferencesUtility;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionRepository {
    private boolean serverCoppaApplies;

    @Nullable
    private Boolean serverGdpr;

    @NotNull
    private String sessionId;

    @NotNull
    private final SharedPreferencesUtility sharedPreferencesUtility;

    public SessionRepository(@NotNull SharedPreferencesUtility sharedPreferencesUtility) {
        Intrinsics.checkNotNullParameter(sharedPreferencesUtility, "sharedPreferencesUtility");
        this.sharedPreferencesUtility = sharedPreferencesUtility;
        this.sessionId = "SESSION_ID_NOT_AVAILABLE";
    }

    @Nullable
    public final AdCache getAdCache() {
        return this.sharedPreferencesUtility.getAdCache();
    }

    @NotNull
    public final String getAdReportURL() {
        return this.sharedPreferencesUtility.getAdReportURL();
    }

    @NotNull
    public final List<SessionAdUnitConfig> getAdUnits() {
        return this.sharedPreferencesUtility.getAdUnits();
    }

    @NotNull
    public final String getBaseNonTrackingURL() {
        return ApplicationUtility.Companion.splitURL(this.sharedPreferencesUtility.getNonTrackingURL()).getFirst();
    }

    @NotNull
    public final String getBaseTrackingURL() {
        return ApplicationUtility.Companion.splitURL(this.sharedPreferencesUtility.getTrackingURL()).getFirst();
    }

    @NotNull
    public final String getCloseAdButtonLabel() {
        return this.sharedPreferencesUtility.getCloseAdButtonLabel();
    }

    public final boolean getCoppaApplies() {
        return this.serverCoppaApplies;
    }

    @NotNull
    public final String getErrorURL() {
        return this.sharedPreferencesUtility.getErrorURL();
    }

    @NotNull
    public final FrequencyCapConfig getFrequencyCap() {
        return this.sharedPreferencesUtility.getFrequencyCap();
    }

    @Nullable
    public final Boolean getGdprApplies() {
        return this.serverGdpr;
    }

    @NotNull
    public final Map<String, String> getHeaders() {
        return this.sharedPreferencesUtility.getHeaders();
    }

    @NotNull
    public final String getNonTrackingURL() {
        return this.sharedPreferencesUtility.getNonTrackingURL();
    }

    public final int getOmImpressionDelay() {
        return this.sharedPreferencesUtility.getOmImpressionDelay();
    }

    @NotNull
    public final String getPathNonTrackingURL() {
        return ApplicationUtility.Companion.splitURL(this.sharedPreferencesUtility.getNonTrackingURL()).getSecond();
    }

    @NotNull
    public final String getPathTrackingURL() {
        return ApplicationUtility.Companion.splitURL(this.sharedPreferencesUtility.getTrackingURL()).getSecond();
    }

    @NotNull
    public final String getRaiseVolumeButtonLabel() {
        return this.sharedPreferencesUtility.getRaiseVolumeButtonLabel();
    }

    @NotNull
    public final String getRaiseVolumeNoticeLabel() {
        return this.sharedPreferencesUtility.getRaiseVolumeNoticeLabel();
    }

    @NotNull
    public final String getReportAdButtonLabel() {
        return this.sharedPreferencesUtility.getReportAdButtonLabel();
    }

    public final int getRequestTimeout() {
        return this.sharedPreferencesUtility.getRequestTimeout();
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getTrackingURL() {
        return this.sharedPreferencesUtility.getTrackingURL();
    }

    @NotNull
    public final String getUnmuteNoticeLabel() {
        return this.sharedPreferencesUtility.getUnmuteNoticeLabel();
    }

    public final void revertToDefaultConfigurationForCriticalValues() {
        this.sharedPreferencesUtility.revertToDefaultConfigurationForCriticalValues();
    }

    public final void setSessionId(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.sessionId = sessionId;
    }

    public final void updateConfiguration(@NotNull SessionConfiguration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.serverCoppaApplies = newConfig.getRegs().getCoppaApplies();
        this.serverGdpr = Boolean.valueOf(newConfig.getRegs().getGdprApplies());
        this.sharedPreferencesUtility.setSessionConfiguration(newConfig);
    }
}
