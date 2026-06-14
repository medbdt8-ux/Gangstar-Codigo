package com.google.firebase.analytics.ktx;

import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ConsentBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FirebaseAnalytics.ConsentStatus f28522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FirebaseAnalytics.ConsentStatus f28523b;

    @NotNull
    public final Map<FirebaseAnalytics.ConsentType, FirebaseAnalytics.ConsentStatus> asMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FirebaseAnalytics.ConsentStatus consentStatus = this.f28522a;
        if (consentStatus != null) {
            linkedHashMap.put(FirebaseAnalytics.ConsentType.AD_STORAGE, consentStatus);
        }
        FirebaseAnalytics.ConsentStatus consentStatus2 = this.f28523b;
        if (consentStatus2 != null) {
            linkedHashMap.put(FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE, consentStatus2);
        }
        return linkedHashMap;
    }

    @Nullable
    public final FirebaseAnalytics.ConsentStatus getAdStorage() {
        return this.f28522a;
    }

    @Nullable
    public final FirebaseAnalytics.ConsentStatus getAnalyticsStorage() {
        return this.f28523b;
    }

    public final void setAdStorage(@org.jetbrains.annotations.Nullable FirebaseAnalytics.ConsentStatus consentStatus) {
        this.f28522a = consentStatus;
    }

    public final void setAnalyticsStorage(@org.jetbrains.annotations.Nullable FirebaseAnalytics.ConsentStatus consentStatus) {
        this.f28523b = consentStatus;
    }
}
