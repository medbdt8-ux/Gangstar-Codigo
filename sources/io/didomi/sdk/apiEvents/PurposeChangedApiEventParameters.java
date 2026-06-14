package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class PurposeChangedApiEventParameters implements k {

    @SerializedName("action")
    @NotNull
    private final String action;

    @SerializedName("category")
    @Nullable
    private final Boolean category;

    public PurposeChangedApiEventParameters(@NotNull String action, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
        this.category = bool;
    }

    public static /* synthetic */ PurposeChangedApiEventParameters copy$default(PurposeChangedApiEventParameters purposeChangedApiEventParameters, String str, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = purposeChangedApiEventParameters.action;
        }
        if ((i10 & 2) != 0) {
            bool = purposeChangedApiEventParameters.category;
        }
        return purposeChangedApiEventParameters.copy(str, bool);
    }

    @NotNull
    public final String component1() {
        return this.action;
    }

    @Nullable
    public final Boolean component2() {
        return this.category;
    }

    @NotNull
    public final PurposeChangedApiEventParameters copy(@NotNull String action, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new PurposeChangedApiEventParameters(action, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurposeChangedApiEventParameters)) {
            return false;
        }
        PurposeChangedApiEventParameters purposeChangedApiEventParameters = (PurposeChangedApiEventParameters) obj;
        return Intrinsics.areEqual(this.action, purposeChangedApiEventParameters.action) && Intrinsics.areEqual(this.category, purposeChangedApiEventParameters.category);
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }

    @Nullable
    public final Boolean getCategory() {
        return this.category;
    }

    public int hashCode() {
        int iHashCode = this.action.hashCode() * 31;
        Boolean bool = this.category;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    @NotNull
    public String toString() {
        return "PurposeChangedApiEventParameters(action=" + this.action + ", category=" + this.category + ")";
    }

    public /* synthetic */ PurposeChangedApiEventParameters(String str, Boolean bool, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? null : bool);
    }
}
