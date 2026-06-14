package com.moloco.sdk.common_adapter_internal;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.publisher.bidrequest.Geo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class AdapterSessionData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Geo f47862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f47866e;

    public AdapterSessionData(@NotNull Geo geo, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(geo, "geo");
        this.f47862a = geo;
        this.f47863b = str;
        this.f47864c = str2;
        this.f47865d = str3;
        this.f47866e = str4;
    }

    public static /* synthetic */ AdapterSessionData copy$default(AdapterSessionData adapterSessionData, Geo geo, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            geo = adapterSessionData.f47862a;
        }
        if ((i10 & 2) != 0) {
            str = adapterSessionData.f47863b;
        }
        String str5 = str;
        if ((i10 & 4) != 0) {
            str2 = adapterSessionData.f47864c;
        }
        String str6 = str2;
        if ((i10 & 8) != 0) {
            str3 = adapterSessionData.f47865d;
        }
        String str7 = str3;
        if ((i10 & 16) != 0) {
            str4 = adapterSessionData.f47866e;
        }
        return adapterSessionData.copy(geo, str5, str6, str7, str4);
    }

    @NotNull
    public final Geo component1() {
        return this.f47862a;
    }

    @Nullable
    public final String component2() {
        return this.f47863b;
    }

    @Nullable
    public final String component3() {
        return this.f47864c;
    }

    @Nullable
    public final String component4() {
        return this.f47865d;
    }

    @Nullable
    public final String component5() {
        return this.f47866e;
    }

    @NotNull
    public final AdapterSessionData copy(@NotNull Geo geo, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(geo, "geo");
        return new AdapterSessionData(geo, str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdapterSessionData)) {
            return false;
        }
        AdapterSessionData adapterSessionData = (AdapterSessionData) obj;
        return Intrinsics.areEqual(this.f47862a, adapterSessionData.f47862a) && Intrinsics.areEqual(this.f47863b, adapterSessionData.f47863b) && Intrinsics.areEqual(this.f47864c, adapterSessionData.f47864c) && Intrinsics.areEqual(this.f47865d, adapterSessionData.f47865d) && Intrinsics.areEqual(this.f47866e, adapterSessionData.f47866e);
    }

    @Nullable
    public final String getAppId() {
        return this.f47864c;
    }

    @Nullable
    public final String getBidRequestEndpoint() {
        return this.f47863b;
    }

    @NotNull
    public final Geo getGeo() {
        return this.f47862a;
    }

    @Nullable
    public final String getPlatformId() {
        return this.f47866e;
    }

    @Nullable
    public final String getPublisherId() {
        return this.f47865d;
    }

    public int hashCode() {
        int iHashCode = this.f47862a.hashCode() * 31;
        String str = this.f47863b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f47864c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f47865d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f47866e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdapterSessionData(geo=" + this.f47862a + ", bidRequestEndpoint=" + this.f47863b + ", appId=" + this.f47864c + ", publisherId=" + this.f47865d + ", platformId=" + this.f47866e + ')';
    }
}
