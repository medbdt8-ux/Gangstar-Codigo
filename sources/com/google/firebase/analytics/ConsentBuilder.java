package com.google.firebase.analytics;

import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ConsentBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FirebaseAnalytics.ConsentStatus f28480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FirebaseAnalytics.ConsentStatus f28481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FirebaseAnalytics.ConsentStatus f28482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FirebaseAnalytics.ConsentStatus f28483d;

    @NotNull
    public final Map<FirebaseAnalytics.ConsentType, FirebaseAnalytics.ConsentStatus> asMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FirebaseAnalytics.ConsentStatus consentStatus = this.f28480a;
        if (consentStatus != null) {
            linkedHashMap.put(FirebaseAnalytics.ConsentType.AD_STORAGE, consentStatus);
        }
        FirebaseAnalytics.ConsentStatus consentStatus2 = this.f28481b;
        if (consentStatus2 != null) {
            linkedHashMap.put(FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE, consentStatus2);
        }
        FirebaseAnalytics.ConsentStatus consentStatus3 = this.f28482c;
        if (consentStatus3 != null) {
            linkedHashMap.put(FirebaseAnalytics.ConsentType.AD_USER_DATA, consentStatus3);
        }
        FirebaseAnalytics.ConsentStatus consentStatus4 = this.f28483d;
        if (consentStatus4 != null) {
            linkedHashMap.put(FirebaseAnalytics.ConsentType.AD_PERSONALIZATION, consentStatus4);
        }
        return linkedHashMap;
    }

    @Nullable
    public final FirebaseAnalytics.ConsentStatus getAdPersonalization() {
        return this.f28483d;
    }

    @Nullable
    public final FirebaseAnalytics.ConsentStatus getAdStorage() {
        return this.f28480a;
    }

    @Nullable
    public final FirebaseAnalytics.ConsentStatus getAdUserData() {
        return this.f28482c;
    }

    @Nullable
    public final FirebaseAnalytics.ConsentStatus getAnalyticsStorage() {
        return this.f28481b;
    }

    public final void setAdPersonalization(@org.jetbrains.annotations.Nullable FirebaseAnalytics.ConsentStatus consentStatus) {
        this.f28483d = consentStatus;
    }

    public final void setAdStorage(@org.jetbrains.annotations.Nullable FirebaseAnalytics.ConsentStatus consentStatus) {
        this.f28480a = consentStatus;
    }

    public final void setAdUserData(@org.jetbrains.annotations.Nullable FirebaseAnalytics.ConsentStatus consentStatus) {
        this.f28482c = consentStatus;
    }

    public final void setAnalyticsStorage(@org.jetbrains.annotations.Nullable FirebaseAnalytics.ConsentStatus consentStatus) {
        this.f28481b = consentStatus;
    }
}
