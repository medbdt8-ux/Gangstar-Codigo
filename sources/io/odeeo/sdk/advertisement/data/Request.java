package io.odeeo.sdk.advertisement.data;

import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class Request {

    @SerializedName(MaxNativeAdLoaderImpl.KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE)
    @NotNull
    private final String adRequestType;

    @SerializedName("retry_delay")
    private final long retryDelay;

    @SerializedName("retry_number")
    private final int retryNumber;

    @SerializedName(SDKAnalyticsEvents.PARAMETER_SESSION_ID)
    @NotNull
    private final String sessionId;

    public Request(@NotNull String sessionId, @NotNull String adRequestType, int i10, long j10) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(adRequestType, "adRequestType");
        this.sessionId = sessionId;
        this.adRequestType = adRequestType;
        this.retryNumber = i10;
        this.retryDelay = j10;
    }

    public static /* synthetic */ Request copy$default(Request request, String str, String str2, int i10, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = request.sessionId;
        }
        if ((i11 & 2) != 0) {
            str2 = request.adRequestType;
        }
        String str3 = str2;
        if ((i11 & 4) != 0) {
            i10 = request.retryNumber;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            j10 = request.retryDelay;
        }
        return request.copy(str, str3, i12, j10);
    }

    @NotNull
    public final String component1() {
        return this.sessionId;
    }

    @NotNull
    public final String component2() {
        return this.adRequestType;
    }

    public final int component3() {
        return this.retryNumber;
    }

    public final long component4() {
        return this.retryDelay;
    }

    @NotNull
    public final Request copy(@NotNull String sessionId, @NotNull String adRequestType, int i10, long j10) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(adRequestType, "adRequestType");
        return new Request(sessionId, adRequestType, i10, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Request)) {
            return false;
        }
        Request request = (Request) obj;
        return Intrinsics.areEqual(this.sessionId, request.sessionId) && Intrinsics.areEqual(this.adRequestType, request.adRequestType) && this.retryNumber == request.retryNumber && this.retryDelay == request.retryDelay;
    }

    @NotNull
    public final String getAdRequestType() {
        return this.adRequestType;
    }

    public final long getRetryDelay() {
        return this.retryDelay;
    }

    public final int getRetryNumber() {
        return this.retryNumber;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return (((((this.sessionId.hashCode() * 31) + this.adRequestType.hashCode()) * 31) + Integer.hashCode(this.retryNumber)) * 31) + Long.hashCode(this.retryDelay);
    }

    @NotNull
    public String toString() {
        return "Request(sessionId=" + this.sessionId + ", adRequestType=" + this.adRequestType + ", retryNumber=" + this.retryNumber + ", retryDelay=" + this.retryDelay + ')';
    }
}
