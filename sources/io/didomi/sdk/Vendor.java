package io.didomi.sdk;

import androidx.annotation.Keep;
import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class Vendor {

    @SerializedName("featureIds")
    @NotNull
    private final List<String> featureIds;

    @SerializedName("flexiblePurposeIds")
    @NotNull
    private final List<String> flexiblePurposeIds;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @NotNull
    private final String f65136id;

    @SerializedName("isIAB")
    private final boolean isIAB;

    @SerializedName("legIntPurposeIds")
    @NotNull
    private final List<String> legIntPurposeIds;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("namespaces")
    @Nullable
    private final Namespaces namespaces;

    @SerializedName("policyUrl")
    @Nullable
    private final String policyUrl;

    @SerializedName("purposeIds")
    @NotNull
    private final List<String> purposeIds;

    @SerializedName("specialFeatureIds")
    @NotNull
    private final List<String> specialFeatureIds;

    @SerializedName("specialPurposeIds")
    @NotNull
    private final List<String> specialPurposeIds;

    @SerializedName("urls")
    @Nullable
    private final List<Url> urls;

    @Keep
    public static final class Namespaces implements ha {

        @SerializedName("iab2")
        @Nullable
        private String iab2;

        @SerializedName("num")
        @Nullable
        private Integer num;

        /* JADX WARN: Multi-variable type inference failed */
        public Namespaces() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Namespaces copy$default(Namespaces namespaces, String str, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = namespaces.iab2;
            }
            if ((i10 & 2) != 0) {
                num = namespaces.num;
            }
            return namespaces.copy(str, num);
        }

        @Nullable
        public final String component1() {
            return this.iab2;
        }

        @Nullable
        public final Integer component2() {
            return this.num;
        }

        @NotNull
        public final Namespaces copy(@Nullable String str, @Nullable Integer num) {
            return new Namespaces(str, num);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Namespaces)) {
                return false;
            }
            Namespaces namespaces = (Namespaces) obj;
            return Intrinsics.areEqual(this.iab2, namespaces.iab2) && Intrinsics.areEqual(this.num, namespaces.num);
        }

        @Nullable
        public final String getIab2() {
            return this.iab2;
        }

        @Override // io.didomi.sdk.ha
        @Nullable
        public Integer getNum() {
            return this.num;
        }

        public int hashCode() {
            String str = this.iab2;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.num;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public final void setIab2(@Nullable String str) {
            this.iab2 = str;
        }

        public void setNum(@Nullable Integer num) {
            this.num = num;
        }

        @NotNull
        public String toString() {
            return "Namespaces(iab2=" + this.iab2 + ", num=" + this.num + ")";
        }

        public Namespaces(@Nullable String str, @Nullable Integer num) {
            this.iab2 = str;
            this.num = num;
        }

        public /* synthetic */ Namespaces(String str, Integer num, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num);
        }
    }

    @Keep
    public static final class Url {

        @SerializedName("langId")
        @Nullable
        private final String langId;

        @SerializedName("legIntClaim")
        @Nullable
        private final String legIntClaim;

        @SerializedName(ShareConstants.WEB_DIALOG_PARAM_PRIVACY)
        @Nullable
        private final String privacy;

        public Url() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ Url copy$default(Url url, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = url.langId;
            }
            if ((i10 & 2) != 0) {
                str2 = url.privacy;
            }
            if ((i10 & 4) != 0) {
                str3 = url.legIntClaim;
            }
            return url.copy(str, str2, str3);
        }

        @Nullable
        public final String component1() {
            return this.langId;
        }

        @Nullable
        public final String component2() {
            return this.privacy;
        }

        @Nullable
        public final String component3() {
            return this.legIntClaim;
        }

        @NotNull
        public final Url copy(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return new Url(str, str2, str3);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Url)) {
                return false;
            }
            Url url = (Url) obj;
            return Intrinsics.areEqual(this.langId, url.langId) && Intrinsics.areEqual(this.privacy, url.privacy) && Intrinsics.areEqual(this.legIntClaim, url.legIntClaim);
        }

        @Nullable
        public final String getLangId() {
            return this.langId;
        }

        @Nullable
        public final String getLegIntClaim() {
            return this.legIntClaim;
        }

        @Nullable
        public final String getPrivacy() {
            return this.privacy;
        }

        public int hashCode() {
            String str = this.langId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.privacy;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.legIntClaim;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Url(langId=" + this.langId + ", privacy=" + this.privacy + ", legIntClaim=" + this.legIntClaim + ")";
        }

        public Url(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.langId = str;
            this.privacy = str2;
            this.legIntClaim = str3;
        }

        public /* synthetic */ Url(String str, String str2, String str3, int i10, kotlin.jvm.internal.l lVar) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, @Nullable String str, @NotNull List<String> purposeIds, @NotNull List<String> legIntPurposeIds, @NotNull List<String> featureIds, @NotNull List<String> flexiblePurposeIds, @NotNull List<String> specialFeatureIds, @NotNull List<String> specialPurposeIds, boolean z10) {
        this(id2, name, namespaces, str, purposeIds, legIntPurposeIds, featureIds, flexiblePurposeIds, specialFeatureIds, specialPurposeIds, null, z10, 1024, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(featureIds, "featureIds");
        Intrinsics.checkNotNullParameter(flexiblePurposeIds, "flexiblePurposeIds");
        Intrinsics.checkNotNullParameter(specialFeatureIds, "specialFeatureIds");
        Intrinsics.checkNotNullParameter(specialPurposeIds, "specialPurposeIds");
    }

    public static /* synthetic */ void getPrivacyPolicyUrl$annotations() {
    }

    @NotNull
    public final String component1() {
        return this.f65136id;
    }

    @NotNull
    public final List<String> component10() {
        return this.specialPurposeIds;
    }

    @Nullable
    public final List<Url> component11() {
        return this.urls;
    }

    public final boolean component12() {
        return this.isIAB;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @Nullable
    public final Namespaces component3() {
        return this.namespaces;
    }

    @Nullable
    public final String component4() {
        return this.policyUrl;
    }

    @NotNull
    public final List<String> component5() {
        return this.purposeIds;
    }

    @NotNull
    public final List<String> component6() {
        return this.legIntPurposeIds;
    }

    @NotNull
    public final List<String> component7() {
        return this.featureIds;
    }

    @NotNull
    public final List<String> component8() {
        return this.flexiblePurposeIds;
    }

    @NotNull
    public final List<String> component9() {
        return this.specialFeatureIds;
    }

    @NotNull
    public final Vendor copy(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, @Nullable String str, @NotNull List<String> purposeIds, @NotNull List<String> legIntPurposeIds, @NotNull List<String> featureIds, @NotNull List<String> flexiblePurposeIds, @NotNull List<String> specialFeatureIds, @NotNull List<String> specialPurposeIds, @Nullable List<Url> list, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(featureIds, "featureIds");
        Intrinsics.checkNotNullParameter(flexiblePurposeIds, "flexiblePurposeIds");
        Intrinsics.checkNotNullParameter(specialFeatureIds, "specialFeatureIds");
        Intrinsics.checkNotNullParameter(specialPurposeIds, "specialPurposeIds");
        return new Vendor(id2, name, namespaces, str, purposeIds, legIntPurposeIds, featureIds, flexiblePurposeIds, specialFeatureIds, specialPurposeIds, list, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vendor)) {
            return false;
        }
        Vendor vendor = (Vendor) obj;
        return Intrinsics.areEqual(this.f65136id, vendor.f65136id) && Intrinsics.areEqual(this.name, vendor.name) && Intrinsics.areEqual(this.namespaces, vendor.namespaces) && Intrinsics.areEqual(this.policyUrl, vendor.policyUrl) && Intrinsics.areEqual(this.purposeIds, vendor.purposeIds) && Intrinsics.areEqual(this.legIntPurposeIds, vendor.legIntPurposeIds) && Intrinsics.areEqual(this.featureIds, vendor.featureIds) && Intrinsics.areEqual(this.flexiblePurposeIds, vendor.flexiblePurposeIds) && Intrinsics.areEqual(this.specialFeatureIds, vendor.specialFeatureIds) && Intrinsics.areEqual(this.specialPurposeIds, vendor.specialPurposeIds) && Intrinsics.areEqual(this.urls, vendor.urls) && this.isIAB == vendor.isIAB;
    }

    @NotNull
    public final List<String> getFeatureIds() {
        return this.featureIds;
    }

    @NotNull
    public final List<String> getFlexiblePurposeIds() {
        return this.flexiblePurposeIds;
    }

    @NotNull
    public final String getId() {
        return this.f65136id;
    }

    @NotNull
    public final List<String> getLegIntPurposeIds() {
        return this.legIntPurposeIds;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Namespaces getNamespaces() {
        return this.namespaces;
    }

    @Nullable
    public final String getPolicyUrl() {
        return this.policyUrl;
    }

    @Nullable
    public final String getPrivacyPolicyUrl() {
        return this.policyUrl;
    }

    @NotNull
    public final List<String> getPurposeIds() {
        return this.purposeIds;
    }

    @NotNull
    public final List<String> getSpecialFeatureIds() {
        return this.specialFeatureIds;
    }

    @NotNull
    public final List<String> getSpecialPurposeIds() {
        return this.specialPurposeIds;
    }

    @Nullable
    public final List<Url> getUrls() {
        return this.urls;
    }

    public int hashCode() {
        int iHashCode = ((this.f65136id.hashCode() * 31) + this.name.hashCode()) * 31;
        Namespaces namespaces = this.namespaces;
        int iHashCode2 = (iHashCode + (namespaces == null ? 0 : namespaces.hashCode())) * 31;
        String str = this.policyUrl;
        int iHashCode3 = (((((((((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.purposeIds.hashCode()) * 31) + this.legIntPurposeIds.hashCode()) * 31) + this.featureIds.hashCode()) * 31) + this.flexiblePurposeIds.hashCode()) * 31) + this.specialFeatureIds.hashCode()) * 31) + this.specialPurposeIds.hashCode()) * 31;
        List<Url> list = this.urls;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.isIAB);
    }

    public final boolean isIAB() {
        return this.isIAB;
    }

    @NotNull
    public String toString() {
        return "Vendor(id=" + this.f65136id + ", name=" + this.name + ", namespaces=" + this.namespaces + ", policyUrl=" + this.policyUrl + ", purposeIds=" + this.purposeIds + ", legIntPurposeIds=" + this.legIntPurposeIds + ", featureIds=" + this.featureIds + ", flexiblePurposeIds=" + this.flexiblePurposeIds + ", specialFeatureIds=" + this.specialFeatureIds + ", specialPurposeIds=" + this.specialPurposeIds + ", urls=" + this.urls + ", isIAB=" + this.isIAB + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, @Nullable String str, @NotNull List<String> purposeIds, @NotNull List<String> legIntPurposeIds, @NotNull List<String> featureIds, @NotNull List<String> flexiblePurposeIds, @NotNull List<String> specialFeatureIds, boolean z10) {
        this(id2, name, namespaces, str, purposeIds, legIntPurposeIds, featureIds, flexiblePurposeIds, specialFeatureIds, null, null, z10, 1536, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(featureIds, "featureIds");
        Intrinsics.checkNotNullParameter(flexiblePurposeIds, "flexiblePurposeIds");
        Intrinsics.checkNotNullParameter(specialFeatureIds, "specialFeatureIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, @Nullable String str, @NotNull List<String> purposeIds, @NotNull List<String> legIntPurposeIds, @NotNull List<String> featureIds, @NotNull List<String> flexiblePurposeIds, boolean z10) {
        this(id2, name, namespaces, str, purposeIds, legIntPurposeIds, featureIds, flexiblePurposeIds, null, null, null, z10, 1792, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(featureIds, "featureIds");
        Intrinsics.checkNotNullParameter(flexiblePurposeIds, "flexiblePurposeIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, @Nullable String str, @NotNull List<String> purposeIds, @NotNull List<String> legIntPurposeIds, @NotNull List<String> featureIds, boolean z10) {
        this(id2, name, namespaces, str, purposeIds, legIntPurposeIds, featureIds, null, null, null, null, z10, 1920, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(featureIds, "featureIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, @Nullable String str, @NotNull List<String> purposeIds, @NotNull List<String> legIntPurposeIds, boolean z10) {
        this(id2, name, namespaces, str, purposeIds, legIntPurposeIds, null, null, null, null, null, z10, 1984, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, @Nullable String str, @NotNull List<String> purposeIds, boolean z10) {
        this(id2, name, namespaces, str, purposeIds, null, null, null, null, null, null, z10, 2016, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, @Nullable String str, boolean z10) {
        this(id2, name, namespaces, str, null, null, null, null, null, null, null, z10, 2032, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, boolean z10) {
        this(id2, name, namespaces, null, null, null, null, null, null, null, null, z10, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, @NotNull String name, boolean z10) {
        this(id2, name, null, null, null, null, null, null, null, null, null, z10, 2044, null);
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Vendor(@NotNull String id2, boolean z10) {
        this(id2, null, null, null, null, null, null, null, null, null, null, z10, 2046, null);
        Intrinsics.checkNotNullParameter(id2, "id");
    }

    public Vendor(boolean z10) {
        this(null, null, null, null, null, null, null, null, null, null, null, z10, 2047, null);
    }

    public Vendor(@NotNull String id2, @NotNull String name, @Nullable Namespaces namespaces, @Nullable String str, @NotNull List<String> purposeIds, @NotNull List<String> legIntPurposeIds, @NotNull List<String> featureIds, @NotNull List<String> flexiblePurposeIds, @NotNull List<String> specialFeatureIds, @NotNull List<String> specialPurposeIds, @Nullable List<Url> list, boolean z10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(purposeIds, "purposeIds");
        Intrinsics.checkNotNullParameter(legIntPurposeIds, "legIntPurposeIds");
        Intrinsics.checkNotNullParameter(featureIds, "featureIds");
        Intrinsics.checkNotNullParameter(flexiblePurposeIds, "flexiblePurposeIds");
        Intrinsics.checkNotNullParameter(specialFeatureIds, "specialFeatureIds");
        Intrinsics.checkNotNullParameter(specialPurposeIds, "specialPurposeIds");
        this.f65136id = id2;
        this.name = name;
        this.namespaces = namespaces;
        this.policyUrl = str;
        this.purposeIds = purposeIds;
        this.legIntPurposeIds = legIntPurposeIds;
        this.featureIds = featureIds;
        this.flexiblePurposeIds = flexiblePurposeIds;
        this.specialFeatureIds = specialFeatureIds;
        this.specialPurposeIds = specialPurposeIds;
        this.urls = list;
        this.isIAB = z10;
    }

    public /* synthetic */ Vendor(String str, String str2, Namespaces namespaces, String str3, List list, List list2, List list3, List list4, List list5, List list6, List list7, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? null : namespaces, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? kotlin.collections.b0.emptyList() : list, (i10 & 32) != 0 ? kotlin.collections.b0.emptyList() : list2, (i10 & 64) != 0 ? kotlin.collections.b0.emptyList() : list3, (i10 & 128) != 0 ? kotlin.collections.b0.emptyList() : list4, (i10 & 256) != 0 ? kotlin.collections.b0.emptyList() : list5, (i10 & 512) != 0 ? kotlin.collections.b0.emptyList() : list6, (i10 & 1024) != 0 ? null : list7, z10);
    }
}
