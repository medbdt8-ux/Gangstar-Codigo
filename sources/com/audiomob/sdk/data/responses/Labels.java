package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Labels {

    @SerializedName("close_ad_button")
    @NotNull
    private final String closeAdButton;

    @SerializedName("raise_volume_button")
    @NotNull
    private final String raiseVolumeButton;

    @SerializedName("raise_volume_notice")
    @NotNull
    private final String raiseVolumeNotice;

    @SerializedName("report_ad_button")
    @NotNull
    private final String reportAdButton;

    @SerializedName("unmute_notice")
    @NotNull
    private final String unmuteNotice;

    public Labels(@NotNull String raiseVolumeNotice, @NotNull String unmuteNotice, @NotNull String raiseVolumeButton, @NotNull String closeAdButton, @NotNull String reportAdButton) {
        Intrinsics.checkNotNullParameter(raiseVolumeNotice, "raiseVolumeNotice");
        Intrinsics.checkNotNullParameter(unmuteNotice, "unmuteNotice");
        Intrinsics.checkNotNullParameter(raiseVolumeButton, "raiseVolumeButton");
        Intrinsics.checkNotNullParameter(closeAdButton, "closeAdButton");
        Intrinsics.checkNotNullParameter(reportAdButton, "reportAdButton");
        this.raiseVolumeNotice = raiseVolumeNotice;
        this.unmuteNotice = unmuteNotice;
        this.raiseVolumeButton = raiseVolumeButton;
        this.closeAdButton = closeAdButton;
        this.reportAdButton = reportAdButton;
    }

    public static /* synthetic */ Labels copy$default(Labels labels, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = labels.raiseVolumeNotice;
        }
        if ((i10 & 2) != 0) {
            str2 = labels.unmuteNotice;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = labels.raiseVolumeButton;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = labels.closeAdButton;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = labels.reportAdButton;
        }
        return labels.copy(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.raiseVolumeNotice;
    }

    @NotNull
    public final String component2() {
        return this.unmuteNotice;
    }

    @NotNull
    public final String component3() {
        return this.raiseVolumeButton;
    }

    @NotNull
    public final String component4() {
        return this.closeAdButton;
    }

    @NotNull
    public final String component5() {
        return this.reportAdButton;
    }

    @NotNull
    public final Labels copy(@NotNull String raiseVolumeNotice, @NotNull String unmuteNotice, @NotNull String raiseVolumeButton, @NotNull String closeAdButton, @NotNull String reportAdButton) {
        Intrinsics.checkNotNullParameter(raiseVolumeNotice, "raiseVolumeNotice");
        Intrinsics.checkNotNullParameter(unmuteNotice, "unmuteNotice");
        Intrinsics.checkNotNullParameter(raiseVolumeButton, "raiseVolumeButton");
        Intrinsics.checkNotNullParameter(closeAdButton, "closeAdButton");
        Intrinsics.checkNotNullParameter(reportAdButton, "reportAdButton");
        return new Labels(raiseVolumeNotice, unmuteNotice, raiseVolumeButton, closeAdButton, reportAdButton);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Labels)) {
            return false;
        }
        Labels labels = (Labels) obj;
        return Intrinsics.areEqual(this.raiseVolumeNotice, labels.raiseVolumeNotice) && Intrinsics.areEqual(this.unmuteNotice, labels.unmuteNotice) && Intrinsics.areEqual(this.raiseVolumeButton, labels.raiseVolumeButton) && Intrinsics.areEqual(this.closeAdButton, labels.closeAdButton) && Intrinsics.areEqual(this.reportAdButton, labels.reportAdButton);
    }

    @NotNull
    public final String getCloseAdButton() {
        return this.closeAdButton;
    }

    @NotNull
    public final String getRaiseVolumeButton() {
        return this.raiseVolumeButton;
    }

    @NotNull
    public final String getRaiseVolumeNotice() {
        return this.raiseVolumeNotice;
    }

    @NotNull
    public final String getReportAdButton() {
        return this.reportAdButton;
    }

    @NotNull
    public final String getUnmuteNotice() {
        return this.unmuteNotice;
    }

    public int hashCode() {
        return (((((((this.raiseVolumeNotice.hashCode() * 31) + this.unmuteNotice.hashCode()) * 31) + this.raiseVolumeButton.hashCode()) * 31) + this.closeAdButton.hashCode()) * 31) + this.reportAdButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "Labels(raiseVolumeNotice=" + this.raiseVolumeNotice + ", unmuteNotice=" + this.unmuteNotice + ", raiseVolumeButton=" + this.raiseVolumeButton + ", closeAdButton=" + this.closeAdButton + ", reportAdButton=" + this.reportAdButton + ')';
    }
}
