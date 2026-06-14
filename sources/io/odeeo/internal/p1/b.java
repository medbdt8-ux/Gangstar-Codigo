package io.odeeo.internal.p1;

import io.odeeo.sdk.advertisement.data.AdInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AdInfo f73950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f73951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f73952c;

    public b(@NotNull AdInfo adInfo, @NotNull String customTag, @NotNull String placementId) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Intrinsics.checkNotNullParameter(customTag, "customTag");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        this.f73950a = adInfo;
        this.f73951b = customTag;
        this.f73952c = placementId;
    }

    public static /* synthetic */ b copy$default(b bVar, AdInfo adInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            adInfo = bVar.f73950a;
        }
        if ((i10 & 2) != 0) {
            str = bVar.f73951b;
        }
        if ((i10 & 4) != 0) {
            str2 = bVar.f73952c;
        }
        return bVar.copy(adInfo, str, str2);
    }

    @NotNull
    public final AdInfo component1() {
        return this.f73950a;
    }

    @NotNull
    public final String component2() {
        return this.f73951b;
    }

    @NotNull
    public final String component3() {
        return this.f73952c;
    }

    @NotNull
    public final b copy(@NotNull AdInfo adInfo, @NotNull String customTag, @NotNull String placementId) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Intrinsics.checkNotNullParameter(customTag, "customTag");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        return new b(adInfo, customTag, placementId);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.f73950a, bVar.f73950a) && Intrinsics.areEqual(this.f73951b, bVar.f73951b) && Intrinsics.areEqual(this.f73952c, bVar.f73952c);
    }

    @NotNull
    public final AdInfo getAdInfo() {
        return this.f73950a;
    }

    @NotNull
    public final String getCustomTag() {
        return this.f73951b;
    }

    @NotNull
    public final String getPlacementId() {
        return this.f73952c;
    }

    public int hashCode() {
        return (((this.f73950a.hashCode() * 31) + this.f73951b.hashCode()) * 31) + this.f73952c.hashCode();
    }

    @NotNull
    public String toString() {
        return "DisplayBannerTrackingData(adInfo=" + this.f73950a + ", customTag=" + this.f73951b + ", placementId=" + this.f73952c + ')';
    }
}
