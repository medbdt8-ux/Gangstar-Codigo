package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdRequestAdUnit {

    @SerializedName("frequency_cap")
    @NotNull
    private final FrequencyCount frequencyCap;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final String f10335id;

    public AdRequestAdUnit(@NotNull String id2, @NotNull FrequencyCount frequencyCap) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(frequencyCap, "frequencyCap");
        this.f10335id = id2;
        this.frequencyCap = frequencyCap;
    }

    public static /* synthetic */ AdRequestAdUnit copy$default(AdRequestAdUnit adRequestAdUnit, String str, FrequencyCount frequencyCount, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = adRequestAdUnit.f10335id;
        }
        if ((i10 & 2) != 0) {
            frequencyCount = adRequestAdUnit.frequencyCap;
        }
        return adRequestAdUnit.copy(str, frequencyCount);
    }

    @NotNull
    public final String component1() {
        return this.f10335id;
    }

    @NotNull
    public final FrequencyCount component2() {
        return this.frequencyCap;
    }

    @NotNull
    public final AdRequestAdUnit copy(@NotNull String id2, @NotNull FrequencyCount frequencyCap) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(frequencyCap, "frequencyCap");
        return new AdRequestAdUnit(id2, frequencyCap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdRequestAdUnit)) {
            return false;
        }
        AdRequestAdUnit adRequestAdUnit = (AdRequestAdUnit) obj;
        return Intrinsics.areEqual(this.f10335id, adRequestAdUnit.f10335id) && Intrinsics.areEqual(this.frequencyCap, adRequestAdUnit.frequencyCap);
    }

    @NotNull
    public final FrequencyCount getFrequencyCap() {
        return this.frequencyCap;
    }

    @NotNull
    public final String getId() {
        return this.f10335id;
    }

    public int hashCode() {
        return (this.f10335id.hashCode() * 31) + this.frequencyCap.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdRequestAdUnit(id=" + this.f10335id + ", frequencyCap=" + this.frequencyCap + ')';
    }
}
