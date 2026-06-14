package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import com.ironsource.C3411b4;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Languages {

    @SerializedName("primary")
    @Nullable
    private final String primary;

    @SerializedName(C3411b4.i.Y)
    @NotNull
    private final List<String> secondary;

    public Languages(@Nullable String str, @NotNull List<String> secondary) {
        Intrinsics.checkNotNullParameter(secondary, "secondary");
        this.primary = str;
        this.secondary = secondary;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Languages copy$default(Languages languages, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = languages.primary;
        }
        if ((i10 & 2) != 0) {
            list = languages.secondary;
        }
        return languages.copy(str, list);
    }

    @Nullable
    public final String component1() {
        return this.primary;
    }

    @NotNull
    public final List<String> component2() {
        return this.secondary;
    }

    @NotNull
    public final Languages copy(@Nullable String str, @NotNull List<String> secondary) {
        Intrinsics.checkNotNullParameter(secondary, "secondary");
        return new Languages(str, secondary);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Languages)) {
            return false;
        }
        Languages languages = (Languages) obj;
        return Intrinsics.areEqual(this.primary, languages.primary) && Intrinsics.areEqual(this.secondary, languages.secondary);
    }

    @Nullable
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final List<String> getSecondary() {
        return this.secondary;
    }

    public int hashCode() {
        String str = this.primary;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.secondary.hashCode();
    }

    @NotNull
    public String toString() {
        return "Languages(primary=" + this.primary + ", secondary=" + this.secondary + ')';
    }
}
