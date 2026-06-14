package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class CompanionBanner {

    @SerializedName("allow_markup")
    private final boolean allowMarkup;

    public CompanionBanner(boolean z10) {
        this.allowMarkup = z10;
    }

    public static /* synthetic */ CompanionBanner copy$default(CompanionBanner companionBanner, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = companionBanner.allowMarkup;
        }
        return companionBanner.copy(z10);
    }

    public final boolean component1() {
        return this.allowMarkup;
    }

    @NotNull
    public final CompanionBanner copy(boolean z10) {
        return new CompanionBanner(z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CompanionBanner) && this.allowMarkup == ((CompanionBanner) obj).allowMarkup;
    }

    public final boolean getAllowMarkup() {
        return this.allowMarkup;
    }

    public int hashCode() {
        boolean z10 = this.allowMarkup;
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "CompanionBanner(allowMarkup=" + this.allowMarkup + ')';
    }
}
