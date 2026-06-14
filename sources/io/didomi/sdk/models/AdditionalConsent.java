package io.didomi.sdk.models;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class AdditionalConsent {

    @SerializedName("negative")
    @Nullable
    private final String negative;

    @SerializedName("positive")
    @Nullable
    private final String positive;

    public AdditionalConsent(@Nullable String str, @Nullable String str2) {
        this.positive = str;
        this.negative = str2;
    }

    public static /* synthetic */ AdditionalConsent copy$default(AdditionalConsent additionalConsent, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = additionalConsent.positive;
        }
        if ((i10 & 2) != 0) {
            str2 = additionalConsent.negative;
        }
        return additionalConsent.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.positive;
    }

    @Nullable
    public final String component2() {
        return this.negative;
    }

    @NotNull
    public final AdditionalConsent copy(@Nullable String str, @Nullable String str2) {
        return new AdditionalConsent(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdditionalConsent)) {
            return false;
        }
        AdditionalConsent additionalConsent = (AdditionalConsent) obj;
        return Intrinsics.areEqual(this.positive, additionalConsent.positive) && Intrinsics.areEqual(this.negative, additionalConsent.negative);
    }

    @Nullable
    public final String getNegative() {
        return this.negative;
    }

    @Nullable
    public final String getPositive() {
        return this.positive;
    }

    public int hashCode() {
        String str = this.positive;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.negative;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdditionalConsent(positive=" + this.positive + ", negative=" + this.negative + ")";
    }
}
