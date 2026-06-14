package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Creative {

    @SerializedName("companion_banner")
    @NotNull
    private final CompanionBanner companionBanner;

    public Creative(@NotNull CompanionBanner companionBanner) {
        Intrinsics.checkNotNullParameter(companionBanner, "companionBanner");
        this.companionBanner = companionBanner;
    }

    public static /* synthetic */ Creative copy$default(Creative creative, CompanionBanner companionBanner, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            companionBanner = creative.companionBanner;
        }
        return creative.copy(companionBanner);
    }

    @NotNull
    public final CompanionBanner component1() {
        return this.companionBanner;
    }

    @NotNull
    public final Creative copy(@NotNull CompanionBanner companionBanner) {
        Intrinsics.checkNotNullParameter(companionBanner, "companionBanner");
        return new Creative(companionBanner);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Creative) && Intrinsics.areEqual(this.companionBanner, ((Creative) obj).companionBanner);
    }

    @NotNull
    public final CompanionBanner getCompanionBanner() {
        return this.companionBanner;
    }

    public int hashCode() {
        return this.companionBanner.hashCode();
    }

    @NotNull
    public String toString() {
        return "Creative(companionBanner=" + this.companionBanner + ')';
    }
}
