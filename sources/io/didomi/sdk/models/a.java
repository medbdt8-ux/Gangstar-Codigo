package io.didomi.sdk.models;

import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.Didomi;
import io.didomi.sdk.models.CurrentUserStatus;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("purposes")
    @NotNull
    private final Map<String, CurrentUserStatus.PurposeStatus> f66665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName(Didomi.VIEW_VENDORS)
    @NotNull
    private final Map<String, CurrentUserStatus.VendorStatus> f66666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("consent_string")
    @NotNull
    private final String f66667c;

    public a() {
        this(null, null, null, 7, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f66665a, aVar.f66665a) && Intrinsics.areEqual(this.f66666b, aVar.f66666b) && Intrinsics.areEqual(this.f66667c, aVar.f66667c);
    }

    public int hashCode() {
        return (((this.f66665a.hashCode() * 31) + this.f66666b.hashCode()) * 31) + this.f66667c.hashCode();
    }

    @NotNull
    public String toString() {
        return "GppCurrentUserStatus(purposes=" + this.f66665a + ", vendors=" + this.f66666b + ", consentString=" + this.f66667c + ")";
    }

    public a(@NotNull Map<String, CurrentUserStatus.PurposeStatus> purposes, @NotNull Map<String, CurrentUserStatus.VendorStatus> vendors, @NotNull String consentString) {
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(consentString, "consentString");
        this.f66665a = purposes;
        this.f66666b = vendors;
        this.f66667c = consentString;
    }

    public /* synthetic */ a(Map map, Map map2, String str, int i10, l lVar) {
        this((i10 & 1) != 0 ? o0.emptyMap() : map, (i10 & 2) != 0 ? o0.emptyMap() : map2, (i10 & 4) != 0 ? "" : str);
    }
}
