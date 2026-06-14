package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SessionConfiguration {

    @SerializedName("ad_cache")
    @Nullable
    private final AdCache adCache;

    @SerializedName("ad_units")
    @NotNull
    private final List<SessionAdUnitConfig> adUnits;

    @SerializedName("endpoints")
    @NotNull
    private final SessionEndpoints endpoints;

    @SerializedName("frequency_cap")
    @NotNull
    private final FrequencyCapConfig frequencyCap;

    @SerializedName("headers")
    @NotNull
    private final List<Header> headers;

    @SerializedName("labels")
    @NotNull
    private final Labels labels;

    @SerializedName("om_impression_delay")
    private final int omImpressionDelay;

    @SerializedName("regs")
    @NotNull
    private final ResponseRegs regs;

    @SerializedName("request_timeout")
    private final int requestTimeout;

    public SessionConfiguration(@NotNull SessionEndpoints endpoints, @NotNull List<Header> headers, @NotNull List<SessionAdUnitConfig> adUnits, @NotNull FrequencyCapConfig frequencyCap, @Nullable AdCache adCache, @NotNull Labels labels, @NotNull ResponseRegs regs, int i10, int i11) {
        Intrinsics.checkNotNullParameter(endpoints, "endpoints");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(adUnits, "adUnits");
        Intrinsics.checkNotNullParameter(frequencyCap, "frequencyCap");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(regs, "regs");
        this.endpoints = endpoints;
        this.headers = headers;
        this.adUnits = adUnits;
        this.frequencyCap = frequencyCap;
        this.adCache = adCache;
        this.labels = labels;
        this.regs = regs;
        this.omImpressionDelay = i10;
        this.requestTimeout = i11;
    }

    @NotNull
    public final SessionEndpoints component1() {
        return this.endpoints;
    }

    @NotNull
    public final List<Header> component2() {
        return this.headers;
    }

    @NotNull
    public final List<SessionAdUnitConfig> component3() {
        return this.adUnits;
    }

    @NotNull
    public final FrequencyCapConfig component4() {
        return this.frequencyCap;
    }

    @Nullable
    public final AdCache component5() {
        return this.adCache;
    }

    @NotNull
    public final Labels component6() {
        return this.labels;
    }

    @NotNull
    public final ResponseRegs component7() {
        return this.regs;
    }

    public final int component8() {
        return this.omImpressionDelay;
    }

    public final int component9() {
        return this.requestTimeout;
    }

    @NotNull
    public final SessionConfiguration copy(@NotNull SessionEndpoints endpoints, @NotNull List<Header> headers, @NotNull List<SessionAdUnitConfig> adUnits, @NotNull FrequencyCapConfig frequencyCap, @Nullable AdCache adCache, @NotNull Labels labels, @NotNull ResponseRegs regs, int i10, int i11) {
        Intrinsics.checkNotNullParameter(endpoints, "endpoints");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(adUnits, "adUnits");
        Intrinsics.checkNotNullParameter(frequencyCap, "frequencyCap");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(regs, "regs");
        return new SessionConfiguration(endpoints, headers, adUnits, frequencyCap, adCache, labels, regs, i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionConfiguration)) {
            return false;
        }
        SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
        return Intrinsics.areEqual(this.endpoints, sessionConfiguration.endpoints) && Intrinsics.areEqual(this.headers, sessionConfiguration.headers) && Intrinsics.areEqual(this.adUnits, sessionConfiguration.adUnits) && Intrinsics.areEqual(this.frequencyCap, sessionConfiguration.frequencyCap) && Intrinsics.areEqual(this.adCache, sessionConfiguration.adCache) && Intrinsics.areEqual(this.labels, sessionConfiguration.labels) && Intrinsics.areEqual(this.regs, sessionConfiguration.regs) && this.omImpressionDelay == sessionConfiguration.omImpressionDelay && this.requestTimeout == sessionConfiguration.requestTimeout;
    }

    @Nullable
    public final AdCache getAdCache() {
        return this.adCache;
    }

    @NotNull
    public final List<SessionAdUnitConfig> getAdUnits() {
        return this.adUnits;
    }

    @NotNull
    public final SessionEndpoints getEndpoints() {
        return this.endpoints;
    }

    @NotNull
    public final FrequencyCapConfig getFrequencyCap() {
        return this.frequencyCap;
    }

    @NotNull
    public final List<Header> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final Labels getLabels() {
        return this.labels;
    }

    public final int getOmImpressionDelay() {
        return this.omImpressionDelay;
    }

    @NotNull
    public final ResponseRegs getRegs() {
        return this.regs;
    }

    public final int getRequestTimeout() {
        return this.requestTimeout;
    }

    public int hashCode() {
        int iHashCode = ((((((this.endpoints.hashCode() * 31) + this.headers.hashCode()) * 31) + this.adUnits.hashCode()) * 31) + this.frequencyCap.hashCode()) * 31;
        AdCache adCache = this.adCache;
        return ((((((((iHashCode + (adCache == null ? 0 : adCache.hashCode())) * 31) + this.labels.hashCode()) * 31) + this.regs.hashCode()) * 31) + Integer.hashCode(this.omImpressionDelay)) * 31) + Integer.hashCode(this.requestTimeout);
    }

    @NotNull
    public String toString() {
        return "SessionConfiguration(endpoints=" + this.endpoints + ", headers=" + this.headers + ", adUnits=" + this.adUnits + ", frequencyCap=" + this.frequencyCap + ", adCache=" + this.adCache + ", labels=" + this.labels + ", regs=" + this.regs + ", omImpressionDelay=" + this.omImpressionDelay + ", requestTimeout=" + this.requestTimeout + ')';
    }
}
