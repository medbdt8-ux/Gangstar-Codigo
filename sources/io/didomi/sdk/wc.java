package io.didomi.sdk;

import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import com.ironsource.C3411b4;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class wc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("purposes")
    @NotNull
    private final zc f68334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName(Didomi.VIEW_VENDORS)
    @NotNull
    private final zc f68335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("user_id")
    @Nullable
    private final String f68336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("created")
    @NotNull
    private final String f68337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("updated")
    @NotNull
    private final String f68338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("source")
    @NotNull
    private final yc f68339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("action")
    @NotNull
    private final String f68340g;

    public wc(@NotNull zc purposes, @NotNull zc vendors, @Nullable String str, @NotNull String created, @NotNull String updated, @NotNull yc source, @NotNull String action) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(action, "action");
        this.f68334a = purposes;
        this.f68335b = vendors;
        this.f68336c = str;
        this.f68337d = created;
        this.f68338e = updated;
        this.f68339f = source;
        this.f68340g = action;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc)) {
            return false;
        }
        wc wcVar = (wc) obj;
        return Intrinsics.areEqual(this.f68334a, wcVar.f68334a) && Intrinsics.areEqual(this.f68335b, wcVar.f68335b) && Intrinsics.areEqual(this.f68336c, wcVar.f68336c) && Intrinsics.areEqual(this.f68337d, wcVar.f68337d) && Intrinsics.areEqual(this.f68338e, wcVar.f68338e) && Intrinsics.areEqual(this.f68339f, wcVar.f68339f) && Intrinsics.areEqual(this.f68340g, wcVar.f68340g);
    }

    public int hashCode() {
        int iHashCode = ((this.f68334a.hashCode() * 31) + this.f68335b.hashCode()) * 31;
        String str = this.f68336c;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f68337d.hashCode()) * 31) + this.f68338e.hashCode()) * 31) + this.f68339f.hashCode()) * 31) + this.f68340g.hashCode();
    }

    @NotNull
    public String toString() {
        return "QueryStringForWebView(purposes=" + this.f68334a + ", vendors=" + this.f68335b + ", userId=" + this.f68336c + ", created=" + this.f68337d + ", updated=" + this.f68338e + ", source=" + this.f68339f + ", action=" + this.f68340g + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wc(@NotNull JsonArray enabledPurposeIds, @NotNull JsonArray disabledPurposeIds, @NotNull JsonArray enabledPurposeLegIntIds, @NotNull JsonArray disabledPurposeLegIntIds, @NotNull JsonArray enabledVendorIds, @NotNull JsonArray disabledVendorIds, @NotNull JsonArray enabledVendorLegIntIds, @NotNull JsonArray disabledVendorLegIntIds, @Nullable String str, @NotNull String created, @NotNull String updated, @Nullable String str2) {
        this(new zc(new xc(enabledPurposeIds, disabledPurposeIds), new xc(enabledPurposeLegIntIds, disabledPurposeLegIntIds)), new zc(new xc(enabledVendorIds, disabledVendorIds), new xc(enabledVendorLegIntIds, disabledVendorLegIntIds)), str, created, updated, new yc(MBridgeConstans.DYNAMIC_VIEW_WX_APP, str2), C3411b4.i.K);
        Intrinsics.checkNotNullParameter(enabledPurposeIds, "enabledPurposeIds");
        Intrinsics.checkNotNullParameter(disabledPurposeIds, "disabledPurposeIds");
        Intrinsics.checkNotNullParameter(enabledPurposeLegIntIds, "enabledPurposeLegIntIds");
        Intrinsics.checkNotNullParameter(disabledPurposeLegIntIds, "disabledPurposeLegIntIds");
        Intrinsics.checkNotNullParameter(enabledVendorIds, "enabledVendorIds");
        Intrinsics.checkNotNullParameter(disabledVendorIds, "disabledVendorIds");
        Intrinsics.checkNotNullParameter(enabledVendorLegIntIds, "enabledVendorLegIntIds");
        Intrinsics.checkNotNullParameter(disabledVendorLegIntIds, "disabledVendorLegIntIds");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
    }
}
