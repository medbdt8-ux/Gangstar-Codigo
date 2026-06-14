package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdCache {

    @SerializedName("max_retries")
    private final int maxRetries;

    @SerializedName("retry_interval")
    private final int retryInterval;

    public AdCache(int i10, int i11) {
        this.maxRetries = i10;
        this.retryInterval = i11;
    }

    public static /* synthetic */ AdCache copy$default(AdCache adCache, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = adCache.maxRetries;
        }
        if ((i12 & 2) != 0) {
            i11 = adCache.retryInterval;
        }
        return adCache.copy(i10, i11);
    }

    public final int component1() {
        return this.maxRetries;
    }

    public final int component2() {
        return this.retryInterval;
    }

    @NotNull
    public final AdCache copy(int i10, int i11) {
        return new AdCache(i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdCache)) {
            return false;
        }
        AdCache adCache = (AdCache) obj;
        return this.maxRetries == adCache.maxRetries && this.retryInterval == adCache.retryInterval;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final int getRetryInterval() {
        return this.retryInterval;
    }

    public int hashCode() {
        return (Integer.hashCode(this.maxRetries) * 31) + Integer.hashCode(this.retryInterval);
    }

    @NotNull
    public String toString() {
        return "AdCache(maxRetries=" + this.maxRetries + ", retryInterval=" + this.retryInterval + ')';
    }
}
