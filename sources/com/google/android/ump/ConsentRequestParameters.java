package com.google.android.ump;

import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes5.dex */
public class ConsentRequestParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f25927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConsentDebugSettings f25929c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f25930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f25931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ConsentDebugSettings f25932c;

        @RecentlyNonNull
        public ConsentRequestParameters build() {
            return new ConsentRequestParameters(this, null);
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setAdMobAppId(@Nullable String str) {
            this.f25931b = str;
            return this;
        }

        @RecentlyNonNull
        public Builder setConsentDebugSettings(@Nullable ConsentDebugSettings consentDebugSettings) {
            this.f25932c = consentDebugSettings;
            return this;
        }

        @RecentlyNonNull
        public Builder setTagForUnderAgeOfConsent(boolean z10) {
            this.f25930a = z10;
            return this;
        }
    }

    /* synthetic */ ConsentRequestParameters(Builder builder, zzb zzbVar) {
        this.f25927a = builder.f25930a;
        this.f25928b = builder.f25931b;
        this.f25929c = builder.f25932c;
    }

    @RecentlyNullable
    public ConsentDebugSettings getConsentDebugSettings() {
        return this.f25929c;
    }

    public boolean isTagForUnderAgeOfConsent() {
        return this.f25927a;
    }

    @RecentlyNullable
    public final String zza() {
        return this.f25928b;
    }
}
