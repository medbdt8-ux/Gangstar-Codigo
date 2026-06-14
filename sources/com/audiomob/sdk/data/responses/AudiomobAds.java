package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobAds {

    @SerializedName("ad_unit")
    @NotNull
    private final AdResponseAdUnit adUnit;

    @SerializedName(b.JSON_KEY_ADS)
    @NotNull
    private final List<AdResponse> ads;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f10350id;

    public AudiomobAds(@NotNull String id2, @NotNull AdResponseAdUnit adUnit, @NotNull List<AdResponse> ads) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(ads, "ads");
        this.f10350id = id2;
        this.adUnit = adUnit;
        this.ads = ads;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AudiomobAds copy$default(AudiomobAds audiomobAds, String str, AdResponseAdUnit adResponseAdUnit, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = audiomobAds.f10350id;
        }
        if ((i10 & 2) != 0) {
            adResponseAdUnit = audiomobAds.adUnit;
        }
        if ((i10 & 4) != 0) {
            list = audiomobAds.ads;
        }
        return audiomobAds.copy(str, adResponseAdUnit, list);
    }

    @NotNull
    public final String component1() {
        return this.f10350id;
    }

    @NotNull
    public final AdResponseAdUnit component2() {
        return this.adUnit;
    }

    @NotNull
    public final List<AdResponse> component3() {
        return this.ads;
    }

    @NotNull
    public final AudiomobAds copy(@NotNull String id2, @NotNull AdResponseAdUnit adUnit, @NotNull List<AdResponse> ads) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(ads, "ads");
        return new AudiomobAds(id2, adUnit, ads);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudiomobAds)) {
            return false;
        }
        AudiomobAds audiomobAds = (AudiomobAds) obj;
        return Intrinsics.areEqual(this.f10350id, audiomobAds.f10350id) && Intrinsics.areEqual(this.adUnit, audiomobAds.adUnit) && Intrinsics.areEqual(this.ads, audiomobAds.ads);
    }

    @NotNull
    public final AdResponseAdUnit getAdUnit() {
        return this.adUnit;
    }

    @NotNull
    public final List<AdResponse> getAds() {
        return this.ads;
    }

    @NotNull
    public final String getId() {
        return this.f10350id;
    }

    public int hashCode() {
        return (((this.f10350id.hashCode() * 31) + this.adUnit.hashCode()) * 31) + this.ads.hashCode();
    }

    @NotNull
    public String toString() {
        return "AudiomobAds(id=" + this.f10350id + ", adUnit=" + this.adUnit + ", ads=" + this.ads + ')';
    }
}
