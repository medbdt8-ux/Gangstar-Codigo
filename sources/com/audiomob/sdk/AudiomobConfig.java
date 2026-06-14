package com.audiomob.sdk;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobConfig {

    @Nullable
    private final Boolean doNotSendAnyDeviceIdsForNonConsentedUsers;

    @Nullable
    private final Boolean forceTestAds;

    @Nullable
    private final Boolean onlySendContextualSignals;

    @Nullable
    private final Boolean sendAdvertisingId;

    @Nullable
    private final Boolean sendAndroidIdAsAFallback;

    @Nullable
    private final Boolean sendConsentStrings;

    @Nullable
    private final Boolean sendGeoLocation;

    public static final class Builder {

        @Nullable
        private Boolean doNotSendAnyDeviceIdsForNonConsentedUsers;

        @Nullable
        private Boolean forceTestAds;

        @Nullable
        private Boolean onlySendContextualSignals;

        @Nullable
        private Boolean sendAdvertisingId;

        @Nullable
        private Boolean sendAndroidIdAsAFallback;

        @Nullable
        private Boolean sendConsentStrings;

        @Nullable
        private Boolean sendGeoLocation;

        @NotNull
        public final AudiomobConfig build() {
            return new AudiomobConfig(this.forceTestAds, this.sendGeoLocation, this.sendAdvertisingId, this.sendAndroidIdAsAFallback, this.doNotSendAnyDeviceIdsForNonConsentedUsers, this.onlySendContextualSignals, this.sendConsentStrings, null);
        }

        @NotNull
        public final Builder doNotSendAnyDeviceIdsForNonConsentedUsers(boolean z10) {
            this.doNotSendAnyDeviceIdsForNonConsentedUsers = Boolean.valueOf(z10);
            return this;
        }

        @NotNull
        public final Builder forceTestAds(boolean z10) {
            this.forceTestAds = Boolean.valueOf(z10);
            return this;
        }

        @NotNull
        public final Builder onlySendContextualSignals(boolean z10) {
            this.onlySendContextualSignals = Boolean.valueOf(z10);
            return this;
        }

        @NotNull
        public final Builder sendAdvertisingId(boolean z10) {
            this.sendAdvertisingId = Boolean.valueOf(z10);
            return this;
        }

        @NotNull
        public final Builder sendAndroidIdAsAFallback(boolean z10) {
            this.sendAndroidIdAsAFallback = Boolean.valueOf(z10);
            return this;
        }

        @NotNull
        public final Builder sendConsentStrings(boolean z10) {
            this.sendConsentStrings = Boolean.valueOf(z10);
            return this;
        }

        @NotNull
        public final Builder sendGeoLocation(boolean z10) {
            this.sendGeoLocation = Boolean.valueOf(z10);
            return this;
        }
    }

    public /* synthetic */ AudiomobConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, l lVar) {
        this(bool, bool2, bool3, bool4, bool5, bool6, bool7);
    }

    @Nullable
    public final Boolean getDoNotSendAnyDeviceIdsForNonConsentedUsers() {
        return this.doNotSendAnyDeviceIdsForNonConsentedUsers;
    }

    @Nullable
    public final Boolean getForceTestAds() {
        return this.forceTestAds;
    }

    @Nullable
    public final Boolean getOnlySendContextualSignals() {
        return this.onlySendContextualSignals;
    }

    @Nullable
    public final Boolean getSendAdvertisingId() {
        return this.sendAdvertisingId;
    }

    @Nullable
    public final Boolean getSendAndroidIdAsAFallback() {
        return this.sendAndroidIdAsAFallback;
    }

    @Nullable
    public final Boolean getSendConsentStrings() {
        return this.sendConsentStrings;
    }

    @Nullable
    public final Boolean getSendGeoLocation() {
        return this.sendGeoLocation;
    }

    private AudiomobConfig(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7) {
        this.forceTestAds = bool;
        this.sendGeoLocation = bool2;
        this.sendAdvertisingId = bool3;
        this.sendAndroidIdAsAFallback = bool4;
        this.doNotSendAnyDeviceIdsForNonConsentedUsers = bool5;
        this.onlySendContextualSignals = bool6;
        this.sendConsentStrings = bool7;
    }
}
