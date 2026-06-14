package com.audiomob.sdk.data.requests;

import com.audiomob.sdk.data.models.Moment;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Impression {

    @SerializedName("ad_unit")
    @NotNull
    private final AdRequestAdUnit adUnit;
    private final boolean cached;

    @SerializedName("content_rating")
    @Nullable
    private final String contentRating;

    @NotNull
    private final Creative creative;

    @NotNull
    private final List<Moment> moments;
    private final boolean test;

    public Impression(boolean z10, boolean z11, @Nullable String str, @NotNull AdRequestAdUnit adUnit, @NotNull Creative creative, @NotNull List<Moment> moments) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(creative, "creative");
        Intrinsics.checkNotNullParameter(moments, "moments");
        this.test = z10;
        this.cached = z11;
        this.contentRating = str;
        this.adUnit = adUnit;
        this.creative = creative;
        this.moments = moments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Impression copy$default(Impression impression, boolean z10, boolean z11, String str, AdRequestAdUnit adRequestAdUnit, Creative creative, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = impression.test;
        }
        if ((i10 & 2) != 0) {
            z11 = impression.cached;
        }
        boolean z12 = z11;
        if ((i10 & 4) != 0) {
            str = impression.contentRating;
        }
        String str2 = str;
        if ((i10 & 8) != 0) {
            adRequestAdUnit = impression.adUnit;
        }
        AdRequestAdUnit adRequestAdUnit2 = adRequestAdUnit;
        if ((i10 & 16) != 0) {
            creative = impression.creative;
        }
        Creative creative2 = creative;
        if ((i10 & 32) != 0) {
            list = impression.moments;
        }
        return impression.copy(z10, z12, str2, adRequestAdUnit2, creative2, list);
    }

    public final boolean component1() {
        return this.test;
    }

    public final boolean component2() {
        return this.cached;
    }

    @Nullable
    public final String component3() {
        return this.contentRating;
    }

    @NotNull
    public final AdRequestAdUnit component4() {
        return this.adUnit;
    }

    @NotNull
    public final Creative component5() {
        return this.creative;
    }

    @NotNull
    public final List<Moment> component6() {
        return this.moments;
    }

    @NotNull
    public final Impression copy(boolean z10, boolean z11, @Nullable String str, @NotNull AdRequestAdUnit adUnit, @NotNull Creative creative, @NotNull List<Moment> moments) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(creative, "creative");
        Intrinsics.checkNotNullParameter(moments, "moments");
        return new Impression(z10, z11, str, adUnit, creative, moments);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Impression)) {
            return false;
        }
        Impression impression = (Impression) obj;
        return this.test == impression.test && this.cached == impression.cached && Intrinsics.areEqual(this.contentRating, impression.contentRating) && Intrinsics.areEqual(this.adUnit, impression.adUnit) && Intrinsics.areEqual(this.creative, impression.creative) && Intrinsics.areEqual(this.moments, impression.moments);
    }

    @NotNull
    public final AdRequestAdUnit getAdUnit() {
        return this.adUnit;
    }

    public final boolean getCached() {
        return this.cached;
    }

    @Nullable
    public final String getContentRating() {
        return this.contentRating;
    }

    @NotNull
    public final Creative getCreative() {
        return this.creative;
    }

    @NotNull
    public final List<Moment> getMoments() {
        return this.moments;
    }

    public final boolean getTest() {
        return this.test;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    public int hashCode() {
        boolean z10 = this.test;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        boolean z11 = this.cached;
        int i11 = (i10 + (z11 ? 1 : z11)) * 31;
        String str = this.contentRating;
        return ((((((i11 + (str == null ? 0 : str.hashCode())) * 31) + this.adUnit.hashCode()) * 31) + this.creative.hashCode()) * 31) + this.moments.hashCode();
    }

    @NotNull
    public String toString() {
        return "Impression(test=" + this.test + ", cached=" + this.cached + ", contentRating=" + this.contentRating + ", adUnit=" + this.adUnit + ", creative=" + this.creative + ", moments=" + this.moments + ')';
    }
}
