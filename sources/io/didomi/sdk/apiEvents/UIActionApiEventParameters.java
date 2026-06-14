package io.didomi.sdk.apiEvents;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class UIActionApiEventParameters implements k {

    @SerializedName("action")
    @NotNull
    private final String action;

    public UIActionApiEventParameters(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
    }

    public static /* synthetic */ UIActionApiEventParameters copy$default(UIActionApiEventParameters uIActionApiEventParameters, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = uIActionApiEventParameters.action;
        }
        return uIActionApiEventParameters.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.action;
    }

    @NotNull
    public final UIActionApiEventParameters copy(@NotNull String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new UIActionApiEventParameters(action);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UIActionApiEventParameters) && Intrinsics.areEqual(this.action, ((UIActionApiEventParameters) obj).action);
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }

    public int hashCode() {
        return this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "UIActionApiEventParameters(action=" + this.action + ")";
    }
}
